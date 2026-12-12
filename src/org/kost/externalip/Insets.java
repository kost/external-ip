package org.kost.externalip;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/** Pads the content view so it is not drawn under system bars (edge-to-edge is enforced on API 35+). */
final class Insets {
	private Insets() {
	}

	static void apply(Activity activity) {
		if (Build.VERSION.SDK_INT < 30) {
			return;
		}
		final View content = activity.findViewById(android.R.id.content);
		final int l = content.getPaddingLeft(), t = content.getPaddingTop(),
				r = content.getPaddingRight(), b = content.getPaddingBottom();
		content.setOnApplyWindowInsetsListener((v, insets) -> {
			android.graphics.Insets i = insets.getInsets(WindowInsets.Type.systemBars()
					| WindowInsets.Type.displayCutout() | WindowInsets.Type.ime());
			v.setPadding(l + i.left, t + i.top, r + i.right, b + i.bottom);
			return insets;
		});
		content.requestApplyInsets();
	}
}
