package J;

import I2.C0058n;
import java.util.concurrent.CancellationException;
import p2.C0638h;

/* JADX INFO: loaded from: classes.dex */
public final class K extends A2.j implements z2.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final K f785g = new K(2);

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        Q q3 = (Q) obj;
        Throwable cancellationException = (Throwable) obj2;
        A2.i.e(q3, "msg");
        if (cancellationException == null) {
            cancellationException = new CancellationException("DataStore scope was cancelled before updateData could complete");
        }
        q3.f814b.K(new C0058n(cancellationException, false));
        return C0638h.f5170a;
    }
}
