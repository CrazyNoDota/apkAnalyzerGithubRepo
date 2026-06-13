package r2;

import java.io.Serializable;
import z2.p;

/* JADX INFO: renamed from: r2.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0676j implements InterfaceC0675i, Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0676j f5373f = new C0676j();

    @Override // r2.InterfaceC0675i
    public final InterfaceC0675i c(InterfaceC0674h interfaceC0674h) {
        A2.i.e(interfaceC0674h, "key");
        return this;
    }

    @Override // r2.InterfaceC0675i
    public final InterfaceC0675i d(InterfaceC0675i interfaceC0675i) {
        A2.i.e(interfaceC0675i, "context");
        return interfaceC0675i;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // r2.InterfaceC0675i
    public final InterfaceC0673g n(InterfaceC0674h interfaceC0674h) {
        A2.i.e(interfaceC0674h, "key");
        return null;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // r2.InterfaceC0675i
    public final Object e(Object obj, p pVar) {
        return obj;
    }
}
