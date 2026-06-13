package p126j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1275i;
import com.google.crypto.tink.shaded.protobuf.AbstractC1299w;
import com.google.crypto.tink.shaded.protobuf.C1262b0;
import com.google.crypto.tink.shaded.protobuf.C1287o;
import com.google.crypto.tink.shaded.protobuf.C1298v;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1256X;
import p045M.AbstractC0509j;
import p045M.C0510k;

/* JADX INFO: renamed from: j1.H */
/* JADX INFO: loaded from: classes.dex */
public final class C1562H extends AbstractC1299w {
    private static final C1562H DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 1;
    private static volatile InterfaceC1256X PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 2;
    private int keySize_;
    private int version_;

    static {
        C1562H c1562h = new C1562H();
        DEFAULT_INSTANCE = c1562h;
        AbstractC1299w.m2926v(C1562H.class, c1562h);
    }

    /* JADX INFO: renamed from: A */
    public static C1561G m3341A() {
        return (C1561G) DEFAULT_INSTANCE.m2929j();
    }

    /* JADX INFO: renamed from: B */
    public static C1562H m3342B(AbstractC1275i abstractC1275i, C1287o c1287o) {
        return (C1562H) AbstractC1299w.m2924t(DEFAULT_INSTANCE, abstractC1275i, c1287o);
    }

    /* JADX INFO: renamed from: y */
    public static void m3343y(C1562H c1562h) {
        c1562h.keySize_ = 64;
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
                return new C1262b0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"keySize_", "version_"});
            case 3:
                return new C1562H();
            case 4:
                return new C1561G(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC1256X c1298v = PARSER;
                if (c1298v == null) {
                    synchronized (C1562H.class) {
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

    /* JADX INFO: renamed from: z */
    public final int m3344z() {
        return this.keySize_;
    }
}
