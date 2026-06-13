package p126j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1299w;
import com.google.crypto.tink.shaded.protobuf.C1262b0;
import com.google.crypto.tink.shaded.protobuf.C1298v;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1256X;
import p045M.AbstractC0509j;
import p045M.C0510k;

/* JADX INFO: renamed from: j1.V */
/* JADX INFO: loaded from: classes.dex */
public final class C1575V extends AbstractC1299w {
    private static final C1575V DEFAULT_INSTANCE;
    public static final int HASH_FIELD_NUMBER = 1;
    private static volatile InterfaceC1256X PARSER = null;
    public static final int TAG_SIZE_FIELD_NUMBER = 2;
    private int hash_;
    private int tagSize_;

    static {
        C1575V c1575v = new C1575V();
        DEFAULT_INSTANCE = c1575v;
        AbstractC1299w.m2926v(C1575V.class, c1575v);
    }

    /* JADX INFO: renamed from: A */
    public static C1575V m3375A() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: D */
    public static C1574U m3376D() {
        return (C1574U) DEFAULT_INSTANCE.m2929j();
    }

    /* JADX INFO: renamed from: y */
    public static void m3377y(C1575V c1575v, EnumC1569O enumC1569O) {
        c1575v.getClass();
        c1575v.hash_ = enumC1569O.m3358a();
    }

    /* JADX INFO: renamed from: z */
    public static void m3378z(C1575V c1575v, int i3) {
        c1575v.tagSize_ = i3;
    }

    /* JADX INFO: renamed from: B */
    public final EnumC1569O m3379B() {
        int i3 = this.hash_;
        EnumC1569O enumC1569O = i3 != 0 ? i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? null : EnumC1569O.f4427l : EnumC1569O.f4426k : EnumC1569O.f4425j : EnumC1569O.f4424i : EnumC1569O.f4423h : EnumC1569O.f4422g;
        return enumC1569O == null ? EnumC1569O.f4428m : enumC1569O;
    }

    /* JADX INFO: renamed from: C */
    public final int m3380C() {
        return this.tagSize_;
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
                return new C1262b0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"hash_", "tagSize_"});
            case 3:
                return new C1575V();
            case 4:
                return new C1574U(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC1256X c1298v = PARSER;
                if (c1298v == null) {
                    synchronized (C1575V.class) {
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
