package p098b2;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p009C0.C0098d;

/* JADX INFO: renamed from: b2.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1031h {

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f2907a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0098d f2908b;

    public C1031h(C0098d c0098d) {
        this.f2908b = c0098d;
    }

    /* JADX INFO: renamed from: a */
    public final void m2238a(Object obj) {
        if (this.f2907a.get()) {
            return;
        }
        C0098d c0098d = this.f2908b;
        if (((AtomicReference) c0098d.f124g).get() != this) {
            return;
        }
        C0098d c0098d2 = (C0098d) c0098d.f126i;
        ((InterfaceC1030g) c0098d2.f125h).mo921e((String) c0098d2.f124g, ((C1042s) c0098d2.f126i).mo2241a(obj));
    }
}
