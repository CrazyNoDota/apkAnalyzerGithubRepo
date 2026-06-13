package p063Q2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p034I2.AbstractC0374w;
import p034I2.C0349f;
import p046M0.AbstractC0511a;
import p052N2.C0575w;
import p150p2.C1949h;
import p160s2.EnumC2064a;
import p164t2.AbstractC2081b;

/* JADX INFO: renamed from: Q2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0626d extends C0630h implements InterfaceC0623a {

    /* JADX INFO: renamed from: g */
    public static final AtomicReferenceFieldUpdater f1462g = AtomicReferenceFieldUpdater.newUpdater(C0626d.class, Object.class, "owner");
    private volatile Object owner;

    public C0626d(boolean z3) {
        super(z3 ? 1 : 0);
        this.owner = z3 ? null : AbstractC0627e.f1463a;
    }

    /* JADX INFO: renamed from: c */
    public final Object m1177c(AbstractC2081b abstractC2081b) throws Throwable {
        boolean zM1178d = m1178d(null);
        C1949h c1949h = C1949h.f5410a;
        if (zM1178d) {
            return c1949h;
        }
        C0349f c0349fM871c = AbstractC0374w.m871c(AbstractC0511a.m1036u(abstractC2081b));
        try {
            m1181a(new C0625c(this, c0349fM871c));
            Object objM858u = c0349fM871c.m858u();
            EnumC2064a enumC2064a = EnumC2064a.f5641f;
            if (objM858u != enumC2064a) {
                objM858u = c1949h;
            }
            return objM858u == enumC2064a ? objM858u : c1949h;
        } catch (Throwable th) {
            c0349fM871c.m848B();
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        r0 = 1;
     */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m1178d(java.lang.Object r8) {
        /*
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = p063Q2.C0630h.f1470f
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
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = p063Q2.C0626d.f1462g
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
            N2.w r6 = p063Q2.AbstractC0627e.f1463a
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
        throw new UnsupportedOperationException("Method not decompiled: p063Q2.C0626d.m1178d(java.lang.Object):boolean");
    }

    /* JADX INFO: renamed from: e */
    public final void m1179e(Object obj) {
        while (Math.max(C0630h.f1470f.get(this), 0) == 0) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1462g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            C0575w c0575w = AbstractC0627e.f1463a;
            if (obj2 != c0575w) {
                if (obj2 == obj || obj == null) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0575w)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj2) {
                            break;
                        }
                    }
                    m1182b();
                    return;
                }
                throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(AbstractC0374w.m870b(this));
        sb.append("[isLocked=");
        sb.append(Math.max(C0630h.f1470f.get(this), 0) == 0);
        sb.append(",owner=");
        sb.append(f1462g.get(this));
        sb.append(']');
        return sb.toString();
    }
}
