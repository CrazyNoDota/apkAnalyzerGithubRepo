package p157r2;

import java.io.Serializable;
import p003A2.AbstractC0011i;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: r2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2041c implements InterfaceC2047i, Serializable {

    /* JADX INFO: renamed from: f */
    public final InterfaceC2047i f5622f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC2045g f5623g;

    public C2041c(InterfaceC2047i interfaceC2047i, InterfaceC2045g interfaceC2045g) {
        AbstractC0011i.m26e(interfaceC2047i, "left");
        AbstractC0011i.m26e(interfaceC2045g, "element");
        this.f5622f = interfaceC2047i;
        this.f5623g = interfaceC2045g;
    }

    @Override // p157r2.InterfaceC2047i
    /* JADX INFO: renamed from: c */
    public final InterfaceC2047i mo829c(InterfaceC2046h interfaceC2046h) {
        AbstractC0011i.m26e(interfaceC2046h, "key");
        InterfaceC2045g interfaceC2045g = this.f5623g;
        InterfaceC2045g interfaceC2045gMo832n = interfaceC2045g.mo832n(interfaceC2046h);
        InterfaceC2047i interfaceC2047i = this.f5622f;
        if (interfaceC2045gMo832n != null) {
            return interfaceC2047i;
        }
        InterfaceC2047i interfaceC2047iMo829c = interfaceC2047i.mo829c(interfaceC2046h);
        return interfaceC2047iMo829c == interfaceC2047i ? this : interfaceC2047iMo829c == C2048j.f5625f ? interfaceC2045g : new C2041c(interfaceC2047iMo829c, interfaceC2045g);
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
        return interfaceC2203p.mo664i(this.f5622f.mo831e(obj, interfaceC2203p), this.f5623g);
    }

    public final boolean equals(Object obj) {
        boolean zM22a;
        if (this != obj) {
            if (!(obj instanceof C2041c)) {
                return false;
            }
            C2041c c2041c = (C2041c) obj;
            c2041c.getClass();
            int i3 = 2;
            C2041c c2041c2 = c2041c;
            int i4 = 2;
            while (true) {
                InterfaceC2047i interfaceC2047i = c2041c2.f5622f;
                c2041c2 = interfaceC2047i instanceof C2041c ? (C2041c) interfaceC2047i : null;
                if (c2041c2 == null) {
                    break;
                }
                i4++;
            }
            C2041c c2041c3 = this;
            while (true) {
                InterfaceC2047i interfaceC2047i2 = c2041c3.f5622f;
                c2041c3 = interfaceC2047i2 instanceof C2041c ? (C2041c) interfaceC2047i2 : null;
                if (c2041c3 == null) {
                    break;
                }
                i3++;
            }
            if (i4 != i3) {
                return false;
            }
            C2041c c2041c4 = this;
            while (true) {
                InterfaceC2045g interfaceC2045g = c2041c4.f5623g;
                if (!AbstractC0011i.m22a(c2041c.mo832n(interfaceC2045g.getKey()), interfaceC2045g)) {
                    zM22a = false;
                    break;
                }
                InterfaceC2047i interfaceC2047i3 = c2041c4.f5622f;
                if (!(interfaceC2047i3 instanceof C2041c)) {
                    AbstractC0011i.m24c(interfaceC2047i3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                    InterfaceC2045g interfaceC2045g2 = (InterfaceC2045g) interfaceC2047i3;
                    zM22a = AbstractC0011i.m22a(c2041c.mo832n(interfaceC2045g2.getKey()), interfaceC2045g2);
                    break;
                }
                c2041c4 = (C2041c) interfaceC2047i3;
            }
            if (!zM22a) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.f5623g.hashCode() + this.f5622f.hashCode();
    }

    @Override // p157r2.InterfaceC2047i
    /* JADX INFO: renamed from: n */
    public final InterfaceC2045g mo832n(InterfaceC2046h interfaceC2046h) {
        AbstractC0011i.m26e(interfaceC2046h, "key");
        C2041c c2041c = this;
        while (true) {
            InterfaceC2045g interfaceC2045gMo832n = c2041c.f5623g.mo832n(interfaceC2046h);
            if (interfaceC2045gMo832n != null) {
                return interfaceC2045gMo832n;
            }
            InterfaceC2047i interfaceC2047i = c2041c.f5622f;
            if (!(interfaceC2047i instanceof C2041c)) {
                return interfaceC2047i.mo832n(interfaceC2046h);
            }
            c2041c = (C2041c) interfaceC2047i;
        }
    }

    public final String toString() {
        return "[" + ((String) mo831e("", C2040b.f5619h)) + ']';
    }
}
