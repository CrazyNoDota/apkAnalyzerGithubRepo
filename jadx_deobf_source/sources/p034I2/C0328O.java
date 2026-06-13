package p034I2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p150p2.C1949h;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: I2.O */
/* JADX INFO: loaded from: classes.dex */
public final class C0328O extends AbstractC0332T {

    /* JADX INFO: renamed from: k */
    public static final AtomicIntegerFieldUpdater f710k = AtomicIntegerFieldUpdater.newUpdater(C0328O.class, "_invoked");
    private volatile int _invoked;

    /* JADX INFO: renamed from: j */
    public final InterfaceC2199l f711j;

    public C0328O(InterfaceC2199l interfaceC2199l) {
        this.f711j = interfaceC2199l;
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
        if (f710k.compareAndSet(this, 0, 1)) {
            this.f711j.mo32j(th);
        }
    }
}
