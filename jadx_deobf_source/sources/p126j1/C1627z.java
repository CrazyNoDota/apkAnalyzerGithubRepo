package p126j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1275i;
import com.google.crypto.tink.shaded.protobuf.AbstractC1299w;
import com.google.crypto.tink.shaded.protobuf.C1262b0;
import com.google.crypto.tink.shaded.protobuf.C1287o;
import com.google.crypto.tink.shaded.protobuf.C1298v;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1256X;
import p045M.AbstractC0509j;
import p045M.C0510k;

/* JADX INFO: renamed from: j1.z */
/* JADX INFO: loaded from: classes.dex */
public final class C1627z extends AbstractC1299w {
    private static final C1627z DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    private static volatile InterfaceC1256X PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 3;
    private int keySize_;
    private int version_;

    static {
        C1627z c1627z = new C1627z();
        DEFAULT_INSTANCE = c1627z;
        AbstractC1299w.m2926v(C1627z.class, c1627z);
    }

    /* JADX INFO: renamed from: A */
    public static C1626y m3531A() {
        return (C1626y) DEFAULT_INSTANCE.m2929j();
    }

    /* JADX INFO: renamed from: B */
    public static C1627z m3532B(AbstractC1275i abstractC1275i, C1287o c1287o) {
        return (C1627z) AbstractC1299w.m2924t(DEFAULT_INSTANCE, abstractC1275i, c1287o);
    }

    /* JADX INFO: renamed from: y */
    public static void m3533y(C1627z c1627z, int i3) {
        c1627z.keySize_ = i3;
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
                return new C1262b0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\u000b\u0003\u000b", new Object[]{"keySize_", "version_"});
            case 3:
                return new C1627z();
            case 4:
                return new C1626y(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC1256X c1298v = PARSER;
                if (c1298v == null) {
                    synchronized (C1627z.class) {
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
    public final int m3534z() {
        return this.keySize_;
    }
}
