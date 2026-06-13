package f1;

import B.C0002c;
import e1.C0312a;
import e1.C0313b;
import e1.s;
import j1.r0;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e1.j f3414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e1.i f3415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0313b f3416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0312a f3417d;

    static {
        l1.a aVarB = s.b("type.googleapis.com/google.crypto.tink.AesCmacKey");
        f3414a = new e1.j(e.class);
        f3415b = new e1.i(aVarB);
        f3416c = new C0313b(a.class);
        f3417d = new C0312a(aVarB, new C0002c(21));
    }

    public static d a(r0 r0Var) throws GeneralSecurityException {
        int iOrdinal = r0Var.ordinal();
        if (iOrdinal == 1) {
            return d.f3397c;
        }
        if (iOrdinal == 2) {
            return d.e;
        }
        if (iOrdinal == 3) {
            return d.f3399f;
        }
        if (iOrdinal == 4) {
            return d.f3398d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + r0Var.b());
    }
}
