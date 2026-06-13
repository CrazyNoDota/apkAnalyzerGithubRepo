package Y0;

import com.google.crypto.tink.shaded.protobuf.AbstractC0272a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0280i;
import com.google.crypto.tink.shaded.protobuf.C0286o;
import e1.AbstractC0315d;
import e1.C0314c;
import j1.C0423B;
import j1.C0424C;
import j1.C0425D;
import j1.C0434h;
import j1.C0435i;
import j1.C0436j;
import j1.C0438l;
import j1.C0439m;
import j1.C0440n;
import j1.C0441o;
import j1.C0442p;
import j1.C0444s;
import j1.C0445t;
import j1.C0446u;
import j1.C0447v;
import j1.C0449x;
import j1.C0450y;
import j1.C0451z;
import j1.F;
import j1.J;
import j1.O;
import j1.Q;
import j1.S;
import j1.T;
import j1.U;
import j1.V;
import j1.X;
import j1.m0;
import j1.p0;
import j1.u0;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i extends AbstractC0315d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1969d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(Class cls, g[] gVarArr, int i3) {
        super(cls, gVarArr);
        this.f1969d = i3;
    }

    public static C0314c s(int i3, int i4) {
        C0444s c0444sC = C0445t.C();
        c0444sC.e();
        C0445t.z((C0445t) c0444sC.f3251g, i3);
        C0446u c0446uB = C0447v.B();
        c0446uB.e();
        C0447v.y((C0447v) c0446uB.f3251g);
        C0447v c0447v = (C0447v) c0446uB.b();
        c0444sC.e();
        C0445t.y((C0445t) c0444sC.f3251g, c0447v);
        return new C0314c((C0445t) c0444sC.b(), i4);
    }

    public static C0314c t(int i3, int i4, int i5) {
        O o3 = O.f4227j;
        C0439m c0439mD = C0440n.D();
        C0441o c0441oB = C0442p.B();
        c0441oB.e();
        C0442p.y((C0442p) c0441oB.f3251g);
        C0442p c0442p = (C0442p) c0441oB.b();
        c0439mD.e();
        C0440n.y((C0440n) c0439mD.f3251g, c0442p);
        c0439mD.e();
        C0440n.z((C0440n) c0439mD.f3251g, i3);
        C0440n c0440n = (C0440n) c0439mD.b();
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
        T.z((T) sD.f3251g, 32);
        T t3 = (T) sD.b();
        C0435i c0435iC = C0436j.C();
        c0435iC.e();
        C0436j.y((C0436j) c0435iC.f3251g, c0440n);
        c0435iC.e();
        C0436j.z((C0436j) c0435iC.f3251g, t3);
        return new C0314c((C0436j) c0435iC.b(), i5);
    }

    public static C0314c u(int i3, int i4) {
        C0450y c0450yA = C0451z.A();
        c0450yA.e();
        C0451z.y((C0451z) c0450yA.f3251g, i3);
        return new C0314c((C0451z) c0450yA.b(), i4);
    }

    public static C0314c v(int i3, int i4) {
        C0424C c0424cA = C0425D.A();
        c0424cA.e();
        C0425D.y((C0425D) c0424cA.f3251g, i3);
        return new C0314c((C0425D) c0424cA.b(), i4);
    }

    @Override // e1.AbstractC0315d
    public int k() {
        switch (this.f1969d) {
            case 0:
                return 2;
            case 1:
            default:
                return super.k();
            case 2:
                return 2;
        }
    }

    @Override // e1.AbstractC0315d
    public final String l() {
        switch (this.f1969d) {
            case 0:
                return "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
            case 1:
                return "type.googleapis.com/google.crypto.tink.AesEaxKey";
            case 2:
                return "type.googleapis.com/google.crypto.tink.AesGcmKey";
            case 3:
                return "type.googleapis.com/google.crypto.tink.AesGcmSivKey";
            case 4:
                return "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";
            case 5:
                return "type.googleapis.com/google.crypto.tink.KmsAeadKey";
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                return "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                return "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key";
            default:
                return "type.googleapis.com/google.crypto.tink.AesSivKey";
        }
    }

    @Override // e1.AbstractC0315d
    public final P.b n() {
        switch (this.f1969d) {
            case 0:
                return new h(this);
            case 1:
                return new h(this, (byte) 0);
            case 2:
                return new h(this, (char) 0);
            case 3:
                return new h(this, 0);
            case 4:
                return new h(this, (short) 0);
            case 5:
                return new h(this, (byte) 0, false);
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                return new h(this, (byte) 0, (byte) 0);
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                return new h(this, (byte) 0, (char) 0);
            default:
                return new h(this, (byte) 0, 0);
        }
    }

    @Override // e1.AbstractC0315d
    public final X o() {
        switch (this.f1969d) {
        }
        return X.f4234h;
    }

    @Override // e1.AbstractC0315d
    public final AbstractC0272a p(AbstractC0280i abstractC0280i) {
        switch (this.f1969d) {
            case 0:
                return C0434h.F(abstractC0280i, C0286o.a());
            case 1:
                return j1.r.F(abstractC0280i, C0286o.a());
            case 2:
                return C0449x.D(abstractC0280i, C0286o.a());
            case 3:
                return C0423B.D(abstractC0280i, C0286o.a());
            case 4:
                return J.D(abstractC0280i, C0286o.a());
            case 5:
                return m0.D(abstractC0280i, C0286o.a());
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                return p0.D(abstractC0280i, C0286o.a());
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                return u0.D(abstractC0280i, C0286o.a());
            default:
                return F.D(abstractC0280i, C0286o.a());
        }
    }

    @Override // e1.AbstractC0315d
    public final void r(AbstractC0272a abstractC0272a) throws GeneralSecurityException {
        switch (this.f1969d) {
            case 0:
                C0434h c0434h = (C0434h) abstractC0272a;
                k1.p.c(c0434h.D());
                g[] gVarArr = {new g(k1.l.class, 1)};
                HashMap map = new HashMap();
                for (int i3 = 0; i3 < 1; i3++) {
                    g gVar = gVarArr[i3];
                    boolean zContainsKey = map.containsKey(gVar.f1965a);
                    Class cls = gVar.f1965a;
                    if (zContainsKey) {
                        throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls.getCanonicalName());
                    }
                    map.put(cls, gVar);
                }
                Class cls2 = gVarArr[0].f1965a;
                Collections.unmodifiableMap(map);
                C0438l c0438lB = c0434h.B();
                k1.p.c(c0438lB.E());
                k1.p.a(c0438lB.C().size());
                C0442p c0442pD = c0438lB.D();
                if (c0442pD.A() < 12 || c0442pD.A() > 16) {
                    throw new GeneralSecurityException("invalid IV size");
                }
                g[] gVarArr2 = {new g(X0.j.class, 11)};
                HashMap map2 = new HashMap();
                g gVar2 = gVarArr2[0];
                boolean zContainsKey2 = map2.containsKey(gVar2.f1965a);
                Class cls3 = gVar2.f1965a;
                if (zContainsKey2) {
                    throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls3.getCanonicalName());
                }
                map2.put(cls3, gVar2);
                Class cls4 = gVarArr2[0].f1965a;
                Collections.unmodifiableMap(map2);
                Q qC = c0434h.C();
                k1.p.c(qC.E());
                if (qC.C().size() < 16) {
                    throw new GeneralSecurityException("key too short");
                }
                f1.c.u(qC.D());
                return;
            case 1:
                j1.r rVar = (j1.r) abstractC0272a;
                k1.p.c(rVar.D());
                k1.p.a(rVar.B().size());
                if (rVar.C().A() != 12 && rVar.C().A() != 16) {
                    throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
                }
                return;
            case 2:
                C0449x c0449x = (C0449x) abstractC0272a;
                k1.p.c(c0449x.B());
                k1.p.a(c0449x.A().size());
                return;
            case 3:
                C0423B c0423b = (C0423B) abstractC0272a;
                k1.p.c(c0423b.B());
                k1.p.a(c0423b.A().size());
                return;
            case 4:
                J j3 = (J) abstractC0272a;
                k1.p.c(j3.B());
                if (j3.A().size() != 32) {
                    throw new GeneralSecurityException("invalid ChaCha20Poly1305Key: incorrect key length");
                }
                return;
            case 5:
                k1.p.c(((m0) abstractC0272a).B());
                return;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                k1.p.c(((p0) abstractC0272a).B());
                return;
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                u0 u0Var = (u0) abstractC0272a;
                k1.p.c(u0Var.B());
                if (u0Var.A().size() != 32) {
                    throw new GeneralSecurityException("invalid XChaCha20Poly1305Key: incorrect key length");
                }
                return;
            default:
                F f2 = (F) abstractC0272a;
                k1.p.c(f2.B());
                if (f2.A().size() == 64) {
                    return;
                }
                throw new InvalidKeyException("invalid key size: " + f2.A().size() + ". Valid keys must have 64 bytes.");
        }
    }
}
