package p156r0;

import android.util.Base64;
import java.util.Arrays;
import p131k2.C1744h;
import p144o0.EnumC1906d;

/* JADX INFO: renamed from: r0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C2032i {

    /* JADX INFO: renamed from: a */
    public final String f5597a;

    /* JADX INFO: renamed from: b */
    public final byte[] f5598b;

    /* JADX INFO: renamed from: c */
    public final EnumC1906d f5599c;

    public C2032i(String str, byte[] bArr, EnumC1906d enumC1906d) {
        this.f5597a = str;
        this.f5598b = bArr;
        this.f5599c = enumC1906d;
    }

    /* JADX INFO: renamed from: a */
    public static C1744h m3894a() {
        C1744h c1744h = new C1744h();
        c1744h.f4816i = EnumC1906d.f5316f;
        return c1744h;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2032i)) {
            return false;
        }
        C2032i c2032i = (C2032i) obj;
        return this.f5597a.equals(c2032i.f5597a) && Arrays.equals(this.f5598b, c2032i.f5598b) && this.f5599c.equals(c2032i.f5599c);
    }

    public final int hashCode() {
        return ((((this.f5597a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f5598b)) * 1000003) ^ this.f5599c.hashCode();
    }

    public final String toString() {
        byte[] bArr = this.f5598b;
        return "TransportContext(" + this.f5597a + ", " + this.f5599c + ", " + (bArr == null ? "" : Base64.encodeToString(bArr, 2)) + ")";
    }
}
