package p008C;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: renamed from: C.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0082f {
    /* JADX INFO: renamed from: a */
    public static Object m346a(int i3, float f2, float f3, float f4) {
        return new AccessibilityNodeInfo.RangeInfo(i3, f2, f3, f4);
    }

    /* JADX INFO: renamed from: b */
    public static CharSequence m347b(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getStateDescription();
    }

    /* JADX INFO: renamed from: c */
    public static void m348c(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
        accessibilityNodeInfo.setStateDescription(charSequence);
    }
}
