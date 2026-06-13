package p004B;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: renamed from: B.t */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0067t {
    /* JADX INFO: renamed from: a */
    public static C0044W m252a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        C0044W c0044wM142a = C0044W.m142a(rootWindowInsets, null);
        C0042U c0042u = c0044wM142a.f59a;
        c0042u.mo97o(c0044wM142a);
        c0042u.mo92d(view.getRootView());
        return c0044wM142a;
    }

    /* JADX INFO: renamed from: b */
    public static int m253b(View view) {
        return view.getScrollIndicators();
    }

    /* JADX INFO: renamed from: c */
    public static void m254c(View view, int i3) {
        view.setScrollIndicators(i3);
    }

    /* JADX INFO: renamed from: d */
    public static void m255d(View view, int i3, int i4) {
        view.setScrollIndicators(i3, i4);
    }
}
