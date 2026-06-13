package M2;

import java.util.ArrayList;
import p2.C0638h;
import q2.AbstractC0645d;
import r2.C0676j;
import r2.InterfaceC0670d;
import r2.InterfaceC0675i;
import s2.EnumC0678a;

/* JADX INFO: loaded from: classes.dex */
public abstract class f implements j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC0675i f1182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1183g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1184h;

    public f(InterfaceC0675i interfaceC0675i, int i3, int i4) {
        this.f1182f = interfaceC0675i;
        this.f1183g = i3;
        this.f1184h = i4;
    }

    public abstract Object a(K2.p pVar, InterfaceC0670d interfaceC0670d);

    public abstract f b(InterfaceC0675i interfaceC0675i, int i3, int i4);

    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    @Override // M2.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final L2.d d(r2.InterfaceC0675i r5, int r6, int r7) {
        /*
            r4 = this;
            r2.i r0 = r4.f1182f
            r2.i r5 = r5.d(r0)
            r1 = 1
            int r2 = r4.f1184h
            int r3 = r4.f1183g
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
            boolean r0 = A2.i.a(r5, r0)
            if (r0 == 0) goto L30
            if (r6 != r3) goto L30
            if (r7 != r2) goto L30
            return r4
        L30:
            M2.f r5 = r4.b(r5, r6, r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: M2.f.d(r2.i, int, int):L2.d");
    }

    @Override // L2.d
    public Object g(L2.e eVar, InterfaceC0670d interfaceC0670d) throws Throwable {
        d dVar = new d(eVar, this, null);
        N2.t tVar = new N2.t(interfaceC0670d, interfaceC0670d.h());
        Object objQ = T2.a.Q(tVar, tVar, dVar);
        return objQ == EnumC0678a.f5389f ? objQ : C0638h.f5170a;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        C0676j c0676j = C0676j.f5373f;
        InterfaceC0675i interfaceC0675i = this.f1182f;
        if (interfaceC0675i != c0676j) {
            arrayList.add("context=" + interfaceC0675i);
        }
        int i3 = this.f1183g;
        if (i3 != -3) {
            arrayList.add("capacity=" + i3);
        }
        int i4 = this.f1184h;
        if (i4 != 1) {
            arrayList.add("onBufferOverflow=".concat(i4 != 1 ? i4 != 2 ? i4 != 3 ? "null" : "DROP_LATEST" : "DROP_OLDEST" : "SUSPEND"));
        }
        return getClass().getSimpleName() + '[' + AbstractC0645d.Q(arrayList, ", ", null, null, null, 62) + ']';
    }
}
