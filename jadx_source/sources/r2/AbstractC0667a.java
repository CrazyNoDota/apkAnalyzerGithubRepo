package r2;

import a.AbstractC0119a;
import z2.p;

/* JADX INFO: renamed from: r2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0667a implements InterfaceC0673g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC0674h f5366f;

    public AbstractC0667a(InterfaceC0674h interfaceC0674h) {
        this.f5366f = interfaceC0674h;
    }

    @Override // r2.InterfaceC0675i
    public InterfaceC0675i c(InterfaceC0674h interfaceC0674h) {
        return AbstractC0119a.m0(this, interfaceC0674h);
    }

    @Override // r2.InterfaceC0675i
    public final InterfaceC0675i d(InterfaceC0675i interfaceC0675i) {
        A2.i.e(interfaceC0675i, "context");
        return interfaceC0675i == C0676j.f5373f ? this : (InterfaceC0675i) interfaceC0675i.e(this, C0668b.f5368i);
    }

    @Override // r2.InterfaceC0675i
    public final Object e(Object obj, p pVar) {
        return pVar.i(obj, this);
    }

    @Override // r2.InterfaceC0673g
    public final InterfaceC0674h getKey() {
        return this.f5366f;
    }

    @Override // r2.InterfaceC0675i
    public InterfaceC0673g n(InterfaceC0674h interfaceC0674h) {
        return AbstractC0119a.c0(this, interfaceC0674h);
    }
}
