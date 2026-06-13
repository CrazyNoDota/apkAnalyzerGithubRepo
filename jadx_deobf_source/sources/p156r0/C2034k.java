package p156r0;

import java.util.Arrays;
import p144o0.C1905c;

/* JADX INFO: renamed from: r0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C2034k {

    /* JADX INFO: renamed from: a */
    public final C1905c f5606a;

    /* JADX INFO: renamed from: b */
    public final byte[] f5607b;

    public C2034k(C1905c c1905c, byte[] bArr) {
        if (c1905c == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f5606a = c1905c;
        this.f5607b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2034k)) {
            return false;
        }
        C2034k c2034k = (C2034k) obj;
        if (this.f5606a.equals(c2034k.f5606a)) {
            return Arrays.equals(this.f5607b, c2034k.f5607b);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f5606a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f5607b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.f5606a + ", bytes=[...]}";
    }
}
