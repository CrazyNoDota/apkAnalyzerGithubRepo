package l1;

import a.AbstractC0119a;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f4672a;

    public a(byte[] bArr, int i3) {
        byte[] bArr2 = new byte[i3];
        this.f4672a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i3);
    }

    public static a a(byte[] bArr) {
        if (bArr != null) {
            return new a(bArr, bArr.length);
        }
        throw new NullPointerException("data must be non-null");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return Arrays.equals(((a) obj).f4672a, this.f4672a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f4672a);
    }

    public final String toString() {
        return "Bytes(" + AbstractC0119a.Z(this.f4672a) + ")";
    }
}
