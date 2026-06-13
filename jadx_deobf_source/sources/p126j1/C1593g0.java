package p126j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1261b;
import com.google.crypto.tink.shaded.protobuf.AbstractC1299w;
import com.google.crypto.tink.shaded.protobuf.C1236C;
import com.google.crypto.tink.shaded.protobuf.C1258Z;
import com.google.crypto.tink.shaded.protobuf.C1260a0;
import com.google.crypto.tink.shaded.protobuf.C1262b0;
import com.google.crypto.tink.shaded.protobuf.C1265d;
import com.google.crypto.tink.shaded.protobuf.C1268e0;
import com.google.crypto.tink.shaded.protobuf.C1279k;
import com.google.crypto.tink.shaded.protobuf.C1287o;
import com.google.crypto.tink.shaded.protobuf.C1298v;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1256X;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1264c0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1302z;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.List;
import p045M.AbstractC0509j;
import p045M.C0510k;

/* JADX INFO: renamed from: j1.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1593g0 extends AbstractC1299w {
    private static final C1593g0 DEFAULT_INSTANCE;
    public static final int KEY_FIELD_NUMBER = 2;
    private static volatile InterfaceC1256X PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private InterfaceC1302z key_ = C1260a0.f3320i;
    private int primaryKeyId_;

    static {
        C1593g0 c1593g0 = new C1593g0();
        DEFAULT_INSTANCE = c1593g0;
        AbstractC1299w.m2926v(C1593g0.class, c1593g0);
    }

    /* JADX INFO: renamed from: E */
    public static C1587d0 m3426E() {
        return (C1587d0) DEFAULT_INSTANCE.m2929j();
    }

    /* JADX INFO: renamed from: F */
    public static C1593g0 m3427F(ByteArrayInputStream byteArrayInputStream, C1287o c1287o) throws C1236C {
        AbstractC1299w abstractC1299wM2925u = AbstractC1299w.m2925u(DEFAULT_INSTANCE, new C1279k(byteArrayInputStream), c1287o);
        AbstractC1299w.m2920g(abstractC1299wM2925u);
        return (C1593g0) abstractC1299wM2925u;
    }

    /* JADX INFO: renamed from: G */
    public static C1593g0 m3428G(byte[] bArr, C1287o c1287o) {
        C1593g0 c1593g0 = DEFAULT_INSTANCE;
        int length = bArr.length;
        AbstractC1299w abstractC1299wM2935s = c1593g0.m2935s();
        try {
            C1258Z c1258z = C1258Z.f3317c;
            c1258z.getClass();
            InterfaceC1264c0 interfaceC1264c0M2734a = c1258z.m2734a(abstractC1299wM2935s.getClass());
            C1265d c1265d = new C1265d();
            c1287o.getClass();
            interfaceC1264c0M2734a.mo2717g(abstractC1299wM2935s, bArr, 0, length, c1265d);
            interfaceC1264c0M2734a.mo2714d(abstractC1299wM2935s);
            AbstractC1299w.m2920g(abstractC1299wM2935s);
            return (C1593g0) abstractC1299wM2935s;
        } catch (C1236C e) {
            if (e.f3272f) {
                throw new C1236C(e.getMessage(), e);
            }
            throw e;
        } catch (C1268e0 e3) {
            throw new C1236C(e3.getMessage());
        } catch (IOException e4) {
            if (e4.getCause() instanceof C1236C) {
                throw ((C1236C) e4.getCause());
            }
            throw new C1236C(e4.getMessage(), e4);
        } catch (IndexOutOfBoundsException unused) {
            throw C1236C.m2638g();
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m3429y(C1593g0 c1593g0, int i3) {
        c1593g0.primaryKeyId_ = i3;
    }

    /* JADX INFO: renamed from: z */
    public static void m3430z(C1593g0 c1593g0, C1591f0 c1591f0) {
        c1593g0.getClass();
        InterfaceC1302z interfaceC1302z = c1593g0.key_;
        if (!((AbstractC1261b) interfaceC1302z).f3323f) {
            int size = interfaceC1302z.size();
            c1593g0.key_ = interfaceC1302z.mo2641d(size == 0 ? 10 : size * 2);
        }
        c1593g0.key_.add(c1591f0);
    }

    /* JADX INFO: renamed from: A */
    public final C1591f0 m3431A(int i3) {
        return (C1591f0) this.key_.get(i3);
    }

    /* JADX INFO: renamed from: B */
    public final int m3432B() {
        return this.key_.size();
    }

    /* JADX INFO: renamed from: C */
    public final List m3433C() {
        return this.key_;
    }

    /* JADX INFO: renamed from: D */
    public final int m3434D() {
        return this.primaryKeyId_;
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
                return new C1262b0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "key_", C1591f0.class});
            case 3:
                return new C1593g0();
            case 4:
                return new C1587d0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                InterfaceC1256X c1298v = PARSER;
                if (c1298v == null) {
                    synchronized (C1593g0.class) {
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
