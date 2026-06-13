package com.google.android.gms.internal.play_billing;

import androidx.datastore.preferences.protobuf.C0938k;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.t1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1210t1 implements InterfaceC1222w1 {

    /* JADX INFO: renamed from: b */
    public static final C1158g1 f3220b = new C1158g1(4);

    /* JADX INFO: renamed from: a */
    public final Object f3221a;

    public C1210t1(InterfaceC1222w1... interfaceC1222w1Arr) {
        this.f3221a = interfaceC1222w1Arr;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1222w1
    /* JADX INFO: renamed from: a */
    public C1069E1 mo2508a(Class cls) {
        for (int i3 = 0; i3 < 2; i3++) {
            InterfaceC1222w1 interfaceC1222w1 = ((InterfaceC1222w1[]) this.f3221a)[i3];
            if (interfaceC1222w1.mo2509b(cls)) {
                return interfaceC1222w1.mo2508a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1222w1
    /* JADX INFO: renamed from: b */
    public boolean mo2509b(Class cls) {
        for (int i3 = 0; i3 < 2; i3++) {
            if (((InterfaceC1222w1[]) this.f3221a)[i3].mo2509b(cls)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public void m2565c(int i3, int i4) throws C0938k {
        ((C1138b1) this.f3221a).m2446f0(i3, (i4 >> 31) ^ (i4 + i4));
    }

    /* JADX INFO: renamed from: d */
    public void m2566d(long j3, int i3) throws C0938k {
        ((C1138b1) this.f3221a).m2448h0((j3 >> 63) ^ (j3 + j3), i3);
    }

    /* JADX INFO: renamed from: e */
    public void m2567e(int i3, List list) throws C0938k {
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((C1138b1) this.f3221a).m2444d0((String) list.get(i4), i3);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m2568f(int i3, int i4) throws C0938k {
        ((C1138b1) this.f3221a).m2446f0(i3, i4);
    }

    /* JADX INFO: renamed from: g */
    public void m2569g(long j3, int i3) throws C0938k {
        ((C1138b1) this.f3221a).m2448h0(j3, i3);
    }

    /* JADX INFO: renamed from: h */
    public void m2570h(int i3, boolean z3) throws C0938k {
        IndexOutOfBoundsException indexOutOfBoundsException;
        C1138b1 c1138b1 = (C1138b1) this.f3221a;
        c1138b1.m2447g0(i3 << 3);
        int i4 = c1138b1.f3129j;
        try {
            int i5 = i4 + 1;
            try {
                c1138b1.f3127h[i4] = z3 ? (byte) 1 : (byte) 0;
                c1138b1.f3129j = i5;
            } catch (IndexOutOfBoundsException e) {
                indexOutOfBoundsException = e;
                i4 = i5;
                throw new C0938k(i4, c1138b1.f3128i, 1, indexOutOfBoundsException);
            }
        } catch (IndexOutOfBoundsException e3) {
            indexOutOfBoundsException = e3;
        }
    }

    /* JADX INFO: renamed from: i */
    public void m2571i(int i3, C1134a1 c1134a1) throws C0938k {
        ((C1138b1) this.f3221a).m2437W(i3, c1134a1);
    }

    /* JADX INFO: renamed from: j */
    public void m2572j(int i3, List list) throws C0938k {
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((C1138b1) this.f3221a).m2437W(i3, (C1134a1) list.get(i4));
        }
    }

    /* JADX INFO: renamed from: k */
    public void m2573k(int i3, double d3) throws C0938k {
        ((C1138b1) this.f3221a).m2440Z(Double.doubleToRawLongBits(d3), i3);
    }

    /* JADX INFO: renamed from: l */
    public void m2574l(int i3, int i4) throws C0938k {
        ((C1138b1) this.f3221a).m2442b0(i3, i4);
    }

    /* JADX INFO: renamed from: m */
    public void m2575m(int i3, int i4) throws C0938k {
        ((C1138b1) this.f3221a).m2438X(i3, i4);
    }

    /* JADX INFO: renamed from: n */
    public void m2576n(long j3, int i3) throws C0938k {
        ((C1138b1) this.f3221a).m2440Z(j3, i3);
    }

    /* JADX INFO: renamed from: o */
    public void m2577o(int i3, float f2) throws C0938k {
        ((C1138b1) this.f3221a).m2438X(i3, Float.floatToRawIntBits(f2));
    }

    /* JADX INFO: renamed from: p */
    public void m2578p(int i3, Object obj, InterfaceC1072F1 interfaceC1072F1) throws C0938k {
        C1138b1 c1138b1 = (C1138b1) this.f3221a;
        c1138b1.m2445e0(i3, 3);
        interfaceC1072F1.mo2299d((AbstractC1115U0) obj, c1138b1.f3126g);
        c1138b1.m2445e0(i3, 4);
    }

    /* JADX INFO: renamed from: q */
    public void m2579q(int i3, int i4) throws C0938k {
        ((C1138b1) this.f3221a).m2442b0(i3, i4);
    }

    /* JADX INFO: renamed from: r */
    public void m2580r(long j3, int i3) throws C0938k {
        ((C1138b1) this.f3221a).m2448h0(j3, i3);
    }

    /* JADX INFO: renamed from: s */
    public void m2581s(int i3, Object obj, InterfaceC1072F1 interfaceC1072F1) throws C0938k {
        AbstractC1115U0 abstractC1115U0 = (AbstractC1115U0) obj;
        C1138b1 c1138b1 = (C1138b1) this.f3221a;
        c1138b1.m2447g0((i3 << 3) | 2);
        c1138b1.m2447g0(abstractC1115U0.mo2392a(interfaceC1072F1));
        interfaceC1072F1.mo2299d(abstractC1115U0, c1138b1.f3126g);
    }

    /* JADX INFO: renamed from: t */
    public void m2582t(int i3, int i4) throws C0938k {
        ((C1138b1) this.f3221a).m2438X(i3, i4);
    }

    /* JADX INFO: renamed from: u */
    public void m2583u(long j3, int i3) throws C0938k {
        ((C1138b1) this.f3221a).m2440Z(j3, i3);
    }

    public C1210t1() {
        C1063C1 c1063c1 = C1063C1.f2997c;
        C1210t1 c1210t1 = new C1210t1(C1158g1.f3154b, f3220b);
        Charset charset = AbstractC1186n1.f3184a;
        this.f3221a = c1210t1;
    }

    public C1210t1(C1138b1 c1138b1) {
        Charset charset = AbstractC1186n1.f3184a;
        this.f3221a = c1138b1;
        c1138b1.f3126g = this;
    }
}
