package M2;

import p2.C0638h;
import r2.InterfaceC0670d;
import r2.InterfaceC0675i;
import s2.EnumC0678a;

/* JADX INFO: loaded from: classes.dex */
public final class h extends f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final L2.d f1188i;

    public h(L2.d dVar, InterfaceC0675i interfaceC0675i, int i3, int i4) {
        super(interfaceC0675i, i3, i4);
        this.f1188i = dVar;
    }

    @Override // M2.f
    public final Object a(K2.p pVar, InterfaceC0670d interfaceC0670d) {
        Object objG = this.f1188i.g(new r(pVar), interfaceC0670d);
        EnumC0678a enumC0678a = EnumC0678a.f5389f;
        C0638h c0638h = C0638h.f5170a;
        if (objG != enumC0678a) {
            objG = c0638h;
        }
        return objG == enumC0678a ? objG : c0638h;
    }

    @Override // M2.f
    public final f b(InterfaceC0675i interfaceC0675i, int i3, int i4) {
        return new h(this.f1188i, interfaceC0675i, i3, i4);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
    @Override // M2.f, L2.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(L2.e r7, r2.InterfaceC0670d r8) throws java.lang.Throwable {
        /*
            r6 = this;
            s2.a r0 = s2.EnumC0678a.f5389f
            p2.h r1 = p2.C0638h.f5170a
            int r2 = r6.f1183g
            r3 = -3
            if (r2 != r3) goto L71
            r2.i r2 = r8.h()
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            I2.p r4 = I2.C0060p.f718i
            r2.i r5 = r6.f1182f
            java.lang.Object r3 = r5.e(r3, r4)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L24
            r2.i r3 = r2.d(r5)
            goto L29
        L24:
            r3 = 0
            r2.i r3 = I2.AbstractC0066w.a(r2, r5, r3)
        L29:
            boolean r4 = A2.i.a(r3, r2)
            if (r4 == 0) goto L3d
            L2.d r2 = r6.f1188i
            java.lang.Object r7 = r2.g(r7, r8)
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
            r2.e r4 = r2.C0671e.f5372f
            r2.g r5 = r3.n(r4)
            r2.g r2 = r2.n(r4)
            boolean r2 = A2.i.a(r5, r2)
            if (r2 == 0) goto L71
            r2.i r2 = r8.h()
            boolean r4 = r7 instanceof M2.r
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
            java.lang.Object r4 = N2.AbstractC0095a.l(r3)
            java.lang.Object r7 = M2.l.b(r3, r7, r4, r2, r8)
            if (r7 != r0) goto L6d
            goto L6e
        L6d:
            r7 = r1
        L6e:
            if (r7 != r0) goto L78
            goto L3b
        L71:
            java.lang.Object r7 = super.g(r7, r8)
            if (r7 != r0) goto L78
            goto L3b
        L78:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: M2.h.g(L2.e, r2.d):java.lang.Object");
    }

    @Override // M2.f
    public final String toString() {
        return this.f1188i + " -> " + super.toString();
    }
}
