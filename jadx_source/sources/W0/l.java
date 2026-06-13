package W0;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class l implements n, e, d, b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1904f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Executor f1905g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f1906h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q f1907i;

    public /* synthetic */ l(Executor executor, a aVar, q qVar, int i3) {
        this.f1904f = i3;
        this.f1905g = executor;
        this.f1906h = aVar;
        this.f1907i = qVar;
    }

    @Override // W0.n
    public final void a(h hVar) {
        switch (this.f1904f) {
            case 0:
                this.f1905g.execute(new C0.j(this, hVar, 4, false));
                break;
            default:
                this.f1905g.execute(new C0.j(this, hVar, 5, false));
                break;
        }
    }

    @Override // W0.b
    public void b() {
        this.f1907i.n();
    }

    @Override // W0.d
    public void d(Exception exc) {
        this.f1907i.l(exc);
    }

    @Override // W0.e
    public void p(Object obj) {
        this.f1907i.m(obj);
    }
}
