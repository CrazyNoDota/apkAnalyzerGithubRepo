package K2;

import I2.AbstractC0066w;
import I2.C0050f;
import I2.m0;
import N2.u;
import N2.v;
import N2.w;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import r2.InterfaceC0675i;

/* JADX INFO: loaded from: classes.dex */
public final class a implements m0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f971f = d.f1000p;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0050f f972g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b f973h;

    public a(b bVar) {
        this.f973h = bVar;
    }

    @Override // I2.m0
    public final void a(u uVar, int i3) {
        C0050f c0050f = this.f972g;
        if (c0050f != null) {
            c0050f.a(uVar, i3);
        }
    }

    public final Object b(L2.f fVar) throws Throwable {
        C0050f c0050f;
        Boolean bool;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b.f979m;
        b bVar = this.f973h;
        j jVar = (j) atomicReferenceFieldUpdater.get(bVar);
        while (true) {
            bVar.getClass();
            if (bVar.r(b.f974h.get(bVar), true)) {
                this.f971f = d.f996l;
                Throwable thM = bVar.m();
                if (thM == null) {
                    return Boolean.FALSE;
                }
                int i3 = v.f1274a;
                throw thM;
            }
            long andIncrement = b.f975i.getAndIncrement(bVar);
            long j3 = d.f987b;
            long j4 = andIncrement / j3;
            int i4 = (int) (andIncrement % j3);
            if (jVar.f1273h != j4) {
                j jVarK = bVar.k(j4, jVar);
                if (jVarK == null) {
                    continue;
                } else {
                    jVar = jVarK;
                }
            }
            Object objA = bVar.A(jVar, i4, andIncrement, null);
            w wVar = d.f997m;
            if (objA == wVar) {
                throw new IllegalStateException("unreachable");
            }
            w wVar2 = d.f999o;
            if (objA == wVar2) {
                if (andIncrement < bVar.p()) {
                    jVar.a();
                }
            } else {
                if (objA != d.f998n) {
                    jVar.a();
                    this.f971f = objA;
                    return Boolean.TRUE;
                }
                b bVar2 = this.f973h;
                C0050f c0050fC = AbstractC0066w.c(M0.a.u(fVar));
                try {
                    this.f972g = c0050fC;
                    c0050f = c0050fC;
                    try {
                        Object objA2 = bVar2.A(jVar, i4, andIncrement, this);
                        if (objA2 == wVar) {
                            a(jVar, i4);
                        } else {
                            N2.p pVar = null;
                            InterfaceC0675i interfaceC0675i = c0050f.f701j;
                            z2.l lVar = bVar2.f984g;
                            if (objA2 == wVar2) {
                                if (andIncrement < bVar2.p()) {
                                    jVar.a();
                                }
                                j jVar2 = (j) b.f979m.get(bVar2);
                                while (true) {
                                    if (bVar2.r(b.f974h.get(bVar2), true)) {
                                        C0050f c0050f2 = this.f972g;
                                        A2.i.b(c0050f2);
                                        this.f972g = null;
                                        this.f971f = d.f996l;
                                        Throwable thM2 = bVar.m();
                                        if (thM2 == null) {
                                            c0050f2.m(Boolean.FALSE);
                                        } else {
                                            c0050f2.m(T2.a.l(thM2));
                                        }
                                    } else {
                                        long andIncrement2 = b.f975i.getAndIncrement(bVar2);
                                        long j5 = d.f987b;
                                        long j6 = andIncrement2 / j5;
                                        int i5 = (int) (andIncrement2 % j5);
                                        if (jVar2.f1273h != j6) {
                                            j jVarK2 = bVar2.k(j6, jVar2);
                                            if (jVarK2 != null) {
                                                jVar2 = jVarK2;
                                            }
                                        }
                                        z2.l lVar2 = lVar;
                                        Object objA3 = bVar2.A(jVar2, i5, andIncrement2, this);
                                        if (objA3 == d.f997m) {
                                            a(jVar2, i5);
                                            break;
                                        }
                                        if (objA3 == d.f999o) {
                                            if (andIncrement2 < bVar2.p()) {
                                                jVar2.a();
                                            }
                                            lVar = lVar2;
                                        } else {
                                            if (objA3 == d.f998n) {
                                                throw new IllegalStateException("unexpected");
                                            }
                                            jVar2.a();
                                            this.f971f = objA3;
                                            this.f972g = null;
                                            bool = Boolean.TRUE;
                                            if (lVar2 != null) {
                                                pVar = new N2.p(lVar2, objA3, interfaceC0675i);
                                            }
                                        }
                                    }
                                }
                            } else {
                                jVar.a();
                                this.f971f = objA2;
                                this.f972g = null;
                                bool = Boolean.TRUE;
                                if (lVar != null) {
                                    pVar = new N2.p(lVar, objA2, interfaceC0675i);
                                }
                            }
                            c0050f.f(bool, pVar);
                        }
                        return c0050f.u();
                    } catch (Throwable th) {
                        th = th;
                        c0050f.B();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    c0050f = c0050fC;
                }
            }
        }
    }
}
