package p034I2;

import java.util.concurrent.locks.LockSupport;
import p003A2.AbstractC0011i;
import p157r2.InterfaceC2047i;

/* JADX INFO: renamed from: I2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0343c extends AbstractC0339a {

    /* JADX INFO: renamed from: i */
    public final Thread f734i;

    /* JADX INFO: renamed from: j */
    public final AbstractC0322I f735j;

    public C0343c(InterfaceC2047i interfaceC2047i, Thread thread, AbstractC0322I abstractC0322I) {
        super(interfaceC2047i, true);
        this.f734i = thread;
        this.f735j = abstractC0322I;
    }

    @Override // p034I2.C0340a0
    /* JADX INFO: renamed from: q */
    public final void mo769q(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.f734i;
        if (AbstractC0011i.m22a(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
