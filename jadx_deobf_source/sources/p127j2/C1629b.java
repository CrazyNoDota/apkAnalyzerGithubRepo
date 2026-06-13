package p127j2;

import java.nio.ByteBuffer;
import p098b2.C1040q;
import p098b2.C1041r;

/* JADX INFO: renamed from: j2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1629b extends C1041r {

    /* JADX INFO: renamed from: d */
    public static final C1629b f4456d = new C1629b();

    @Override // p098b2.C1041r
    /* JADX INFO: renamed from: f */
    public final Object mo2255f(byte b3, ByteBuffer byteBuffer) {
        if (b3 != -127) {
            return super.mo2255f(b3, byteBuffer);
        }
        Object objM2254e = m2254e(byteBuffer);
        if (objM2254e == null) {
            return null;
        }
        return EnumC1630c.values()[((Long) objM2254e).intValue()];
    }

    @Override // p098b2.C1041r
    /* JADX INFO: renamed from: k */
    public final void mo2256k(C1040q c1040q, Object obj) {
        if (!(obj instanceof EnumC1630c)) {
            super.mo2256k(c1040q, obj);
        } else {
            c1040q.write(129);
            mo2256k(c1040q, obj == null ? null : Integer.valueOf(((EnumC1630c) obj).f4458f));
        }
    }
}
