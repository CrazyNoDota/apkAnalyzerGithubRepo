package com.google.android.gms.internal.play_billing;

import androidx.datastore.preferences.protobuf.C0140d;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.a1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0197a1 implements Iterable, Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0197a1 f2979h = new C0197a1(AbstractC0236n1.f3044b);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2980f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f2981g;

    static {
        int i3 = W0.f2944a;
    }

    public C0197a1(byte[] bArr) {
        bArr.getClass();
        this.f2981g = bArr;
    }

    public static int j(int i3, int i4, int i5) {
        int i6 = i4 - i3;
        if ((i3 | i4 | i6 | (i5 - i4)) >= 0) {
            return i6;
        }
        if (i3 < 0) {
            throw new IndexOutOfBoundsException(A2.h.i(i3, "Beginning index: ", " < 0"));
        }
        if (i4 < i3) {
            throw new IndexOutOfBoundsException(A2.h.k("Beginning index larger than ending index: ", i3, ", ", i4));
        }
        throw new IndexOutOfBoundsException(A2.h.k("End index: ", i4, " >= ", i5));
    }

    public static C0197a1 k(byte[] bArr, int i3, int i4) {
        j(i3, i3 + i4, bArr.length);
        byte[] bArr2 = new byte[i4];
        System.arraycopy(bArr, i3, bArr2, 0, i4);
        return new C0197a1(bArr2);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0197a1) || i() != ((C0197a1) obj).i()) {
            return false;
        }
        if (i() == 0) {
            return true;
        }
        if (!(obj instanceof C0197a1)) {
            return obj.equals(this);
        }
        C0197a1 c0197a1 = (C0197a1) obj;
        int i3 = this.f2980f;
        int i4 = c0197a1.f2980f;
        if (i3 != 0 && i4 != 0 && i3 != i4) {
            return false;
        }
        int i5 = i();
        if (i5 > c0197a1.i()) {
            throw new IllegalArgumentException("Length too large: " + i5 + i());
        }
        if (i5 > c0197a1.i()) {
            throw new IllegalArgumentException(A2.h.k("Ran off end of other: 0, ", i5, ", ", c0197a1.i()));
        }
        int i6 = 0;
        int i7 = 0;
        while (i6 < i5) {
            if (this.f2981g[i6] != c0197a1.f2981g[i7]) {
                return false;
            }
            i6++;
            i7++;
        }
        return true;
    }

    public byte g(int i3) {
        return this.f2981g[i3];
    }

    public byte h(int i3) {
        return this.f2981g[i3];
    }

    public final int hashCode() {
        int i3 = this.f2980f;
        if (i3 != 0) {
            return i3;
        }
        int i4 = i();
        int i5 = i4;
        for (int i6 = 0; i6 < i4; i6++) {
            i5 = (i5 * 31) + this.f2981g[i6];
        }
        if (i5 == 0) {
            i5 = 1;
        }
        this.f2980f = i5;
        return i5;
    }

    public int i() {
        return this.f2981g.length;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C0140d(this);
    }

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int i3 = i();
        if (i() <= 50) {
            strConcat = AbstractC0212f1.e(this);
        } else {
            int iJ = j(0, 47, i());
            strConcat = AbstractC0212f1.e(iJ == 0 ? f2979h : new Z0(this.f2981g, iJ)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(i3);
        sb.append(" contents=\"");
        return k.d0.c(sb, strConcat, "\">");
    }
}
