package p087Y0;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import p096b0.C1022o;
import p133l1.C1767a;

/* JADX INFO: renamed from: Y0.z */
/* JADX INFO: loaded from: classes.dex */
public final class C0862z extends AbstractC0838b {
    /* JADX INFO: renamed from: b */
    public static C0862z m1557b(C0846j c0846j, C1022o c1022o, Integer num) throws GeneralSecurityException {
        C0846j c0846j2 = C0846j.f2085y;
        if (c0846j != c0846j2 && num == null) {
            throw new GeneralSecurityException("For given Variant " + c0846j + " the value of idRequirement must be non-null");
        }
        if (c0846j == c0846j2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        C1767a c1767a = (C1767a) c1022o.f2897g;
        if (c1767a.f4889a.length != 32) {
            throw new GeneralSecurityException("XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + c1767a.f4889a.length);
        }
        if (c0846j == c0846j2) {
            C1767a.m3668a(new byte[0]);
        } else if (c0846j == C0846j.f2084x) {
            C1767a.m3668a(ByteBuffer.allocate(5).put((byte) 0).putInt(num.intValue()).array());
        } else {
            if (c0846j != C0846j.f2083w) {
                throw new IllegalStateException("Unknown Variant: " + c0846j);
            }
            C1767a.m3668a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        }
        return new C0862z();
    }
}
