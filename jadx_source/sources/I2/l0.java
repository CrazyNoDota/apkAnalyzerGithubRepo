package I2;

import a.AbstractC0119a;
import r2.C0668b;
import r2.C0676j;
import r2.InterfaceC0673g;
import r2.InterfaceC0674h;
import r2.InterfaceC0675i;

/* JADX INFO: loaded from: classes.dex */
public final class l0 implements InterfaceC0673g, InterfaceC0674h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l0 f708f = new l0();

    @Override // r2.InterfaceC0675i
    public final InterfaceC0675i c(InterfaceC0674h interfaceC0674h) {
        return AbstractC0119a.m0(this, interfaceC0674h);
    }

    @Override // r2.InterfaceC0675i
    public final InterfaceC0675i d(InterfaceC0675i interfaceC0675i) {
        A2.i.e(interfaceC0675i, "context");
        return interfaceC0675i == C0676j.f5373f ? this : (InterfaceC0675i) interfaceC0675i.e(this, C0668b.f5368i);
    }

    @Override // r2.InterfaceC0675i
    public final Object e(Object obj, z2.p pVar) {
        return pVar.i(obj, this);
    }

    @Override // r2.InterfaceC0675i
    public final InterfaceC0673g n(InterfaceC0674h interfaceC0674h) {
        return AbstractC0119a.c0(this, interfaceC0674h);
    }

    @Override // r2.InterfaceC0673g
    public final InterfaceC0674h getKey() {
        return this;
    }
}
