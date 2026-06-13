package p063Q2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p030H2.C0260k;
import p052N2.AbstractC0553a;
import p052N2.AbstractC0573u;
import p052N2.C0575w;
import p150p2.C1949h;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: Q2.h */
/* JADX INFO: loaded from: classes.dex */
public class C0630h {

    /* JADX INFO: renamed from: b */
    public static final AtomicReferenceFieldUpdater f1466b = AtomicReferenceFieldUpdater.newUpdater(C0630h.class, Object.class, "head");

    /* JADX INFO: renamed from: c */
    public static final AtomicLongFieldUpdater f1467c = AtomicLongFieldUpdater.newUpdater(C0630h.class, "deqIdx");

    /* JADX INFO: renamed from: d */
    public static final AtomicReferenceFieldUpdater f1468d = AtomicReferenceFieldUpdater.newUpdater(C0630h.class, Object.class, "tail");

    /* JADX INFO: renamed from: e */
    public static final AtomicLongFieldUpdater f1469e = AtomicLongFieldUpdater.newUpdater(C0630h.class, "enqIdx");

    /* JADX INFO: renamed from: f */
    public static final AtomicIntegerFieldUpdater f1470f = AtomicIntegerFieldUpdater.newUpdater(C0630h.class, "_availablePermits");
    private volatile int _availablePermits;

    /* JADX INFO: renamed from: a */
    public final C0260k f1471a;
    private volatile long deqIdx;
    private volatile long enqIdx;
    private volatile Object head;
    private volatile Object tail;

    public C0630h(int i3) {
        if (i3 < 0 || i3 > 1) {
            throw new IllegalArgumentException("The number of acquired permits should be in 0..1".toString());
        }
        C0632j c0632j = new C0632j(0L, null, 2);
        this.head = c0632j;
        this.tail = c0632j;
        this._availablePermits = 1 - i3;
        this.f1471a = new C0260k(3, this);
    }

    /* JADX INFO: renamed from: a */
    public final void m1181a(C0625c c0625c) {
        Object objM1081b;
        C0628f c0628f;
        long j3;
        while (true) {
            int andDecrement = f1470f.getAndDecrement(this);
            if (andDecrement <= 1) {
                Object obj = C1949h.f5410a;
                InterfaceC2199l interfaceC2199l = this.f1471a;
                if (andDecrement > 0) {
                    c0625c.mo843f(obj, interfaceC2199l);
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1468d;
                C0632j c0632j = (C0632j) atomicReferenceFieldUpdater.get(this);
                long andIncrement = f1469e.getAndIncrement(this);
                C0628f c0628f2 = C0628f.f1464n;
                long j4 = andIncrement / ((long) AbstractC0631i.f1477f);
                while (true) {
                    objM1081b = AbstractC0553a.m1081b(c0632j, j4, c0628f2);
                    if (!AbstractC0553a.m1084e(objM1081b)) {
                        AbstractC0573u abstractC0573uM1082c = AbstractC0553a.m1082c(objM1081b);
                        while (true) {
                            AbstractC0573u abstractC0573u = (AbstractC0573u) atomicReferenceFieldUpdater.get(this);
                            c0628f = c0628f2;
                            j3 = j4;
                            if (abstractC0573u.f1325h >= abstractC0573uM1082c.f1325h) {
                                break;
                            }
                            if (!abstractC0573uM1082c.m1116i()) {
                                break;
                            }
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, abstractC0573u, abstractC0573uM1082c)) {
                                if (atomicReferenceFieldUpdater.get(this) != abstractC0573u) {
                                    if (abstractC0573uM1082c.m1114e()) {
                                        abstractC0573uM1082c.m1097d();
                                    }
                                    c0628f2 = c0628f;
                                    j4 = j3;
                                }
                            }
                            if (abstractC0573u.m1114e()) {
                                abstractC0573u.m1097d();
                            }
                        }
                    } else {
                        break;
                    }
                    c0628f2 = c0628f;
                    j4 = j3;
                }
                C0632j c0632j2 = (C0632j) AbstractC0553a.m1082c(objM1081b);
                int i3 = (int) (andIncrement % ((long) AbstractC0631i.f1477f));
                AtomicReferenceArray atomicReferenceArray = c0632j2.f1478j;
                while (!atomicReferenceArray.compareAndSet(i3, null, c0625c)) {
                    if (atomicReferenceArray.get(i3) != null) {
                        C0575w c0575w = AbstractC0631i.f1473b;
                        C0575w c0575w2 = AbstractC0631i.f1474c;
                        while (!atomicReferenceArray.compareAndSet(i3, c0575w, c0575w2)) {
                            if (atomicReferenceArray.get(i3) != c0575w) {
                                break;
                            }
                        }
                        c0625c.mo843f(obj, interfaceC2199l);
                        return;
                    }
                }
                c0625c.mo850a(c0632j2, i3);
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0075  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m1182b() {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p063Q2.C0630h.m1182b():void");
    }
}
