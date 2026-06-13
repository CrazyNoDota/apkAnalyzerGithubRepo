package p034I2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p046M0.AbstractC0511a;
import p052N2.AbstractC0553a;
import p052N2.C0572t;

/* JADX INFO: renamed from: I2.A */
/* JADX INFO: loaded from: classes.dex */
public final class C0314A extends C0572t {

    /* JADX INFO: renamed from: j */
    public static final AtomicIntegerFieldUpdater f694j = AtomicIntegerFieldUpdater.newUpdater(C0314A.class, "_decision");
    private volatile int _decision;

    @Override // p052N2.C0572t, p034I2.C0340a0
    /* JADX INFO: renamed from: q */
    public final void mo769q(Object obj) {
        mo770r(obj);
    }

    @Override // p052N2.C0572t, p034I2.C0340a0
    /* JADX INFO: renamed from: r */
    public final void mo770r(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f694j;
            int i3 = atomicIntegerFieldUpdater.get(this);
            if (i3 != 0) {
                if (i3 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                AbstractC0553a.m1087h(AbstractC0511a.m1036u(this.f1323i), AbstractC0374w.m876h(obj), null);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
