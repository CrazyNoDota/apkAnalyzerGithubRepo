package p132l;

import p091a.AbstractC0872a;

/* JADX INFO: renamed from: l.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1763a extends AbstractC0872a {

    /* JADX INFO: renamed from: b */
    public static volatile C1763a f4884b;

    /* JADX INFO: renamed from: a */
    public final C1766d f4885a = new C1766d();

    /* JADX INFO: renamed from: K0 */
    public static C1763a m3665K0() {
        if (f4884b != null) {
            return f4884b;
        }
        synchronized (C1763a.class) {
            try {
                if (f4884b == null) {
                    f4884b = new C1763a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f4884b;
    }
}
