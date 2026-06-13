package p111f1;

import java.security.GeneralSecurityException;
import p004B.C0050c;
import p108e1.AbstractC1343s;
import p108e1.C1325a;
import p108e1.C1326b;
import p108e1.C1333i;
import p108e1.C1334j;
import p126j1.EnumC1569O;
import p126j1.EnumC1615r0;
import p133l1.C1767a;

/* JADX INFO: renamed from: f1.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1357l {

    /* JADX INFO: renamed from: a */
    public static final C1334j f3578a;

    /* JADX INFO: renamed from: b */
    public static final C1333i f3579b;

    /* JADX INFO: renamed from: c */
    public static final C1326b f3580c;

    /* JADX INFO: renamed from: d */
    public static final C1325a f3581d;

    static {
        C1767a c1767aM3027b = AbstractC1343s.m3027b("type.googleapis.com/google.crypto.tink.HmacKey");
        f3578a = new C1334j(C1356k.class);
        f3579b = new C1333i(c1767aM3027b);
        f3580c = new C1326b(C1355j.class);
        f3581d = new C1325a(c1767aM3027b, new C0050c(23));
    }

    /* JADX INFO: renamed from: a */
    public static C1349d m3038a(EnumC1569O enumC1569O) throws GeneralSecurityException {
        int iOrdinal = enumC1569O.ordinal();
        if (iOrdinal == 1) {
            return C1349d.f3553g;
        }
        if (iOrdinal == 2) {
            return C1349d.f3556j;
        }
        if (iOrdinal == 3) {
            return C1349d.f3555i;
        }
        if (iOrdinal == 4) {
            return C1349d.f3557k;
        }
        if (iOrdinal == 5) {
            return C1349d.f3554h;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + enumC1569O.m3358a());
    }

    /* JADX INFO: renamed from: b */
    public static C1349d m3039b(EnumC1615r0 enumC1615r0) throws GeneralSecurityException {
        int iOrdinal = enumC1615r0.ordinal();
        if (iOrdinal == 1) {
            return C1349d.f3558l;
        }
        if (iOrdinal == 2) {
            return C1349d.f3560n;
        }
        if (iOrdinal == 3) {
            return C1349d.f3561o;
        }
        if (iOrdinal == 4) {
            return C1349d.f3559m;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + enumC1615r0.m3506b());
    }
}
