package N2;

import I2.AbstractC0062s;
import I2.AbstractC0068y;
import I2.InterfaceC0069z;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import r2.InterfaceC0675i;

/* JADX INFO: loaded from: classes.dex */
public final class i extends AbstractC0062s implements InterfaceC0069z {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1250l = AtomicIntegerFieldUpdater.newUpdater(i.class, "runningWorkers");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final P2.l f1251h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1252i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final l f1253j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f1254k;
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public i(P2.l lVar, int i3) {
        this.f1251h = lVar;
        this.f1252i = i3;
        if ((lVar instanceof InterfaceC0069z ? (InterfaceC0069z) lVar : null) == null) {
            int i4 = AbstractC0068y.f736a;
        }
        this.f1253j = new l();
        this.f1254k = new Object();
    }

    @Override // I2.AbstractC0062s
    public final void g(InterfaceC0675i interfaceC0675i, Runnable runnable) {
        this.f1253j.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f1250l;
        if (atomicIntegerFieldUpdater.get(this) < this.f1252i) {
            synchronized (this.f1254k) {
                if (atomicIntegerFieldUpdater.get(this) >= this.f1252i) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable runnableI = i();
                if (runnableI == null) {
                    return;
                }
                this.f1251h.g(this, new C0.j(this, runnableI, 3, false));
            }
        }
    }

    public final Runnable i() {
        while (true) {
            Runnable runnable = (Runnable) this.f1253j.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f1254k) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f1250l;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f1253j.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }
}
