package I2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p2.C0638h;

/* JADX INFO: loaded from: classes.dex */
public final class O extends T {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f670k = AtomicIntegerFieldUpdater.newUpdater(O.class, "_invoked");
    private volatile int _invoked;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final z2.l f671j;

    public O(z2.l lVar) {
        this.f671j = lVar;
    }

    @Override // z2.l
    public final /* bridge */ /* synthetic */ Object j(Object obj) {
        o((Throwable) obj);
        return C0638h.f5170a;
    }

    @Override // I2.V
    public final void o(Throwable th) {
        if (f670k.compareAndSet(this, 0, 1)) {
            this.f671j.j(th);
        }
    }
}
