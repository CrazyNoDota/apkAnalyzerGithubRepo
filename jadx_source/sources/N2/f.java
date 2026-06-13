package N2;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f1243a;

    static {
        try {
            Iterator it = Arrays.asList(new J2.b()).iterator();
            A2.i.e(it, "<this>");
            f1243a = G2.c.N(new G2.a(new G2.e(it)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
