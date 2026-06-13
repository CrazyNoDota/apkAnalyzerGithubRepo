package p137m1;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import p021F0.InterfaceC0167b;

/* JADX INFO: renamed from: m1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1823e implements InterfaceC0167b {

    /* JADX INFO: renamed from: a */
    public static final AtomicReference f5087a = new AtomicReference();

    @Override // p021F0.InterfaceC0167b
    /* JADX INFO: renamed from: a */
    public final void mo540a(boolean z3) {
        synchronized (C1825g.f5090k) {
            try {
                for (C1825g c1825g : new ArrayList(C1825g.f5091l.values())) {
                    if (c1825g.f5096e.get()) {
                        c1825g.m3746j(z3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
