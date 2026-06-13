package Q2;

import I2.AbstractC0066w;
import I2.C0050f;
import N2.w;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p2.C0638h;
import s2.EnumC0678a;

/* JADX INFO: loaded from: classes.dex */
public final class d extends h implements a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1405g = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "owner");
    private volatile Object owner;

    public d(boolean z3) {
        super(z3 ? 1 : 0);
        this.owner = z3 ? null : e.f1406a;
    }

    public final Object c(t2.b bVar) throws Throwable {
        boolean zD = d(null);
        C0638h c0638h = C0638h.f5170a;
        if (zD) {
            return c0638h;
        }
        C0050f c0050fC = AbstractC0066w.c(M0.a.u(bVar));
        try {
            a(new c(this, c0050fC));
            Object objU = c0050fC.u();
            EnumC0678a enumC0678a = EnumC0678a.f5389f;
            if (objU != enumC0678a) {
                objU = c0638h;
            }
            return objU == enumC0678a ? objU : c0638h;
        } catch (Throwable th) {
            c0050fC.B();
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        r0 = 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d(java.lang.Object r8) {
        /*
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = Q2.h.f1412f
            int r1 = r0.get(r7)
            r2 = 1
            if (r1 <= r2) goto L16
        L9:
            int r1 = r0.get(r7)
            if (r1 <= r2) goto L0
            boolean r1 = r0.compareAndSet(r7, r1, r2)
            if (r1 == 0) goto L9
            goto L0
        L16:
            r3 = 0
            r4 = 2
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = Q2.d.f1405g
            if (r1 > 0) goto L40
            if (r8 != 0) goto L20
        L1e:
            r0 = r2
            goto L4c
        L20:
            int r1 = r0.get(r7)
            int r1 = java.lang.Math.max(r1, r3)
            if (r1 != 0) goto L38
            java.lang.Object r1 = r5.get(r7)
            N2.w r6 = Q2.e.f1406a
            if (r1 == r6) goto L20
            if (r1 != r8) goto L36
            r0 = r2
            goto L39
        L36:
            r0 = r4
            goto L39
        L38:
            r0 = r3
        L39:
            if (r0 == r2) goto L3e
            if (r0 == r4) goto L1e
            goto L0
        L3e:
            r0 = r4
            goto L4c
        L40:
            int r6 = r1 + (-1)
            boolean r0 = r0.compareAndSet(r7, r1, r6)
            if (r0 == 0) goto L0
            r5.set(r7, r8)
            r0 = r3
        L4c:
            if (r0 == 0) goto L73
            if (r0 == r2) goto L72
            if (r0 == r4) goto L5a
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "unexpected"
            r8.<init>(r0)
            throw r8
        L5a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "This mutex is already locked by the specified owner: "
            r1.<init>(r2)
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            java.lang.String r8 = r8.toString()
            r0.<init>(r8)
            throw r0
        L72:
            r2 = r3
        L73:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: Q2.d.d(java.lang.Object):boolean");
    }

    public final void e(Object obj) {
        while (Math.max(h.f1412f.get(this), 0) == 0) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1405g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            w wVar = e.f1406a;
            if (obj2 != wVar) {
                if (obj2 == obj || obj == null) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, wVar)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj2) {
                            break;
                        }
                    }
                    b();
                    return;
                }
                throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(AbstractC0066w.b(this));
        sb.append("[isLocked=");
        sb.append(Math.max(h.f1412f.get(this), 0) == 0);
        sb.append(",owner=");
        sb.append(f1405g.get(this));
        sb.append(']');
        return sb.toString();
    }
}
