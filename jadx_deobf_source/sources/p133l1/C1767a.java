package p133l1;

import java.util.Arrays;
import p091a.AbstractC0872a;

/* JADX INFO: renamed from: l1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1767a {

    /* JADX INFO: renamed from: a */
    public final byte[] f4889a;

    public C1767a(byte[] bArr, int i3) {
        byte[] bArr2 = new byte[i3];
        this.f4889a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i3);
    }

    /* JADX INFO: renamed from: a */
    public static C1767a m3668a(byte[] bArr) {
        if (bArr != null) {
            return new C1767a(bArr, bArr.length);
        }
        throw new NullPointerException("data must be non-null");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1767a) {
            return Arrays.equals(((C1767a) obj).f4889a, this.f4889a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f4889a);
    }

    public final String toString() {
        return "Bytes(" + AbstractC0872a.m1641Z(this.f4889a) + ")";
    }
}
