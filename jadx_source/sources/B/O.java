package B;

import android.view.WindowInsets;
import u.C0697c;

/* JADX INFO: loaded from: classes.dex */
public class O extends N {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0697c f50m;

    public O(W w, WindowInsets windowInsets) {
        super(w, windowInsets);
        this.f50m = null;
    }

    @Override // B.U
    public W b() {
        return W.a(this.f46c.consumeStableInsets(), null);
    }

    @Override // B.U
    public W c() {
        return W.a(this.f46c.consumeSystemWindowInsets(), null);
    }

    @Override // B.U
    public final C0697c g() {
        if (this.f50m == null) {
            WindowInsets windowInsets = this.f46c;
            this.f50m = C0697c.a(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f50m;
    }

    @Override // B.U
    public boolean k() {
        return this.f46c.isConsumed();
    }

    @Override // B.U
    public void p(C0697c c0697c) {
        this.f50m = c0697c;
    }
}
