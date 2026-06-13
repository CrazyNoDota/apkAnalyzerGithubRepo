package p041K2;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p030H2.C0260k;
import p034I2.AbstractC0339a;
import p034I2.AbstractC0374w;
import p034I2.C0331S;
import p034I2.C0337Y;
import p034I2.C0365n;
import p052N2.C0575w;
import p157r2.InterfaceC2042d;
import p157r2.InterfaceC2047i;

/* JADX INFO: renamed from: K2.o */
/* JADX INFO: loaded from: classes.dex */
public final class C0463o extends AbstractC0339a implements InterfaceC0464p, InterfaceC0454f {

    /* JADX INFO: renamed from: i */
    public final C0450b f1062i;

    public C0463o(InterfaceC2047i interfaceC2047i, C0450b c0450b) {
        super(interfaceC2047i, true);
        this.f1062i = c0450b;
    }

    @Override // p034I2.AbstractC0339a
    /* JADX INFO: renamed from: U */
    public final void mo806U(Throwable th, boolean z3) {
        if (this.f1062i.m937f(th, false) || z3) {
            return;
        }
        AbstractC0374w.m872d(th, this.f730h);
    }

    @Override // p034I2.AbstractC0339a
    /* JADX INFO: renamed from: V */
    public final void mo807V(Object obj) {
        this.f1062i.m937f(null, false);
    }

    /* JADX INFO: renamed from: X */
    public final void m967X(C0260k c0260k) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C0450b c0450b = this.f1062i;
        c0450b.getClass();
        do {
            atomicReferenceFieldUpdater = C0450b.f1027p;
            if (atomicReferenceFieldUpdater.compareAndSet(c0450b, null, c0260k)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(c0450b) == null);
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(c0450b);
            C0575w c0575w = AbstractC0452d.f1047q;
            if (obj != c0575w) {
                if (obj == AbstractC0452d.f1048r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
            C0575w c0575w2 = AbstractC0452d.f1048r;
            while (!atomicReferenceFieldUpdater.compareAndSet(c0450b, c0575w, c0575w2)) {
                if (atomicReferenceFieldUpdater.get(c0450b) != c0575w) {
                    break;
                }
            }
            c0260k.mo32j(c0450b.m944m());
            return;
        }
    }

    @Override // p034I2.C0340a0, p034I2.InterfaceC0330Q
    /* JADX INFO: renamed from: a */
    public final void mo790a(CancellationException cancellationException) {
        Object objM817E = m817E();
        if (objM817E instanceof C0365n) {
            return;
        }
        if ((objM817E instanceof C0337Y) && ((C0337Y) objM817E).m799d()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new C0331S(mo812v(), null, this);
        }
        mo835t(cancellationException);
    }

    @Override // p041K2.InterfaceC0466r
    /* JADX INFO: renamed from: i */
    public final Object mo940i(Object obj) {
        return this.f1062i.mo940i(obj);
    }

    @Override // p041K2.InterfaceC0466r
    /* JADX INFO: renamed from: l */
    public final Object mo943l(Object obj, InterfaceC2042d interfaceC2042d) {
        return this.f1062i.mo943l(obj, interfaceC2042d);
    }

    @Override // p034I2.C0340a0
    /* JADX INFO: renamed from: t */
    public final void mo835t(CancellationException cancellationException) {
        this.f1062i.m937f(cancellationException, true);
        m834s(cancellationException);
    }
}
