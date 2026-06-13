package p035J;

import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: J.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0411f extends AbstractC2085f implements InterfaceC2199l {

    /* JADX INFO: renamed from: j */
    public int f896j;

    @Override // p184z2.InterfaceC2199l
    /* JADX INFO: renamed from: j */
    public final Object mo32j(Object obj) throws Throwable {
        C0411f c0411f = new C0411f(1, (InterfaceC2042d) obj);
        C1949h c1949h = C1949h.f5410a;
        c0411f.mo884l(c1949h);
        return c1949h;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        int i3 = this.f896j;
        if (i3 == 0) {
            AbstractC0776a.m1422R(obj);
            this.f896j = 1;
            throw null;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC0776a.m1422R(obj);
        return C1949h.f5410a;
    }
}
