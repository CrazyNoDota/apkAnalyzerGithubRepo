package com.google.android.gms.internal.play_billing;

import androidx.datastore.preferences.protobuf.C0938k;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import p003A2.AbstractC0010h;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.b1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1138b1 extends AbstractC1154f1 {

    /* JADX INFO: renamed from: k */
    public static final Logger f3124k = Logger.getLogger(C1138b1.class.getName());

    /* JADX INFO: renamed from: l */
    public static final boolean f3125l = AbstractC1099O1.f3058e;

    /* JADX INFO: renamed from: g */
    public C1210t1 f3126g;

    /* JADX INFO: renamed from: h */
    public final byte[] f3127h;

    /* JADX INFO: renamed from: i */
    public final int f3128i;

    /* JADX INFO: renamed from: j */
    public int f3129j;

    public C1138b1(byte[] bArr, int i3) {
        super(11);
        int length = bArr.length;
        if (((length - i3) | i3) < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(AbstractC0010h.m16k("Array range is invalid. Buffer.length=", length, ", offset=0, length=", i3));
        }
        this.f3127h = bArr;
        this.f3129j = 0;
        this.f3128i = i3;
    }

    /* JADX INFO: renamed from: U */
    public static int m2431U(long j3) {
        return (640 - (Long.numberOfLeadingZeros(j3) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: j0 */
    public static int m2432j0(int i3, AbstractC1115U0 abstractC1115U0, InterfaceC1072F1 interfaceC1072F1) {
        int iM2435m0 = m2435m0(i3 << 3);
        return abstractC1115U0.mo2392a(interfaceC1072F1) + iM2435m0 + iM2435m0;
    }

    /* JADX INFO: renamed from: k0 */
    public static int m2433k0(AbstractC1115U0 abstractC1115U0, InterfaceC1072F1 interfaceC1072F1) {
        int iMo2392a = abstractC1115U0.mo2392a(interfaceC1072F1);
        return m2435m0(iMo2392a) + iMo2392a;
    }

    /* JADX INFO: renamed from: l0 */
    public static int m2434l0(String str) {
        int length;
        try {
            length = AbstractC1105Q1.m2380c(str);
        } catch (C1102P1 unused) {
            length = str.getBytes(AbstractC1186n1.f3184a).length;
        }
        return m2435m0(length) + length;
    }

    /* JADX INFO: renamed from: m0 */
    public static int m2435m0(int i3) {
        return (352 - (Integer.numberOfLeadingZeros(i3) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: V */
    public final void m2436V(byte[] bArr, int i3) throws C0938k {
        try {
            System.arraycopy(bArr, 0, this.f3127h, this.f3129j, i3);
            this.f3129j += i3;
        } catch (IndexOutOfBoundsException e) {
            throw new C0938k(this.f3129j, this.f3128i, i3, e);
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m2437W(int i3, C1134a1 c1134a1) throws C0938k {
        m2447g0((i3 << 3) | 2);
        m2447g0(c1134a1.mo2412i());
        m2436V(c1134a1.f3122g, c1134a1.mo2412i());
    }

    /* JADX INFO: renamed from: X */
    public final void m2438X(int i3, int i4) throws C0938k {
        m2447g0((i3 << 3) | 5);
        m2439Y(i4);
    }

    /* JADX INFO: renamed from: Y */
    public final void m2439Y(int i3) throws C0938k {
        int i4 = this.f3129j;
        try {
            byte[] bArr = this.f3127h;
            bArr[i4] = (byte) (i3 & 255);
            bArr[i4 + 1] = (byte) ((i3 >> 8) & 255);
            bArr[i4 + 2] = (byte) ((i3 >> 16) & 255);
            bArr[i4 + 3] = (byte) ((i3 >> 24) & 255);
            this.f3129j = i4 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new C0938k(i4, this.f3128i, 4, e);
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m2440Z(long j3, int i3) throws C0938k {
        m2447g0((i3 << 3) | 1);
        m2441a0(j3);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m2441a0(long j3) throws C0938k {
        int i3 = this.f3129j;
        try {
            byte[] bArr = this.f3127h;
            bArr[i3] = (byte) (((int) j3) & 255);
            bArr[i3 + 1] = (byte) (((int) (j3 >> 8)) & 255);
            bArr[i3 + 2] = (byte) (((int) (j3 >> 16)) & 255);
            bArr[i3 + 3] = (byte) (((int) (j3 >> 24)) & 255);
            bArr[i3 + 4] = (byte) (((int) (j3 >> 32)) & 255);
            bArr[i3 + 5] = (byte) (((int) (j3 >> 40)) & 255);
            bArr[i3 + 6] = (byte) (((int) (j3 >> 48)) & 255);
            bArr[i3 + 7] = (byte) (((int) (j3 >> 56)) & 255);
            this.f3129j = i3 + 8;
        } catch (IndexOutOfBoundsException e) {
            throw new C0938k(i3, this.f3128i, 8, e);
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final void m2442b0(int i3, int i4) throws C0938k {
        m2447g0(i3 << 3);
        m2443c0(i4);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m2443c0(int i3) throws C0938k {
        if (i3 >= 0) {
            m2447g0(i3);
        } else {
            m2449i0(i3);
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final void m2444d0(String str, int i3) throws C0938k {
        m2447g0((i3 << 3) | 2);
        int i4 = this.f3129j;
        try {
            int iM2435m0 = m2435m0(str.length() * 3);
            int iM2435m02 = m2435m0(str.length());
            byte[] bArr = this.f3127h;
            int i5 = this.f3128i;
            if (iM2435m02 == iM2435m0) {
                int i6 = i4 + iM2435m02;
                this.f3129j = i6;
                int iM2379b = AbstractC1105Q1.m2379b(str, bArr, i6, i5 - i6);
                this.f3129j = i4;
                m2447g0((iM2379b - i4) - iM2435m02);
                this.f3129j = iM2379b;
            } else {
                m2447g0(AbstractC1105Q1.m2380c(str));
                int i7 = this.f3129j;
                this.f3129j = AbstractC1105Q1.m2379b(str, bArr, i7, i5 - i7);
            }
        } catch (C1102P1 e) {
            this.f3129j = i4;
            f3124k.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
            byte[] bytes = str.getBytes(AbstractC1186n1.f3184a);
            try {
                int length = bytes.length;
                m2447g0(length);
                m2436V(bytes, length);
            } catch (IndexOutOfBoundsException e3) {
                throw new C0938k(e3);
            }
        } catch (IndexOutOfBoundsException e4) {
            throw new C0938k(e4);
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final void m2445e0(int i3, int i4) throws C0938k {
        m2447g0((i3 << 3) | i4);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m2446f0(int i3, int i4) throws C0938k {
        m2447g0(i3 << 3);
        m2447g0(i4);
    }

    /* JADX INFO: renamed from: g0 */
    public final void m2447g0(int i3) throws C0938k {
        while (true) {
            int i4 = i3 & (-128);
            byte[] bArr = this.f3127h;
            if (i4 == 0) {
                int i5 = this.f3129j;
                this.f3129j = i5 + 1;
                bArr[i5] = (byte) i3;
                return;
            } else {
                try {
                    int i6 = this.f3129j;
                    this.f3129j = i6 + 1;
                    bArr[i6] = (byte) ((i3 | 128) & 255);
                    i3 >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new C0938k(this.f3129j, this.f3128i, 1, e);
                }
            }
            throw new C0938k(this.f3129j, this.f3128i, 1, e);
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final void m2448h0(long j3, int i3) throws C0938k {
        m2447g0(i3 << 3);
        m2449i0(j3);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m2449i0(long j3) throws C0938k {
        byte[] bArr = this.f3127h;
        boolean z3 = f3125l;
        int i3 = this.f3128i;
        if (!z3 || i3 - this.f3129j < 10) {
            while ((j3 & (-128)) != 0) {
                try {
                    int i4 = this.f3129j;
                    this.f3129j = i4 + 1;
                    bArr[i4] = (byte) ((((int) j3) | 128) & 255);
                    j3 >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new C0938k(this.f3129j, i3, 1, e);
                }
            }
            int i5 = this.f3129j;
            this.f3129j = i5 + 1;
            bArr[i5] = (byte) j3;
            return;
        }
        while (true) {
            int i6 = (int) j3;
            if ((j3 & (-128)) == 0) {
                int i7 = this.f3129j;
                this.f3129j = i7 + 1;
                AbstractC1099O1.f3056c.mo2348d(bArr, AbstractC1099O1.f3059f + ((long) i7), (byte) i6);
                return;
            }
            int i8 = this.f3129j;
            this.f3129j = i8 + 1;
            AbstractC1099O1.f3056c.mo2348d(bArr, AbstractC1099O1.f3059f + i8, (byte) ((i6 | 128) & 255));
            j3 >>>= 7;
        }
    }
}
