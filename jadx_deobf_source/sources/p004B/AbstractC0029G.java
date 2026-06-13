package p004B;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: renamed from: B.G */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0029G {
    /* JADX INFO: renamed from: a */
    public static boolean m47a(ViewParent viewParent, View view, float f2, float f3, boolean z3) {
        return viewParent.onNestedFling(view, f2, f3, z3);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m48b(ViewParent viewParent, View view, float f2, float f3) {
        return viewParent.onNestedPreFling(view, f2, f3);
    }

    /* JADX INFO: renamed from: c */
    public static void m49c(ViewParent viewParent, View view, int i3, int i4, int[] iArr) {
        viewParent.onNestedPreScroll(view, i3, i4, iArr);
    }

    /* JADX INFO: renamed from: d */
    public static void m50d(ViewParent viewParent, View view, int i3, int i4, int i5, int i6) {
        viewParent.onNestedScroll(view, i3, i4, i5, i6);
    }

    /* JADX INFO: renamed from: e */
    public static void m51e(ViewParent viewParent, View view, View view2, int i3) {
        viewParent.onNestedScrollAccepted(view, view2, i3);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m52f(ViewParent viewParent, View view, View view2, int i3) {
        return viewParent.onStartNestedScroll(view, view2, i3);
    }

    /* JADX INFO: renamed from: g */
    public static void m53g(ViewParent viewParent, View view) {
        viewParent.onStopNestedScroll(view);
    }
}
