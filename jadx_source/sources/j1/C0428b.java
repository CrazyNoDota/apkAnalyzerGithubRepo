package j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC0280i;
import com.google.crypto.tink.shaded.protobuf.AbstractC0293w;
import com.google.crypto.tink.shaded.protobuf.C0279h;
import com.google.crypto.tink.shaded.protobuf.C0286o;
import com.google.crypto.tink.shaded.protobuf.C0292v;

/* JADX INFO: renamed from: j1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0428b extends AbstractC0293w {
    private static final C0428b DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.X PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC0280i keyValue_ = AbstractC0280i.f3204g;
    private C0432f params_;
    private int version_;

    static {
        C0428b c0428b = new C0428b();
        DEFAULT_INSTANCE = c0428b;
        AbstractC0293w.v(C0428b.class, c0428b);
    }

    public static void A(C0428b c0428b, C0432f c0432f) {
        c0428b.getClass();
        c0432f.getClass();
        c0428b.params_ = c0432f;
    }

    public static C0427a E() {
        return (C0427a) DEFAULT_INSTANCE.j();
    }

    public static C0428b F(AbstractC0280i abstractC0280i, C0286o c0286o) {
        return (C0428b) AbstractC0293w.t(DEFAULT_INSTANCE, abstractC0280i, c0286o);
    }

    public static void y(C0428b c0428b) {
        c0428b.version_ = 0;
    }

    public static void z(C0428b c0428b, C0279h c0279h) {
        c0428b.getClass();
        c0428b.keyValue_ = c0279h;
    }

    public final AbstractC0280i B() {
        return this.keyValue_;
    }

    public final C0432f C() {
        C0432f c0432f = this.params_;
        return c0432f == null ? C0432f.z() : c0432f;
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
                return new com.google.crypto.tink.shaded.protobuf.b0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003\t", new Object[]{"version_", "keyValue_", "params_"});
            case 3:
                return new C0428b();
            case 4:
                return new C0427a(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                com.google.crypto.tink.shaded.protobuf.X c0292v = PARSER;
                if (c0292v == null) {
                    synchronized (C0428b.class) {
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
