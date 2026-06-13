package p059P2;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import p034I2.AbstractC0323J;
import p157r2.InterfaceC2047i;

/* JADX INFO: renamed from: P2.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0612g extends AbstractC0323J {

    /* JADX INFO: renamed from: h */
    public ExecutorC0607b f1425h;

    @Override // p034I2.AbstractC0370s
    /* JADX INFO: renamed from: g */
    public final void mo781g(InterfaceC2047i interfaceC2047i, Runnable runnable) {
        ExecutorC0607b executorC0607b = this.f1425h;
        AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC0607b.f1410m;
        executorC0607b.m1167b(runnable, AbstractC0616k.f1436g, false);
    }
}
