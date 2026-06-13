package p004B;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: renamed from: B.q */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0064q {
    /* JADX INFO: renamed from: a */
    public static WindowInsets m223a(View view, WindowInsets windowInsets) {
        return view.dispatchApplyWindowInsets(windowInsets);
    }

    /* JADX INFO: renamed from: b */
    public static WindowInsets m224b(View view, WindowInsets windowInsets) {
        return view.onApplyWindowInsets(windowInsets);
    }

    /* JADX INFO: renamed from: c */
    public static void m225c(View view) {
        view.requestApplyInsets();
    }
}
