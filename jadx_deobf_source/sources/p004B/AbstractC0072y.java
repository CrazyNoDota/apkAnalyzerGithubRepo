package p004B;

import android.view.View;

/* JADX INFO: renamed from: B.y */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0072y {
    /* JADX INFO: renamed from: a */
    public static int m288a(View view) {
        return view.getImportantForContentCapture();
    }

    /* JADX INFO: renamed from: b */
    public static CharSequence m289b(View view) {
        return view.getStateDescription();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m290c(View view) {
        return view.isImportantForContentCapture();
    }

    /* JADX INFO: renamed from: d */
    public static void m291d(View view, int i3) {
        view.setImportantForContentCapture(i3);
    }

    /* JADX INFO: renamed from: e */
    public static void m292e(View view, CharSequence charSequence) {
        view.setStateDescription(charSequence);
    }
}
