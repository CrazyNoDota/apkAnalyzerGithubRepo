package p004B;

import android.content.Context;
import android.os.Message;
import com.google.crypto.tink.shaded.protobuf.AbstractC1275i;
import com.google.crypto.tink.shaded.protobuf.C1236C;
import com.google.crypto.tink.shaded.protobuf.C1287o;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p003A2.AbstractC0010h;
import p003A2.AbstractC0011i;
import p009C0.C0098d;
import p033I1.AbstractC0312y;
import p033I1.C0271C;
import p033I1.C0273E;
import p037J1.C0437e;
import p040K1.C0446a;
import p040K1.C0447b;
import p040K1.C0448c;
import p045M.C0510k;
import p046M0.AbstractC0511a;
import p051N1.C0549b;
import p051N1.C0551d;
import p074T2.AbstractC0776a;
import p081W0.AbstractC0804h;
import p081W0.InterfaceC0797a;
import p084X0.AbstractC0818b;
import p084X0.C0831o;
import p087Y0.AbstractC0848l;
import p087Y0.C0846j;
import p087Y0.C0847k;
import p087Y0.C0850n;
import p087Y0.C0853q;
import p087Y0.C0856t;
import p087Y0.C0858v;
import p087Y0.C0862z;
import p096b0.C1022o;
import p098b2.InterfaceC1026c;
import p101c1.AbstractC1049d;
import p101c1.C1047b;
import p101c1.C1048c;
import p108e1.C1338n;
import p111f1.AbstractC1351f;
import p111f1.AbstractC1357l;
import p111f1.C1349d;
import p111f1.C1350e;
import p111f1.C1356k;
import p126j1.C1556B;
import p126j1.C1560F;
import p126j1.C1564J;
import p126j1.C1571Q;
import p126j1.C1582b;
import p126j1.C1594h;
import p126j1.C1614r;
import p126j1.C1621u0;
import p126j1.C1625x;
import p126j1.EnumC1615r0;
import p131k2.C1744h;
import p144o0.InterfaceC1907e;
import p149p1.C1940p;
import p149p1.InterfaceC1927c;
import p183z1.C2186g;

