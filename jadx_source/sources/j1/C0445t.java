package j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC0280i;
import com.google.crypto.tink.shaded.protobuf.AbstractC0293w;
import com.google.crypto.tink.shaded.protobuf.C0286o;
import com.google.crypto.tink.shaded.protobuf.C0292v;

/* JADX INFO: renamed from: j1.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0445t extends AbstractC0293w {
    private static final C0445t DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 1;
    private static volatile com.google.crypto.tink.shaded.protobuf.X PARSER;
    private int keySize_;
    private C0447v params_;

    static {
        C0445t c0445t = new C0445t();
        DEFAULT_INSTANCE = c0445t;
        AbstractC0293w.v(C0445t.class, c0445t);
    }

    public static C0444s C() {
        return (C0444s) DEFAULT_INSTANCE.j();
    }

    public static C0445t D(AbstractC0280i abstractC0280i, C0286o c0286o) {
        return (C0445t) AbstractC0293w.t(DEFAULT_INSTANCE, abstractC0280i, c0286o);
    }

    public static void y(C0445t c0445t, C0447v c0447v) {
        c0445t.getClass();
        c0445t.params_ = c0447v;
    }

    public static void z(C0445t c0445t, int i3) {
        c0445t.keySize_ = i3;
    }

    public final int A() {
        return this.keySize_;
    }

    public final C0447v B() {
        C0447v c0447v = this.params_;
        return c0447v == null ? C0447v.z() : c0447v;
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
                return new C0445t();
            case 4:
                return new C0444s(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                com.google.crypto.tink.shaded.protobuf.X c0292v = PARSER;
                if (c0292v == null) {
                    synchronized (C0445t.class) {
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
