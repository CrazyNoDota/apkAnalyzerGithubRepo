package p048M2;

import p157r2.InterfaceC2042d;
import p157r2.InterfaceC2047i;
import p164t2.InterfaceC2082c;

/* JADX INFO: renamed from: M2.s */
/* JADX INFO: loaded from: classes.dex */
public final class C0536s implements InterfaceC2042d, InterfaceC2082c {

    /* JADX INFO: renamed from: f */
    public final InterfaceC2042d f1253f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC2047i f1254g;

    public C0536s(InterfaceC2042d interfaceC2042d, InterfaceC2047i interfaceC2047i) {
        this.f1253f = interfaceC2042d;
        this.f1254g = interfaceC2047i;
    }

    @Override // p164t2.InterfaceC2082c
    /* JADX INFO: renamed from: g */
    public final InterfaceC2082c mo851g() {
        InterfaceC2042d interfaceC2042d = this.f1253f;
        if (interfaceC2042d instanceof InterfaceC2082c) {
            return (InterfaceC2082c) interfaceC2042d;
        }
        return null;
    }

    @Override // p157r2.InterfaceC2042d
    /* JADX INFO: renamed from: h */
    public final InterfaceC2047i mo809h() {
        return this.f1254g;
    }

    @Override // p157r2.InterfaceC2042d
    /* JADX INFO: renamed from: m */
    public final void mo811m(Object obj) {
        this.f1253f.mo811m(obj);
    }
}
