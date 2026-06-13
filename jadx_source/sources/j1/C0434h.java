package j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC0280i;
import com.google.crypto.tink.shaded.protobuf.AbstractC0293w;
import com.google.crypto.tink.shaded.protobuf.C0286o;
import com.google.crypto.tink.shaded.protobuf.C0292v;

/* JADX INFO: renamed from: j1.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0434h extends AbstractC0293w {
    public static final int AES_CTR_KEY_FIELD_NUMBER = 2;
    private static final C0434h DEFAULT_INSTANCE;
    public static final int HMAC_KEY_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.X PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private C0438l aesCtrKey_;
    private Q hmacKey_;
    private int version_;

    static {
        C0434h c0434h = new C0434h();
        DEFAULT_INSTANCE = c0434h;
        AbstractC0293w.v(C0434h.class, c0434h);
    }

    public static void A(C0434h c0434h, Q q3) {
        c0434h.getClass();
        q3.getClass();
        c0434h.hmacKey_ = q3;
    }

    public static C0433g E() {
        return (C0433g) DEFAULT_INSTANCE.j();
    }

    public static C0434h F(AbstractC0280i abstractC0280i, C0286o c0286o) {
        return (C0434h) AbstractC0293w.t(DEFAULT_INSTANCE, abstractC0280i, c0286o);
    }

    public static void y(C0434h c0434h) {
        c0434h.version_ = 0;
    }

    public static void z(C0434h c0434h, C0438l c0438l) {
        c0434h.getClass();
        c0438l.getClass();
        c0434h.aesCtrKey_ = c0438l;
    }

    public final C0438l B() {
        C0438l c0438l = this.aesCtrKey_;
        return c0438l == null ? C0438l.B() : c0438l;
    }

    public final Q C() {
        Q q3 = this.hmacKey_;
        return q3 == null ? Q.B() : q3;
    }

    public final int D() {
        return this.version_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0293w
    public final Object k(int i3) {
        switch (M.j.b(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new com.google.crypto.tink.shaded.protobuf.b0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\t", new Object[]{"version_", "aesCtrKey_", "hmacKey_"});
            case 3:
                return new C0434h();
            case 4:
                return new C0433g(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                com.google.crypto.tink.shaded.protobuf.X c0292v = PARSER;
                if (c0292v == null) {
                    synchronized (C0434h.class) {
                        try {
                            c0292v = PARSER;
                            if (c0292v == null) {
                                c0292v = new C0292v();
                                PARSER = c0292v;
                            }
                        } finally {
                        }
                        break;
                    }
                }
                return c0292v;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
