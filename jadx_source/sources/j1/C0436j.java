package j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC0280i;
import com.google.crypto.tink.shaded.protobuf.AbstractC0293w;
import com.google.crypto.tink.shaded.protobuf.C0286o;
import com.google.crypto.tink.shaded.protobuf.C0292v;

/* JADX INFO: renamed from: j1.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0436j extends AbstractC0293w {
    public static final int AES_CTR_KEY_FORMAT_FIELD_NUMBER = 1;
    private static final C0436j DEFAULT_INSTANCE;
    public static final int HMAC_KEY_FORMAT_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.X PARSER;
    private C0440n aesCtrKeyFormat_;
    private T hmacKeyFormat_;

    static {
        C0436j c0436j = new C0436j();
        DEFAULT_INSTANCE = c0436j;
        AbstractC0293w.v(C0436j.class, c0436j);
    }

    public static C0435i C() {
        return (C0435i) DEFAULT_INSTANCE.j();
    }

    public static C0436j D(AbstractC0280i abstractC0280i, C0286o c0286o) {
        return (C0436j) AbstractC0293w.t(DEFAULT_INSTANCE, abstractC0280i, c0286o);
    }

    public static void y(C0436j c0436j, C0440n c0440n) {
        c0436j.getClass();
        c0436j.aesCtrKeyFormat_ = c0440n;
    }

    public static void z(C0436j c0436j, T t3) {
        c0436j.getClass();
        c0436j.hmacKeyFormat_ = t3;
    }

    public final C0440n A() {
        C0440n c0440n = this.aesCtrKeyFormat_;
        return c0440n == null ? C0440n.A() : c0440n;
    }

    public final T B() {
        T t3 = this.hmacKeyFormat_;
        return t3 == null ? T.A() : t3;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0293w
    public final Object k(int i3) {
        switch (M.j.b(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new com.google.crypto.tink.shaded.protobuf.b0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\t", new Object[]{"aesCtrKeyFormat_", "hmacKeyFormat_"});
            case 3:
                return new C0436j();
            case 4:
                return new C0435i(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                com.google.crypto.tink.shaded.protobuf.X c0292v = PARSER;
                if (c0292v == null) {
                    synchronized (C0436j.class) {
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
