package p126j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1261b;
import com.google.crypto.tink.shaded.protobuf.AbstractC1299w;
import com.google.crypto.tink.shaded.protobuf.C1260a0;
import com.google.crypto.tink.shaded.protobuf.C1262b0;
import com.google.crypto.tink.shaded.protobuf.C1298v;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1256X;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1302z;
import p045M.AbstractC0509j;
import p045M.C0510k;

/* JADX INFO: renamed from: j1.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1601k0 extends AbstractC1299w {
    private static final C1601k0 DEFAULT_INSTANCE;
    public static final int KEY_INFO_FIELD_NUMBER = 2;
    private static volatile InterfaceC1256X PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private InterfaceC1302z keyInfo_ = C1260a0.f3320i;
    private int primaryKeyId_;

    static {
        C1601k0 c1601k0 = new C1601k0();
        DEFAULT_INSTANCE = c1601k0;
        AbstractC1299w.m2926v(C1601k0.class, c1601k0);
    }

    /* JADX INFO: renamed from: B */
    public static C1595h0 m3455B() {
        return (C1595h0) DEFAULT_INSTANCE.m2929j();
    }

    /* JADX INFO: renamed from: y */
    public static void m3456y(C1601k0 c1601k0, int i3) {
        c1601k0.primaryKeyId_ = i3;
    }

    /* JADX INFO: renamed from: z */
    public static void m3457z(C1601k0 c1601k0, C1599j0 c1599j0) {
        c1601k0.getClass();
        InterfaceC1302z interfaceC1302z = c1601k0.keyInfo_;
        if (!((AbstractC1261b) interfaceC1302z).f3323f) {
            int size = interfaceC1302z.size();
            c1601k0.keyInfo_ = interfaceC1302z.mo2641d(size == 0 ? 10 : size * 2);
        }
        c1601k0.keyInfo_.add(c1599j0);
    }

    /* JADX INFO: renamed from: A */
    public final C1599j0 m3458A() {
        return (C1599j0) this.keyInfo_.get(0);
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
                return new C1262b0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "keyInfo_", C1599j0.class});
            case 3:
                return new C1601k0();
            case 4:
                return new C1595h0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC1256X c1298v = PARSER;
                if (c1298v == null) {
                    synchronized (C1601k0.class) {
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
