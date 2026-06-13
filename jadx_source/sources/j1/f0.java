package j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC0293w;
import com.google.crypto.tink.shaded.protobuf.C0292v;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends AbstractC0293w {
    private static final f0 DEFAULT_INSTANCE;
    public static final int KEY_DATA_FIELD_NUMBER = 1;
    public static final int KEY_ID_FIELD_NUMBER = 3;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
    private static volatile com.google.crypto.tink.shaded.protobuf.X PARSER = null;
    public static final int STATUS_FIELD_NUMBER = 2;
    private Y keyData_;
    private int keyId_;
    private int outputPrefixType_;
    private int status_;

    static {
        f0 f0Var = new f0();
        DEFAULT_INSTANCE = f0Var;
        AbstractC0293w.v(f0.class, f0Var);
    }

    public static void A(f0 f0Var) {
        Z z3 = Z.f4242h;
        f0Var.getClass();
        f0Var.status_ = z3.a();
    }

    public static void B(f0 f0Var, int i3) {
        f0Var.keyId_ = i3;
    }

    public static e0 H() {
        return (e0) DEFAULT_INSTANCE.j();
    }

    public static void y(f0 f0Var, Y y2) {
        f0Var.getClass();
        f0Var.keyData_ = y2;
    }

    public static void z(f0 f0Var, r0 r0Var) {
        f0Var.getClass();
        f0Var.outputPrefixType_ = r0Var.b();
    }

    public final Y C() {
        Y y2 = this.keyData_;
        return y2 == null ? Y.B() : y2;
    }

    public final int D() {
        return this.keyId_;
    }

    public final r0 E() {
        r0 r0VarA = r0.a(this.outputPrefixType_);
        return r0VarA == null ? r0.f4253l : r0VarA;
    }

    public final Z F() {
        int i3 = this.status_;
        Z z3 = i3 != 0 ? i3 != 1 ? i3 != 2 ? i3 != 3 ? null : Z.f4244j : Z.f4243i : Z.f4242h : Z.f4241g;
        return z3 == null ? Z.f4245k : z3;
    }

    public final boolean G() {
        return this.keyData_ != null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0293w
    public final Object k(int i3) {
        switch (M.j.b(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new com.google.crypto.tink.shaded.protobuf.b0(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\f\u0003\u000b\u0004\f", new Object[]{"keyData_", "status_", "keyId_", "outputPrefixType_"});
            case 3:
                return new f0();
            case 4:
                return new e0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                com.google.crypto.tink.shaded.protobuf.X c0292v = PARSER;
                if (c0292v == null) {
                    synchronized (f0.class) {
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
