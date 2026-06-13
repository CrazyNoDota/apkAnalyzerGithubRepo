package io.flutter.view;

import android.view.accessibility.AccessibilityManager;

/* JADX INFO: loaded from: classes.dex */
public final class c implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccessibilityManager f3950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f3951b;

    public c(g gVar, AccessibilityManager accessibilityManager) {
        this.f3951b = gVar;
        this.f3950a = accessibilityManager;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z3) {
        g gVar = this.f3951b;
        if (gVar.f4052u) {
            return;
        }
        boolean z4 = false;
        if (!z3) {
            gVar.j(false);
            f fVar = gVar.f4047p;
            if (fVar != null) {
                gVar.h(fVar.f4008b, 256);
                gVar.f4047p = null;
            }
        }
        C.k kVar = gVar.f4050s;
        if (kVar != null) {
            boolean zIsEnabled = this.f3950a.isEnabled();
            R1.o oVar = (R1.o) kVar.f99g;
            if (oVar.f1532m.f1622b.f3762a.getIsSoftwareRenderingEnabled()) {
                oVar.setWillNotDraw(false);
                return;
            }
            if (!zIsEnabled && !z3) {
                z4 = true;
            }
            oVar.setWillNotDraw(z4);
        }
    }
}
