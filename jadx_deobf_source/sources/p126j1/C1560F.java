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

/* JADX INFO: renamed from: j1.F */
/* JADX INFO: loaded from: classes.dex */
public final class C1560F extends AbstractC1299w {
    private static final C1560F DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 2;
    private static volatile InterfaceC1256X PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC1275i keyValue_ = AbstractC1275i.f3348g;
    private int version_;

    static {
        C1560F c1560f = new C1560F();
        DEFAULT_INSTANCE = c1560f;
        AbstractC1299w.m2926v(C1560F.class, c1560f);
    }

    /* JADX INFO: renamed from: C */
    public static C1559E m3335C() {
        return (C1559E) DEFAULT_INSTANCE.m2929j();
    }

    /* JADX INFO: renamed from: D */
    public static C1560F m3336D(AbstractC1275i abstractC1275i, C1287o c1287o) {
        return (C1560F) AbstractC1299w.m2924t(DEFAULT_INSTANCE, abstractC1275i, c1287o);
    }

    /* JADX INFO: renamed from: y */
    public static void m3337y(C1560F c1560f) {
        c1560f.version_ = 0;
    }

    /* JADX INFO: renamed from: z */
    public static void m3338z(C1560F c1560f, C1273h c1273h) {
        c1560f.getClass();
        c1560f.keyValue_ = c1273h;
    }

    /* JADX INFO: renamed from: A */
    public final AbstractC1275i m3339A() {
        return this.keyValue_;
    }

    /* JADX INFO: renamed from: B */
    public final int m3340B() {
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
                return new C1262b0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"version_", "keyValue_"});
            case 3:
                return new C1560F();
            case 4:
                return new C1559E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC1256X c1298v = PARSER;
                if (c1298v == null) {
                    synchronized (C1560F.class) {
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
