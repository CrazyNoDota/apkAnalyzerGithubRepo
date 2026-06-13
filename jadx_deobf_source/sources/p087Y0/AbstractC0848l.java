package p087Y0;

import java.security.GeneralSecurityException;
import p004B.C0050c;
import p108e1.AbstractC1343s;
import p108e1.C1325a;
import p108e1.C1326b;
import p108e1.C1333i;
import p108e1.C1334j;
import p126j1.EnumC1569O;
import p133l1.C1767a;

/* JADX INFO: renamed from: Y0.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0848l {

    /* JADX INFO: renamed from: a */
    public static final C1334j f2093a;

    /* JADX INFO: renamed from: b */
    public static final C1333i f2094b;

    /* JADX INFO: renamed from: c */
    public static final C1326b f2095c;

    /* JADX INFO: renamed from: d */
    public static final C1325a f2096d;

    static {
        C1767a c1767aM3027b = AbstractC1343s.m3027b("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        f2093a = new C1334j(C0847k.class);
        f2094b = new C1333i(c1767aM3027b);
        f2095c = new C1326b(C0842f.class);
        f2096d = new C1325a(c1767aM3027b, new C0050c(13));
    }

    /* JADX INFO: renamed from: a */
    public static C0846j m1555a(EnumC1569O enumC1569O) throws GeneralSecurityException {
        int iOrdinal = enumC1569O.ordinal();
        if (iOrdinal == 1) {
            return C0846j.f2063c;
        }
        if (iOrdinal == 2) {
            return C0846j.f2066f;
        }
        if (iOrdinal == 3) {
            return C0846j.f2065e;
        }
        if (iOrdinal == 4) {
            return C0846j.f2067g;
        }
        if (iOrdinal == 5) {
            return C0846j.f2064d;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + enumC1569O.m3358a());
    }
}
