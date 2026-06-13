package Y0;

import com.google.crypto.tink.shaded.protobuf.AbstractC0272a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0280i;
import com.google.crypto.tink.shaded.protobuf.C0279h;
import com.google.crypto.tink.shaded.protobuf.C0286o;
import e1.AbstractC0315d;
import e1.C0314c;
import j1.C0422A;
import j1.C0423B;
import j1.C0425D;
import j1.C0426E;
import j1.C0433g;
import j1.C0434h;
import j1.C0436j;
import j1.C0437k;
import j1.C0438l;
import j1.C0440n;
import j1.C0442p;
import j1.C0443q;
import j1.C0445t;
import j1.C0447v;
import j1.C0448w;
import j1.C0449x;
import j1.C0451z;
import j1.F;
import j1.G;
import j1.H;
import j1.I;
import j1.J;
import j1.L;
import j1.O;
import j1.P;
import j1.Q;
import j1.T;
import j1.V;
import j1.l0;
import j1.m0;
import j1.n0;
import j1.o0;
import j1.p0;
import j1.q0;
import j1.t0;
import j1.u0;
import j1.v0;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class h extends P.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1967b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC0315d f1968c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, byte b3, boolean z3) {
        super(n0.class);
        this.f1968c = iVar;
    }

    @Override // P.b
    public final AbstractC0272a b(AbstractC0272a abstractC0272a) {
        switch (this.f1967b) {
            case 0:
                C0436j c0436j = (C0436j) abstractC0272a;
                g[] gVarArr = {new g(k1.l.class, 1)};
                HashMap map = new HashMap();
                for (g gVar : gVarArr) {
                    boolean zContainsKey = map.containsKey(gVar.f1965a);
                    Class cls = gVar.f1965a;
                    if (zContainsKey) {
                        throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls.getCanonicalName());
                    }
                    map.put(cls, gVar);
                }
                if (gVarArr.length > 0) {
                    Class cls2 = gVarArr[0].f1965a;
                }
                Collections.unmodifiableMap(map);
                C0440n c0440nA = c0436j.A();
                C0437k c0437kF = C0438l.F();
                C0442p c0442pC = c0440nA.C();
                c0437kF.e();
                C0438l.z((C0438l) c0437kF.f3251g, c0442pC);
                byte[] bArrA = k1.o.a(c0440nA.B());
                C0279h c0279hI = AbstractC0280i.i(bArrA, 0, bArrA.length);
                c0437kF.e();
                C0438l.A((C0438l) c0437kF.f3251g, c0279hI);
                c0437kF.e();
                C0438l.y((C0438l) c0437kF.f3251g);
                C0438l c0438l = (C0438l) c0437kF.b();
                g[] gVarArr2 = {new g(X0.j.class, 11)};
                HashMap map2 = new HashMap();
                for (g gVar2 : gVarArr2) {
                    boolean zContainsKey2 = map2.containsKey(gVar2.f1965a);
                    Class cls3 = gVar2.f1965a;
                    if (zContainsKey2) {
                        throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls3.getCanonicalName());
                    }
                    map2.put(cls3, gVar2);
                }
                if (gVarArr2.length > 0) {
                    Class cls4 = gVarArr2[0].f1965a;
                }
                Collections.unmodifiableMap(map2);
                T tB = c0436j.B();
                P pF = Q.F();
                pF.e();
                Q.y((Q) pF.f3251g);
                V vC = tB.C();
                pF.e();
                Q.z((Q) pF.f3251g, vC);
                byte[] bArrA2 = k1.o.a(tB.B());
                C0279h c0279hI2 = AbstractC0280i.i(bArrA2, 0, bArrA2.length);
                pF.e();
                Q.A((Q) pF.f3251g, c0279hI2);
                Q q3 = (Q) pF.b();
                C0433g c0433gE = C0434h.E();
                c0433gE.e();
                C0434h.z((C0434h) c0433gE.f3251g, c0438l);
                c0433gE.e();
                C0434h.A((C0434h) c0433gE.f3251g, q3);
                ((i) this.f1968c).getClass();
                c0433gE.e();
                C0434h.y((C0434h) c0433gE.f3251g);
                return (C0434h) c0433gE.b();
            case 1:
                C0445t c0445t = (C0445t) abstractC0272a;
                C0443q c0443qE = j1.r.E();
                byte[] bArrA3 = k1.o.a(c0445t.A());
                C0279h c0279hI3 = AbstractC0280i.i(bArrA3, 0, bArrA3.length);
                c0443qE.e();
                j1.r.A((j1.r) c0443qE.f3251g, c0279hI3);
                C0447v c0447vB = c0445t.B();
                c0443qE.e();
                j1.r.z((j1.r) c0443qE.f3251g, c0447vB);
                ((i) this.f1968c).getClass();
                c0443qE.e();
                j1.r.y((j1.r) c0443qE.f3251g);
                return (j1.r) c0443qE.b();
            case 2:
                C0448w c0448wC = C0449x.C();
                byte[] bArrA4 = k1.o.a(((C0451z) abstractC0272a).z());
                C0279h c0279hI4 = AbstractC0280i.i(bArrA4, 0, bArrA4.length);
                c0448wC.e();
                C0449x.z((C0449x) c0448wC.f3251g, c0279hI4);
                ((i) this.f1968c).getClass();
                c0448wC.e();
                C0449x.y((C0449x) c0448wC.f3251g);
                return (C0449x) c0448wC.b();
            case 3:
                C0422A c0422aC = C0423B.C();
                byte[] bArrA5 = k1.o.a(((C0425D) abstractC0272a).z());
                C0279h c0279hI5 = AbstractC0280i.i(bArrA5, 0, bArrA5.length);
                c0422aC.e();
                C0423B.z((C0423B) c0422aC.f3251g, c0279hI5);
                ((i) this.f1968c).getClass();
                c0422aC.e();
                C0423B.y((C0423B) c0422aC.f3251g);
                return (C0423B) c0422aC.b();
            case 4:
                I iC = J.C();
                ((i) this.f1968c).getClass();
                iC.e();
                J.y((J) iC.f3251g);
                byte[] bArrA6 = k1.o.a(32);
                C0279h c0279hI6 = AbstractC0280i.i(bArrA6, 0, bArrA6.length);
                iC.e();
                J.z((J) iC.f3251g, c0279hI6);
                return (J) iC.b();
            case 5:
                l0 l0VarC = m0.C();
                l0VarC.e();
                m0.z((m0) l0VarC.f3251g, (n0) abstractC0272a);
                ((i) this.f1968c).getClass();
                l0VarC.e();
                m0.y((m0) l0VarC.f3251g);
                return (m0) l0VarC.b();
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                o0 o0VarC = p0.C();
                o0VarC.e();
                p0.z((p0) o0VarC.f3251g, (q0) abstractC0272a);
                ((i) this.f1968c).getClass();
                o0VarC.e();
                p0.y((p0) o0VarC.f3251g);
                return (p0) o0VarC.b();
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                t0 t0VarC = u0.C();
                ((i) this.f1968c).getClass();
                t0VarC.e();
                u0.y((u0) t0VarC.f3251g);
                byte[] bArrA7 = k1.o.a(32);
                C0279h c0279hI7 = AbstractC0280i.i(bArrA7, 0, bArrA7.length);
                t0VarC.e();
                u0.z((u0) t0VarC.f3251g, c0279hI7);
                return (u0) t0VarC.b();
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
                C0426E c0426eC = F.C();
                byte[] bArrA8 = k1.o.a(((H) abstractC0272a).z());
                C0279h c0279hI8 = AbstractC0280i.i(bArrA8, 0, bArrA8.length);
                c0426eC.e();
                F.z((F) c0426eC.f3251g, c0279hI8);
                ((i) this.f1968c).getClass();
                c0426eC.e();
                F.y((F) c0426eC.f3251g);
                return (F) c0426eC.b();
            default:
                T t3 = (T) abstractC0272a;
                P pF2 = Q.F();
                ((f1.c) this.f1968c).getClass();
                pF2.e();
                Q.y((Q) pF2.f3251g);
                V vC2 = t3.C();
                pF2.e();
                Q.z((Q) pF2.f3251g, vC2);
                byte[] bArrA9 = k1.o.a(t3.B());
                C0279h c0279hI9 = AbstractC0280i.i(bArrA9, 0, bArrA9.length);
                pF2.e();
                Q.A((Q) pF2.f3251g, c0279hI9);
                return (Q) pF2.b();
        }
    }

    @Override // P.b
    public Map j() {
        switch (this.f1967b) {
            case 0:
                HashMap map = new HashMap();
                map.put("AES128_CTR_HMAC_SHA256", i.t(16, 16, 1));
                map.put("AES128_CTR_HMAC_SHA256_RAW", i.t(16, 16, 3));
                map.put("AES256_CTR_HMAC_SHA256", i.t(32, 32, 1));
                map.put("AES256_CTR_HMAC_SHA256_RAW", i.t(32, 32, 3));
                return Collections.unmodifiableMap(map);
            case 1:
                HashMap map2 = new HashMap();
                map2.put("AES128_EAX", i.s(16, 1));
                map2.put("AES128_EAX_RAW", i.s(16, 3));
                map2.put("AES256_EAX", i.s(32, 1));
                map2.put("AES256_EAX_RAW", i.s(32, 3));
                return Collections.unmodifiableMap(map2);
            case 2:
                HashMap map3 = new HashMap();
                map3.put("AES128_GCM", i.u(16, 1));
                map3.put("AES128_GCM_RAW", i.u(16, 3));
                map3.put("AES256_GCM", i.u(32, 1));
                map3.put("AES256_GCM_RAW", i.u(32, 3));
                return Collections.unmodifiableMap(map3);
            case 3:
                HashMap map4 = new HashMap();
                map4.put("AES128_GCM_SIV", i.v(16, 1));
                map4.put("AES128_GCM_SIV_RAW", i.v(16, 3));
                map4.put("AES256_GCM_SIV", i.v(32, 1));
                map4.put("AES256_GCM_SIV_RAW", i.v(32, 3));
                return Collections.unmodifiableMap(map4);
            case 4:
                HashMap map5 = new HashMap();
                map5.put("CHACHA20_POLY1305", new C0314c(L.y(), 1));
                map5.put("CHACHA20_POLY1305_RAW", new C0314c(L.y(), 3));
                return Collections.unmodifiableMap(map5);
            case 5:
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
            default:
                return super.j();
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                HashMap map6 = new HashMap();
                map6.put("XCHACHA20_POLY1305", new C0314c(v0.y(), 1));
                map6.put("XCHACHA20_POLY1305_RAW", new C0314c(v0.y(), 3));
                return Collections.unmodifiableMap(map6);
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
                HashMap map7 = new HashMap();
                G gA = H.A();
                gA.e();
                H.y((H) gA.f3251g);
                map7.put("AES256_SIV", new C0314c((H) gA.b(), 1));
                G gA2 = H.A();
                gA2.e();
                H.y((H) gA2.f3251g);
                map7.put("AES256_SIV_RAW", new C0314c((H) gA2.b(), 3));
                return Collections.unmodifiableMap(map7);
            case 9:
                HashMap map8 = new HashMap();
                O o3 = O.f4227j;
                map8.put("HMAC_SHA256_128BITTAG", f1.c.s(32, 16, o3, 1));
                map8.put("HMAC_SHA256_128BITTAG_RAW", f1.c.s(32, 16, o3, 3));
                map8.put("HMAC_SHA256_256BITTAG", f1.c.s(32, 32, o3, 1));
                map8.put("HMAC_SHA256_256BITTAG_RAW", f1.c.s(32, 32, o3, 3));
                O o4 = O.f4228k;
                map8.put("HMAC_SHA512_128BITTAG", f1.c.s(64, 16, o4, 1));
                map8.put("HMAC_SHA512_128BITTAG_RAW", f1.c.s(64, 16, o4, 3));
                map8.put("HMAC_SHA512_256BITTAG", f1.c.s(64, 32, o4, 1));
                map8.put("HMAC_SHA512_256BITTAG_RAW", f1.c.s(64, 32, o4, 3));
                map8.put("HMAC_SHA512_512BITTAG", f1.c.s(64, 64, o4, 1));
                map8.put("HMAC_SHA512_512BITTAG_RAW", f1.c.s(64, 64, o4, 3));
                return Collections.unmodifiableMap(map8);
        }
    }

    @Override // P.b
    public final AbstractC0272a k(AbstractC0280i abstractC0280i) {
        switch (this.f1967b) {
            case 0:
                return C0436j.D(abstractC0280i, C0286o.a());
            case 1:
                return C0445t.D(abstractC0280i, C0286o.a());
            case 2:
                return C0451z.B(abstractC0280i, C0286o.a());
            case 3:
                return C0425D.B(abstractC0280i, C0286o.a());
            case 4:
                return L.z(abstractC0280i, C0286o.a());
            case 5:
                return n0.A(abstractC0280i, C0286o.a());
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                return q0.C(abstractC0280i, C0286o.a());
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                return v0.z(abstractC0280i, C0286o.a());
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
                return H.B(abstractC0280i, C0286o.a());
            default:
                return T.E(abstractC0280i, C0286o.a());
        }
    }

    @Override // P.b
    public final void l(AbstractC0272a abstractC0272a) throws GeneralSecurityException {
        switch (this.f1967b) {
            case 0:
                C0436j c0436j = (C0436j) abstractC0272a;
                g[] gVarArr = {new g(k1.l.class, 1)};
                HashMap map = new HashMap();
                for (g gVar : gVarArr) {
                    boolean zContainsKey = map.containsKey(gVar.f1965a);
                    Class cls = gVar.f1965a;
                    if (zContainsKey) {
                        throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls.getCanonicalName());
                    }
                    map.put(cls, gVar);
                }
                if (gVarArr.length > 0) {
                    Class cls2 = gVarArr[0].f1965a;
                }
                Collections.unmodifiableMap(map);
                C0440n c0440nA = c0436j.A();
                k1.p.a(c0440nA.B());
                C0442p c0442pC = c0440nA.C();
                if (c0442pC.A() < 12 || c0442pC.A() > 16) {
                    throw new GeneralSecurityException("invalid IV size");
                }
                g[] gVarArr2 = {new g(X0.j.class, 11)};
                HashMap map2 = new HashMap();
                for (g gVar2 : gVarArr2) {
                    boolean zContainsKey2 = map2.containsKey(gVar2.f1965a);
                    Class cls3 = gVar2.f1965a;
                    if (zContainsKey2) {
                        throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls3.getCanonicalName());
                    }
                    map2.put(cls3, gVar2);
                }
                if (gVarArr2.length > 0) {
                    Class cls4 = gVarArr2[0].f1965a;
                }
                Collections.unmodifiableMap(map2);
                T tB = c0436j.B();
                if (tB.B() < 16) {
                    throw new GeneralSecurityException("key too short");
                }
                f1.c.u(tB.C());
                k1.p.a(c0436j.A().B());
                return;
            case 1:
                C0445t c0445t = (C0445t) abstractC0272a;
                k1.p.a(c0445t.A());
                if (c0445t.B().A() != 12 && c0445t.B().A() != 16) {
                    throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
                }
                return;
            case 2:
                k1.p.a(((C0451z) abstractC0272a).z());
                return;
            case 3:
                k1.p.a(((C0425D) abstractC0272a).z());
                return;
            case 4:
                return;
            case 5:
                return;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                q0 q0Var = (q0) abstractC0272a;
                if (q0Var.A().isEmpty() || !q0Var.B()) {
                    throw new GeneralSecurityException("invalid key format: missing KEK URI or DEK template");
                }
                return;
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                return;
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
                H h3 = (H) abstractC0272a;
                if (h3.z() == 64) {
                    return;
                }
                throw new InvalidAlgorithmParameterException("invalid key size: " + h3.z() + ". Valid keys must have 64 bytes.");
            default:
                T t3 = (T) abstractC0272a;
                if (t3.B() < 16) {
                    throw new GeneralSecurityException("key too short");
                }
                f1.c.u(t3.C());
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, byte b3, byte b4) {
        super(q0.class);
        this.f1968c = iVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, char c3) {
        super(C0451z.class);
        this.f1968c = iVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, byte b3) {
        super(C0445t.class);
        this.f1968c = iVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, int i3) {
        super(C0425D.class);
        this.f1968c = iVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, short s3) {
        super(L.class);
        this.f1968c = iVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, byte b3, char c3) {
        super(v0.class);
        this.f1968c = iVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, byte b3, int i3) {
        super(H.class);
        this.f1968c = iVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar) {
        super(C0436j.class);
        this.f1968c = iVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(f1.c cVar) {
        super(T.class);
        this.f1968c = cVar;
    }
}
