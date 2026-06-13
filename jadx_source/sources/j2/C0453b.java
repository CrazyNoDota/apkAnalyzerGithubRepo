package j2;

import b2.q;
import b2.r;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: j2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0453b extends r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0453b f4258d = new C0453b();

    @Override // b2.r
    public final Object f(byte b3, ByteBuffer byteBuffer) {
        if (b3 != -127) {
            return super.f(b3, byteBuffer);
        }
        Object objE = e(byteBuffer);
        if (objE == null) {
            return null;
        }
        return EnumC0454c.values()[((Long) objE).intValue()];
    }

    @Override // b2.r
    public final void k(q qVar, Object obj) {
        if (!(obj instanceof EnumC0454c)) {
            super.k(qVar, obj);
        } else {
            qVar.write(129);
            k(qVar, obj == null ? null : Integer.valueOf(((EnumC0454c) obj).f4260f));
        }
    }
}
