package p081W0;

import p024G0.AbstractC0223o;

/* JADX INFO: renamed from: W0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0805i {

    /* JADX INFO: renamed from: a */
    public final C0813q f1990a = new C0813q();

    /* JADX INFO: renamed from: a */
    public final void m1494a(Exception exc) {
        this.f1990a.m1505l(exc);
    }

    /* JADX INFO: renamed from: b */
    public final void m1495b(Object obj) {
        this.f1990a.m1506m(obj);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m1496c(Exception exc) {
        C0813q c0813q = this.f1990a;
        c0813q.getClass();
        AbstractC0223o.m637g(exc, "Exception must not be null");
        synchronized (c0813q.f2004a) {
            try {
                if (c0813q.f2006c) {
                    return false;
                }
                c0813q.f2006c = true;
                c0813q.f2009f = exc;
                c0813q.f2005b.m576f(c0813q);
                return true;
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1497d(Object obj) {
        C0813q c0813q = this.f1990a;
        synchronized (c0813q.f2004a) {
            try {
                if (c0813q.f2006c) {
                    return;
                }
                c0813q.f2006c = true;
                c0813q.f2008e = obj;
                c0813q.f2005b.m576f(c0813q);
            } finally {
            }
        }
    }
}
