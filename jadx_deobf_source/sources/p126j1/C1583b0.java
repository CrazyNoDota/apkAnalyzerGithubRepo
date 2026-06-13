package p126j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1275i;
import com.google.crypto.tink.shaded.protobuf.AbstractC1299w;
import com.google.crypto.tink.shaded.protobuf.C1262b0;
import com.google.crypto.tink.shaded.protobuf.C1273h;
import com.google.crypto.tink.shaded.protobuf.C1298v;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1256X;
import p045M.AbstractC0509j;
import p045M.C0510k;

/* JADX INFO: renamed from: j1.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1583b0 extends AbstractC1299w {
    private static final C1583b0 DEFAULT_INSTANCE;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 3;
    private static volatile InterfaceC1256X PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int outputPrefixType_;
    private String typeUrl_ = "";
    private AbstractC1275i value_ = AbstractC1275i.f3348g;

    static {
        C1583b0 c1583b0 = new C1583b0();
        DEFAULT_INSTANCE = c1583b0;
        AbstractC1299w.m2926v(C1583b0.class, c1583b0);
    }

    /* JADX INFO: renamed from: A */
    public static void m3398A(C1583b0 c1583b0, EnumC1615r0 enumC1615r0) {
        c1583b0.getClass();
        c1583b0.outputPrefixType_ = enumC1615r0.m3506b();
    }

    /* JADX INFO: renamed from: B */
    public static C1583b0 m3399B() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: F */
    public static C1581a0 m3400F() {
        return (C1581a0) DEFAULT_INSTANCE.m2929j();
    }

    /* JADX INFO: renamed from: y */
    public static void m3401y(C1583b0 c1583b0, String str) {
        c1583b0.getClass();
        str.getClass();
        c1583b0.typeUrl_ = str;
    }

    /* JADX INFO: renamed from: z */
    public static void m3402z(C1583b0 c1583b0, C1273h c1273h) {
        c1583b0.getClass();
        c1583b0.value_ = c1273h;
    }

    /* JADX INFO: renamed from: C */
    public final EnumC1615r0 m3403C() {
        EnumC1615r0 enumC1615r0M3505a = EnumC1615r0.m3505a(this.outputPrefixType_);
        return enumC1615r0M3505a == null ? EnumC1615r0.f4451l : enumC1615r0M3505a;
    }

    /* JADX INFO: renamed from: D */
    public final String m3404D() {
        return this.typeUrl_;
    }

    /* JADX INFO: renamed from: E */
    public final AbstractC1275i m3405E() {
        return this.value_;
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
                return new C1262b0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"typeUrl_", "value_", "outputPrefixType_"});
            case 3:
                return new C1583b0();
            case 4:
                return new C1581a0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC1256X c1298v = PARSER;
                if (c1298v == null) {
                    synchronized (C1583b0.class) {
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
