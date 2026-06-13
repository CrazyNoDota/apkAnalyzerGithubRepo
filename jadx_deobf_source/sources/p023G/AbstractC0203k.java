package p023G;

import android.widget.PopupWindow;

/* JADX INFO: renamed from: G.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0203k {
    /* JADX INFO: renamed from: a */
    public static boolean m593a(PopupWindow popupWindow) {
        return popupWindow.getOverlapAnchor();
    }

    /* JADX INFO: renamed from: b */
    public static int m594b(PopupWindow popupWindow) {
        return popupWindow.getWindowLayoutType();
    }

    /* JADX INFO: renamed from: c */
    public static void m595c(PopupWindow popupWindow, boolean z3) {
        popupWindow.setOverlapAnchor(z3);
    }

    /* JADX INFO: renamed from: d */
    public static void m596d(PopupWindow popupWindow, int i3) {
        popupWindow.setWindowLayoutType(i3);
    }
}
