package W0;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f1900a = new q();

    public final void a(Exception exc) {
        this.f1900a.l(exc);
    }

    public final void b(Object obj) {
        this.f1900a.m(obj);
    }

    public final boolean c(Exception exc) {
        q qVar = this.f1900a;
        qVar.getClass();
        G0.o.g(exc, "Exception must not be null");
        synchronized (qVar.f1914a) {
            try {
                if (qVar.f1916c) {
                    return false;
                }
                qVar.f1916c = true;
                qVar.f1918f = exc;
                qVar.f1915b.f(qVar);
                return true;
            } finally {
            }
        }
    }

    public final void d(Object obj) {
        q qVar = this.f1900a;
        synchronized (qVar.f1914a) {
            try {
                if (qVar.f1916c) {
                    return;
                }
                qVar.f1916c = true;
                qVar.e = obj;
                qVar.f1915b.f(qVar);
            } finally {
            }
        }
    }
}
