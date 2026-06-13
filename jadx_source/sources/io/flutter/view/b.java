package io.flutter.view;

import android.view.accessibility.AccessibilityManager;
import io.flutter.embedding.engine.FlutterJNI;

/* JADX INFO: loaded from: classes.dex */
public final class b implements AccessibilityManager.AccessibilityStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f3949a;

    public b(g gVar) {
        this.f3949a = gVar;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z3) {
        g gVar = this.f3949a;
        if (gVar.f4052u) {
            return;
        }
        boolean z4 = false;
        C0.d dVar = gVar.f4034b;
        if (z3) {
            a aVar = gVar.f4053v;
            dVar.f117i = aVar;
            ((FlutterJNI) dVar.f115g).setAccessibilityDelegate(aVar);
            ((FlutterJNI) dVar.f115g).setSemanticsEnabled(true);
        } else {
            gVar.j(false);
            dVar.f117i = null;
            ((FlutterJNI) dVar.f115g).setAccessibilityDelegate(null);
            ((FlutterJNI) dVar.f115g).setSemanticsEnabled(false);
        }
        C.k kVar = gVar.f4050s;
        if (kVar != null) {
            boolean zIsTouchExplorationEnabled = gVar.f4035c.isTouchExplorationEnabled();
            R1.o oVar = (R1.o) kVar.f99g;
            if (oVar.f1532m.f1622b.f3762a.getIsSoftwareRenderingEnabled()) {
                oVar.setWillNotDraw(false);
                return;
            }
            if (!z3 && !zIsTouchExplorationEnabled) {
                z4 = true;
            }
            oVar.setWillNotDraw(z4);
        }
    }
}
