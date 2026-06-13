package B;

import android.view.WindowInsets;
import u.C0697c;

/* JADX INFO: loaded from: classes.dex */
public class Q extends P {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C0697c f51n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C0697c f52o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public C0697c f53p;

    public Q(W w, WindowInsets windowInsets) {
        super(w, windowInsets);
        this.f51n = null;
        this.f52o = null;
        this.f53p = null;
    }

    @Override // B.U
    public C0697c f() {
        if (this.f52o == null) {
            this.f52o = C0697c.b(this.f46c.getMandatorySystemGestureInsets());
        }
        return this.f52o;
    }

    @Override // B.U
    public C0697c h() {
        if (this.f51n == null) {
            this.f51n = C0697c.b(this.f46c.getSystemGestureInsets());
        }
        return this.f51n;
    }

    @Override // B.U
    public C0697c j() {
        if (this.f53p == null) {
            this.f53p = C0697c.b(this.f46c.getTappableElementInsets());
        }
        return this.f53p;
    }

    @Override // B.O, B.U
    public void p(C0697c c0697c) {
    }
}
