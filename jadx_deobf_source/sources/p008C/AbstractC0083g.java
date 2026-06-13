package p008C;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: renamed from: C.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0083g {
    /* JADX INFO: renamed from: a */
    public static C0085i m349a(boolean z3, int i3, int i4, int i5, int i6, boolean z4, String str, String str2) {
        new AccessibilityNodeInfo.CollectionItemInfo.Builder().setHeading(z3).setColumnIndex(i3).setRowIndex(i4).setColumnSpan(i5).setRowSpan(i6).setSelected(z4).setRowTitle(str).setColumnTitle(str2).build();
        return new C0085i();
    }

    /* JADX INFO: renamed from: b */
    public static C0086j m350b(AccessibilityNodeInfo accessibilityNodeInfo, int i3, int i4) {
        AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i3, i4);
        if (child != null) {
            return new C0086j(child, 0);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static String m351c(Object obj) {
        return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getColumnTitle();
    }

    /* JADX INFO: renamed from: d */
    public static String m352d(Object obj) {
        return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getRowTitle();
    }

    /* JADX INFO: renamed from: e */
    public static AccessibilityNodeInfo.ExtraRenderingInfo m353e(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getExtraRenderingInfo();
    }

    /* JADX INFO: renamed from: f */
    public static C0086j m354f(AccessibilityNodeInfo accessibilityNodeInfo, int i3) {
        AccessibilityNodeInfo parent = accessibilityNodeInfo.getParent(i3);
        if (parent != null) {
            return new C0086j(parent, 0);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static String m355g(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getUniqueId();
    }

    /* JADX INFO: renamed from: h */
    public static boolean m356h(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isTextSelectable();
    }

    /* JADX INFO: renamed from: i */
    public static void m357i(AccessibilityNodeInfo accessibilityNodeInfo, boolean z3) {
        accessibilityNodeInfo.setTextSelectable(z3);
    }

    /* JADX INFO: renamed from: j */
    public static void m358j(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        accessibilityNodeInfo.setUniqueId(str);
    }
}
