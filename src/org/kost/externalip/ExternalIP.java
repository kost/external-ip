package org.kost.externalip;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.URL;
import java.util.Enumeration;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.preference.PreferenceManager;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class ExternalIP extends Activity implements OnClickListener {
	private EditText ip;
	private EditText aip;
	private final ExecutorService executor = Executors.newCachedThreadPool();
	private final Handler mainHandler = new Handler(Looper.getMainLooper());

	/** Called when the activity is first created. */
	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.main);
		Insets.apply(this);

		ip = (EditText) findViewById(R.id.extip);
		aip = (EditText) findViewById(R.id.androidip);

		Button btnRefresh = (Button) findViewById(R.id.btnRefresh);
		btnRefresh.setOnClickListener(this);

		Button btnPrefs = (Button) findViewById(R.id.btnPreferences);
		btnPrefs.setOnClickListener(this);

		Button btnCopyExtIP = (Button) findViewById(R.id.btnExtIP);
		btnCopyExtIP.setOnClickListener(this);

		Button btnCopyIntfIP = (Button) findViewById(R.id.btnIntfIP);
		btnCopyIntfIP.setOnClickListener(this);

		updateIP();
	}

	private void updateIP() {
		final Context context = getApplicationContext();
		ip.setText(getString(R.string.info_please_wait));
		aip.setText(getString(R.string.info_please_wait));

		executor.execute(() -> {
			final String extIP = getCurrentIP(context);
			mainHandler.post(() -> {
				if (isFinishing() || isDestroyed()) {
					return;
				}
				ip.setText(extIP);
				Toast.makeText(context, "External IP refreshed", Toast.LENGTH_SHORT).show();
			});
		});

		executor.execute(() -> {
			final String andIP = getAndroidIP();
			mainHandler.post(() -> {
				if (isFinishing() || isDestroyed()) {
					return;
				}
				aip.setText(andIP == null || andIP.isEmpty() ? getString(R.string.info_error) : andIP);
				Toast.makeText(context, "Android IP refreshed", Toast.LENGTH_SHORT).show();
			});
		});
	}

	@Override
	protected void onDestroy() {
		super.onDestroy();
		executor.shutdownNow();
	}

	private void copyToClipboard(CharSequence text) {
		ClipboardManager clipboard = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
		clipboard.setPrimaryClip(ClipData.newPlainText(getString(R.string.app_name), text));

		Toast.makeText(
				getApplicationContext(),
				getString(R.string.toast_copied) + " " + text + " "
						+ getString(R.string.toast_to_clipboard),
				Toast.LENGTH_SHORT).show();
	}

	private void copyExtIP() {
		copyToClipboard(ip.getText().toString());
	}

	private void copyIntfIP() {
		copyToClipboard(aip.getText().toString());
	}

	public void onClick(View v) {
		int id = v.getId();
		if (id == R.id.btnPreferences) {
			startActivity(new Intent(this, PrefsActivity.class));
		} else if (id == R.id.btnRefresh) {
			updateIP();
		} else if (id == R.id.btnExtIP) {
			copyExtIP();
		} else if (id == R.id.btnIntfIP) {
			copyIntfIP();
		}
	}

	private String getAndroidIP() {
		try {
			String interfaces = "";
			for (Enumeration<NetworkInterface> en = NetworkInterface
					.getNetworkInterfaces(); en.hasMoreElements();) {
				NetworkInterface intf = en.nextElement();
				for (Enumeration<InetAddress> enumIpAddr = intf
						.getInetAddresses(); enumIpAddr.hasMoreElements();) {
					InetAddress inetAddress = enumIpAddr.nextElement();
					if (!inetAddress.isLoopbackAddress()
							&& inetAddress instanceof Inet4Address) {
						interfaces = interfaces
								+ inetAddress.getHostAddress()
								+ "\n";
					}
				}
			}
			return interfaces.trim();
		} catch (SocketException ex) {
		}
		return null;
	}

	@SuppressWarnings("deprecation")
	private String getCurrentIP(Context context) {
		SharedPreferences prefs = PreferenceManager
				.getDefaultSharedPreferences(context);
		String useurl = prefs.getString("remoteurl", "").trim();
		if (useurl.isEmpty()) {
			useurl = prefs.getString("remoteurllist", "https://wtfismyip.com/text");
		}

		HttpURLConnection conn = null;
		try {
			conn = (HttpURLConnection) new URL(useurl).openConnection();
			conn.setConnectTimeout(10000);
			conn.setReadTimeout(10000);
			conn.setRequestProperty("User-Agent", "ExternalIP-Android");

			int code = conn.getResponseCode();
			if (code != HttpURLConnection.HTTP_OK) {
				return getString(R.string.info_error) + " HTTP " + code;
			}

			InputStream in = conn.getInputStream();
			ByteArrayOutputStream out = new ByteArrayOutputStream();
			byte[] buf = new byte[256];
			int n;
			while ((n = in.read(buf)) != -1) {
				out.write(buf, 0, n);
				if (out.size() >= 1024) {
					return getString(R.string.info_response_long);
				}
			}
			return out.toString("UTF-8").trim();
		} catch (Exception e) {
			return getString(R.string.info_error);
		} finally {
			if (conn != null) {
				conn.disconnect();
			}
		}
	}
}
