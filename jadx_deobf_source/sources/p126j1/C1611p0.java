package p126j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1275i;
import com.google.crypto.tink.shaded.protobuf.AbstractC1299w;
import com.google.crypto.tink.shaded.protobuf.C1262b0;
import com.google.crypto.tink.shaded.protobuf.C1287o;
import com.google.crypto.tink.shaded.protobuf.C1298v;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1256X;
import p045M.AbstractC0509j;
import p045M.C0510k;

/* JADX INFO: renamed from: j1.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1611p0 extends AbstractC1299w {
    private static final C1611p0 DEFAULT_INSTANCE;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile InterfaceC1256X PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private C1613q0 params_;
    private int version_;

    static {
        C1611p0 c1611p0 = new C1611p0();
        DEFAULT_INSTANCE = c1611p0;
        AbstractC1299w.m2926v(C1611p0.class, c1611p0);
    }

    /* JADX INFO: renamed from: C */
    public static C1609o0 m3486C() {
        return (C1609o0) DEFAULT_INSTANCE.m2929j();
    }

    /* JADX INFO: renamed from: D */
    public static C1611p0 m3487D(AbstractC1275i abstractC1275i, C1287o c1287o) {
        return (C1611p0) AbstractC1299w.m2924t(DEFAULT_INSTANCE, abstractC1275i, c1287o);
    }

    /* JADX INFO: renamed from: y */
    public static void m3488y(C1611p0 c1611p0) {
        c1611p0.version_ = 0;
    }

    /* JADX INFO: renamed from: z */
    public static void m3489z(C1611p0 c1611p0, C1613q0 c1613q0) {
        c1611p0.getClass();
        c1613q0.getClass();
        c1611p0.params_ = c1613q0;
    }

    /* JADX INFO: renamed from: A */
    public final C1613q0 m3490A() {
        C1613q0 c1613q0 = this.params_;
        return c1613q0 == null ? C1613q0.m3493y() : c1613q0;
    }

    /* JADX INFO: renamed from: B */
    public final int m3491B() {
        return this.version_;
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
                return new C1262b0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\t", new Object[]{"version_", "params_"});
            case 3:
                return new C1611p0();
            case 4:
                return new C1609o0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC1256X c1298v = PARSER;
                if (c1298v == null) {
                    synchronized (C1611p0.class) {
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
