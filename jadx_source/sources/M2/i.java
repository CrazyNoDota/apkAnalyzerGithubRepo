package M2;

import r2.InterfaceC0673g;
import r2.InterfaceC0674h;
import r2.InterfaceC0675i;

/* JADX INFO: loaded from: classes.dex */
public final class i implements InterfaceC0675i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Throwable f1189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0675i f1190g;

    public i(Throwable th, InterfaceC0675i interfaceC0675i) {
        this.f1189f = th;
        this.f1190g = interfaceC0675i;
    }

    @Override // r2.InterfaceC0675i
    public final InterfaceC0675i c(InterfaceC0674h interfaceC0674h) {
        return this.f1190g.c(interfaceC0674h);
    }

    @Override // r2.InterfaceC0675i
    public final InterfaceC0675i d(InterfaceC0675i interfaceC0675i) {
        return this.f1190g.d(interfaceC0675i);
    }

    @Override // r2.InterfaceC0675i
    public final Object e(Object obj, z2.p pVar) {
        return this.f1190g.e(obj, pVar);
    }

    @Override // r2.InterfaceC0675i
    public final InterfaceC0673g n(InterfaceC0674h interfaceC0674h) {
        return this.f1190g.n(interfaceC0674h);
    }
}
