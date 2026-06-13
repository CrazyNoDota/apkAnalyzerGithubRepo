package p126j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1275i;
import com.google.crypto.tink.shaded.protobuf.AbstractC1299w;
import com.google.crypto.tink.shaded.protobuf.C1262b0;
import com.google.crypto.tink.shaded.protobuf.C1273h;
import com.google.crypto.tink.shaded.protobuf.C1298v;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1256X;
import p045M.AbstractC0509j;
import p045M.C0510k;

/* JADX INFO: renamed from: j1.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1602l extends AbstractC1299w {
    private static final C1602l DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile InterfaceC1256X PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC1275i keyValue_ = AbstractC1275i.f3348g;
    private C1610p params_;
    private int version_;

    static {
        C1602l c1602l = new C1602l();
        DEFAULT_INSTANCE = c1602l;
        AbstractC1299w.m2926v(C1602l.class, c1602l);
    }

    /* JADX INFO: renamed from: A */
    public static void m3459A(C1602l c1602l, C1273h c1273h) {
        c1602l.getClass();
        c1602l.keyValue_ = c1273h;
    }

    /* JADX INFO: renamed from: B */
    public static C1602l m3460B() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: F */
    public static C1600k m3461F() {
        return (C1600k) DEFAULT_INSTANCE.m2929j();
    }

    /* JADX INFO: renamed from: y */
    public static void m3462y(C1602l c1602l) {
        c1602l.version_ = 0;
    }

    /* JADX INFO: renamed from: z */
    public static void m3463z(C1602l c1602l, C1610p c1610p) {
        c1602l.getClass();
        c1610p.getClass();
        c1602l.params_ = c1610p;
    }

    /* JADX INFO: renamed from: C */
    public final AbstractC1275i m3464C() {
        return this.keyValue_;
    }

    /* JADX INFO: renamed from: D */
    public final C1610p m3465D() {
        C1610p c1610p = this.params_;
        return c1610p == null ? C1610p.m3484z() : c1610p;
    }

    /* JADX INFO: renamed from: E */
    public final int m3466E() {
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
                return new C1602l();
            case 4:
                return new C1600k(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC1256X c1298v = PARSER;
                if (c1298v == null) {
                    synchronized (C1602l.class) {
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
