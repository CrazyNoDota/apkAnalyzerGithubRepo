package p004B;

import android.view.WindowInsets;
import p165u.C2088c;

/* JADX INFO: renamed from: B.Q */
/* JADX INFO: loaded from: classes.dex */
public class C0039Q extends C0038P {

    /* JADX INFO: renamed from: n */
    public C2088c f53n;

    /* JADX INFO: renamed from: o */
    public C2088c f54o;

    /* JADX INFO: renamed from: p */
    public C2088c f55p;

    public C0039Q(C0044W c0044w, WindowInsets windowInsets) {
        super(c0044w, windowInsets);
        this.f53n = null;
        this.f54o = null;
        this.f55p = null;
    }

    @Override // p004B.C0042U
    /* JADX INFO: renamed from: f */
    public C2088c mo108f() {
        if (this.f54o == null) {
            this.f54o = C2088c.m3931b(this.f47c.getMandatorySystemGestureInsets());
        }
        return this.f54o;
    }

    @Override // p004B.C0042U
    /* JADX INFO: renamed from: h */
    public C2088c mo109h() {
        if (this.f53n == null) {
            this.f53n = C2088c.m3931b(this.f47c.getSystemGestureInsets());
        }
        return this.f53n;
    }

    @Override // p004B.C0042U
    /* JADX INFO: renamed from: j */
    public C2088c mo110j() {
        if (this.f55p == null) {
            this.f55p = C2088c.m3931b(this.f47c.getTappableElementInsets());
        }
        return this.f55p;
    }

    @Override // p004B.C0037O, p004B.C0042U
    /* JADX INFO: renamed from: p */
    public void mo105p(C2088c c2088c) {
    }
}
