package p052N2;

import p034I2.AbstractC0339a;
import p034I2.AbstractC0374w;
import p046M0.AbstractC0511a;
import p157r2.InterfaceC2042d;
import p157r2.InterfaceC2047i;
import p164t2.InterfaceC2082c;

/* JADX INFO: renamed from: N2.t */
/* JADX INFO: loaded from: classes.dex */
public class C0572t extends AbstractC0339a implements InterfaceC2082c {

    /* JADX INFO: renamed from: i */
    public final InterfaceC2042d f1323i;

    public C0572t(InterfaceC2042d interfaceC2042d, InterfaceC2047i interfaceC2047i) {
        super(interfaceC2047i, true);
        this.f1323i = interfaceC2042d;
    }

    @Override // p034I2.C0340a0
    /* JADX INFO: renamed from: J */
    public final boolean mo821J() {
        return true;
    }

    @Override // p164t2.InterfaceC2082c
    /* JADX INFO: renamed from: g */
    public final InterfaceC2082c mo851g() {
        InterfaceC2042d interfaceC2042d = this.f1323i;
        if (interfaceC2042d instanceof InterfaceC2082c) {
            return (InterfaceC2082c) interfaceC2042d;
        }
        return null;
    }

    @Override // p034I2.C0340a0
    /* JADX INFO: renamed from: q */
    public void mo769q(Object obj) {
        AbstractC0553a.m1087h(AbstractC0511a.m1036u(this.f1323i), AbstractC0374w.m876h(obj), null);
    }

    @Override // p034I2.C0340a0
    /* JADX INFO: renamed from: r */
    public void mo770r(Object obj) {
        this.f1323i.mo811m(AbstractC0374w.m876h(obj));
    }
}
