package p126j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1299w;
import com.google.crypto.tink.shaded.protobuf.C1262b0;
import com.google.crypto.tink.shaded.protobuf.C1298v;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1256X;
import p045M.AbstractC0509j;
import p045M.C0510k;

/* JADX INFO: renamed from: j1.n */
/* JADX INFO: loaded from: classes.dex */
public final class C1606n extends AbstractC1299w {
    private static final C1606n DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 1;
    private static volatile InterfaceC1256X PARSER;
    private int keySize_;
    private C1610p params_;

    static {
        C1606n c1606n = new C1606n();
        DEFAULT_INSTANCE = c1606n;
        AbstractC1299w.m2926v(C1606n.class, c1606n);
    }

    /* JADX INFO: renamed from: A */
    public static C1606n m3473A() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: D */
    public static C1604m m3474D() {
        return (C1604m) DEFAULT_INSTANCE.m2929j();
    }

    /* JADX INFO: renamed from: y */
    public static void m3475y(C1606n c1606n, C1610p c1610p) {
        c1606n.getClass();
        c1606n.params_ = c1610p;
    }

    /* JADX INFO: renamed from: z */
    public static void m3476z(C1606n c1606n, int i3) {
        c1606n.keySize_ = i3;
    }

    /* JADX INFO: renamed from: B */
    public final int m3477B() {
        return this.keySize_;
    }

    /* JADX INFO: renamed from: C */
    public final C1610p m3478C() {
        C1610p c1610p = this.params_;
        return c1610p == null ? C1610p.m3484z() : c1610p;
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
                return new C1262b0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\u000b", new Object[]{"params_", "keySize_"});
            case 3:
                return new C1606n();
            case 4:
                return new C1604m(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC1256X c1298v = PARSER;
                if (c1298v == null) {
                    synchronized (C1606n.class) {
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
