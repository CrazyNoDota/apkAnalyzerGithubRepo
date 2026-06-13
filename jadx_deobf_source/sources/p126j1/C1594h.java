package p126j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1275i;
import com.google.crypto.tink.shaded.protobuf.AbstractC1299w;
import com.google.crypto.tink.shaded.protobuf.C1262b0;
import com.google.crypto.tink.shaded.protobuf.C1287o;
import com.google.crypto.tink.shaded.protobuf.C1298v;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1256X;
import p045M.AbstractC0509j;
import p045M.C0510k;

/* JADX INFO: renamed from: j1.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1594h extends AbstractC1299w {
    public static final int AES_CTR_KEY_FIELD_NUMBER = 2;
    private static final C1594h DEFAULT_INSTANCE;
    public static final int HMAC_KEY_FIELD_NUMBER = 3;
    private static volatile InterfaceC1256X PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private C1602l aesCtrKey_;
    private C1571Q hmacKey_;
    private int version_;

    static {
        C1594h c1594h = new C1594h();
        DEFAULT_INSTANCE = c1594h;
        AbstractC1299w.m2926v(C1594h.class, c1594h);
    }

    /* JADX INFO: renamed from: A */
    public static void m3435A(C1594h c1594h, C1571Q c1571q) {
        c1594h.getClass();
        c1571q.getClass();
        c1594h.hmacKey_ = c1571q;
    }

    /* JADX INFO: renamed from: E */
    public static C1592g m3436E() {
        return (C1592g) DEFAULT_INSTANCE.m2929j();
    }

    /* JADX INFO: renamed from: F */
    public static C1594h m3437F(AbstractC1275i abstractC1275i, C1287o c1287o) {
        return (C1594h) AbstractC1299w.m2924t(DEFAULT_INSTANCE, abstractC1275i, c1287o);
    }

    /* JADX INFO: renamed from: y */
    public static void m3438y(C1594h c1594h) {
        c1594h.version_ = 0;
    }

    /* JADX INFO: renamed from: z */
    public static void m3439z(C1594h c1594h, C1602l c1602l) {
        c1594h.getClass();
        c1602l.getClass();
        c1594h.aesCtrKey_ = c1602l;
    }

    /* JADX INFO: renamed from: B */
    public final C1602l m3440B() {
        C1602l c1602l = this.aesCtrKey_;
        return c1602l == null ? C1602l.m3460B() : c1602l;
    }

    /* JADX INFO: renamed from: C */
    public final C1571Q m3441C() {
        C1571Q c1571q = this.hmacKey_;
        return c1571q == null ? C1571Q.m3360B() : c1571q;
    }

    /* JADX INFO: renamed from: D */
    public final int m3442D() {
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
                return new C1262b0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\t", new Object[]{"version_", "aesCtrKey_", "hmacKey_"});
            case 3:
                return new C1594h();
            case 4:
                return new C1592g(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC1256X c1298v = PARSER;
                if (c1298v == null) {
                    synchronized (C1594h.class) {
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
