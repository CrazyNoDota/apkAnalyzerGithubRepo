package j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC0280i;
import com.google.crypto.tink.shaded.protobuf.AbstractC0293w;
import com.google.crypto.tink.shaded.protobuf.C0279h;
import com.google.crypto.tink.shaded.protobuf.C0292v;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends AbstractC0293w {
    private static final Y DEFAULT_INSTANCE;
    public static final int KEY_MATERIAL_TYPE_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.X PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int keyMaterialType_;
    private String typeUrl_ = "";
    private AbstractC0280i value_ = AbstractC0280i.f3204g;

    static {
        Y y2 = new Y();
        DEFAULT_INSTANCE = y2;
        AbstractC0293w.v(Y.class, y2);
    }

    public static void A(Y y2, X x2) {
        y2.getClass();
        if (x2 != X.f4238l) {
            y2.keyMaterialType_ = x2.f4240f;
        } else {
            x2.getClass();
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
    }

    public static Y B() {
        return DEFAULT_INSTANCE;
    }

    public static W F() {
        return (W) DEFAULT_INSTANCE.j();
    }

    public static void y(Y y2, String str) {
        y2.getClass();
        str.getClass();
        y2.typeUrl_ = str;
    }

    public static void z(Y y2, C0279h c0279h) {
        y2.getClass();
        y2.value_ = c0279h;
    }

    public final X C() {
        int i3 = this.keyMaterialType_;
        X x2 = i3 != 0 ? i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? null : X.f4237k : X.f4236j : X.f4235i : X.f4234h : X.f4233g;
        return x2 == null ? X.f4238l : x2;
    }

    public final String D() {
        return this.typeUrl_;
    }

    public final AbstractC0280i E() {
        return this.value_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0293w
    public final Object k(int i3) {
        switch (M.j.b(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new com.google.crypto.tink.shaded.protobuf.b0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"typeUrl_", "value_", "keyMaterialType_"});
            case 3:
                return new Y();
            case 4:
                return new W(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                com.google.crypto.tink.shaded.protobuf.X c0292v = PARSER;
                if (c0292v == null) {
                    synchronized (Y.class) {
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
