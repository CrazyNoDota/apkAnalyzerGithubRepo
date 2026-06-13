package p008C;

import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: renamed from: C.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0081e {

    /* JADX INFO: renamed from: c */
    public static final C0081e f98c;

    /* JADX INFO: renamed from: d */
    public static final C0081e f99d;

    /* JADX INFO: renamed from: e */
    public static final C0081e f100e;

    /* JADX INFO: renamed from: f */
    public static final C0081e f101f;

    /* JADX INFO: renamed from: a */
    public final Object f102a;

    /* JADX INFO: renamed from: b */
    public final int f103b;

    static {
        new C0081e(null, 1, null);
        new C0081e(null, 2, null);
        new C0081e(null, 4, null);
        new C0081e(null, 8, null);
        new C0081e(null, 16, null);
        new C0081e(null, 32, null);
        new C0081e(null, 64, null);
        new C0081e(null, 128, null);
        new C0081e(null, 256, AbstractC0088l.class);
        new C0081e(null, 512, AbstractC0088l.class);
        new C0081e(null, 1024, AbstractC0089m.class);
        new C0081e(null, 2048, AbstractC0089m.class);
        f98c = new C0081e(null, 4096, null);
        f99d = new C0081e(null, 8192, null);
        new C0081e(null, 16384, null);
        new C0081e(null, 32768, null);
        new C0081e(null, 65536, null);
        new C0081e(null, 131072, AbstractC0093q.class);
        new C0081e(null, 262144, null);
        new C0081e(null, 524288, null);
        new C0081e(null, 1048576, null);
        new C0081e(null, 2097152, AbstractC0094r.class);
        int i3 = Build.VERSION.SDK_INT;
        new C0081e(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null);
        new C0081e(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, AbstractC0091o.class);
        f100e = new C0081e(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null);
        new C0081e(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null);
        f101f = new C0081e(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null);
        new C0081e(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null);
        new C0081e(i3 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null);
        new C0081e(i3 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null);
        new C0081e(i3 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null);
        new C0081e(i3 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null);
        new C0081e(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null);
        new C0081e(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, AbstractC0092p.class);
        new C0081e(i3 >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, R.id.accessibilityActionMoveWindow, AbstractC0090n.class);
        new C0081e(i3 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null);
        new C0081e(i3 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null);
        new C0081e(i3 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null);
        new C0081e(i3 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null);
        new C0081e(i3 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null);
        new C0081e(i3 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null);
        new C0081e(i3 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null);
        new C0081e(i3 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null);
        new C0081e(i3 >= 34 ? AbstractC0084h.m359a() : null, R.id.accessibilityActionScrollInDirection, null);
    }

    public C0081e(Object obj, int i3, Class cls) {
        this.f103b = i3;
        if (obj == null) {
            this.f102a = new AccessibilityNodeInfo.AccessibilityAction(i3, null);
        } else {
            this.f102a = obj;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C0081e)) {
            return false;
        }
        Object obj2 = ((C0081e) obj).f102a;
        Object obj3 = this.f102a;
        return obj3 == null ? obj2 == null : obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.f102a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String strM371b = C0086j.m371b(this.f103b);
        if (strM371b.equals("ACTION_UNKNOWN")) {
            Object obj = this.f102a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                strM371b = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb.append(strM371b);
        return sb.toString();
    }
}
