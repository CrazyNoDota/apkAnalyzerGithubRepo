package p126j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1275i;
import com.google.crypto.tink.shaded.protobuf.AbstractC1299w;
import com.google.crypto.tink.shaded.protobuf.C1236C;
import com.google.crypto.tink.shaded.protobuf.C1262b0;
import com.google.crypto.tink.shaded.protobuf.C1273h;
import com.google.crypto.tink.shaded.protobuf.C1279k;
import com.google.crypto.tink.shaded.protobuf.C1287o;
import com.google.crypto.tink.shaded.protobuf.C1298v;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1256X;
import java.io.ByteArrayInputStream;
import p045M.AbstractC0509j;
import p045M.C0510k;

/* JADX INFO: renamed from: j1.N */
/* JADX INFO: loaded from: classes.dex */
public final class C1568N extends AbstractC1299w {
    private static final C1568N DEFAULT_INSTANCE;
    public static final int ENCRYPTED_KEYSET_FIELD_NUMBER = 2;
    public static final int KEYSET_INFO_FIELD_NUMBER = 3;
    private static volatile InterfaceC1256X PARSER;
    private AbstractC1275i encryptedKeyset_ = AbstractC1275i.f3348g;
    private C1601k0 keysetInfo_;

    static {
        C1568N c1568n = new C1568N();
        DEFAULT_INSTANCE = c1568n;
        AbstractC1299w.m2926v(C1568N.class, c1568n);
    }

    /* JADX INFO: renamed from: B */
    public static C1567M m3353B() {
        return (C1567M) DEFAULT_INSTANCE.m2929j();
    }

    /* JADX INFO: renamed from: C */
    public static C1568N m3354C(ByteArrayInputStream byteArrayInputStream, C1287o c1287o) throws C1236C {
        AbstractC1299w abstractC1299wM2925u = AbstractC1299w.m2925u(DEFAULT_INSTANCE, new C1279k(byteArrayInputStream), c1287o);
        AbstractC1299w.m2920g(abstractC1299wM2925u);
        return (C1568N) abstractC1299wM2925u;
    }

    /* JADX INFO: renamed from: y */
    public static void m3355y(C1568N c1568n, C1273h c1273h) {
        c1568n.getClass();
        c1568n.encryptedKeyset_ = c1273h;
    }

    /* JADX INFO: renamed from: z */
    public static void m3356z(C1568N c1568n, C1601k0 c1601k0) {
        c1568n.getClass();
        c1568n.keysetInfo_ = c1601k0;
    }

    /* JADX INFO: renamed from: A */
    public final AbstractC1275i m3357A() {
        return this.encryptedKeyset_;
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
                return new C1262b0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\n\u0003\t", new Object[]{"encryptedKeyset_", "keysetInfo_"});
            case 3:
                return new C1568N();
            case 4:
                return new C1567M(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC1256X c1298v = PARSER;
                if (c1298v == null) {
                    synchronized (C1568N.class) {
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
