package p147p;

import p091a.AbstractC0872a;

/* JADX INFO: renamed from: p.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1918e extends AbstractC0872a {
    @Override // p091a.AbstractC0872a
    /* JADX INFO: renamed from: b */
    public final boolean mo1691b(AbstractFutureC1920g abstractFutureC1920g, C1916c c1916c) {
        C1916c c1916c2 = C1916c.f5328b;
        synchronized (abstractFutureC1920g) {
            try {
                if (abstractFutureC1920g.f5343g != c1916c) {
                    return false;
                }
                abstractFutureC1920g.f5343g = c1916c2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p091a.AbstractC0872a
    /* JADX INFO: renamed from: c */
    public final boolean mo1692c(AbstractFutureC1920g abstractFutureC1920g, Object obj, Object obj2) {
        synchronized (abstractFutureC1920g) {
            try {
                if (abstractFutureC1920g.f5342f != obj) {
                    return false;
                }
                abstractFutureC1920g.f5342f = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p091a.AbstractC0872a
    /* JADX INFO: renamed from: d */
    public final boolean mo1693d(AbstractFutureC1920g abstractFutureC1920g, C1919f c1919f, C1919f c1919f2) {
        synchronized (abstractFutureC1920g) {
            try {
                if (abstractFutureC1920g.f5344h != c1919f) {
                    return false;
                }
                abstractFutureC1920g.f5344h = c1919f2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p091a.AbstractC0872a
    /* JADX INFO: renamed from: n0 */
    public final void mo1694n0(C1919f c1919f, C1919f c1919f2) {
        c1919f.f5337b = c1919f2;
    }

    @Override // p091a.AbstractC0872a
    /* JADX INFO: renamed from: o0 */
    public final void mo1695o0(C1919f c1919f, Thread thread) {
        c1919f.f5336a = thread;
    }
}
