package p126j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1275i;
import com.google.crypto.tink.shaded.protobuf.AbstractC1299w;
import com.google.crypto.tink.shaded.protobuf.C1262b0;
import com.google.crypto.tink.shaded.protobuf.C1287o;
import com.google.crypto.tink.shaded.protobuf.C1298v;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1256X;
import p045M.AbstractC0509j;
import p045M.C0510k;

/* JADX INFO: renamed from: j1.T */
/* JADX INFO: loaded from: classes.dex */
public final class C1573T extends AbstractC1299w {
    private static final C1573T DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 1;
    private static volatile InterfaceC1256X PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 3;
    private int keySize_;
    private C1575V params_;
    private int version_;

    static {
        C1573T c1573t = new C1573T();
        DEFAULT_INSTANCE = c1573t;
        AbstractC1299w.m2926v(C1573T.class, c1573t);
    }

    /* JADX INFO: renamed from: A */
    public static C1573T m3368A() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: D */
    public static C1572S m3369D() {
        return (C1572S) DEFAULT_INSTANCE.m2929j();
    }

    /* JADX INFO: renamed from: E */
    public static C1573T m3370E(AbstractC1275i abstractC1275i, C1287o c1287o) {
        return (C1573T) AbstractC1299w.m2924t(DEFAULT_INSTANCE, abstractC1275i, c1287o);
    }

    /* JADX INFO: renamed from: y */
    public static void m3371y(C1573T c1573t, C1575V c1575v) {
        c1573t.getClass();
        c1573t.params_ = c1575v;
    }

    /* JADX INFO: renamed from: z */
    public static void m3372z(C1573T c1573t, int i3) {
        c1573t.keySize_ = i3;
    }

    /* JADX INFO: renamed from: B */
    public final int m3373B() {
        return this.keySize_;
    }

    /* JADX INFO: renamed from: C */
    public final C1575V m3374C() {
        C1575V c1575v = this.params_;
        return c1575v == null ? C1575V.m3375A() : c1575v;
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
                return new C1262b0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\u000b\u0003\u000b", new Object[]{"params_", "keySize_", "version_"});
            case 3:
                return new C1573T();
            case 4:
                return new C1572S(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC1256X c1298v = PARSER;
                if (c1298v == null) {
                    synchronized (C1573T.class) {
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
