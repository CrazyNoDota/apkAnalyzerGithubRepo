package Y0;

import B.C0002c;
import e1.C0312a;
import e1.C0313b;
import j1.O;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e1.j f1997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e1.i f1998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0313b f1999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0312a f2000d;

    static {
        l1.a aVarB = e1.s.b("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        f1997a = new e1.j(k.class);
        f1998b = new e1.i(aVarB);
        f1999c = new C0313b(f.class);
        f2000d = new C0312a(aVarB, new C0002c(13));
    }

    public static j a(O o3) throws GeneralSecurityException {
        int iOrdinal = o3.ordinal();
        if (iOrdinal == 1) {
            return j.f1970c;
        }
        if (iOrdinal == 2) {
            return j.f1972f;
        }
        if (iOrdinal == 3) {
            return j.e;
        }
        if (iOrdinal == 4) {
            return j.f1973g;
        }
        if (iOrdinal == 5) {
            return j.f1971d;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + o3.a());
    }
}
