package r0;

import java.util.Arrays;
import o0.C0622c;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0622c f5355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f5356b;

    public k(C0622c c0622c, byte[] bArr) {
        if (c0622c == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f5355a = c0622c;
        this.f5356b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (this.f5355a.equals(kVar.f5355a)) {
            return Arrays.equals(this.f5356b, kVar.f5356b);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f5355a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f5356b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.f5355a + ", bytes=[...]}";
    }
}
