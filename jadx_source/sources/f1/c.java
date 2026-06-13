package f1;

import B.C0002c;
import com.google.crypto.tink.shaded.protobuf.AbstractC0272a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0280i;
import com.google.crypto.tink.shaded.protobuf.C0286o;
import e1.AbstractC0315d;
import e1.C0314c;
import j1.C0428b;
import j1.C0430d;
import j1.C0432f;
import j1.O;
import j1.Q;
import j1.S;
import j1.T;
import j1.U;
import j1.V;
import j1.X;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class c extends AbstractC0315d {
    public static final e1.k e = new e1.k(a.class, new C0002c(20));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e1.k f3395f = new e1.k(j.class, new C0002c(22));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3396d = 1;

    public /* synthetic */ c(Class cls, Y0.g[] gVarArr) {
        super(cls, gVarArr);
    }

    public static C0314c s(int i3, int i4, O o3, int i5) {
        S sD = T.D();
        U uD = V.D();
        uD.e();
        V.y((V) uD.f3251g, o3);
        uD.e();
        V.z((V) uD.f3251g, i4);
        V v3 = (V) uD.b();
        sD.e();
        T.y((T) sD.f3251g, v3);
        sD.e();
        T.z((T) sD.f3251g, i3);
        return new C0314c((T) sD.b(), i5);
    }

    public static void t(C0432f c0432f) {
        if (c0432f.A() < 10) {
            throw new GeneralSecurityException("tag size too short");
        }
        if (c0432f.A() > 16) {
            throw new GeneralSecurityException("tag size too long");
        }
    }

    public static void u(V v3) {
        if (v3.C() < 10) {
            throw new GeneralSecurityException("tag size too small");
        }
        int iOrdinal = v3.B().ordinal();
        if (iOrdinal == 1) {
            if (v3.C() > 20) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (iOrdinal == 2) {
            if (v3.C() > 48) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (iOrdinal == 3) {
            if (v3.C() > 32) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else if (iOrdinal == 4) {
            if (v3.C() > 64) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else {
            if (iOrdinal != 5) {
                throw new GeneralSecurityException("unknown hash type");
            }
            if (v3.C() > 28) {
                throw new GeneralSecurityException("tag size too big");
            }
        }
    }

    @Override // e1.AbstractC0315d
    public int k() {
        switch (this.f3396d) {
            case 1:
                return 2;
            default:
                return super.k();
        }
    }

    @Override // e1.AbstractC0315d
    public final String l() {
        switch (this.f3396d) {
            case 0:
                return "type.googleapis.com/google.crypto.tink.AesCmacKey";
            default:
                return "type.googleapis.com/google.crypto.tink.HmacKey";
        }
    }

    @Override // e1.AbstractC0315d
    public final P.b n() {
        switch (this.f3396d) {
            case 0:
                return new b(C0430d.class);
            default:
                return new Y0.h(this);
        }
    }

    @Override // e1.AbstractC0315d
    public final X o() {
        switch (this.f3396d) {
        }
        return X.f4234h;
    }

    @Override // e1.AbstractC0315d
    public final AbstractC0272a p(AbstractC0280i abstractC0280i) {
        switch (this.f3396d) {
            case 0:
                return C0428b.F(abstractC0280i, C0286o.a());
            default:
                return Q.G(abstractC0280i, C0286o.a());
        }
    }

    @Override // e1.AbstractC0315d
    public final void r(AbstractC0272a abstractC0272a) throws GeneralSecurityException {
        switch (this.f3396d) {
            case 0:
                C0428b c0428b = (C0428b) abstractC0272a;
                k1.p.c(c0428b.D());
                if (c0428b.B().size() != 32) {
                    throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
                }
                t(c0428b.C());
                return;
            default:
                Q q3 = (Q) abstractC0272a;
                k1.p.c(q3.E());
                if (q3.C().size() < 16) {
                    throw new GeneralSecurityException("key too short");
                }
                u(q3.D());
                return;
        }
    }

    public c() {
        super(Q.class, new Y0.g(X0.j.class, 11));
    }
}
