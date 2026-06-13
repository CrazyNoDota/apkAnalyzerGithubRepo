package p004B;

import android.view.WindowInsets;
import p165u.C2088c;

/* JADX INFO: renamed from: B.K */
/* JADX INFO: loaded from: classes.dex */
public class C0033K extends AbstractC0035M {

    /* JADX INFO: renamed from: a */
    public final WindowInsets.Builder f41a = AbstractC0032J.m69h();

    @Override // p004B.AbstractC0035M
    /* JADX INFO: renamed from: b */
    public C0044W mo55b() {
        m88a();
        C0044W c0044wM142a = C0044W.m142a(this.f41a.build(), null);
        c0044wM142a.f59a.mo96n(null);
        return c0044wM142a;
    }

    @Override // p004B.AbstractC0035M
    /* JADX INFO: renamed from: c */
    public void mo56c(C2088c c2088c) {
        this.f41a.setStableInsets(c2088c.m3932c());
    }

    @Override // p004B.AbstractC0035M
    /* JADX INFO: renamed from: d */
    public void mo57d(C2088c c2088c) {
        this.f41a.setSystemWindowInsets(c2088c.m3932c());
    }
}
