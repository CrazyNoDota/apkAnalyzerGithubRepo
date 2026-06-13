package p126j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1275i;
import com.google.crypto.tink.shaded.protobuf.AbstractC1299w;
import com.google.crypto.tink.shaded.protobuf.C1262b0;
import com.google.crypto.tink.shaded.protobuf.C1287o;
import com.google.crypto.tink.shaded.protobuf.C1298v;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1256X;
import p045M.AbstractC0509j;
import p045M.C0510k;

/* JADX INFO: renamed from: j1.t */
/* JADX INFO: loaded from: classes.dex */
public final class C1618t extends AbstractC1299w {
    private static final C1618t DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 1;
    private static volatile InterfaceC1256X PARSER;
    private int keySize_;
    private C1622v params_;

    static {
        C1618t c1618t = new C1618t();
        DEFAULT_INSTANCE = c1618t;
        AbstractC1299w.m2926v(C1618t.class, c1618t);
    }

    /* JADX INFO: renamed from: C */
    public static C1616s m3507C() {
        return (C1616s) DEFAULT_INSTANCE.m2929j();
    }

    /* JADX INFO: renamed from: D */
    public static C1618t m3508D(AbstractC1275i abstractC1275i, C1287o c1287o) {
        return (C1618t) AbstractC1299w.m2924t(DEFAULT_INSTANCE, abstractC1275i, c1287o);
    }

    /* JADX INFO: renamed from: y */
    public static void m3509y(C1618t c1618t, C1622v c1622v) {
        c1618t.getClass();
        c1618t.params_ = c1622v;
    }

    /* JADX INFO: renamed from: z */
    public static void m3510z(C1618t c1618t, int i3) {
        c1618t.keySize_ = i3;
    }

    /* JADX INFO: renamed from: A */
    public final int m3511A() {
        return this.keySize_;
    }

    /* JADX INFO: renamed from: B */
    public final C1622v m3512B() {
        C1622v c1622v = this.params_;
        return c1622v == null ? C1622v.m3521z() : c1622v;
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
                return new C1618t();
            case 4:
                return new C1616s(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC1256X c1298v = PARSER;
                if (c1298v == null) {
                    synchronized (C1618t.class) {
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
