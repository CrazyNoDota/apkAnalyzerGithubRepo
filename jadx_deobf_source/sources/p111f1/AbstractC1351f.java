package p111f1;

import java.security.GeneralSecurityException;
import p004B.C0050c;
import p108e1.AbstractC1343s;
import p108e1.C1325a;
import p108e1.C1326b;
import p108e1.C1333i;
import p108e1.C1334j;
import p126j1.EnumC1615r0;
import p133l1.C1767a;

/* JADX INFO: renamed from: f1.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1351f {

    /* JADX INFO: renamed from: a */
    public static final C1334j f3567a;

    /* JADX INFO: renamed from: b */
    public static final C1333i f3568b;

    /* JADX INFO: renamed from: c */
    public static final C1326b f3569c;

    /* JADX INFO: renamed from: d */
    public static final C1325a f3570d;

    static {
        C1767a c1767aM3027b = AbstractC1343s.m3027b("type.googleapis.com/google.crypto.tink.AesCmacKey");
        f3567a = new C1334j(C1350e.class);
        f3568b = new C1333i(c1767aM3027b);
        f3569c = new C1326b(C1346a.class);
        f3570d = new C1325a(c1767aM3027b, new C0050c(21));
    }

    /* JADX INFO: renamed from: a */
    public static C1349d m3036a(EnumC1615r0 enumC1615r0) throws GeneralSecurityException {
        int iOrdinal = enumC1615r0.ordinal();
        if (iOrdinal == 1) {
            return C1349d.f3549c;
        }
        if (iOrdinal == 2) {
            return C1349d.f3551e;
        }
        if (iOrdinal == 3) {
            return C1349d.f3552f;
        }
        if (iOrdinal == 4) {
            return C1349d.f3550d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + enumC1615r0.m3506b());
    }
}
