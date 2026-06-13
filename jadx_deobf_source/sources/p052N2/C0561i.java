package p052N2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p009C0.RunnableC0104j;
import p034I2.AbstractC0370s;
import p034I2.AbstractC0376y;
import p034I2.InterfaceC0377z;
import p059P2.C0617l;
import p157r2.InterfaceC2047i;

/* JADX INFO: renamed from: N2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0561i extends AbstractC0370s implements InterfaceC0377z {

    /* JADX INFO: renamed from: l */
    public static final AtomicIntegerFieldUpdater f1301l = AtomicIntegerFieldUpdater.newUpdater(C0561i.class, "runningWorkers");

    /* JADX INFO: renamed from: h */
    public final C0617l f1302h;

    /* JADX INFO: renamed from: i */
    public final int f1303i;

    /* JADX INFO: renamed from: j */
    public final C0564l f1304j;

    /* JADX INFO: renamed from: k */
    public final Object f1305k;
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public C0561i(C0617l c0617l, int i3) {
        this.f1302h = c0617l;
        this.f1303i = i3;
        if ((c0617l instanceof InterfaceC0377z ? (InterfaceC0377z) c0617l : null) == null) {
            int i4 = AbstractC0376y.f779a;
        }
        this.f1304j = new C0564l();
        this.f1305k = new Object();
    }

    @Override // p034I2.AbstractC0370s
    /* JADX INFO: renamed from: g */
    public final void mo781g(InterfaceC2047i interfaceC2047i, Runnable runnable) {
        this.f1304j.m1103a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f1301l;
        if (atomicIntegerFieldUpdater.get(this) < this.f1303i) {
            synchronized (this.f1305k) {
                if (atomicIntegerFieldUpdater.get(this) >= this.f1303i) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable runnableM1098i = m1098i();
                if (runnableM1098i == null) {
                    return;
                }
                this.f1302h.mo781g(this, new RunnableC0104j(this, runnableM1098i, 3, false));
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final Runnable m1098i() {
        while (true) {
            Runnable runnable = (Runnable) this.f1304j.m1106d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f1305k) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f1301l;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f1304j.m1105c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }
}
