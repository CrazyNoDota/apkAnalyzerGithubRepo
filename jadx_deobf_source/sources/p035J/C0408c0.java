package p035J;

import p003A2.AbstractC0011i;
import p091a.AbstractC0872a;
import p157r2.C2040b;
import p157r2.C2048j;
import p157r2.InterfaceC2045g;
import p157r2.InterfaceC2046h;
import p157r2.InterfaceC2047i;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: J.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0408c0 implements InterfaceC2045g {

    /* JADX INFO: renamed from: f */
    public final C0408c0 f887f;

    /* JADX INFO: renamed from: g */
    public final C0392O f888g;

    public C0408c0(C0408c0 c0408c0, C0392O c0392o) {
        AbstractC0011i.m26e(c0392o, "instance");
        this.f887f = c0408c0;
        this.f888g = c0392o;
    }

    @Override // p157r2.InterfaceC2047i
    /* JADX INFO: renamed from: c */
    public final InterfaceC2047i mo829c(InterfaceC2046h interfaceC2046h) {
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

    /* JADX INFO: renamed from: f */
    public final void m899f(C0392O c0392o) {
        if (this.f888g == c0392o) {
            throw new IllegalStateException("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
        }
        C0408c0 c0408c0 = this.f887f;
        if (c0408c0 != null) {
            c0408c0.m899f(c0392o);
        }
    }

    @Override // p157r2.InterfaceC2045g
    public final InterfaceC2046h getKey() {
        return C0406b0.f884f;
    }

    @Override // p157r2.InterfaceC2047i
    /* JADX INFO: renamed from: n */
    public final InterfaceC2045g mo832n(InterfaceC2046h interfaceC2046h) {
        return AbstractC0872a.m1644c0(this, interfaceC2046h);
    }
}
