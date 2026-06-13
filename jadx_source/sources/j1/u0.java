package j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC0280i;
import com.google.crypto.tink.shaded.protobuf.AbstractC0293w;
import com.google.crypto.tink.shaded.protobuf.C0279h;
import com.google.crypto.tink.shaded.protobuf.C0286o;
import com.google.crypto.tink.shaded.protobuf.C0292v;

/* JADX INFO: loaded from: classes.dex */
public final class u0 extends AbstractC0293w {
    private static final u0 DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.X PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC0280i keyValue_ = AbstractC0280i.f3204g;
    private int version_;

    static {
        u0 u0Var = new u0();
        DEFAULT_INSTANCE = u0Var;
        AbstractC0293w.v(u0.class, u0Var);
    }

    public static t0 C() {
        return (t0) DEFAULT_INSTANCE.j();
    }

    public static u0 D(AbstractC0280i abstractC0280i, C0286o c0286o) {
        return (u0) AbstractC0293w.t(DEFAULT_INSTANCE, abstractC0280i, c0286o);
    }

    public static void y(u0 u0Var) {
        u0Var.version_ = 0;
    }

    public static void z(u0 u0Var, C0279h c0279h) {
        u0Var.getClass();
        u0Var.keyValue_ = c0279h;
    }

    public final AbstractC0280i A() {
        return this.keyValue_;
    }

    public final int B() {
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
                return new com.google.crypto.tink.shaded.protobuf.b0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"version_", "keyValue_"});
            case 3:
                return new u0();
            case 4:
                return new t0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                com.google.crypto.tink.shaded.protobuf.X c0292v = PARSER;
                if (c0292v == null) {
                    synchronized (u0.class) {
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
