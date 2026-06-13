package N2;

import I2.AbstractC0045a;
import I2.AbstractC0066w;
import r2.InterfaceC0670d;
import r2.InterfaceC0675i;

/* JADX INFO: loaded from: classes.dex */
public class t extends AbstractC0045a implements t2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final InterfaceC0670d f1271i;

    public t(InterfaceC0670d interfaceC0670d, InterfaceC0675i interfaceC0675i) {
        super(interfaceC0675i, true);
        this.f1271i = interfaceC0670d;
    }

    @Override // I2.a0
    public final boolean J() {
        return true;
    }

    @Override // t2.c
    public final t2.c g() {
        InterfaceC0670d interfaceC0670d = this.f1271i;
        if (interfaceC0670d instanceof t2.c) {
            return (t2.c) interfaceC0670d;
        }
        return null;
    }

    @Override // I2.a0
    public void q(Object obj) {
        AbstractC0095a.h(M0.a.u(this.f1271i), AbstractC0066w.h(obj), null);
    }

    @Override // I2.a0
    public void r(Object obj) {
        this.f1271i.m(AbstractC0066w.h(obj));
    }
}
