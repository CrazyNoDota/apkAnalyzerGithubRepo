package p066R1;

import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: R1.f */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC0659f implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0668o f1552f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C0660g f1553g;

    public ViewTreeObserverOnPreDrawListenerC0659f(C0660g c0660g, C0668o c0668o) {
        this.f1553g = c0660g;
        this.f1552f = c0668o;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        C0660g c0660g = this.f1553g;
        if (c0660g.f1561h && c0660g.f1559f != null) {
            this.f1552f.getViewTreeObserver().removeOnPreDrawListener(this);
            c0660g.f1559f = null;
        }
        return c0660g.f1561h;
    }
}
