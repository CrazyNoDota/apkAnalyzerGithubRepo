package p034I2;

import p003A2.AbstractC0011i;
import p157r2.AbstractC2039a;
import p157r2.C2043e;
import p157r2.C2048j;
import p157r2.InterfaceC2044f;
import p157r2.InterfaceC2045g;
import p157r2.InterfaceC2046h;
import p157r2.InterfaceC2047i;

/* JADX INFO: renamed from: I2.s */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0370s extends AbstractC2039a implements InterfaceC2044f {

    /* JADX INFO: renamed from: g */
    public static final C0369r f765g = new C0369r(C2043e.f5624f, C0368q.f762g);

    public AbstractC0370s() {
        super(C2043e.f5624f);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [A2.j, z2.l] */
    @Override // p157r2.AbstractC2039a, p157r2.InterfaceC2047i
    /* JADX INFO: renamed from: c */
    public final InterfaceC2047i mo829c(InterfaceC2046h interfaceC2046h) {
        AbstractC0011i.m26e(interfaceC2046h, "key");
        boolean z3 = interfaceC2046h instanceof C0369r;
        C2048j c2048j = C2048j.f5625f;
        if (z3) {
            C0369r c0369r = (C0369r) interfaceC2046h;
            InterfaceC2046h interfaceC2046h2 = this.f5618f;
            if ((interfaceC2046h2 == c0369r || c0369r.f764g == interfaceC2046h2) && ((InterfaceC2045g) c0369r.f763f.mo32j(this)) != null) {
                return c2048j;
            }
        } else if (C2043e.f5624f == interfaceC2046h) {
            return c2048j;
        }
        return this;
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo781g(InterfaceC2047i interfaceC2047i, Runnable runnable);

    /* JADX INFO: renamed from: h */
    public boolean mo868h() {
        return !(this instanceof AbstractC0358j0);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [A2.j, z2.l] */
    @Override // p157r2.AbstractC2039a, p157r2.InterfaceC2047i
    /* JADX INFO: renamed from: n */
    public final InterfaceC2045g mo832n(InterfaceC2046h interfaceC2046h) {
        InterfaceC2045g interfaceC2045g;
        AbstractC0011i.m26e(interfaceC2046h, "key");
        if (!(interfaceC2046h instanceof C0369r)) {
            if (C2043e.f5624f == interfaceC2046h) {
                return this;
            }
            return null;
        }
        C0369r c0369r = (C0369r) interfaceC2046h;
        InterfaceC2046h interfaceC2046h2 = this.f5618f;
        if ((interfaceC2046h2 == c0369r || c0369r.f764g == interfaceC2046h2) && (interfaceC2045g = (InterfaceC2045g) c0369r.f763f.mo32j(this)) != null) {
            return interfaceC2045g;
        }
        return null;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0374w.m870b(this);
    }
}
