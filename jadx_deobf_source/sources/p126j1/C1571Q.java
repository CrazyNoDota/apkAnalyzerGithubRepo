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

/* JADX INFO: renamed from: j1.Q */
/* JADX INFO: loaded from: classes.dex */
public final class C1571Q extends AbstractC1299w {
    private static final C1571Q DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile InterfaceC1256X PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC1275i keyValue_ = AbstractC1275i.f3348g;
    private C1575V params_;
    private int version_;

    static {
        C1571Q c1571q = new C1571Q();
        DEFAULT_INSTANCE = c1571q;
        AbstractC1299w.m2926v(C1571Q.class, c1571q);
    }

    /* JADX INFO: renamed from: A */
    public static void m3359A(C1571Q c1571q, C1273h c1273h) {
        c1571q.getClass();
        c1571q.keyValue_ = c1273h;
    }

    /* JADX INFO: renamed from: B */
    public static C1571Q m3360B() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: F */
    public static C1570P m3361F() {
        return (C1570P) DEFAULT_INSTANCE.m2929j();
    }

    /* JADX INFO: renamed from: G */
    public static C1571Q m3362G(AbstractC1275i abstractC1275i, C1287o c1287o) {
        return (C1571Q) AbstractC1299w.m2924t(DEFAULT_INSTANCE, abstractC1275i, c1287o);
    }

    /* JADX INFO: renamed from: y */
    public static void m3363y(C1571Q c1571q) {
        c1571q.version_ = 0;
    }

    /* JADX INFO: renamed from: z */
    public static void m3364z(C1571Q c1571q, C1575V c1575v) {
        c1571q.getClass();
        c1575v.getClass();
        c1571q.params_ = c1575v;
    }

    /* JADX INFO: renamed from: C */
    public final AbstractC1275i m3365C() {
        return this.keyValue_;
    }

    /* JADX INFO: renamed from: D */
    public final C1575V m3366D() {
        C1575V c1575v = this.params_;
        return c1575v == null ? C1575V.m3375A() : c1575v;
    }

    /* JADX INFO: renamed from: E */
    public final int m3367E() {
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
                return new C1262b0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"version_", "params_", "keyValue_"});
            case 3:
                return new C1571Q();
            case 4:
                return new C1570P(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC1256X c1298v = PARSER;
                if (c1298v == null) {
                    synchronized (C1571Q.class) {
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
