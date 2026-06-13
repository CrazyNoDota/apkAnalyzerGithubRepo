package j1;

import com.google.crypto.tink.shaded.protobuf.AbstractC0273b;
import com.google.crypto.tink.shaded.protobuf.AbstractC0293w;
import com.google.crypto.tink.shaded.protobuf.C0275d;
import com.google.crypto.tink.shaded.protobuf.C0282k;
import com.google.crypto.tink.shaded.protobuf.C0286o;
import com.google.crypto.tink.shaded.protobuf.C0292v;
import com.google.crypto.tink.shaded.protobuf.InterfaceC0296z;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends AbstractC0293w {
    private static final g0 DEFAULT_INSTANCE;
    public static final int KEY_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.X PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private InterfaceC0296z key_ = com.google.crypto.tink.shaded.protobuf.a0.f3177i;
    private int primaryKeyId_;

    static {
        g0 g0Var = new g0();
        DEFAULT_INSTANCE = g0Var;
        AbstractC0293w.v(g0.class, g0Var);
    }

    public static d0 E() {
        return (d0) DEFAULT_INSTANCE.j();
    }

    public static g0 F(ByteArrayInputStream byteArrayInputStream, C0286o c0286o) throws com.google.crypto.tink.shaded.protobuf.C {
        AbstractC0293w abstractC0293wU = AbstractC0293w.u(DEFAULT_INSTANCE, new C0282k(byteArrayInputStream), c0286o);
        AbstractC0293w.g(abstractC0293wU);
        return (g0) abstractC0293wU;
    }

    public static g0 G(byte[] bArr, C0286o c0286o) {
        g0 g0Var = DEFAULT_INSTANCE;
        int length = bArr.length;
        AbstractC0293w abstractC0293wS = g0Var.s();
        try {
            com.google.crypto.tink.shaded.protobuf.Z z3 = com.google.crypto.tink.shaded.protobuf.Z.f3174c;
            z3.getClass();
            com.google.crypto.tink.shaded.protobuf.c0 c0VarA = z3.a(abstractC0293wS.getClass());
            C0275d c0275d = new C0275d();
            c0286o.getClass();
            c0VarA.g(abstractC0293wS, bArr, 0, length, c0275d);
            c0VarA.d(abstractC0293wS);
            AbstractC0293w.g(abstractC0293wS);
            return (g0) abstractC0293wS;
        } catch (com.google.crypto.tink.shaded.protobuf.C e) {
            if (e.f3130f) {
                throw new com.google.crypto.tink.shaded.protobuf.C(e.getMessage(), e);
            }
            throw e;
        } catch (com.google.crypto.tink.shaded.protobuf.e0 e3) {
            throw new com.google.crypto.tink.shaded.protobuf.C(e3.getMessage());
        } catch (IOException e4) {
            if (e4.getCause() instanceof com.google.crypto.tink.shaded.protobuf.C) {
                throw ((com.google.crypto.tink.shaded.protobuf.C) e4.getCause());
            }
            throw new com.google.crypto.tink.shaded.protobuf.C(e4.getMessage(), e4);
        } catch (IndexOutOfBoundsException unused) {
            throw com.google.crypto.tink.shaded.protobuf.C.g();
        }
    }

    public static void y(g0 g0Var, int i3) {
        g0Var.primaryKeyId_ = i3;
    }

    public static void z(g0 g0Var, f0 f0Var) {
        g0Var.getClass();
        InterfaceC0296z interfaceC0296z = g0Var.key_;
        if (!((AbstractC0273b) interfaceC0296z).f3180f) {
            int size = interfaceC0296z.size();
            g0Var.key_ = interfaceC0296z.d(size == 0 ? 10 : size * 2);
        }
        g0Var.key_.add(f0Var);
    }

    public final f0 A(int i3) {
        return (f0) this.key_.get(i3);
    }

    public final int B() {
        return this.key_.size();
    }

    public final List C() {
        return this.key_;
    }

    public final int D() {
        return this.primaryKeyId_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0293w
    public final Object k(int i3) {
        switch (M.j.b(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new com.google.crypto.tink.shaded.protobuf.b0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "key_", f0.class});
            case 3:
                return new g0();
            case 4:
                return new d0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                com.google.crypto.tink.shaded.protobuf.X c0292v = PARSER;
                if (c0292v == null) {
                    synchronized (g0.class) {
                        try {
                            c0292v = PARSER;
                            if (c0292v == null) {
                                c0292v = new C0292v();
                                PARSER = c0292v;
                            }
                        } finally {
                        }
                        break;
                    }
                }
                return c0292v;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
