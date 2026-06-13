package p048M2;

import java.util.ArrayList;
import p041K2.InterfaceC0464p;
import p044L2.InterfaceC0484e;
import p052N2.C0572t;
import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p154q2.AbstractC1988d;
import p157r2.C2048j;
import p157r2.InterfaceC2042d;
import p157r2.InterfaceC2047i;
import p160s2.EnumC2064a;

/* JADX INFO: renamed from: M2.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0523f implements InterfaceC0527j {

    /* JADX INFO: renamed from: f */
    public final InterfaceC2047i f1232f;

    /* JADX INFO: renamed from: g */
    public final int f1233g;

    /* JADX INFO: renamed from: h */
    public final int f1234h;

    public AbstractC0523f(InterfaceC2047i interfaceC2047i, int i3, int i4) {
        this.f1232f = interfaceC2047i;
        this.f1233g = i3;
        this.f1234h = i4;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo972a(InterfaceC0464p interfaceC0464p, InterfaceC2042d interfaceC2042d);

    /* JADX INFO: renamed from: b */
    public abstract AbstractC0523f mo973b(InterfaceC2047i interfaceC2047i, int i3, int i4);

    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    @Override // p048M2.InterfaceC0527j
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p044L2.InterfaceC0483d mo975d(p157r2.InterfaceC2047i r5, int r6, int r7) {
        /*
            r4 = this;
            r2.i r0 = r4.f1232f
            r2.i r5 = r5.mo830d(r0)
            r1 = 1
            int r2 = r4.f1234h
            int r3 = r4.f1233g
            if (r7 == r1) goto Le
            goto L25
        Le:
            r7 = -3
            if (r3 != r7) goto L12
            goto L24
        L12:
            if (r6 != r7) goto L16
        L14:
            r6 = r3
            goto L24
        L16:
            r7 = -2
            if (r3 != r7) goto L1a
            goto L24
        L1a:
            if (r6 != r7) goto L1d
            goto L14
        L1d:
            int r6 = r6 + r3
            if (r6 < 0) goto L21
            goto L24
        L21:
            r6 = 2147483647(0x7fffffff, float:NaN)
        L24:
            r7 = r2
        L25:
            boolean r0 = p003A2.AbstractC0011i.m22a(r5, r0)
            if (r0 == 0) goto L30
            if (r6 != r3) goto L30
            if (r7 != r2) goto L30
            return r4
        L30:
            M2.f r5 = r4.mo973b(r5, r6, r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p048M2.AbstractC0523f.mo975d(r2.i, int, int):L2.d");
    }

    @Override // p044L2.InterfaceC0483d
    /* JADX INFO: renamed from: g */
    public Object mo384g(InterfaceC0484e interfaceC0484e, InterfaceC2042d interfaceC2042d) throws Throwable {
        C0521d c0521d = new C0521d(interfaceC0484e, this, null);
        C0572t c0572t = new C0572t(interfaceC2042d, interfaceC2042d.mo809h());
        Object objM1421Q = AbstractC0776a.m1421Q(c0572t, c0572t, c0521d);
        return objM1421Q == EnumC2064a.f5641f ? objM1421Q : C1949h.f5410a;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        C2048j c2048j = C2048j.f5625f;
        InterfaceC2047i interfaceC2047i = this.f1232f;
        if (interfaceC2047i != c2048j) {
            arrayList.add("context=" + interfaceC2047i);
        }
        int i3 = this.f1233g;
        if (i3 != -3) {
            arrayList.add("capacity=" + i3);
        }
        int i4 = this.f1234h;
        if (i4 != 1) {
            arrayList.add("onBufferOverflow=".concat(i4 != 1 ? i4 != 2 ? i4 != 3 ? "null" : "DROP_LATEST" : "DROP_OLDEST" : "SUSPEND"));
        }
        return getClass().getSimpleName() + '[' + AbstractC1988d.m3818Q(arrayList, ", ", null, null, null, 62) + ']';
    }
}
