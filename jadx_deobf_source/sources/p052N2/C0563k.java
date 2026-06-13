package p052N2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p003A2.AbstractC0011i;
import p034I2.AbstractC0374w;

/* JADX INFO: renamed from: N2.k */
/* JADX INFO: loaded from: classes.dex */
public class C0563k {

    /* JADX INFO: renamed from: f */
    public static final AtomicReferenceFieldUpdater f1306f = AtomicReferenceFieldUpdater.newUpdater(C0563k.class, Object.class, "_next");

    /* JADX INFO: renamed from: g */
    public static final AtomicReferenceFieldUpdater f1307g = AtomicReferenceFieldUpdater.newUpdater(C0563k.class, Object.class, "_prev");

    /* JADX INFO: renamed from: h */
    public static final AtomicReferenceFieldUpdater f1308h = AtomicReferenceFieldUpdater.newUpdater(C0563k.class, Object.class, "_removedRef");
    private volatile Object _next = this;
    private volatile Object _prev = this;
    private volatile Object _removedRef;

    /* JADX WARN: Code restructure failed: missing block: B:25:0x003e, code lost:
    
        r6 = ((p052N2.C0570r) r6).f1322a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0046, code lost:
    
        if (r5.compareAndSet(r4, r3, r6) == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004e, code lost:
    
        if (r5.get(r4) == r3) goto L51;
     */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p052N2.C0563k m1099g() {
        /*
            r9 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = p052N2.C0563k.f1307g
            java.lang.Object r1 = r0.get(r9)
            N2.k r1 = (p052N2.C0563k) r1
            r2 = 0
            r3 = r1
        La:
            r4 = r2
        Lb:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = p052N2.C0563k.f1306f
            java.lang.Object r6 = r5.get(r3)
            if (r6 != r9) goto L24
            if (r1 != r3) goto L16
            return r3
        L16:
            boolean r2 = r0.compareAndSet(r9, r1, r3)
            if (r2 == 0) goto L1d
            return r3
        L1d:
            java.lang.Object r2 = r0.get(r9)
            if (r2 == r1) goto L16
            goto L0
        L24:
            boolean r7 = r9.mo841m()
            if (r7 == 0) goto L2b
            return r2
        L2b:
            if (r6 != 0) goto L2e
            return r3
        L2e:
            boolean r7 = r6 instanceof p052N2.AbstractC0569q
            if (r7 == 0) goto L38
            N2.q r6 = (p052N2.AbstractC0569q) r6
            r6.mo1093a(r3)
            goto L0
        L38:
            boolean r7 = r6 instanceof p052N2.C0570r
            if (r7 == 0) goto L58
            if (r4 == 0) goto L51
            N2.r r6 = (p052N2.C0570r) r6
            N2.k r6 = r6.f1322a
        L42:
            boolean r7 = r5.compareAndSet(r4, r3, r6)
            if (r7 == 0) goto L4a
            r3 = r4
            goto La
        L4a:
            java.lang.Object r7 = r5.get(r4)
            if (r7 == r3) goto L42
            goto L0
        L51:
            java.lang.Object r3 = r0.get(r3)
            N2.k r3 = (p052N2.C0563k) r3
            goto Lb
        L58:
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }"
            p003A2.AbstractC0011i.m24c(r6, r4)
            r4 = r6
            N2.k r4 = (p052N2.C0563k) r4
            r8 = r4
            r4 = r3
            r3 = r8
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: p052N2.C0563k.m1099g():N2.k");
    }

    /* JADX INFO: renamed from: h */
    public final void m1100h(C0563k c0563k) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1307g;
            C0563k c0563k2 = (C0563k) atomicReferenceFieldUpdater.get(c0563k);
            if (m1101k() != c0563k) {
                return;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(c0563k, c0563k2, this)) {
                if (atomicReferenceFieldUpdater.get(c0563k) != c0563k2) {
                    break;
                }
            }
            if (mo841m()) {
                c0563k.m1099g();
                return;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: k */
    public final Object m1101k() {
        while (true) {
            Object obj = f1306f.get(this);
            if (!(obj instanceof AbstractC0569q)) {
                return obj;
            }
            ((AbstractC0569q) obj).mo1093a(this);
        }
    }

    /* JADX INFO: renamed from: l */
    public final C0563k m1102l() {
        C0563k c0563k;
        Object objM1101k = m1101k();
        C0570r c0570r = objM1101k instanceof C0570r ? (C0570r) objM1101k : null;
        if (c0570r != null && (c0563k = c0570r.f1322a) != null) {
            return c0563k;
        }
        AbstractC0011i.m24c(objM1101k, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        return (C0563k) objM1101k;
    }

    /* JADX INFO: renamed from: m */
    public boolean mo841m() {
        return m1101k() instanceof C0570r;
    }

    public String toString() {
        return new C0562j(this, AbstractC0374w.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;") + '@' + AbstractC0374w.m870b(this);
    }
}
