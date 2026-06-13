package p052N2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p034I2.InterfaceC0346d0;
import p157r2.InterfaceC2047i;

/* JADX INFO: renamed from: N2.u */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0573u extends AbstractC0556d implements InterfaceC0346d0 {

    /* JADX INFO: renamed from: i */
    public static final AtomicIntegerFieldUpdater f1324i = AtomicIntegerFieldUpdater.newUpdater(AbstractC0573u.class, "cleanedAndPointers");
    private volatile int cleanedAndPointers;

    /* JADX INFO: renamed from: h */
    public final long f1325h;

    public AbstractC0573u(long j3, AbstractC0573u abstractC0573u, int i3) {
        super(abstractC0573u);
        this.f1325h = j3;
        this.cleanedAndPointers = i3 << 16;
    }

    @Override // p052N2.AbstractC0556d
    /* JADX INFO: renamed from: c */
    public final boolean mo1096c() {
        return f1324i.get(this) == mo959f() && m1095b() != null;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m1114e() {
        return f1324i.addAndGet(this, -65536) == mo959f() && m1095b() != null;
    }

    /* JADX INFO: renamed from: f */
    public abstract int mo959f();

    /* JADX INFO: renamed from: g */
    public abstract void mo960g(int i3, InterfaceC2047i interfaceC2047i);

    /* JADX INFO: renamed from: h */
    public final void m1115h() {
        if (f1324i.incrementAndGet(this) == mo959f()) {
            m1097d();
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m1116i() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = f1324i;
            i3 = atomicIntegerFieldUpdater.get(this);
            if (i3 == mo959f() && m1095b() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, 65536 + i3));
        return true;
    }
}
