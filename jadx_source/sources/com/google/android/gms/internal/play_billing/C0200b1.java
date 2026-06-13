package com.google.android.gms.internal.play_billing;

import androidx.datastore.preferences.protobuf.C0147k;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.b1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0200b1 extends AbstractC0212f1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Logger f2983k = Logger.getLogger(C0200b1.class.getName());

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final boolean f2984l = O1.e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0253t1 f2985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f2986h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2987i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2988j;

    public C0200b1(byte[] bArr, int i3) {
        super(11);
        int length = bArr.length;
        if (((length - i3) | i3) < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(A2.h.k("Array range is invalid. Buffer.length=", length, ", offset=0, length=", i3));
        }
        this.f2986h = bArr;
        this.f2988j = 0;
        this.f2987i = i3;
    }

    public static int U(long j3) {
        return (640 - (Long.numberOfLeadingZeros(j3) * 9)) >>> 6;
    }

    public static int j0(int i3, U0 u02, F1 f12) {
        int iM0 = m0(i3 << 3);
        return u02.a(f12) + iM0 + iM0;
    }

    public static int k0(U0 u02, F1 f12) {
        int iA = u02.a(f12);
        return m0(iA) + iA;
    }

    public static int l0(String str) {
        int length;
        try {
            length = Q1.c(str);
        } catch (P1 unused) {
            length = str.getBytes(AbstractC0236n1.f3043a).length;
        }
        return m0(length) + length;
    }

    public static int m0(int i3) {
        return (352 - (Integer.numberOfLeadingZeros(i3) * 9)) >>> 6;
    }

    public final void V(byte[] bArr, int i3) throws C0147k {
        try {
            System.arraycopy(bArr, 0, this.f2986h, this.f2988j, i3);
            this.f2988j += i3;
        } catch (IndexOutOfBoundsException e) {
            throw new C0147k(this.f2988j, this.f2987i, i3, e);
        }
    }

    public final void W(int i3, C0197a1 c0197a1) throws C0147k {
        g0((i3 << 3) | 2);
        g0(c0197a1.i());
        V(c0197a1.f2981g, c0197a1.i());
    }

    public final void X(int i3, int i4) throws C0147k {
        g0((i3 << 3) | 5);
        Y(i4);
    }

    public final void Y(int i3) throws C0147k {
        int i4 = this.f2988j;
        try {
            byte[] bArr = this.f2986h;
            bArr[i4] = (byte) (i3 & 255);
            bArr[i4 + 1] = (byte) ((i3 >> 8) & 255);
            bArr[i4 + 2] = (byte) ((i3 >> 16) & 255);
            bArr[i4 + 3] = (byte) ((i3 >> 24) & 255);
            this.f2988j = i4 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new C0147k(i4, this.f2987i, 4, e);
        }
    }

    public final void Z(long j3, int i3) throws C0147k {
        g0((i3 << 3) | 1);
        a0(j3);
    }

    public final void a0(long j3) throws C0147k {
        int i3 = this.f2988j;
        try {
            byte[] bArr = this.f2986h;
            bArr[i3] = (byte) (((int) j3) & 255);
            bArr[i3 + 1] = (byte) (((int) (j3 >> 8)) & 255);
            bArr[i3 + 2] = (byte) (((int) (j3 >> 16)) & 255);
            bArr[i3 + 3] = (byte) (((int) (j3 >> 24)) & 255);
            bArr[i3 + 4] = (byte) (((int) (j3 >> 32)) & 255);
            bArr[i3 + 5] = (byte) (((int) (j3 >> 40)) & 255);
            bArr[i3 + 6] = (byte) (((int) (j3 >> 48)) & 255);
            bArr[i3 + 7] = (byte) (((int) (j3 >> 56)) & 255);
            this.f2988j = i3 + 8;
        } catch (IndexOutOfBoundsException e) {
            throw new C0147k(i3, this.f2987i, 8, e);
        }
    }

    public final void b0(int i3, int i4) throws C0147k {
        g0(i3 << 3);
        c0(i4);
    }

    public final void c0(int i3) throws C0147k {
        if (i3 >= 0) {
            g0(i3);
        } else {
            i0(i3);
        }
    }

    public final void d0(String str, int i3) throws C0147k {
        g0((i3 << 3) | 2);
        int i4 = this.f2988j;
        try {
            int iM0 = m0(str.length() * 3);
            int iM02 = m0(str.length());
            byte[] bArr = this.f2986h;
            int i5 = this.f2987i;
            if (iM02 == iM0) {
                int i6 = i4 + iM02;
                this.f2988j = i6;
                int iB = Q1.b(str, bArr, i6, i5 - i6);
                this.f2988j = i4;
                g0((iB - i4) - iM02);
                this.f2988j = iB;
            } else {
                g0(Q1.c(str));
                int i7 = this.f2988j;
                this.f2988j = Q1.b(str, bArr, i7, i5 - i7);
            }
        } catch (P1 e) {
            this.f2988j = i4;
            f2983k.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
            byte[] bytes = str.getBytes(AbstractC0236n1.f3043a);
            try {
                int length = bytes.length;
                g0(length);
                V(bytes, length);
            } catch (IndexOutOfBoundsException e3) {
                throw new C0147k(e3);
            }
        } catch (IndexOutOfBoundsException e4) {
            throw new C0147k(e4);
        }
    }

    public final void e0(int i3, int i4) throws C0147k {
        g0((i3 << 3) | i4);
    }

    public final void f0(int i3, int i4) throws C0147k {
        g0(i3 << 3);
        g0(i4);
    }

    public final void g0(int i3) throws C0147k {
        while (true) {
            int i4 = i3 & (-128);
            byte[] bArr = this.f2986h;
            if (i4 == 0) {
                int i5 = this.f2988j;
                this.f2988j = i5 + 1;
                bArr[i5] = (byte) i3;
                return;
            } else {
                try {
                    int i6 = this.f2988j;
                    this.f2988j = i6 + 1;
                    bArr[i6] = (byte) ((i3 | 128) & 255);
                    i3 >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new C0147k(this.f2988j, this.f2987i, 1, e);
                }
            }
            throw new C0147k(this.f2988j, this.f2987i, 1, e);
        }
    }

    public final void h0(long j3, int i3) throws C0147k {
        g0(i3 << 3);
        i0(j3);
    }

    public final void i0(long j3) throws C0147k {
        byte[] bArr = this.f2986h;
        boolean z3 = f2984l;
        int i3 = this.f2987i;
        if (!z3 || i3 - this.f2988j < 10) {
            while ((j3 & (-128)) != 0) {
                try {
                    int i4 = this.f2988j;
                    this.f2988j = i4 + 1;
                    bArr[i4] = (byte) ((((int) j3) | 128) & 255);
                    j3 >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new C0147k(this.f2988j, i3, 1, e);
                }
            }
            int i5 = this.f2988j;
            this.f2988j = i5 + 1;
            bArr[i5] = (byte) j3;
            return;
        }
        while (true) {
            int i6 = (int) j3;
            if ((j3 & (-128)) == 0) {
                int i7 = this.f2988j;
                this.f2988j = i7 + 1;
                O1.f2917c.d(bArr, O1.f2919f + ((long) i7), (byte) i6);
                return;
            }
            int i8 = this.f2988j;
            this.f2988j = i8 + 1;
            O1.f2917c.d(bArr, O1.f2919f + i8, (byte) ((i6 | 128) & 255));
            j3 >>>= 7;
        }
    }
}
