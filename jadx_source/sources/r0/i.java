package r0;

import android.util.Base64;
import java.util.Arrays;
import k2.C0507h;
import o0.EnumC0623d;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f5347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EnumC0623d f5348c;

    public i(String str, byte[] bArr, EnumC0623d enumC0623d) {
        this.f5346a = str;
        this.f5347b = bArr;
        this.f5348c = enumC0623d;
    }

    public static C0507h a() {
        C0507h c0507h = new C0507h();
        c0507h.f4601i = EnumC0623d.f5081f;
        return c0507h;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f5346a.equals(iVar.f5346a) && Arrays.equals(this.f5347b, iVar.f5347b) && this.f5348c.equals(iVar.f5348c);
    }

    public final int hashCode() {
        return ((((this.f5346a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f5347b)) * 1000003) ^ this.f5348c.hashCode();
    }

    public final String toString() {
        byte[] bArr = this.f5347b;
        return "TransportContext(" + this.f5346a + ", " + this.f5348c + ", " + (bArr == null ? "" : Base64.encodeToString(bArr, 2)) + ")";
    }
}
