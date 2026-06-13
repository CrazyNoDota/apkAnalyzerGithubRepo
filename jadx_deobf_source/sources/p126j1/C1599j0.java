package p126j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1299w;
import com.google.crypto.tink.shaded.protobuf.C1262b0;
import com.google.crypto.tink.shaded.protobuf.C1298v;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1256X;
import p045M.AbstractC0509j;
import p045M.C0510k;

/* JADX INFO: renamed from: j1.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1599j0 extends AbstractC1299w {
    private static final C1599j0 DEFAULT_INSTANCE;
    public static final int KEY_ID_FIELD_NUMBER = 3;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
    private static volatile InterfaceC1256X PARSER = null;
    public static final int STATUS_FIELD_NUMBER = 2;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    private int keyId_;
    private int outputPrefixType_;
    private int status_;
    private String typeUrl_ = "";

    static {
        C1599j0 c1599j0 = new C1599j0();
        DEFAULT_INSTANCE = c1599j0;
        AbstractC1299w.m2926v(C1599j0.class, c1599j0);
    }

    /* JADX INFO: renamed from: A */
    public static void m3449A(C1599j0 c1599j0, EnumC1579Z enumC1579Z) {
        c1599j0.getClass();
        c1599j0.status_ = enumC1579Z.m3389a();
    }

    /* JADX INFO: renamed from: B */
    public static void m3450B(C1599j0 c1599j0, int i3) {
        c1599j0.keyId_ = i3;
    }

    /* JADX INFO: renamed from: D */
    public static C1597i0 m3451D() {
        return (C1597i0) DEFAULT_INSTANCE.m2929j();
    }

    /* JADX INFO: renamed from: y */
    public static void m3452y(C1599j0 c1599j0, String str) {
        c1599j0.getClass();
        str.getClass();
        c1599j0.typeUrl_ = str;
    }

    /* JADX INFO: renamed from: z */
    public static void m3453z(C1599j0 c1599j0, EnumC1615r0 enumC1615r0) {
        c1599j0.getClass();
        c1599j0.outputPrefixType_ = enumC1615r0.m3506b();
    }

    /* JADX INFO: renamed from: C */
    public final int m3454C() {
        return this.keyId_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1299w
    /* JADX INFO: renamed from: k */
    public final Object mo2930k(int i3) {
        switch (AbstractC0509j.m989b(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C1262b0(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"typeUrl_", "status_", "keyId_", "outputPrefixType_"});
            case 3:
                return new C1599j0();
            case 4:
                return new C1597i0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC1256X c1298v = PARSER;
                if (c1298v == null) {
                    synchronized (C1599j0.class) {
                        try {
                            c1298v = PARSER;
                            if (c1298v == null) {
                                c1298v = new C1298v();
                                PARSER = c1298v;
                            }
                        } finally {
                        }
                        break;
                    }
                }
                return c1298v;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
