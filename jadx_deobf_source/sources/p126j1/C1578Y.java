package p126j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1275i;
import com.google.crypto.tink.shaded.protobuf.AbstractC1299w;
import com.google.crypto.tink.shaded.protobuf.C1262b0;
import com.google.crypto.tink.shaded.protobuf.C1273h;
import com.google.crypto.tink.shaded.protobuf.C1298v;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1256X;
import p045M.AbstractC0509j;
import p045M.C0510k;

/* JADX INFO: renamed from: j1.Y */
/* JADX INFO: loaded from: classes.dex */
public final class C1578Y extends AbstractC1299w {
    private static final C1578Y DEFAULT_INSTANCE;
    public static final int KEY_MATERIAL_TYPE_FIELD_NUMBER = 3;
    private static volatile InterfaceC1256X PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int keyMaterialType_;
    private String typeUrl_ = "";
    private AbstractC1275i value_ = AbstractC1275i.f3348g;

    static {
        C1578Y c1578y = new C1578Y();
        DEFAULT_INSTANCE = c1578y;
        AbstractC1299w.m2926v(C1578Y.class, c1578y);
    }

    /* JADX INFO: renamed from: A */
    public static void m3381A(C1578Y c1578y, EnumC1577X enumC1577X) {
        c1578y.getClass();
        if (enumC1577X != EnumC1577X.f4436l) {
            c1578y.keyMaterialType_ = enumC1577X.f4438f;
        } else {
            enumC1577X.getClass();
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
    }

    /* JADX INFO: renamed from: B */
    public static C1578Y m3382B() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: F */
    public static C1576W m3383F() {
        return (C1576W) DEFAULT_INSTANCE.m2929j();
    }

    /* JADX INFO: renamed from: y */
    public static void m3384y(C1578Y c1578y, String str) {
        c1578y.getClass();
        str.getClass();
        c1578y.typeUrl_ = str;
    }

    /* JADX INFO: renamed from: z */
    public static void m3385z(C1578Y c1578y, C1273h c1273h) {
        c1578y.getClass();
        c1578y.value_ = c1273h;
    }

    /* JADX INFO: renamed from: C */
    public final EnumC1577X m3386C() {
        int i3 = this.keyMaterialType_;
        EnumC1577X enumC1577X = i3 != 0 ? i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? null : EnumC1577X.f4435k : EnumC1577X.f4434j : EnumC1577X.f4433i : EnumC1577X.f4432h : EnumC1577X.f4431g;
        return enumC1577X == null ? EnumC1577X.f4436l : enumC1577X;
    }

    /* JADX INFO: renamed from: D */
    public final String m3387D() {
        return this.typeUrl_;
    }

    /* JADX INFO: renamed from: E */
    public final AbstractC1275i m3388E() {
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
                return new C1262b0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"typeUrl_", "value_", "keyMaterialType_"});
            case 3:
                return new C1578Y();
            case 4:
                return new C1576W(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC1256X c1298v = PARSER;
                if (c1298v == null) {
                    synchronized (C1578Y.class) {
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
