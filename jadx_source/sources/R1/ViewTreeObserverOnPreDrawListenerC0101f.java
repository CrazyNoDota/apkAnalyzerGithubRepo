package R1;

import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: R1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC0101f implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f1488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g f1489g;

    public ViewTreeObserverOnPreDrawListenerC0101f(g gVar, o oVar) {
        this.f1489g = gVar;
        this.f1488f = oVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        g gVar = this.f1489g;
        if (gVar.f1496h && gVar.f1494f != null) {
            this.f1488f.getViewTreeObserver().removeOnPreDrawListener(this);
            gVar.f1494f = null;
        }
        return gVar.f1496h;
    }
}
