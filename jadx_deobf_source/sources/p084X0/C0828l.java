package p084X0;

import java.util.Arrays;
import p091a.AbstractC0872a;

/* JADX INFO: renamed from: X0.l */
/* JADX INFO: loaded from: classes.dex */
public final class C0828l implements Comparable {

    /* JADX INFO: renamed from: f */
    public final byte[] f2042f;

    public C0828l(byte[] bArr) {
        this.f2042f = Arrays.copyOf(bArr, bArr.length);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C0828l c0828l = (C0828l) obj;
        byte[] bArr = this.f2042f;
        int length = bArr.length;
        byte[] bArr2 = c0828l.f2042f;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i3 = 0; i3 < bArr.length; i3++) {
            byte b3 = bArr[i3];
            byte b4 = c0828l.f2042f[i3];
            if (b3 != b4) {
                return b3 - b4;
            }
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0828l) {
            return Arrays.equals(this.f2042f, ((C0828l) obj).f2042f);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f2042f);
    }

    public final String toString() {
        return AbstractC0872a.m1641Z(this.f2042f);
    }
}
