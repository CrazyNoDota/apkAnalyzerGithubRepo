package p126j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1299w;
import com.google.crypto.tink.shaded.protobuf.C1262b0;
import com.google.crypto.tink.shaded.protobuf.C1298v;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1256X;
import p045M.AbstractC0509j;
import p045M.C0510k;

/* JADX INFO: renamed from: j1.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1591f0 extends AbstractC1299w {
    private static final C1591f0 DEFAULT_INSTANCE;
    public static final int KEY_DATA_FIELD_NUMBER = 1;
    public static final int KEY_ID_FIELD_NUMBER = 3;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
    private static volatile InterfaceC1256X PARSER = null;
    public static final int STATUS_FIELD_NUMBER = 2;
    private C1578Y keyData_;
    private int keyId_;
    private int outputPrefixType_;
    private int status_;

    static {
        C1591f0 c1591f0 = new C1591f0();
        DEFAULT_INSTANCE = c1591f0;
        AbstractC1299w.m2926v(C1591f0.class, c1591f0);
    }

    /* JADX INFO: renamed from: A */
    public static void m3416A(C1591f0 c1591f0) {
        EnumC1579Z enumC1579Z = EnumC1579Z.f4440h;
        c1591f0.getClass();
        c1591f0.status_ = enumC1579Z.m3389a();
    }

    /* JADX INFO: renamed from: B */
    public static void m3417B(C1591f0 c1591f0, int i3) {
        c1591f0.keyId_ = i3;
    }

    /* JADX INFO: renamed from: H */
    public static C1589e0 m3418H() {
        return (C1589e0) DEFAULT_INSTANCE.m2929j();
    }

    /* JADX INFO: renamed from: y */
    public static void m3419y(C1591f0 c1591f0, C1578Y c1578y) {
        c1591f0.getClass();
        c1591f0.keyData_ = c1578y;
    }

    /* JADX INFO: renamed from: z */
    public static void m3420z(C1591f0 c1591f0, EnumC1615r0 enumC1615r0) {
        c1591f0.getClass();
        c1591f0.outputPrefixType_ = enumC1615r0.m3506b();
    }

    /* JADX INFO: renamed from: C */
    public final C1578Y m3421C() {
        C1578Y c1578y = this.keyData_;
        return c1578y == null ? C1578Y.m3382B() : c1578y;
    }

    /* JADX INFO: renamed from: D */
    public final int m3422D() {
        return this.keyId_;
    }

    /* JADX INFO: renamed from: E */
    public final EnumC1615r0 m3423E() {
        EnumC1615r0 enumC1615r0M3505a = EnumC1615r0.m3505a(this.outputPrefixType_);
        return enumC1615r0M3505a == null ? EnumC1615r0.f4451l : enumC1615r0M3505a;
    }

    /* JADX INFO: renamed from: F */
    public final EnumC1579Z m3424F() {
        int i3 = this.status_;
        EnumC1579Z enumC1579Z = i3 != 0 ? i3 != 1 ? i3 != 2 ? i3 != 3 ? null : EnumC1579Z.f4442j : EnumC1579Z.f4441i : EnumC1579Z.f4440h : EnumC1579Z.f4439g;
        return enumC1579Z == null ? EnumC1579Z.f4443k : enumC1579Z;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m3425G() {
        return this.keyData_ != null;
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
                return new C1262b0(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\f\u0003\u000b\u0004\f", new Object[]{"keyData_", "status_", "keyId_", "outputPrefixType_"});
            case 3:
                return new C1591f0();
            case 4:
                return new C1589e0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC1256X c1298v = PARSER;
                if (c1298v == null) {
                    synchronized (C1591f0.class) {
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
