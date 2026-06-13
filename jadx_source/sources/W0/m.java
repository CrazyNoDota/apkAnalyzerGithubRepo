package W0;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class m implements n, e, d, b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1908f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f1909g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Executor f1910h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f1911i;

    public m(o oVar, b bVar) {
        this.f1908f = 0;
        this.f1909g = new Object();
        this.f1910h = oVar;
        this.f1911i = bVar;
    }

    private final void c(h hVar) {
        if (hVar.f() || ((q) hVar).f1917d) {
            return;
        }
        synchronized (this.f1909g) {
            try {
                if (((d) this.f1911i) == null) {
                    return;
                }
                ((o) this.f1910h).getClass();
                synchronized (this.f1909g) {
                    try {
                        d dVar = (d) this.f1911i;
                        if (dVar != null) {
                            Exception excB = hVar.b();
                            G0.o.f(excB);
                            dVar.d(excB);
                        }
                    } finally {
                    }
                }
            } finally {
            }
        }
    }

    @Override // W0.n
    public final void a(h hVar) {
        switch (this.f1908f) {
            case 0:
                if (((q) hVar).f1917d) {
                    synchronized (this.f1909g) {
                        try {
                            if (((b) this.f1911i) != null) {
                                ((o) this.f1910h).getClass();
                                synchronized (this.f1909g) {
                                    try {
                                        b bVar = (b) this.f1911i;
                                        if (bVar != null) {
                                            bVar.b();
                                        }
                                    } finally {
                                    }
                                    break;
                                }
                            }
                        } finally {
                        }
                    }
                    return;
                }
                return;
            case 1:
                synchronized (this.f1909g) {
                    break;
                }
                this.f1910h.execute(new C0.j(this, hVar, 6, false));
                return;
            case 2:
                c(hVar);
                return;
            case 3:
                if (hVar.f()) {
                    synchronized (this.f1909g) {
                        try {
                            if (((e) this.f1911i) != null) {
                                this.f1910h.execute(new C0.j(this, hVar, 7, false));
                            }
                        } finally {
                        }
                    }
                    return;
                }
                return;
            default:
                this.f1910h.execute(new C0.j(this, hVar, 8, false));
                return;
        }
    }

    @Override // W0.b
    public void b() {
        ((q) this.f1911i).n();
    }

    @Override // W0.d
    public void d(Exception exc) {
        ((q) this.f1911i).l(exc);
    }

    @Override // W0.e
    public void p(Object obj) {
        ((q) this.f1911i).m(obj);
    }

    public m(o oVar, d dVar) {
        this.f1908f = 2;
        this.f1909g = new Object();
        this.f1910h = oVar;
        this.f1911i = dVar;
    }

    public m(Executor executor, c cVar) {
        this.f1908f = 1;
        this.f1909g = new Object();
        this.f1910h = executor;
        this.f1911i = cVar;
    }

    public m(Executor executor, e eVar) {
        this.f1908f = 3;
        this.f1909g = new Object();
        this.f1910h = executor;
        this.f1911i = eVar;
    }

    public m(Executor executor, g gVar, q qVar) {
        this.f1908f = 4;
        this.f1910h = executor;
        this.f1909g = gVar;
        this.f1911i = qVar;
    }
}
