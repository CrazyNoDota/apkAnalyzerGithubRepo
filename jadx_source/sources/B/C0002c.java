package B;

import android.content.Context;
import android.os.Message;
import c1.AbstractC0190d;
import c1.C0188b;
import c1.C0189c;
import com.google.crypto.tink.shaded.protobuf.AbstractC0280i;
import com.google.crypto.tink.shaded.protobuf.C0286o;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import j1.C0423B;
import j1.C0428b;
import j1.C0434h;
import j1.C0449x;
import j1.r0;
import j1.u0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k2.C0507h;
import o0.InterfaceC0624e;

/* JADX INFO: renamed from: B.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0002c implements p1.c, W0.a, InterfaceC0624e, b2.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f63f;

    public /* synthetic */ C0002c(int i3) {
        this.f63f = i3;
    }

    private final X0.b f(e1.n nVar) throws GeneralSecurityException {
        Y0.j jVar;
        X0.o oVar = X0.o.f1954a;
        if (!((String) nVar.f3353a).equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305Parameters.parseParameters");
        }
        try {
            u0 u0VarD = u0.D((AbstractC0280i) nVar.f3355c, C0286o.a());
            if (u0VarD.B() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            r0 r0Var = (r0) nVar.e;
            int iOrdinal = r0Var.ordinal();
            if (iOrdinal == 1) {
                jVar = Y0.j.w;
            } else if (iOrdinal == 2) {
                jVar = Y0.j.f1989x;
            } else if (iOrdinal == 3) {
                jVar = Y0.j.f1990y;
            } else {
                if (iOrdinal != 4) {
                    throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + r0Var.b());
                }
                jVar = Y0.j.f1989x;
            }
            return Y0.z.b(jVar, b0.o.c(u0VarD.A().k(), oVar), (Integer) nVar.f3357f);
        } catch (com.google.crypto.tink.shaded.protobuf.C unused) {
            throw new GeneralSecurityException("Parsing XChaCha20Poly1305Key failed");
        }
    }

    private final X0.b g(e1.n nVar) throws GeneralSecurityException {
        X0.o oVar = X0.o.f1954a;
        if (!((String) nVar.f3353a).equals("type.googleapis.com/google.crypto.tink.AesSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesSivParameters.parseParameters");
        }
        try {
            j1.F fD = j1.F.D((AbstractC0280i) nVar.f3355c, C0286o.a());
            if (fD.B() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            int size = fD.A().size();
            if (size != 32 && size != 48 && size != 64) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 32-byte, 48-byte and 64-byte AES-SIV keys are supported", Integer.valueOf(size)));
            }
            r0 r0Var = (r0) nVar.e;
            Map map = AbstractC0190d.e;
            if (!map.containsKey(r0Var)) {
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + r0Var.b());
            }
            C0188b c0188b = (C0188b) map.get(r0Var);
            if (c0188b == null) {
                throw new GeneralSecurityException("Variant is not set");
            }
            C0189c c0189c = new C0189c(size, c0188b);
            C0.d dVar = new C0.d(20, false);
            dVar.f115g = null;
            dVar.f117i = null;
            dVar.f116h = c0189c;
            dVar.f115g = b0.o.c(fD.A().k(), oVar);
            dVar.f117i = (Integer) nVar.f3357f;
            return dVar.g();
        } catch (com.google.crypto.tink.shaded.protobuf.C unused) {
            throw new GeneralSecurityException("Parsing AesSivKey failed");
        }
    }

    private final X0.b h(e1.n nVar) throws GeneralSecurityException {
        X0.o oVar = X0.o.f1954a;
        if (!((String) nVar.f3353a).equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCmacParameters.parseParameters");
        }
        try {
            C0428b c0428bF = C0428b.F((AbstractC0280i) nVar.f3355c, C0286o.a());
            if (c0428bF.D() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            C0.d dVar = new C0.d(24, false);
            dVar.f116h = null;
            dVar.f115g = null;
            dVar.f117i = f1.d.f3399f;
            dVar.O(c0428bF.B().size());
            int iA = c0428bF.C().A();
            if (iA < 10 || 16 < iA) {
                throw new GeneralSecurityException(A2.h.j("Invalid tag size for AesCmacParameters: ", iA));
            }
            dVar.f115g = Integer.valueOf(iA);
            dVar.f117i = f1.f.a((r0) nVar.e);
            f1.e eVarJ = dVar.j();
            C0.d dVar2 = new C0.d(23, false);
            dVar2.f115g = null;
            dVar2.f117i = null;
            dVar2.f116h = eVarJ;
            dVar2.f115g = b0.o.c(c0428bF.B().k(), oVar);
            dVar2.f117i = (Integer) nVar.f3357f;
            return dVar2.i();
        } catch (com.google.crypto.tink.shaded.protobuf.C | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing AesCmacKey failed");
        }
    }

    public C0.d a(Context context, z1.g gVar) {
        switch (this.f63f) {
            case 10:
                return new C0.d(context, gVar);
            default:
                return new N1.d(context, gVar);
        }
    }

    @Override // o0.InterfaceC0624e
    public Object apply(Object obj) {
        J1.e eVar = (J1.e) obj;
        C0507h c0507h = I1.y.f650a;
        c0507h.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            c0507h.u(eVar, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // b2.c
    public void b(Object obj, z1.g gVar) {
        List listX;
        List listX2;
        switch (this.f63f) {
            case 28:
                A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj2 = ((List) obj).get(0);
                A2.i.c(obj2, "null cannot be cast to non-null type android.os.Message");
                try {
                    ((Message) obj2).sendToTarget();
                    listX = M0.a.v(null);
                    break;
                } catch (Throwable th) {
                    listX = T2.a.X(th);
                }
                gVar.f(listX);
                return;
            default:
                A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj3 = ((List) obj).get(0);
                A2.i.c(obj3, "null cannot be cast to non-null type java.security.cert.Certificate");
                try {
                    try {
                        listX2 = M0.a.v(((Certificate) obj3).getEncoded());
                    } catch (CertificateEncodingException e) {
                        throw new RuntimeException(e);
                    }
                } catch (Throwable th2) {
                    listX2 = T2.a.X(th2);
                }
                gVar.f(listX2);
                return;
        }
    }

    public z1.g c(Context context) {
        switch (this.f63f) {
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
                return new z1.g(context, 15);
            default:
                return new N1.b(context, 15);
        }
    }

    @Override // p1.c
    public Object d(e1.n nVar) {
        switch (this.f63f) {
            case 2:
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(nVar);
            case 5:
                return FirebaseMessagingRegistrar.lambda$getComponents$0(nVar);
            default:
                Set setB = nVar.b(p1.p.a(K1.a.class));
                K1.c cVar = K1.c.f968h;
                if (cVar == null) {
                    synchronized (K1.c.class) {
                        try {
                            cVar = K1.c.f968h;
                            if (cVar == null) {
                                cVar = new K1.c(0);
                                K1.c.f968h = cVar;
                            }
                        } finally {
                        }
                        break;
                    }
                }
                return new K1.b(setB, cVar);
        }
    }

    public X0.b e(e1.n nVar) throws GeneralSecurityException {
        Y0.j jVar;
        switch (this.f63f) {
            case 13:
                X0.o oVar = X0.o.f1954a;
                if (!((String) nVar.f3353a).equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
                }
                try {
                    C0434h c0434hF = C0434h.F((AbstractC0280i) nVar.f3355c, C0286o.a());
                    if (c0434hF.D() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    I1.E e = new I1.E();
                    e.f519g = null;
                    e.f520h = null;
                    e.f521i = null;
                    e.f522j = null;
                    Y0.j jVar2 = Y0.j.f1976j;
                    e.f523k = jVar2;
                    int size = c0434hF.B().C().size();
                    if (size != 16 && size != 24 && size != 32) {
                        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(size)));
                    }
                    e.f519g = Integer.valueOf(size);
                    int size2 = c0434hF.C().C().size();
                    if (size2 < 16) {
                        throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; HMAC key must be at least 16 bytes", Integer.valueOf(size2)));
                    }
                    e.f520h = Integer.valueOf(size2);
                    int iC = c0434hF.C().D().C();
                    if (iC < 10) {
                        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(iC)));
                    }
                    e.f521i = Integer.valueOf(iC);
                    e.f522j = Y0.l.a(c0434hF.C().D().B());
                    r0 r0Var = (r0) nVar.e;
                    int iOrdinal = r0Var.ordinal();
                    if (iOrdinal == 1) {
                        jVar2 = Y0.j.f1974h;
                    } else if (iOrdinal == 2) {
                        jVar2 = Y0.j.f1975i;
                    } else if (iOrdinal != 3) {
                        if (iOrdinal != 4) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + r0Var.b());
                        }
                        jVar2 = Y0.j.f1975i;
                    }
                    e.f523k = jVar2;
                    Y0.k kVarB = e.b();
                    I1.C c3 = new I1.C();
                    c3.f513g = null;
                    c3.f514h = null;
                    c3.f515i = null;
                    c3.f512f = kVarB;
                    c3.f513g = b0.o.c(c0434hF.B().C().k(), oVar);
                    c3.f514h = b0.o.c(c0434hF.C().C().k(), oVar);
                    c3.f515i = (Integer) nVar.f3357f;
                    return c3.a();
                } catch (com.google.crypto.tink.shaded.protobuf.C unused) {
                    throw new GeneralSecurityException("Parsing AesCtrHmacAeadKey failed");
                }
            case 14:
                X0.o oVar2 = X0.o.f1954a;
                if (!((String) nVar.f3353a).equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesEaxParameters.parseParameters");
                }
                try {
                    j1.r rVarF = j1.r.F((AbstractC0280i) nVar.f3355c, C0286o.a());
                    if (rVarF.D() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    Y0.j jVar3 = Y0.j.f1979m;
                    int size3 = rVarF.B().size();
                    if (size3 != 16 && size3 != 24 && size3 != 32) {
                        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(size3)));
                    }
                    int iA = rVarF.C().A();
                    if (iA != 12 && iA != 16) {
                        throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", Integer.valueOf(iA)));
                    }
                    r0 r0Var2 = (r0) nVar.e;
                    int iOrdinal2 = r0Var2.ordinal();
                    if (iOrdinal2 == 1) {
                        jVar3 = Y0.j.f1977k;
                    } else if (iOrdinal2 == 2) {
                        jVar3 = Y0.j.f1978l;
                    } else if (iOrdinal2 != 3) {
                        if (iOrdinal2 != 4) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + r0Var2.b());
                        }
                        jVar3 = Y0.j.f1978l;
                    }
                    Y0.n nVar2 = new Y0.n(size3, iA, 16, jVar3);
                    C0.d dVar = new C0.d(12, false);
                    dVar.f115g = null;
                    dVar.f117i = null;
                    dVar.f116h = nVar2;
                    dVar.f115g = b0.o.c(rVarF.B().k(), oVar2);
                    dVar.f117i = (Integer) nVar.f3357f;
                    return dVar.b();
                } catch (com.google.crypto.tink.shaded.protobuf.C unused2) {
                    throw new GeneralSecurityException("Parsing AesEaxcKey failed");
                }
            case 15:
                X0.o oVar3 = X0.o.f1954a;
                if (!((String) nVar.f3353a).equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesGcmParameters.parseParameters");
                }
                try {
                    C0449x c0449xD = C0449x.D((AbstractC0280i) nVar.f3355c, C0286o.a());
                    if (c0449xD.B() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    Y0.j jVar4 = Y0.j.f1982p;
                    int size4 = c0449xD.A().size();
                    if (size4 != 16 && size4 != 24 && size4 != 32) {
                        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(size4)));
                    }
                    r0 r0Var3 = (r0) nVar.e;
                    int iOrdinal3 = r0Var3.ordinal();
                    if (iOrdinal3 == 1) {
                        jVar4 = Y0.j.f1980n;
                    } else if (iOrdinal3 == 2) {
                        jVar4 = Y0.j.f1981o;
                    } else if (iOrdinal3 != 3) {
                        if (iOrdinal3 != 4) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + r0Var3.b());
                        }
                        jVar4 = Y0.j.f1981o;
                    }
                    Y0.q qVar = new Y0.q(size4, 12, 16, jVar4);
                    C0.d dVar2 = new C0.d(13, false);
                    dVar2.f115g = null;
                    dVar2.f117i = null;
                    dVar2.f116h = qVar;
                    dVar2.f115g = b0.o.c(c0449xD.A().k(), oVar3);
                    dVar2.f117i = (Integer) nVar.f3357f;
                    return dVar2.d();
                } catch (com.google.crypto.tink.shaded.protobuf.C unused3) {
                    throw new GeneralSecurityException("Parsing AesGcmKey failed");
                }
            case 16:
                X0.o oVar4 = X0.o.f1954a;
                if (!((String) nVar.f3353a).equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivParameters.parseParameters");
                }
                try {
                    C0423B c0423bD = C0423B.D((AbstractC0280i) nVar.f3355c, C0286o.a());
                    if (c0423bD.B() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    Y0.j jVar5 = Y0.j.f1985s;
                    int size5 = c0423bD.A().size();
                    if (size5 != 16 && size5 != 32) {
                        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(size5)));
                    }
                    r0 r0Var4 = (r0) nVar.e;
                    int iOrdinal4 = r0Var4.ordinal();
                    if (iOrdinal4 == 1) {
                        jVar5 = Y0.j.f1983q;
                    } else if (iOrdinal4 == 2) {
                        jVar5 = Y0.j.f1984r;
                    } else if (iOrdinal4 != 3) {
                        if (iOrdinal4 != 4) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + r0Var4.b());
                        }
                        jVar5 = Y0.j.f1984r;
                    }
                    Y0.t tVar = new Y0.t(size5, jVar5);
                    C0.d dVar3 = new C0.d(14, false);
                    dVar3.f115g = null;
                    dVar3.f117i = null;
                    dVar3.f116h = tVar;
                    dVar3.f115g = b0.o.c(c0423bD.A().k(), oVar4);
                    dVar3.f117i = (Integer) nVar.f3357f;
                    return dVar3.e();
                } catch (com.google.crypto.tink.shaded.protobuf.C unused4) {
                    throw new GeneralSecurityException("Parsing AesGcmSivKey failed");
                }
            case 17:
                X0.o oVar5 = X0.o.f1954a;
                if (!((String) nVar.f3353a).equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
                    throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305Parameters.parseParameters");
                }
                try {
                    j1.J jD = j1.J.D((AbstractC0280i) nVar.f3355c, C0286o.a());
                    if (jD.B() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    r0 r0Var5 = (r0) nVar.e;
                    int iOrdinal5 = r0Var5.ordinal();
                    if (iOrdinal5 == 1) {
                        jVar = Y0.j.f1986t;
                    } else if (iOrdinal5 == 2) {
                        jVar = Y0.j.f1987u;
                    } else if (iOrdinal5 == 3) {
                        jVar = Y0.j.f1988v;
                    } else {
                        if (iOrdinal5 != 4) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + r0Var5.b());
                        }
                        jVar = Y0.j.f1987u;
                    }
                    return Y0.v.b(jVar, b0.o.c(jD.A().k(), oVar5), (Integer) nVar.f3357f);
                } catch (com.google.crypto.tink.shaded.protobuf.C unused5) {
                    throw new GeneralSecurityException("Parsing ChaCha20Poly1305Key failed");
                }
            case 18:
                return f(nVar);
            case 19:
                return g(nVar);
            case 20:
            default:
                X0.o oVar6 = X0.o.f1954a;
                if (!((String) nVar.f3353a).equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseKey");
                }
                try {
                    j1.Q qG = j1.Q.G((AbstractC0280i) nVar.f3355c, C0286o.a());
                    if (qG.E() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    I1.C c4 = new I1.C();
                    c4.f512f = null;
                    c4.f513g = null;
                    c4.f514h = null;
                    c4.f515i = f1.d.f3408o;
                    c4.f512f = Integer.valueOf(qG.C().size());
                    c4.f513g = Integer.valueOf(qG.D().C());
                    c4.f514h = f1.l.a(qG.D().B());
                    c4.f515i = f1.l.b((r0) nVar.e);
                    f1.k kVarC = c4.c();
                    C0.d dVar4 = new C0.d(25, false);
                    dVar4.f115g = null;
                    dVar4.f117i = null;
                    dVar4.f116h = kVarC;
                    dVar4.f115g = b0.o.c(qG.C().k(), oVar6);
                    dVar4.f117i = (Integer) nVar.f3357f;
                    return dVar4.k();
                } catch (com.google.crypto.tink.shaded.protobuf.C | IllegalArgumentException unused6) {
                    throw new GeneralSecurityException("Parsing HmacKey failed");
                }
            case 21:
                return h(nVar);
        }
    }

    @Override // W0.a
    public Object m(W0.h hVar) {
        switch (this.f63f) {
            case 3:
                return 403;
            default:
                return -1;
        }
    }
}
