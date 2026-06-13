package Q2;

import H2.k;
import N2.AbstractC0095a;
import N2.u;
import N2.w;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p2.C0638h;
import z2.l;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1409b = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "head");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f1410c = AtomicLongFieldUpdater.newUpdater(h.class, "deqIdx");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1411d = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "tail");
    public static final AtomicLongFieldUpdater e = AtomicLongFieldUpdater.newUpdater(h.class, "enqIdx");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1412f = AtomicIntegerFieldUpdater.newUpdater(h.class, "_availablePermits");
    private volatile int _availablePermits;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f1413a;
    private volatile long deqIdx;
    private volatile long enqIdx;
    private volatile Object head;
    private volatile Object tail;

    public h(int i3) {
        if (i3 < 0 || i3 > 1) {
            throw new IllegalArgumentException("The number of acquired permits should be in 0..1".toString());
        }
        j jVar = new j(0L, null, 2);
        this.head = jVar;
        this.tail = jVar;
        this._availablePermits = 1 - i3;
        this.f1413a = new k(3, this);
    }

    public final void a(c cVar) {
        Object objB;
        f fVar;
        long j3;
        while (true) {
            int andDecrement = f1412f.getAndDecrement(this);
            if (andDecrement <= 1) {
                Object obj = C0638h.f5170a;
                l lVar = this.f1413a;
                if (andDecrement > 0) {
                    cVar.f(obj, lVar);
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1411d;
                j jVar = (j) atomicReferenceFieldUpdater.get(this);
                long andIncrement = e.getAndIncrement(this);
                f fVar2 = f.f1407n;
                long j4 = andIncrement / ((long) i.f1418f);
                while (true) {
                    objB = AbstractC0095a.b(jVar, j4, fVar2);
                    if (!AbstractC0095a.e(objB)) {
                        u uVarC = AbstractC0095a.c(objB);
                        while (true) {
                            u uVar = (u) atomicReferenceFieldUpdater.get(this);
                            fVar = fVar2;
                            j3 = j4;
                            if (uVar.f1273h >= uVarC.f1273h) {
                                break;
                            }
                            if (!uVarC.i()) {
                                break;
                            }
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, uVar, uVarC)) {
                                if (atomicReferenceFieldUpdater.get(this) != uVar) {
                                    if (uVarC.e()) {
                                        uVarC.d();
                                    }
                                    fVar2 = fVar;
                                    j4 = j3;
                                }
                            }
                            if (uVar.e()) {
                                uVar.d();
                            }
                        }
                    } else {
                        break;
                    }
                    fVar2 = fVar;
                    j4 = j3;
                }
                j jVar2 = (j) AbstractC0095a.c(objB);
                int i3 = (int) (andIncrement % ((long) i.f1418f));
                AtomicReferenceArray atomicReferenceArray = jVar2.f1419j;
                while (!atomicReferenceArray.compareAndSet(i3, null, cVar)) {
                    if (atomicReferenceArray.get(i3) != null) {
                        w wVar = i.f1415b;
                        w wVar2 = i.f1416c;
                        while (!atomicReferenceArray.compareAndSet(i3, wVar, wVar2)) {
                            if (atomicReferenceArray.get(i3) != wVar) {
                                break;
                            }
                        }
                        cVar.f(obj, lVar);
                        return;
                    }
                }
                cVar.a(jVar2, i3);
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b() {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Q2.h.b():void");
    }
}
