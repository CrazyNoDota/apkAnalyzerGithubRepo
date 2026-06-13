package N2;

import I2.d0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import r2.InterfaceC0675i;

/* JADX INFO: loaded from: classes.dex */
public abstract class u extends d implements d0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1272i = AtomicIntegerFieldUpdater.newUpdater(u.class, "cleanedAndPointers");
    private volatile int cleanedAndPointers;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f1273h;

    public u(long j3, u uVar, int i3) {
        super(uVar);
        this.f1273h = j3;
        this.cleanedAndPointers = i3 << 16;
    }

    @Override // N2.d
    public final boolean c() {
        return f1272i.get(this) == f() && b() != null;
    }

    public final boolean e() {
        return f1272i.addAndGet(this, -65536) == f() && b() != null;
    }

    public abstract int f();

    public abstract void g(int i3, InterfaceC0675i interfaceC0675i);

    public final void h() {
        if (f1272i.incrementAndGet(this) == f()) {
            d();
        }
    }

    public final boolean i() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = f1272i;
            i3 = atomicIntegerFieldUpdater.get(this);
            if (i3 == f() && b() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, 65536 + i3));
        return true;
    }
}
