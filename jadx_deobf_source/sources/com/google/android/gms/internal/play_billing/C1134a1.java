package com.google.android.gms.internal.play_billing;

import androidx.datastore.preferences.protobuf.C0924d;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
import p003A2.AbstractC0010h;
import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.a1 */
/* JADX INFO: loaded from: classes.dex */
public class C1134a1 implements Iterable, Serializable {

    /* JADX INFO: renamed from: h */
    public static final C1134a1 f3120h = new C1134a1(AbstractC1186n1.f3185b);

    /* JADX INFO: renamed from: f */
    public int f3121f = 0;

    /* JADX INFO: renamed from: g */
    public final byte[] f3122g;

    static {
        int i3 = AbstractC1121W0.f3085a;
    }

    public C1134a1(byte[] bArr) {
        bArr.getClass();
        this.f3122g = bArr;
    }

    /* JADX INFO: renamed from: j */
    public static int m2416j(int i3, int i4, int i5) {
        int i6 = i4 - i3;
        if ((i3 | i4 | i6 | (i5 - i4)) >= 0) {
            return i6;
        }
        if (i3 < 0) {
            throw new IndexOutOfBoundsException(AbstractC0010h.m14i(i3, "Beginning index: ", " < 0"));
        }
        if (i4 < i3) {
            throw new IndexOutOfBoundsException(AbstractC0010h.m16k("Beginning index larger than ending index: ", i3, ", ", i4));
        }
        throw new IndexOutOfBoundsException(AbstractC0010h.m16k("End index: ", i4, " >= ", i5));
    }

    /* JADX INFO: renamed from: k */
    public static C1134a1 m2417k(byte[] bArr, int i3, int i4) {
        m2416j(i3, i3 + i4, bArr.length);
        byte[] bArr2 = new byte[i4];
        System.arraycopy(bArr, i3, bArr2, 0, i4);
        return new C1134a1(bArr2);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1134a1) || mo2412i() != ((C1134a1) obj).mo2412i()) {
            return false;
        }
        if (mo2412i() == 0) {
            return true;
        }
        if (!(obj instanceof C1134a1)) {
            return obj.equals(this);
        }
        C1134a1 c1134a1 = (C1134a1) obj;
        int i3 = this.f3121f;
        int i4 = c1134a1.f3121f;
        if (i3 != 0 && i4 != 0 && i3 != i4) {
            return false;
        }
        int iMo2412i = mo2412i();
        if (iMo2412i > c1134a1.mo2412i()) {
            throw new IllegalArgumentException("Length too large: " + iMo2412i + mo2412i());
        }
        if (iMo2412i > c1134a1.mo2412i()) {
            throw new IllegalArgumentException(AbstractC0010h.m16k("Ran off end of other: 0, ", iMo2412i, ", ", c1134a1.mo2412i()));
        }
        int i5 = 0;
        int i6 = 0;
        while (i5 < iMo2412i) {
            if (this.f3122g[i5] != c1134a1.f3122g[i6]) {
                return false;
            }
            i5++;
            i6++;
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public byte mo2410g(int i3) {
        return this.f3122g[i3];
    }

    /* JADX INFO: renamed from: h */
    public byte mo2411h(int i3) {
        return this.f3122g[i3];
    }

    public final int hashCode() {
        int i3 = this.f3121f;
        if (i3 != 0) {
            return i3;
        }
        int iMo2412i = mo2412i();
        int i4 = iMo2412i;
        for (int i5 = 0; i5 < iMo2412i; i5++) {
            i4 = (i4 * 31) + this.f3122g[i5];
        }
        if (i4 == 0) {
            i4 = 1;
        }
        this.f3121f = i4;
        return i4;
    }

    /* JADX INFO: renamed from: i */
    public int mo2412i() {
        return this.f3122g.length;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C0924d(this);
    }

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iMo2412i = mo2412i();
        if (mo2412i() <= 50) {
            strConcat = AbstractC1154f1.m2477e(this);
        } else {
            int iM2416j = m2416j(0, 47, mo2412i());
            strConcat = AbstractC1154f1.m2477e(iM2416j == 0 ? f3120h : new C1130Z0(this.f3122g, iM2416j)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(iMo2412i);
        sb.append(" contents=\"");
        return AbstractC1664d0.m3553c(sb, strConcat, "\">");
    }
}
