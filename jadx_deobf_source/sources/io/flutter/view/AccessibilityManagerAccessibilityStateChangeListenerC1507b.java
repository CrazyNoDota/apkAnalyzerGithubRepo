package io.flutter.view;

import android.view.accessibility.AccessibilityManager;
import io.flutter.embedding.engine.FlutterJNI;
import p008C.C0087k;
import p009C0.C0098d;
import p066R1.C0668o;

/* JADX INFO: renamed from: io.flutter.view.b */
/* JADX INFO: loaded from: classes.dex */
public final class AccessibilityManagerAccessibilityStateChangeListenerC1507b implements AccessibilityManager.AccessibilityStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1512g f4129a;

    public AccessibilityManagerAccessibilityStateChangeListenerC1507b(C1512g c1512g) {
        this.f4129a = c1512g;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z3) {
        C1512g c1512g = this.f4129a;
        if (c1512g.f4238u) {
            return;
        }
        boolean z4 = false;
        C0098d c0098d = c1512g.f4219b;
        if (z3) {
            C1506a c1506a = c1512g.f4239v;
            c0098d.f126i = c1506a;
            ((FlutterJNI) c0098d.f124g).setAccessibilityDelegate(c1506a);
            ((FlutterJNI) c0098d.f124g).setSemanticsEnabled(true);
        } else {
            c1512g.m3232j(false);
            c0098d.f126i = null;
            ((FlutterJNI) c0098d.f124g).setAccessibilityDelegate(null);
            ((FlutterJNI) c0098d.f124g).setSemanticsEnabled(false);
        }
        C0087k c0087k = c1512g.f4236s;
        if (c0087k != null) {
            boolean zIsTouchExplorationEnabled = c1512g.f4220c.isTouchExplorationEnabled();
            C0668o c0668o = (C0668o) c0087k.f107g;
            if (c0668o.f1597m.f1692b.f3934a.getIsSoftwareRenderingEnabled()) {
                c0668o.setWillNotDraw(false);
                return;
            }
            if (!z3 && !zIsTouchExplorationEnabled) {
                z4 = true;
            }
            c0668o.setWillNotDraw(z4);
        }
    }
}
