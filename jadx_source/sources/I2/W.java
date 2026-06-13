package I2;

import r2.InterfaceC0670d;

/* JADX INFO: loaded from: classes.dex */
public final class W extends C0050f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0056l f677n;

    public W(InterfaceC0670d interfaceC0670d, C0056l c0056l) {
        super(1, interfaceC0670d);
        this.f677n = c0056l;
    }

    @Override // I2.C0050f
    public final String A() {
        return "AwaitContinuation";
    }

    @Override // I2.C0050f
    public final Throwable t(a0 a0Var) {
        Throwable thC;
        Object objE = this.f677n.E();
        return (!(objE instanceof Y) || (thC = ((Y) objE).c()) == null) ? objE instanceof C0058n ? ((C0058n) objE).f714a : a0Var.A() : thC;
    }
}
