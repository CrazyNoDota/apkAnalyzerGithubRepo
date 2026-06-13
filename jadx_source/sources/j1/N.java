package j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC0280i;
import com.google.crypto.tink.shaded.protobuf.AbstractC0293w;
import com.google.crypto.tink.shaded.protobuf.C0279h;
import com.google.crypto.tink.shaded.protobuf.C0282k;
import com.google.crypto.tink.shaded.protobuf.C0286o;
import com.google.crypto.tink.shaded.protobuf.C0292v;
import java.io.ByteArrayInputStream;

/* JADX INFO: loaded from: classes.dex */
public final class N extends AbstractC0293w {
    private static final N DEFAULT_INSTANCE;
    public static final int ENCRYPTED_KEYSET_FIELD_NUMBER = 2;
    public static final int KEYSET_INFO_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.X PARSER;
    private AbstractC0280i encryptedKeyset_ = AbstractC0280i.f3204g;
    private k0 keysetInfo_;

    static {
        N n3 = new N();
        DEFAULT_INSTANCE = n3;
        AbstractC0293w.v(N.class, n3);
    }

    public static M B() {
        return (M) DEFAULT_INSTANCE.j();
    }

    public static N C(ByteArrayInputStream byteArrayInputStream, C0286o c0286o) throws com.google.crypto.tink.shaded.protobuf.C {
        AbstractC0293w abstractC0293wU = AbstractC0293w.u(DEFAULT_INSTANCE, new C0282k(byteArrayInputStream), c0286o);
        AbstractC0293w.g(abstractC0293wU);
        return (N) abstractC0293wU;
    }

    public static void y(N n3, C0279h c0279h) {
        n3.getClass();
        n3.encryptedKeyset_ = c0279h;
    }

    public static void z(N n3, k0 k0Var) {
        n3.getClass();
        n3.keysetInfo_ = k0Var;
    }

    public final AbstractC0280i A() {
        return this.encryptedKeyset_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0293w
    public final Object k(int i3) {
        switch (M.j.b(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new com.google.crypto.tink.shaded.protobuf.b0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\n\u0003\t", new Object[]{"encryptedKeyset_", "keysetInfo_"});
            case 3:
                return new N();
            case 4:
                return new M(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                com.google.crypto.tink.shaded.protobuf.X c0292v = PARSER;
                if (c0292v == null) {
                    synchronized (N.class) {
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
