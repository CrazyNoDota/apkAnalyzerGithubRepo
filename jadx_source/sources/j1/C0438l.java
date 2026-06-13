package j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC0280i;
import com.google.crypto.tink.shaded.protobuf.AbstractC0293w;
import com.google.crypto.tink.shaded.protobuf.C0279h;
import com.google.crypto.tink.shaded.protobuf.C0292v;

/* JADX INFO: renamed from: j1.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0438l extends AbstractC0293w {
    private static final C0438l DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.X PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC0280i keyValue_ = AbstractC0280i.f3204g;
    private C0442p params_;
    private int version_;

    static {
        C0438l c0438l = new C0438l();
        DEFAULT_INSTANCE = c0438l;
        AbstractC0293w.v(C0438l.class, c0438l);
    }

    public static void A(C0438l c0438l, C0279h c0279h) {
        c0438l.getClass();
        c0438l.keyValue_ = c0279h;
    }

    public static C0438l B() {
        return DEFAULT_INSTANCE;
    }

    public static C0437k F() {
        return (C0437k) DEFAULT_INSTANCE.j();
    }

    public static void y(C0438l c0438l) {
        c0438l.version_ = 0;
    }

    public static void z(C0438l c0438l, C0442p c0442p) {
        c0438l.getClass();
        c0442p.getClass();
        c0438l.params_ = c0442p;
    }

    public final AbstractC0280i C() {
        return this.keyValue_;
    }

    public final C0442p D() {
        C0442p c0442p = this.params_;
        return c0442p == null ? C0442p.z() : c0442p;
    }

    public final int E() {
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
                return new com.google.crypto.tink.shaded.protobuf.b0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"version_", "params_", "keyValue_"});
            case 3:
                return new C0438l();
            case 4:
                return new C0437k(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                com.google.crypto.tink.shaded.protobuf.X c0292v = PARSER;
                if (c0292v == null) {
                    synchronized (C0438l.class) {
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
