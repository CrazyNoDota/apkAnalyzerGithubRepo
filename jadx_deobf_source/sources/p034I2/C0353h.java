package p034I2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p003A2.AbstractC0011i;
import p052N2.AbstractC0553a;
import p052N2.C0560h;
import p052N2.C0575w;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;

/* JADX INFO: renamed from: I2.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0353h extends AbstractC0332T {

    /* JADX INFO: renamed from: j */
    public final C0349f f744j;

    public C0353h(C0349f c0349f) {
        this.f744j = c0349f;
    }

    @Override // p184z2.InterfaceC2199l
    /* JADX INFO: renamed from: j */
    public final /* bridge */ /* synthetic */ Object mo32j(Object obj) {
        mo789o((Throwable) obj);
        return C1949h.f5410a;
    }

    @Override // p034I2.AbstractC0334V
    /* JADX INFO: renamed from: o */
    public final void mo789o(Throwable th) {
        C0340a0 c0340a0M794n = m794n();
        C0349f c0349f = this.f744j;
        Throwable thMo796t = c0349f.mo796t(c0340a0M794n);
        if (c0349f.m862y()) {
            InterfaceC2042d interfaceC2042d = c0349f.f741i;
            AbstractC0011i.m24c(interfaceC2042d, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            C0560h c0560h = (C0560h) interfaceC2042d;
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0560h.f1296m;
                Object obj = atomicReferenceFieldUpdater.get(c0560h);
                C0575w c0575w = AbstractC0553a.f1286d;
                if (!AbstractC0011i.m22a(obj, c0575w)) {
                    if (!(obj instanceof Throwable)) {
                        while (!atomicReferenceFieldUpdater.compareAndSet(c0560h, obj, null)) {
                            if (atomicReferenceFieldUpdater.get(c0560h) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    return;
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(c0560h, c0575w, thMo796t)) {
                    if (atomicReferenceFieldUpdater.get(c0560h) != c0575w) {
                        break;
                    }
                }
                return;
            }
        }
        c0349f.m855q(thMo796t);
        if (c0349f.m862y()) {
            return;
        }
        c0349f.m856r();
    }
}
