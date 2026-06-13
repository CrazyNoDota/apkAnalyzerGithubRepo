package P2;

import I2.J;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import r2.InterfaceC0675i;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends J {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f1371h;

    @Override // I2.AbstractC0062s
    public final void g(InterfaceC0675i interfaceC0675i, Runnable runnable) {
        b bVar = this.f1371h;
        AtomicLongFieldUpdater atomicLongFieldUpdater = b.f1356m;
        bVar.b(runnable, k.f1381g, false);
    }
}
