package Q2;

import H2.k;
import I1.C;
import I2.m0;
import J.K;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p2.C0638h;
import z2.l;

/* JADX INFO: loaded from: classes.dex */
public final class b extends A2.j implements l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f1400g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f1401h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f1402i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Object obj, int i3, Object obj2) {
        super(1);
        this.f1400g = i3;
        this.f1401h = obj;
        this.f1402i = obj2;
    }

    @Override // z2.l
    public final Object j(Object obj) {
        Object gVar;
        K2.j jVar;
        C0638h c0638h;
        C0638h c0638h2;
        switch (this.f1400g) {
            case 0:
                ((c) this.f1402i).getClass();
                ((d) this.f1401h).e(null);
                return C0638h.f5170a;
            case 1:
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d.f1405g;
                ((c) this.f1402i).getClass();
                d dVar = (d) this.f1401h;
                atomicReferenceFieldUpdater.set(dVar, null);
                dVar.e(null);
                return C0638h.f5170a;
            default:
                Throwable th = (Throwable) obj;
                ((k) this.f1401h).j(th);
                C c3 = (C) this.f1402i;
                ((K2.b) c3.f514h).f(th, false);
                do {
                    K2.b bVar = (K2.b) c3.f514h;
                    bVar.getClass();
                    AtomicLongFieldUpdater atomicLongFieldUpdater = K2.b.f975i;
                    long j3 = atomicLongFieldUpdater.get(bVar);
                    AtomicLongFieldUpdater atomicLongFieldUpdater2 = K2.b.f974h;
                    long j4 = atomicLongFieldUpdater2.get(bVar);
                    if (bVar.r(j4, true)) {
                        gVar = new K2.g(bVar.m());
                    } else {
                        long j5 = j4 & 1152921504606846975L;
                        Object obj2 = K2.i.f1008a;
                        if (j3 >= j5) {
                            gVar = obj2;
                        } else {
                            Object obj3 = K2.d.f995k;
                            K2.j jVar2 = (K2.j) K2.b.f979m.get(bVar);
                            for (boolean z3 = true; !bVar.r(atomicLongFieldUpdater2.get(bVar), z3); z3 = true) {
                                long andIncrement = atomicLongFieldUpdater.getAndIncrement(bVar);
                                long j6 = K2.d.f987b;
                                Object obj4 = obj2;
                                long j7 = andIncrement / j6;
                                int i3 = (int) (andIncrement % j6);
                                if (jVar2.f1273h != j7) {
                                    K2.j jVarK = bVar.k(j7, jVar2);
                                    if (jVarK == null) {
                                        continue;
                                        obj2 = obj4;
                                    } else {
                                        jVar = jVarK;
                                    }
                                } else {
                                    jVar = jVar2;
                                }
                                Object objA = bVar.A(jVar, i3, andIncrement, obj3);
                                if (objA == K2.d.f997m) {
                                    m0 m0Var = obj3 instanceof m0 ? (m0) obj3 : null;
                                    if (m0Var != null) {
                                        m0Var.a(jVar, i3);
                                    }
                                    bVar.C(andIncrement);
                                    jVar.h();
                                    obj2 = obj4;
                                } else if (objA == K2.d.f999o) {
                                    if (andIncrement < bVar.p()) {
                                        jVar.a();
                                    }
                                    jVar2 = jVar;
                                    obj2 = obj4;
                                } else {
                                    if (objA == K2.d.f998n) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    jVar.a();
                                    obj2 = objA;
                                }
                                gVar = obj2;
                            }
                            gVar = new K2.g(bVar.m());
                        }
                    }
                    c0638h = null;
                    if (gVar instanceof K2.h) {
                        gVar = null;
                    }
                    c0638h2 = C0638h.f5170a;
                    if (gVar != null) {
                        K.f785g.i(gVar, th);
                        c0638h = c0638h2;
                    }
                } while (c0638h != null);
                return c0638h2;
        }
    }
}
