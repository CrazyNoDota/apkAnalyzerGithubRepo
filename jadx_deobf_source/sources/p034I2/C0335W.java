package p034I2;

import p157r2.InterfaceC2042d;

/* JADX INFO: renamed from: I2.W */
/* JADX INFO: loaded from: classes.dex */
public final class C0335W extends C0349f {

    /* JADX INFO: renamed from: n */
    public final C0361l f717n;

    public C0335W(InterfaceC2042d interfaceC2042d, C0361l c0361l) {
        super(1, interfaceC2042d);
        this.f717n = c0361l;
    }

    @Override // p034I2.C0349f
    /* JADX INFO: renamed from: A */
    public final String mo795A() {
        return "AwaitContinuation";
    }

    @Override // p034I2.C0349f
    /* JADX INFO: renamed from: t */
    public final Throwable mo796t(C0340a0 c0340a0) {
        Throwable thM798c;
        Object objM817E = this.f717n.m817E();
        return (!(objM817E instanceof C0337Y) || (thM798c = ((C0337Y) objM817E).m798c()) == null) ? objM817E instanceof C0365n ? ((C0365n) objM817E).f756a : c0340a0.m815A() : thM798c;
    }
}
