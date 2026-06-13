package I2;

import N2.AbstractC0095a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p2.C0638h;
import r2.InterfaceC0670d;

/* JADX INFO: renamed from: I2.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0052h extends T {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0050f f703j;

    public C0052h(C0050f c0050f) {
        this.f703j = c0050f;
    }

    @Override // z2.l
    public final /* bridge */ /* synthetic */ Object j(Object obj) {
        o((Throwable) obj);
        return C0638h.f5170a;
    }

    @Override // I2.V
    public final void o(Throwable th) {
        a0 a0VarN = n();
        C0050f c0050f = this.f703j;
        Throwable thT = c0050f.t(a0VarN);
        if (c0050f.y()) {
            InterfaceC0670d interfaceC0670d = c0050f.f700i;
            A2.i.c(interfaceC0670d, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            N2.h hVar = (N2.h) interfaceC0670d;
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = N2.h.f1245m;
                Object obj = atomicReferenceFieldUpdater.get(hVar);
                N2.w wVar = AbstractC0095a.f1236d;
                if (!A2.i.a(obj, wVar)) {
                    if (!(obj instanceof Throwable)) {
                        while (!atomicReferenceFieldUpdater.compareAndSet(hVar, obj, null)) {
                            if (atomicReferenceFieldUpdater.get(hVar) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    return;
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(hVar, wVar, thT)) {
                    if (atomicReferenceFieldUpdater.get(hVar) != wVar) {
                        break;
                    }
                }
                return;
            }
        }
        c0050f.q(thT);
        if (c0050f.y()) {
            return;
        }
        c0050f.r();
    }
}
