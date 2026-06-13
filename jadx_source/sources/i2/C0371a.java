package i2;

import R1.AbstractActivityC0099d;
import android.content.Context;
import m0.C0543d;

/* JADX INFO: renamed from: i2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0371a implements X1.a, Y1.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0370G f3633f;

    @Override // Y1.a
    public final void b() {
        C0370G c0370g = this.f3633f;
        c0370g.f3629h = null;
        C0543d c0543d = c0370g.f3627f;
        if (c0543d != null) {
            c0543d.d();
            c0370g.f3627f = null;
        }
    }

    @Override // Y1.a
    public final void c() {
        this.f3633f.f3629h = null;
    }

    @Override // X1.a
    public final void d(I1.C c3) {
        C0370G.d((b2.g) c3.f513g, null);
        this.f3633f = null;
    }

    @Override // Y1.a
    public final void e(e1.n nVar) {
        ((AbstractActivityC0099d) nVar.f3353a).getIntent().putExtra("PROXY_PACKAGE", "io.flutter.plugins.inapppurchase");
        this.f3633f.f3629h = (AbstractActivityC0099d) nVar.f3353a;
    }

    @Override // Y1.a
    public final void f(e1.n nVar) {
        e(nVar);
    }

    @Override // X1.a
    public final void g(I1.C c3) {
        b2.g gVar = (b2.g) c3.f513g;
        C0370G c0370g = new C0370G((Context) c3.f512f, new b0.o(3, gVar), new y1.d(12));
        this.f3633f = c0370g;
        C0370G.d(gVar, c0370g);
    }
}
