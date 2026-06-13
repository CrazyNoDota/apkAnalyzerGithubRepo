package io.flutter.view;

import android.view.accessibility.AccessibilityManager;
import p008C.C0087k;
import p066R1.C0668o;

/* JADX INFO: renamed from: io.flutter.view.c */
/* JADX INFO: loaded from: classes.dex */
public final class AccessibilityManagerTouchExplorationStateChangeListenerC1508c implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AccessibilityManager f4130a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1512g f4131b;

    public AccessibilityManagerTouchExplorationStateChangeListenerC1508c(C1512g c1512g, AccessibilityManager accessibilityManager) {
        this.f4131b = c1512g;
        this.f4130a = accessibilityManager;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z3) {
        C1512g c1512g = this.f4131b;
        if (c1512g.f4238u) {
            return;
        }
        boolean z4 = false;
        if (!z3) {
            c1512g.m3232j(false);
            C1511f c1511f = c1512g.f4233p;
            if (c1511f != null) {
                c1512g.m3230h(c1511f.f4191b, 256);
                c1512g.f4233p = null;
            }
        }
        C0087k c0087k = c1512g.f4236s;
        if (c0087k != null) {
            boolean zIsEnabled = this.f4130a.isEnabled();
            C0668o c0668o = (C0668o) c0087k.f107g;
            if (c0668o.f1597m.f1692b.f3934a.getIsSoftwareRenderingEnabled()) {
                c0668o.setWillNotDraw(false);
                return;
            }
            if (!zIsEnabled && !z3) {
                z4 = true;
            }
            c0668o.setWillNotDraw(z4);
        }
    }
}