/* JADX INFO: renamed from: B.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0050c implements InterfaceC1927c, InterfaceC0797a, InterfaceC1907e, InterfaceC1026c {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f67f;

    public /* synthetic */ C0050c(int i3) {
        this.f67f = i3;
    }

    /* JADX INFO: renamed from: f */
    private final AbstractC0818b m148f(C1338n c1338n) throws GeneralSecurityException {
        C0846j c0846j;
        C0831o c0831o = C0831o.f2047a;
        if (!((String) c1338n.f3502a).equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305Parameters.parseParameters");
        }
        try {
            C1621u0 c1621u0M3514D = C1621u0.m3514D((AbstractC1275i) c1338n.f3504c, C1287o.m2884a());
            if (c1621u0M3514D.m3518B() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            EnumC1615r0 enumC1615r0 = (EnumC1615r0) c1338n.f3506e;
            int iOrdinal = enumC1615r0.ordinal();
            if (iOrdinal == 1) {
                c0846j = C0846j.f2083w;
            } else if (iOrdinal == 2) {
                c0846j = C0846j.f2084x;
            } else if (iOrdinal == 3) {
                c0846j = C0846j.f2085y;
            } else {
                if (iOrdinal != 4) {
                    throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + enumC1615r0.m3506b());
                }
                c0846j = C0846j.f2084x;
            }
            return C0862z.m1557b(c0846j, C1022o.m2209c(c1621u0M3514D.m3517A().m2810k(), c0831o), (Integer) c1338n.f3507f);
        } catch (C1236C unused) {
            throw new GeneralSecurityException("Parsing XChaCha20Poly1305Key failed");
        }
    }

    /* JADX INFO: renamed from: g */
    private final AbstractC0818b m149g(C1338n c1338n) throws GeneralSecurityException {
        C0831o c0831o = C0831o.f2047a;
        if (!((String) c1338n.f3502a).equals("type.googleapis.com/google.crypto.tink.AesSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesSivParameters.parseParameters");
        }
        try {
            C1560F c1560fM3336D = C1560F.m3336D((AbstractC1275i) c1338n.f3504c, C1287o.m2884a());
            if (c1560fM3336D.m3340B() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            int size = c1560fM3336D.m3339A().size();
            if (size != 32 && size != 48 && size != 64) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 32-byte, 48-byte and 64-byte AES-SIV keys are supported", Integer.valueOf(size)));
            }
            EnumC1615r0 enumC1615r0 = (EnumC1615r0) c1338n.f3506e;
            Map map = AbstractC1049d.f2932e;
            if (!map.containsKey(enumC1615r0)) {
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + enumC1615r0.m3506b());
            }
            C1047b c1047b = (C1047b) map.get(enumC1615r0);
            if (c1047b == null) {
                throw new GeneralSecurityException("Variant is not set");
            }
            C1048c c1048c = new C1048c(size, c1047b);
            C0098d c0098d = new C0098d(20, false);
            c0098d.f124g = null;
            c0098d.f126i = null;
            c0098d.f125h = c1048c;
            c0098d.f124g = C1022o.m2209c(c1560fM3336D.m3339A().m2810k(), c0831o);
            c0098d.f126i = (Integer) c1338n.f3507f;
            return c0098d.m431g();
        } catch (C1236C unused) {
            throw new GeneralSecurityException("Parsing AesSivKey failed");
        }
    }

    /* JADX INFO: renamed from: h */
    private final AbstractC0818b m150h(C1338n c1338n) throws GeneralSecurityException {
        C0831o c0831o = C0831o.f2047a;
        if (!((String) c1338n.f3502a).equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCmacParameters.parseParameters");
        }
        try {
            C1582b c1582bM3392F = C1582b.m3392F((AbstractC1275i) c1338n.f3504c, C1287o.m2884a());
            if (c1582bM3392F.m3397D() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            C0098d c0098d = new C0098d(24, false);
            c0098d.f125h = null;
            c0098d.f124g = null;
            c0098d.f126i = C1349d.f3552f;
            c0098d.m422O(c1582bM3392F.m3395B().size());
            int iM3415A = c1582bM3392F.m3396C().m3415A();
            if (iM3415A < 10 || 16 < iM3415A) {
                throw new GeneralSecurityException(AbstractC0010h.m15j("Invalid tag size for AesCmacParameters: ", iM3415A));
            }
            c0098d.f124g = Integer.valueOf(iM3415A);
            c0098d.f126i = AbstractC1351f.m3036a((EnumC1615r0) c1338n.f3506e);
            C1350e c1350eM433j = c0098d.m433j();
            C0098d c0098d2 = new C0098d(23, false);
            c0098d2.f124g = null;
            c0098d2.f126i = null;
            c0098d2.f125h = c1350eM433j;
            c0098d2.f124g = C1022o.m2209c(c1582bM3392F.m3395B().m2810k(), c0831o);
            c0098d2.f126i = (Integer) c1338n.f3507f;
            return c0098d2.m432i();
        } catch (C1236C | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing AesCmacKey failed");
        }
    }

    /* JADX INFO: renamed from: a */
    public C0098d m151a(Context context, C2186g c2186g) {
        switch (this.f67f) {
            case 10:
                return new C0098d(context, c2186g);
            default:
                return new C0551d(context, c2186g);
        }
    }

    @Override // p144o0.InterfaceC1907e
    public Object apply(Object obj) {
        C0437e c0437e = (C0437e) obj;
        C1744h c1744h = AbstractC0312y.f690a;
        c1744h.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            c1744h.m3661u(c0437e, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // p098b2.InterfaceC1026c
    /* JADX INFO: renamed from: b */
    public void mo152b(Object obj, C2186g c2186g) {
        List listM1428X;
        List listM1428X2;
        switch (this.f67f) {
            case 28:
                AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj2 = ((List) obj).get(0);
                AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.os.Message");
                try {
                    ((Message) obj2).sendToTarget();
                    listM1428X = AbstractC0511a.m1037v(null);
                    break;
                } catch (Throwable th) {
                    listM1428X = AbstractC0776a.m1428X(th);
                }
                c2186g.mo747f(listM1428X);
                return;
            default:
                AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj3 = ((List) obj).get(0);
                AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type java.security.cert.Certificate");
                try {
                    try {
                        listM1428X2 = AbstractC0511a.m1037v(((Certificate) obj3).getEncoded());
                    } catch (CertificateEncodingException e) {
                        throw new RuntimeException(e);
                    }
                } catch (Throwable th2) {
                    listM1428X2 = AbstractC0776a.m1428X(th2);
                }
                c2186g.mo747f(listM1428X2);
                return;
        }
    }

    /* JADX INFO: renamed from: c */
    public C2186g m153c(Context context) {
        switch (this.f67f) {
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                return new C2186g(context, 15);
            default:
                return new C0549b(context, 15);
        }
    }

    @Override // p149p1.InterfaceC1927c
    /* JADX INFO: renamed from: d */
    public Object mo154d(C1338n c1338n) {
        switch (this.f67f) {
            case 2:
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(c1338n);
            case 5:
                return FirebaseMessagingRegistrar.lambda$getComponents$0(c1338n);
            default:
                Set setMo3011b = c1338n.mo3011b(C1940p.m3806a(C0446a.class));
                C0448c c0448c = C0448c.f1013h;
                if (c0448c == null) {
                    synchronized (C0448c.class) {
                        try {
                            c0448c = C0448c.f1013h;
                            if (c0448c == null) {
                                c0448c = new C0448c(0);
                                C0448c.f1013h = c0448c;
                            }
                        } finally {
                        }
                        break;
                    }
                }
                return new C0447b(setMo3011b, c0448c);
        }
    }

    /* JADX INFO: renamed from: e */
    public AbstractC0818b m155e(C1338n c1338n) throws GeneralSecurityException {
        C0846j c0846j;
        switch (this.f67f) {
            case 13:
                C0831o c0831o = C0831o.f2047a;
                if (!((String) c1338n.f3502a).equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
                }
                try {
                    C1594h c1594hM3437F = C1594h.m3437F((AbstractC1275i) c1338n.f3504c, C1287o.m2884a());
                    if (c1594hM3437F.m3442D() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    C0273E c0273e = new C0273E();
                    c0273e.f553g = null;
                    c0273e.f554h = null;
                    c0273e.f555i = null;
                    c0273e.f556j = null;
                    C0846j c0846j2 = C0846j.f2070j;
                    c0273e.f557k = c0846j2;
                    int size = c1594hM3437F.m3440B().m3464C().size();
                    if (size != 16 && size != 24 && size != 32) {
                        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(size)));
                    }
                    c0273e.f553g = Integer.valueOf(size);
                    int size2 = c1594hM3437F.m3441C().m3365C().size();
                    if (size2 < 16) {
                        throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; HMAC key must be at least 16 bytes", Integer.valueOf(size2)));
                    }
                    c0273e.f554h = Integer.valueOf(size2);
                    int iM3380C = c1594hM3437F.m3441C().m3366D().m3380C();
                    if (iM3380C < 10) {
                        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(iM3380C)));
                    }
                    c0273e.f555i = Integer.valueOf(iM3380C);
                    c0273e.f556j = AbstractC0848l.m1555a(c1594hM3437F.m3441C().m3366D().m3379B());
                    EnumC1615r0 enumC1615r0 = (EnumC1615r0) c1338n.f3506e;
                    int iOrdinal = enumC1615r0.ordinal();
                    if (iOrdinal == 1) {
                        c0846j2 = C0846j.f2068h;
                    } else if (iOrdinal == 2) {
                        c0846j2 = C0846j.f2069i;
                    } else if (iOrdinal != 3) {
                        if (iOrdinal != 4) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + enumC1615r0.m3506b());
                        }
                        c0846j2 = C0846j.f2069i;
                    }
                    c0273e.f557k = c0846j2;
                    C0847k c0847kM704b = c0273e.m704b();
                    C0271C c0271c = new C0271C();
                    c0271c.f547g = null;
                    c0271c.f548h = null;
                    c0271c.f549i = null;
                    c0271c.f546f = c0847kM704b;
                    c0271c.f547g = C1022o.m2209c(c1594hM3437F.m3440B().m3464C().m2810k(), c0831o);
                    c0271c.f548h = C1022o.m2209c(c1594hM3437F.m3441C().m3365C().m2810k(), c0831o);
                    c0271c.f549i = (Integer) c1338n.f3507f;
                    return c0271c.m686a();
                } catch (C1236C unused) {
                    throw new GeneralSecurityException("Parsing AesCtrHmacAeadKey failed");
                }
            case 14:
                C0831o c0831o2 = C0831o.f2047a;
                if (!((String) c1338n.f3502a).equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesEaxParameters.parseParameters");
                }
                try {
                    C1614r c1614rM3499F = C1614r.m3499F((AbstractC1275i) c1338n.f3504c, C1287o.m2884a());
                    if (c1614rM3499F.m3504D() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    C0846j c0846j3 = C0846j.f2073m;
                    int size3 = c1614rM3499F.m3502B().size();
                    if (size3 != 16 && size3 != 24 && size3 != 32) {
                        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(size3)));
                    }
                    int iM3522A = c1614rM3499F.m3503C().m3522A();
                    if (iM3522A != 12 && iM3522A != 16) {
                        throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", Integer.valueOf(iM3522A)));
                    }
                    EnumC1615r0 enumC1615r02 = (EnumC1615r0) c1338n.f3506e;
                    int iOrdinal2 = enumC1615r02.ordinal();
                    if (iOrdinal2 == 1) {
                        c0846j3 = C0846j.f2071k;
                    } else if (iOrdinal2 == 2) {
                        c0846j3 = C0846j.f2072l;
                    } else if (iOrdinal2 != 3) {
                        if (iOrdinal2 != 4) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + enumC1615r02.m3506b());
                        }
                        c0846j3 = C0846j.f2072l;
                    }
                    C0850n c0850n = new C0850n(size3, iM3522A, 16, c0846j3);
                    C0098d c0098d = new C0098d(12, false);
                    c0098d.f124g = null;
                    c0098d.f126i = null;
                    c0098d.f125h = c0850n;
                    c0098d.f124g = C1022o.m2209c(c1614rM3499F.m3502B().m2810k(), c0831o2);
                    c0098d.f126i = (Integer) c1338n.f3507f;
                    return c0098d.m427b();
                } catch (C1236C unused2) {
                    throw new GeneralSecurityException("Parsing AesEaxcKey failed");
                }
            case 15:
                C0831o c0831o3 = C0831o.f2047a;
                if (!((String) c1338n.f3502a).equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesGcmParameters.parseParameters");
                }
                try {
                    C1625x c1625xM3526D = C1625x.m3526D((AbstractC1275i) c1338n.f3504c, C1287o.m2884a());
                    if (c1625xM3526D.m3530B() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    C0846j c0846j4 = C0846j.f2076p;
                    int size4 = c1625xM3526D.m3529A().size();
                    if (size4 != 16 && size4 != 24 && size4 != 32) {
                        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(size4)));
                    }
                    EnumC1615r0 enumC1615r03 = (EnumC1615r0) c1338n.f3506e;
                    int iOrdinal3 = enumC1615r03.ordinal();
                    if (iOrdinal3 == 1) {
                        c0846j4 = C0846j.f2074n;
                    } else if (iOrdinal3 == 2) {
                        c0846j4 = C0846j.f2075o;
                    } else if (iOrdinal3 != 3) {
                        if (iOrdinal3 != 4) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + enumC1615r03.m3506b());
                        }
                        c0846j4 = C0846j.f2075o;
                    }
                    C0853q c0853q = new C0853q(size4, 12, 16, c0846j4);
                    C0098d c0098d2 = new C0098d(13, false);
                    c0098d2.f124g = null;
                    c0098d2.f126i = null;
                    c0098d2.f125h = c0853q;
                    c0098d2.f124g = C1022o.m2209c(c1625xM3526D.m3529A().m2810k(), c0831o3);
                    c0098d2.f126i = (Integer) c1338n.f3507f;
                    return c0098d2.m429d();
                } catch (C1236C unused3) {
                    throw new GeneralSecurityException("Parsing AesGcmKey failed");
                }
            case 16:
                C0831o c0831o4 = C0831o.f2047a;
                if (!((String) c1338n.f3502a).equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivParameters.parseParameters");
                }
                try {
                    C1556B c1556bM3326D = C1556B.m3326D((AbstractC1275i) c1338n.f3504c, C1287o.m2884a());
                    if (c1556bM3326D.m3330B() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    C0846j c0846j5 = C0846j.f2079s;
                    int size5 = c1556bM3326D.m3329A().size();
                    if (size5 != 16 && size5 != 32) {
                        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(size5)));
                    }
                    EnumC1615r0 enumC1615r04 = (EnumC1615r0) c1338n.f3506e;
                    int iOrdinal4 = enumC1615r04.ordinal();
                    if (iOrdinal4 == 1) {
                        c0846j5 = C0846j.f2077q;
                    } else if (iOrdinal4 == 2) {
                        c0846j5 = C0846j.f2078r;
                    } else if (iOrdinal4 != 3) {
                        if (iOrdinal4 != 4) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + enumC1615r04.m3506b());
                        }
                        c0846j5 = C0846j.f2078r;
                    }
                    C0856t c0856t = new C0856t(size5, c0846j5);
                    C0098d c0098d3 = new C0098d(14, false);
                    c0098d3.f124g = null;
                    c0098d3.f126i = null;
                    c0098d3.f125h = c0856t;
                    c0098d3.f124g = C1022o.m2209c(c1556bM3326D.m3329A().m2810k(), c0831o4);
                    c0098d3.f126i = (Integer) c1338n.f3507f;
                    return c0098d3.m430e();
                } catch (C1236C unused4) {
                    throw new GeneralSecurityException("Parsing AesGcmSivKey failed");
                }
            case 17:
                C0831o c0831o5 = C0831o.f2047a;
                if (!((String) c1338n.f3502a).equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
                    throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305Parameters.parseParameters");
                }
                try {
                    C1564J c1564jM3346D = C1564J.m3346D((AbstractC1275i) c1338n.f3504c, C1287o.m2884a());
                    if (c1564jM3346D.m3350B() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    EnumC1615r0 enumC1615r05 = (EnumC1615r0) c1338n.f3506e;
                    int iOrdinal5 = enumC1615r05.ordinal();
                    if (iOrdinal5 == 1) {
                        c0846j = C0846j.f2080t;
                    } else if (iOrdinal5 == 2) {
                        c0846j = C0846j.f2081u;
                    } else if (iOrdinal5 == 3) {
                        c0846j = C0846j.f2082v;
                    } else {
                        if (iOrdinal5 != 4) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + enumC1615r05.m3506b());
                        }
                        c0846j = C0846j.f2081u;
                    }
                    return C0858v.m1556b(c0846j, C1022o.m2209c(c1564jM3346D.m3349A().m2810k(), c0831o5), (Integer) c1338n.f3507f);
                } catch (C1236C unused5) {
                    throw new GeneralSecurityException("Parsing ChaCha20Poly1305Key failed");
                }
            case 18:
                return m148f(c1338n);
            case 19:
                return m149g(c1338n);
            case 20:
            default:
                C0831o c0831o6 = C0831o.f2047a;
                if (!((String) c1338n.f3502a).equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseKey");
                }
                try {
                    C1571Q c1571qM3362G = C1571Q.m3362G((AbstractC1275i) c1338n.f3504c, C1287o.m2884a());
                    if (c1571qM3362G.m3367E() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    C0271C c0271c2 = new C0271C();
                    c0271c2.f546f = null;
                    c0271c2.f547g = null;
                    c0271c2.f548h = null;
                    c0271c2.f549i = C1349d.f3561o;
                    c0271c2.f546f = Integer.valueOf(c1571qM3362G.m3365C().size());
                    c0271c2.f547g = Integer.valueOf(c1571qM3362G.m3366D().m3380C());
                    c0271c2.f548h = AbstractC1357l.m3038a(c1571qM3362G.m3366D().m3379B());
                    c0271c2.f549i = AbstractC1357l.m3039b((EnumC1615r0) c1338n.f3506e);
                    C1356k c1356kM688c = c0271c2.m688c();
                    C0098d c0098d4 = new C0098d(25, false);
                    c0098d4.f124g = null;
                    c0098d4.f126i = null;
                    c0098d4.f125h = c1356kM688c;
                    c0098d4.f124g = C1022o.m2209c(c1571qM3362G.m3365C().m2810k(), c0831o6);
                    c0098d4.f126i = (Integer) c1338n.f3507f;
                    return c0098d4.m434k();
                } catch (C1236C | IllegalArgumentException unused6) {
                    throw new GeneralSecurityException("Parsing HmacKey failed");
                }
            case 21:
                return m150h(c1338n);
        }
    }

    @Override // p081W0.InterfaceC0797a
    /* JADX INFO: renamed from: m */
    public Object mo156m(AbstractC0804h abstractC0804h) {
        switch (this.f67f) {
            case 3:
                return 403;
            default:
                return -1;
        }
    }
}
