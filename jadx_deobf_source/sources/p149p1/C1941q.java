package p149p1;

import java.util.Set;
import p028H0.C0248b;
import p137m1.C1820b;
import p177x1.C2144a;
import p177x1.InterfaceC2145b;

/* JADX INFO: renamed from: p1.q */
/* JADX INFO: loaded from: classes.dex */
public final class C1941q implements InterfaceC2145b {

    /* JADX INFO: renamed from: a */
    public final Set f5399a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2145b f5400b;

    public C1941q(Set set, InterfaceC2145b interfaceC2145b) {
        this.f5399a = set;
        this.f5400b = interfaceC2145b;
    }

    @Override // p177x1.InterfaceC2145b
    /* JADX INFO: renamed from: a */
    public final void mo3803a(C2144a c2144a) {
        if (this.f5399a.contains(C1820b.class)) {
            this.f5400b.mo3803a(c2144a);
            return;
        }
        throw new C0248b("Attempting to publish an undeclared event " + c2144a + ".");
    }
}
