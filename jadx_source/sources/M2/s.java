package M2;

import r2.InterfaceC0670d;
import r2.InterfaceC0675i;

/* JADX INFO: loaded from: classes.dex */
public final class s implements InterfaceC0670d, t2.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC0670d f1203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final InterfaceC0675i f1204g;

    public s(InterfaceC0670d interfaceC0670d, InterfaceC0675i interfaceC0675i) {
        this.f1203f = interfaceC0670d;
        this.f1204g = interfaceC0675i;
    }

    @Override // t2.c
    public final t2.c g() {
        InterfaceC0670d interfaceC0670d = this.f1203f;
        if (interfaceC0670d instanceof t2.c) {
            return (t2.c) interfaceC0670d;
        }
        return null;
    }

    @Override // r2.InterfaceC0670d
    public final InterfaceC0675i h() {
        return this.f1204g;
    }

    @Override // r2.InterfaceC0670d
    public final void m(Object obj) {
        this.f1203f.m(obj);
    }
}
