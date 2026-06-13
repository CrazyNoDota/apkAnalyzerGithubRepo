package p034I2;

import p150p2.C1949h;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: I2.E */
/* JADX INFO: loaded from: classes.dex */
public final class C0318E implements InterfaceC0346d0, InterfaceC2199l {

    /* JADX INFO: renamed from: f */
    public final InterfaceC0317D f698f;

    public C0318E(InterfaceC0317D interfaceC0317D) {
        this.f698f = interfaceC0317D;
    }

    /* JADX INFO: renamed from: b */
    public final void m778b(Throwable th) {
        this.f698f.mo777c();
    }

    @Override // p184z2.InterfaceC2199l
    /* JADX INFO: renamed from: j */
    public final /* bridge */ /* synthetic */ Object mo32j(Object obj) {
        m778b((Throwable) obj);
        return C1949h.f5410a;
    }

    public final String toString() {
        return "DisposeOnCancel[" + this.f698f + ']';
    }
}
