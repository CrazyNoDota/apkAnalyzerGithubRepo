package p126j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1275i;
import com.google.crypto.tink.shaded.protobuf.AbstractC1299w;
import com.google.crypto.tink.shaded.protobuf.C1262b0;
import com.google.crypto.tink.shaded.protobuf.C1287o;
import com.google.crypto.tink.shaded.protobuf.C1298v;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1256X;
import p045M.AbstractC0509j;
import p045M.C0510k;

/* JADX INFO: renamed from: j1.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1598j extends AbstractC1299w {
    public static final int AES_CTR_KEY_FORMAT_FIELD_NUMBER = 1;
    private static final C1598j DEFAULT_INSTANCE;
    public static final int HMAC_KEY_FORMAT_FIELD_NUMBER = 2;
    private static volatile InterfaceC1256X PARSER;
    private C1606n aesCtrKeyFormat_;
    private C1573T hmacKeyFormat_;

    static {
        C1598j c1598j = new C1598j();
        DEFAULT_INSTANCE = c1598j;
        AbstractC1299w.m2926v(C1598j.class, c1598j);
    }

    /* JADX INFO: renamed from: C */
    public static C1596i m3443C() {
        return (C1596i) DEFAULT_INSTANCE.m2929j();
    }

    /* JADX INFO: renamed from: D */
    public static C1598j m3444D(AbstractC1275i abstractC1275i, C1287o c1287o) {
        return (C1598j) AbstractC1299w.m2924t(DEFAULT_INSTANCE, abstractC1275i, c1287o);
    }

    /* JADX INFO: renamed from: y */
    public static void m3445y(C1598j c1598j, C1606n c1606n) {
        c1598j.getClass();
        c1598j.aesCtrKeyFormat_ = c1606n;
    }

    /* JADX INFO: renamed from: z */
    public static void m3446z(C1598j c1598j, C1573T c1573t) {
        c1598j.getClass();
        c1598j.hmacKeyFormat_ = c1573t;
    }

    /* JADX INFO: renamed from: A */
    public final C1606n m3447A() {
        C1606n c1606n = this.aesCtrKeyFormat_;
        return c1606n == null ? C1606n.m3473A() : c1606n;
    }

    /* JADX INFO: renamed from: B */
    public final C1573T m3448B() {
        C1573T c1573t = this.hmacKeyFormat_;
        return c1573t == null ? C1573T.m3368A() : c1573t;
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
                return new C1262b0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\t", new Object[]{"aesCtrKeyFormat_", "hmacKeyFormat_"});
            case 3:
                return new C1598j();
            case 4:
                return new C1596i(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC1256X c1298v = PARSER;
                if (c1298v == null) {
                    synchronized (C1598j.class) {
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
