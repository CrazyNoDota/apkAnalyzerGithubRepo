package p157r2;

import p003A2.AbstractC0011i;
import p091a.AbstractC0872a;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: r2.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2039a implements InterfaceC2045g {

    /* JADX INFO: renamed from: f */
    public final InterfaceC2046h f5618f;

    public AbstractC2039a(InterfaceC2046h interfaceC2046h) {
        this.f5618f = interfaceC2046h;
    }

    @Override // p157r2.InterfaceC2047i
    /* JADX INFO: renamed from: c */
    public InterfaceC2047i mo829c(InterfaceC2046h interfaceC2046h) {
        return AbstractC0872a.m1663m0(this, interfaceC2046h);
    }

    @Override // p157r2.InterfaceC2047i
    /* JADX INFO: renamed from: d */
    public final InterfaceC2047i mo830d(InterfaceC2047i interfaceC2047i) {
        AbstractC0011i.m26e(interfaceC2047i, "context");
        return interfaceC2047i == C2048j.f5625f ? this : (InterfaceC2047i) interfaceC2047i.mo831e(this, C2040b.f5620i);
    }

    @Override // p157r2.InterfaceC2047i
    /* JADX INFO: renamed from: e */
    public final Object mo831e(Object obj, InterfaceC2203p interfaceC2203p) {
        return interfaceC2203p.mo664i(obj, this);
    }

    @Override // p157r2.InterfaceC2045g
    public final InterfaceC2046h getKey() {
        return this.f5618f;
    }

    @Override // p157r2.InterfaceC2047i
    /* JADX INFO: renamed from: n */
    public InterfaceC2045g mo832n(InterfaceC2046h interfaceC2046h) {
        return AbstractC0872a.m1644c0(this, interfaceC2046h);
    }
}
