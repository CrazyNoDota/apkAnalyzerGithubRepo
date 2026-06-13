package p048M2;

import p041K2.InterfaceC0464p;
import p044L2.InterfaceC0483d;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p157r2.InterfaceC2047i;
import p160s2.EnumC2064a;

/* JADX INFO: renamed from: M2.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0525h extends AbstractC0523f {

    /* JADX INFO: renamed from: i */
    public final InterfaceC0483d f1238i;

    public C0525h(InterfaceC0483d interfaceC0483d, InterfaceC2047i interfaceC2047i, int i3, int i4) {
        super(interfaceC2047i, i3, i4);
        this.f1238i = interfaceC0483d;
    }

    @Override // p048M2.AbstractC0523f
    /* JADX INFO: renamed from: a */
    public final Object mo972a(InterfaceC0464p interfaceC0464p, InterfaceC2042d interfaceC2042d) {
        Object objMo384g = this.f1238i.mo384g(new C0535r(interfaceC0464p), interfaceC2042d);
        EnumC2064a enumC2064a = EnumC2064a.f5641f;
        C1949h c1949h = C1949h.f5410a;
        if (objMo384g != enumC2064a) {
            objMo384g = c1949h;
        }
        return objMo384g == enumC2064a ? objMo384g : c1949h;
    }

    @Override // p048M2.AbstractC0523f
    /* JADX INFO: renamed from: b */
    public final AbstractC0523f mo973b(InterfaceC2047i interfaceC2047i, int i3, int i4) {
        return new C0525h(this.f1238i, interfaceC2047i, i3, i4);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
    @Override // p048M2.AbstractC0523f, p044L2.InterfaceC0483d
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo384g(p044L2.InterfaceC0484e r7, p157r2.InterfaceC2042d r8) throws java.lang.Throwable {
        /*
            r6 = this;
            s2.a r0 = p160s2.EnumC2064a.f5641f
            p2.h r1 = p150p2.C1949h.f5410a
            int r2 = r6.f1233g
            r3 = -3
            if (r2 != r3) goto L71
            r2.i r2 = r8.mo809h()
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            I2.p r4 = p034I2.C0367p.f760i
            r2.i r5 = r6.f1232f
            java.lang.Object r3 = r5.mo831e(r3, r4)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L24
            r2.i r3 = r2.mo830d(r5)
            goto L29
        L24:
            r3 = 0
            r2.i r3 = p034I2.AbstractC0374w.m869a(r2, r5, r3)
        L29:
            boolean r4 = p003A2.AbstractC0011i.m22a(r3, r2)
            if (r4 == 0) goto L3d
            L2.d r2 = r6.f1238i
            java.lang.Object r7 = r2.mo384g(r7, r8)
            if (r7 != r0) goto L38
            goto L39
        L38:
            r7 = r1
        L39:
            if (r7 != r0) goto L78
        L3b:
            r1 = r7
            goto L78
        L3d:
            r2.e r4 = p157r2.C2043e.f5624f
            r2.g r5 = r3.mo832n(r4)
            r2.g r2 = r2.mo832n(r4)
            boolean r2 = p003A2.AbstractC0011i.m22a(r5, r2)
            if (r2 == 0) goto L71
            r2.i r2 = r8.mo809h()
            boolean r4 = r7 instanceof p048M2.C0535r
            if (r4 == 0) goto L56
            goto L5c
        L56:
            L2.l r4 = new L2.l
            r4.<init>(r7, r2)
            r7 = r4
        L5c:
            M2.g r2 = new M2.g
            r4 = 0
            r2.<init>(r6, r4)
            java.lang.Object r4 = p052N2.AbstractC0553a.m1091l(r3)
            java.lang.Object r7 = p048M2.AbstractC0529l.m1067b(r3, r7, r4, r2, r8)
            if (r7 != r0) goto L6d
            goto L6e
        L6d:
            r7 = r1
        L6e:
            if (r7 != r0) goto L78
            goto L3b
        L71:
            java.lang.Object r7 = super.mo384g(r7, r8)
            if (r7 != r0) goto L78
            goto L3b
        L78:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p048M2.C0525h.mo384g(L2.e, r2.d):java.lang.Object");
    }

    @Override // p048M2.AbstractC0523f
    public final String toString() {
        return this.f1238i + " -> " + super.toString();
    }
}
