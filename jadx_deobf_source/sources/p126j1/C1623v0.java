package p126j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1275i;
import com.google.crypto.tink.shaded.protobuf.AbstractC1299w;
import com.google.crypto.tink.shaded.protobuf.C1262b0;
import com.google.crypto.tink.shaded.protobuf.C1287o;
import com.google.crypto.tink.shaded.protobuf.C1298v;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1256X;
import p045M.AbstractC0509j;
import p045M.C0510k;

/* JADX INFO: renamed from: j1.v0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1623v0 extends AbstractC1299w {
    private static final C1623v0 DEFAULT_INSTANCE;
    private static volatile InterfaceC1256X PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int version_;

    static {
        C1623v0 c1623v0 = new C1623v0();
        DEFAULT_INSTANCE = c1623v0;
        AbstractC1299w.m2926v(C1623v0.class, c1623v0);
    }

    /* JADX INFO: renamed from: y */
    public static C1623v0 m3523y() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: z */
    public static C1623v0 m3524z(AbstractC1275i abstractC1275i, C1287o c1287o) {
        return (C1623v0) AbstractC1299w.m2924t(DEFAULT_INSTANCE, abstractC1275i, c1287o);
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
                return new C1262b0(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"version_"});
            case 3:
                return new C1623v0();
            case 4:
                return new C1565K(DEFAULT_INSTANCE, 5);
            case 5:
                return DEFAULT_INSTANCE;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC1256X c1298v = PARSER;
                if (c1298v == null) {
                    synchronized (C1623v0.class) {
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
