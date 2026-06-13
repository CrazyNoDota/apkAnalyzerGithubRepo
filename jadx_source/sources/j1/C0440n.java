package j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC0293w;
import com.google.crypto.tink.shaded.protobuf.C0292v;

/* JADX INFO: renamed from: j1.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0440n extends AbstractC0293w {
    private static final C0440n DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 1;
    private static volatile com.google.crypto.tink.shaded.protobuf.X PARSER;
    private int keySize_;
    private C0442p params_;

    static {
        C0440n c0440n = new C0440n();
        DEFAULT_INSTANCE = c0440n;
        AbstractC0293w.v(C0440n.class, c0440n);
    }

    public static C0440n A() {
        return DEFAULT_INSTANCE;
    }

    public static C0439m D() {
        return (C0439m) DEFAULT_INSTANCE.j();
    }

    public static void y(C0440n c0440n, C0442p c0442p) {
        c0440n.getClass();
        c0440n.params_ = c0442p;
    }

    public static void z(C0440n c0440n, int i3) {
        c0440n.keySize_ = i3;
    }

    public final int B() {
        return this.keySize_;
    }

    public final C0442p C() {
        C0442p c0442p = this.params_;
        return c0442p == null ? C0442p.z() : c0442p;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0293w
    public final Object k(int i3) {
        switch (M.j.b(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new com.google.crypto.tink.shaded.protobuf.b0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\u000b", new Object[]{"params_", "keySize_"});
            case 3:
                return new C0440n();
            case 4:
                return new C0439m(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                com.google.crypto.tink.shaded.protobuf.X c0292v = PARSER;
                if (c0292v == null) {
                    synchronized (C0440n.class) {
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
