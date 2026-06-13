package p004B;

import android.view.WindowInsets;
import p165u.C2088c;

/* JADX INFO: renamed from: B.O */
/* JADX INFO: loaded from: classes.dex */
public class C0037O extends AbstractC0036N {

    /* JADX INFO: renamed from: m */
    public C2088c f52m;

    public C0037O(C0044W c0044w, WindowInsets windowInsets) {
        super(c0044w, windowInsets);
        this.f52m = null;
    }

    @Override // p004B.C0042U
    /* JADX INFO: renamed from: b */
    public C0044W mo101b() {
        return C0044W.m142a(this.f47c.consumeStableInsets(), null);
    }

    @Override // p004B.C0042U
    /* JADX INFO: renamed from: c */
    public C0044W mo102c() {
        return C0044W.m142a(this.f47c.consumeSystemWindowInsets(), null);
    }

    @Override // p004B.C0042U
    /* JADX INFO: renamed from: g */
    public final C2088c mo103g() {
        if (this.f52m == null) {
            WindowInsets windowInsets = this.f47c;
            this.f52m = C2088c.m3930a(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f52m;
    }

    @Override // p004B.C0042U
    /* JADX INFO: renamed from: k */
    public boolean mo104k() {
        return this.f47c.isConsumed();
    }

    @Override // p004B.C0042U
    /* JADX INFO: renamed from: p */
    public void mo105p(C2088c c2088c) {
        this.f52m = c2088c;
    }
}
