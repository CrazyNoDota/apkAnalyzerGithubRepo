package X0;

import a.AbstractC0119a;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Comparable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f1949f;

    public l(byte[] bArr) {
        this.f1949f = Arrays.copyOf(bArr, bArr.length);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        l lVar = (l) obj;
        byte[] bArr = this.f1949f;
        int length = bArr.length;
        byte[] bArr2 = lVar.f1949f;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i3 = 0; i3 < bArr.length; i3++) {
            byte b3 = bArr[i3];
            byte b4 = lVar.f1949f[i3];
            if (b3 != b4) {
                return b3 - b4;
            }
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return Arrays.equals(this.f1949f, ((l) obj).f1949f);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f1949f);
    }

    public final String toString() {
        return AbstractC0119a.Z(this.f1949f);
    }
}
