package p157r2;

import java.io.Serializable;
import p003A2.AbstractC0011i;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: r2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C2048j implements InterfaceC2047i, Serializable {

    /* JADX INFO: renamed from: f */
    public static final C2048j f5625f = new C2048j();

    @Override // p157r2.InterfaceC2047i
    /* JADX INFO: renamed from: c */
    public final InterfaceC2047i mo829c(InterfaceC2046h interfaceC2046h) {
        AbstractC0011i.m26e(interfaceC2046h, "key");
        return this;
    }

    @Override // p157r2.InterfaceC2047i
    /* JADX INFO: renamed from: d */
    public final InterfaceC2047i mo830d(InterfaceC2047i interfaceC2047i) {
        AbstractC0011i.m26e(interfaceC2047i, "context");
        return interfaceC2047i;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // p157r2.InterfaceC2047i
    /* JADX INFO: renamed from: n */
    public final InterfaceC2045g mo832n(InterfaceC2046h interfaceC2046h) {
        AbstractC0011i.m26e(interfaceC2046h, "key");
        return null;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // p157r2.InterfaceC2047i
    /* JADX INFO: renamed from: e */
    public final Object mo831e(Object obj, InterfaceC2203p interfaceC2203p) {
        return obj;
    }
}
