package j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC0280i;
import com.google.crypto.tink.shaded.protobuf.AbstractC0293w;
import com.google.crypto.tink.shaded.protobuf.C0286o;
import com.google.crypto.tink.shaded.protobuf.C0292v;

/* JADX INFO: renamed from: j1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0430d extends AbstractC0293w {
    private static final C0430d DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 1;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.X PARSER;
    private int keySize_;
    private C0432f params_;

    static {
        C0430d c0430d = new C0430d();
        DEFAULT_INSTANCE = c0430d;
        AbstractC0293w.v(C0430d.class, c0430d);
    }

    public static C0429c C() {
        return (C0429c) DEFAULT_INSTANCE.j();
    }

    public static C0430d D(AbstractC0280i abstractC0280i, C0286o c0286o) {
        return (C0430d) AbstractC0293w.t(DEFAULT_INSTANCE, abstractC0280i, c0286o);
    }

    public static void y(C0430d c0430d) {
        c0430d.keySize_ = 32;
    }

    public static void z(C0430d c0430d, C0432f c0432f) {
        c0430d.getClass();
        c0430d.params_ = c0432f;
    }

    public final int A() {
        return this.keySize_;
    }

    public final C0432f B() {
        C0432f c0432f = this.params_;
        return c0432f == null ? C0432f.z() : c0432f;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0293w
    public final Object k(int i3) {
        switch (M.j.b(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new com.google.crypto.tink.shaded.protobuf.b0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\t", new Object[]{"keySize_", "params_"});
            case 3:
                return new C0430d();
            case 4:
                return new C0429c(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                com.google.crypto.tink.shaded.protobuf.X c0292v = PARSER;
                if (c0292v == null) {
                    synchronized (C0430d.class) {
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
