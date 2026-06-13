package com.google.android.gms.internal.play_billing;

import androidx.datastore.preferences.protobuf.C0147k;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.t1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0253t1 implements InterfaceC0262w1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0215g1 f3079b = new C0215g1(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3080a;

    public C0253t1(InterfaceC0262w1... interfaceC0262w1Arr) {
        this.f3080a = interfaceC0262w1Arr;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC0262w1
    public E1 a(Class cls) {
        for (int i3 = 0; i3 < 2; i3++) {
            InterfaceC0262w1 interfaceC0262w1 = ((InterfaceC0262w1[]) this.f3080a)[i3];
            if (interfaceC0262w1.b(cls)) {
                return interfaceC0262w1.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC0262w1
    public boolean b(Class cls) {
        for (int i3 = 0; i3 < 2; i3++) {
            if (((InterfaceC0262w1[]) this.f3080a)[i3].b(cls)) {
                return true;
            }
        }
        return false;
    }

    public void c(int i3, int i4) throws C0147k {
        ((C0200b1) this.f3080a).f0(i3, (i4 >> 31) ^ (i4 + i4));
    }

    public void d(long j3, int i3) throws C0147k {
        ((C0200b1) this.f3080a).h0((j3 >> 63) ^ (j3 + j3), i3);
    }

    public void e(int i3, List list) throws C0147k {
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((C0200b1) this.f3080a).d0((String) list.get(i4), i3);
        }
    }

    public void f(int i3, int i4) throws C0147k {
        ((C0200b1) this.f3080a).f0(i3, i4);
    }

    public void g(long j3, int i3) throws C0147k {
        ((C0200b1) this.f3080a).h0(j3, i3);
    }

    public void h(int i3, boolean z3) throws C0147k {
        IndexOutOfBoundsException indexOutOfBoundsException;
        C0200b1 c0200b1 = (C0200b1) this.f3080a;
        c0200b1.g0(i3 << 3);
        int i4 = c0200b1.f2988j;
        try {
            int i5 = i4 + 1;
            try {
                c0200b1.f2986h[i4] = z3 ? (byte) 1 : (byte) 0;
                c0200b1.f2988j = i5;
            } catch (IndexOutOfBoundsException e) {
                indexOutOfBoundsException = e;
                i4 = i5;
                throw new C0147k(i4, c0200b1.f2987i, 1, indexOutOfBoundsException);
            }
        } catch (IndexOutOfBoundsException e3) {
            indexOutOfBoundsException = e3;
        }
    }

    public void i(int i3, C0197a1 c0197a1) throws C0147k {
        ((C0200b1) this.f3080a).W(i3, c0197a1);
    }

    public void j(int i3, List list) throws C0147k {
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((C0200b1) this.f3080a).W(i3, (C0197a1) list.get(i4));
        }
    }

    public void k(int i3, double d3) throws C0147k {
        ((C0200b1) this.f3080a).Z(Double.doubleToRawLongBits(d3), i3);
    }

    public void l(int i3, int i4) throws C0147k {
        ((C0200b1) this.f3080a).b0(i3, i4);
    }

    public void m(int i3, int i4) throws C0147k {
        ((C0200b1) this.f3080a).X(i3, i4);
    }

    public void n(long j3, int i3) throws C0147k {
        ((C0200b1) this.f3080a).Z(j3, i3);
    }

    public void o(int i3, float f2) throws C0147k {
        ((C0200b1) this.f3080a).X(i3, Float.floatToRawIntBits(f2));
    }

    public void p(int i3, Object obj, F1 f12) throws C0147k {
        C0200b1 c0200b1 = (C0200b1) this.f3080a;
        c0200b1.e0(i3, 3);
        f12.d((U0) obj, c0200b1.f2985g);
        c0200b1.e0(i3, 4);
    }

    public void q(int i3, int i4) throws C0147k {
        ((C0200b1) this.f3080a).b0(i3, i4);
    }

    public void r(long j3, int i3) throws C0147k {
        ((C0200b1) this.f3080a).h0(j3, i3);
    }

    public void s(int i3, Object obj, F1 f12) throws C0147k {
        U0 u02 = (U0) obj;
        C0200b1 c0200b1 = (C0200b1) this.f3080a;
        c0200b1.g0((i3 << 3) | 2);
        c0200b1.g0(u02.a(f12));
        f12.d(u02, c0200b1.f2985g);
    }

    public void t(int i3, int i4) throws C0147k {
        ((C0200b1) this.f3080a).X(i3, i4);
    }

    public void u(long j3, int i3) throws C0147k {
        ((C0200b1) this.f3080a).Z(j3, i3);
    }

    public C0253t1() {
        C1 c12 = C1.f2859c;
        C0253t1 c0253t1 = new C0253t1(C0215g1.f3013b, f3079b);
        Charset charset = AbstractC0236n1.f3043a;
        this.f3080a = c0253t1;
    }

    public C0253t1(C0200b1 c0200b1) {
        Charset charset = AbstractC0236n1.f3043a;
        this.f3080a = c0200b1;
        c0200b1.f2985g = this;
    }
}
