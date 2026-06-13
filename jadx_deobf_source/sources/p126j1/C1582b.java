package p126j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1275i;
import com.google.crypto.tink.shaded.protobuf.AbstractC1299w;
import com.google.crypto.tink.shaded.protobuf.C1262b0;
import com.google.crypto.tink.shaded.protobuf.C1273h;
import com.google.crypto.tink.shaded.protobuf.C1287o;
import com.google.crypto.tink.shaded.protobuf.C1298v;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1256X;
import p045M.AbstractC0509j;
import p045M.C0510k;

/* JADX INFO: renamed from: j1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1582b extends AbstractC1299w {
    private static final C1582b DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 3;
    private static volatile InterfaceC1256X PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC1275i keyValue_ = AbstractC1275i.f3348g;
    private C1590f params_;
    private int version_;

    static {
        C1582b c1582b = new C1582b();
        DEFAULT_INSTANCE = c1582b;
        AbstractC1299w.m2926v(C1582b.class, c1582b);
    }

    /* JADX INFO: renamed from: A */
    public static void m3390A(C1582b c1582b, C1590f c1590f) {
        c1582b.getClass();
        c1590f.getClass();
        c1582b.params_ = c1590f;
    }

    /* JADX INFO: renamed from: E */
    public static C1580a m3391E() {
        return (C1580a) DEFAULT_INSTANCE.m2929j();
    }

    /* JADX INFO: renamed from: F */
    public static C1582b m3392F(AbstractC1275i abstractC1275i, C1287o c1287o) {
        return (C1582b) AbstractC1299w.m2924t(DEFAULT_INSTANCE, abstractC1275i, c1287o);
    }

    /* JADX INFO: renamed from: y */
    public static void m3393y(C1582b c1582b) {
        c1582b.version_ = 0;
    }

    /* JADX INFO: renamed from: z */
    public static void m3394z(C1582b c1582b, C1273h c1273h) {
        c1582b.getClass();
        c1582b.keyValue_ = c1273h;
    }

    /* JADX INFO: renamed from: B */
    public final AbstractC1275i m3395B() {
        return this.keyValue_;
    }

    /* JADX INFO: renamed from: C */
    public final C1590f m3396C() {
        C1590f c1590f = this.params_;
        return c1590f == null ? C1590f.m3414z() : c1590f;
    }

    /* JADX INFO: renamed from: D */
    public final int m3397D() {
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
                return new C1262b0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003\t", new Object[]{"version_", "keyValue_", "params_"});
            case 3:
                return new C1582b();
            case 4:
                return new C1580a(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC1256X c1298v = PARSER;
                if (c1298v == null) {
                    synchronized (C1582b.class) {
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
