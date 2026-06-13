package p034I2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p003A2.AbstractC0011i;
import p052N2.C0563k;
import p052N2.C0570r;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: I2.V */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0334V extends C0563k implements InterfaceC0317D, InterfaceC0326M, InterfaceC2199l {

    /* JADX INFO: renamed from: i */
    public C0340a0 f716i;

    @Override // p034I2.InterfaceC0326M
    /* JADX INFO: renamed from: b */
    public final boolean mo779b() {
        return true;
    }

    @Override // p034I2.InterfaceC0317D
    /* JADX INFO: renamed from: c */
    public final void mo777c() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2;
        C0340a0 c0340a0M794n = m794n();
        while (true) {
            Object objM817E = c0340a0M794n.m817E();
            if (objM817E instanceof AbstractC0334V) {
                if (objM817E != this) {
                    return;
                }
                C0319F c0319f = AbstractC0374w.f776i;
                do {
                    atomicReferenceFieldUpdater2 = C0340a0.f731f;
                    if (atomicReferenceFieldUpdater2.compareAndSet(c0340a0M794n, objM817E, c0319f)) {
                        return;
                    }
                } while (atomicReferenceFieldUpdater2.get(c0340a0M794n) == objM817E);
            } else {
                if (!(objM817E instanceof InterfaceC0326M) || ((InterfaceC0326M) objM817E).mo780f() == null) {
                    return;
                }
                while (true) {
                    Object objM1101k = m1101k();
                    if (objM1101k instanceof C0570r) {
                        C0563k c0563k = ((C0570r) objM1101k).f1322a;
                        return;
                    }
                    if (objM1101k == this) {
                        return;
                    }
                    AbstractC0011i.m24c(objM1101k, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                    C0563k c0563k2 = (C0563k) objM1101k;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = C0563k.f1308h;
                    C0570r c0570r = (C0570r) atomicReferenceFieldUpdater3.get(c0563k2);
                    if (c0570r == null) {
                        c0570r = new C0570r(c0563k2);
                        atomicReferenceFieldUpdater3.lazySet(c0563k2, c0570r);
                    }
                    do {
                        atomicReferenceFieldUpdater = C0563k.f1306f;
                        if (atomicReferenceFieldUpdater.compareAndSet(this, objM1101k, c0570r)) {
                            c0563k2.m1099g();
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == objM1101k);
                }
            }
        }
    }

    @Override // p034I2.InterfaceC0326M
    /* JADX INFO: renamed from: f */
    public final C0342b0 mo780f() {
        return null;
    }

    public InterfaceC0330Q getParent() {
        return m794n();
    }

    /* JADX INFO: renamed from: n */
    public final C0340a0 m794n() {
        C0340a0 c0340a0 = this.f716i;
        if (c0340a0 != null) {
            return c0340a0;
        }
        AbstractC0011i.m28g("job");
        throw null;
    }

    /* JADX INFO: renamed from: o */
    public abstract void mo789o(Throwable th);

    @Override // p052N2.C0563k
    public final String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0374w.m870b(this) + "[job@" + AbstractC0374w.m870b(m794n()) + ']';
    }
}
