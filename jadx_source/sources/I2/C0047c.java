package I2;

import java.util.concurrent.locks.LockSupport;
import r2.InterfaceC0675i;

/* JADX INFO: renamed from: I2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0047c extends AbstractC0045a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Thread f693i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final I f694j;

    public C0047c(InterfaceC0675i interfaceC0675i, Thread thread, I i3) {
        super(interfaceC0675i, true);
        this.f693i = thread;
        this.f694j = i3;
    }

    @Override // I2.a0
    public final void q(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.f693i;
        if (A2.i.a(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
