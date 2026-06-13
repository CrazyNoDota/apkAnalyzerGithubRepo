package f1;

import B.C0002c;
import e1.C0312a;
import e1.C0313b;
import e1.s;
import j1.O;
import j1.r0;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e1.j f3424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e1.i f3425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0313b f3426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0312a f3427d;

    static {
        l1.a aVarB = s.b("type.googleapis.com/google.crypto.tink.HmacKey");
        f3424a = new e1.j(k.class);
        f3425b = new e1.i(aVarB);
        f3426c = new C0313b(j.class);
        f3427d = new C0312a(aVarB, new C0002c(23));
    }

    public static d a(O o3) throws GeneralSecurityException {
        int iOrdinal = o3.ordinal();
        if (iOrdinal == 1) {
            return d.f3400g;
        }
        if (iOrdinal == 2) {
            return d.f3403j;
        }
        if (iOrdinal == 3) {
            return d.f3402i;
        }
        if (iOrdinal == 4) {
            return d.f3404k;
        }
        if (iOrdinal == 5) {
            return d.f3401h;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + o3.a());
    }

    public static d b(r0 r0Var) throws GeneralSecurityException {
        int iOrdinal = r0Var.ordinal();
        if (iOrdinal == 1) {
            return d.f3405l;
        }
        if (iOrdinal == 2) {
            return d.f3407n;
        }
        if (iOrdinal == 3) {
            return d.f3408o;
        }
        if (iOrdinal == 4) {
            return d.f3406m;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + r0Var.b());
    }
}
