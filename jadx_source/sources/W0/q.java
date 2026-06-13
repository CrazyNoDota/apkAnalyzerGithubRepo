package W0;

import F0.u;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class q extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1914a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f1915b = new u();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f1917d;
    public Object e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Exception f1918f;

    @Override // W0.h
    public final q a(Executor executor, e eVar) {
        this.f1915b.e(new m(executor, eVar));
        p();
        return this;
    }

    @Override // W0.h
    public final Exception b() {
        Exception exc;
        synchronized (this.f1914a) {
            exc = this.f1918f;
        }
        return exc;
    }

    @Override // W0.h
    public final Object c() {
        Object obj;
        synchronized (this.f1914a) {
            try {
                if (!this.f1916c) {
                    throw new IllegalStateException("Task is not yet complete");
                }
                if (this.f1917d) {
                    throw new CancellationException("Task is already canceled.");
                }
                Exception exc = this.f1918f;
                if (exc != null) {
                    throw new f(exc);
                }
                obj = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // W0.h
    public final Object d() {
        Object obj;
        synchronized (this.f1914a) {
            try {
                if (!this.f1916c) {
                    throw new IllegalStateException("Task is not yet complete");
                }
                if (this.f1917d) {
                    throw new CancellationException("Task is already canceled.");
                }
                if (IOException.class.isInstance(this.f1918f)) {
                    throw ((Throwable) IOException.class.cast(this.f1918f));
                }
                Exception exc = this.f1918f;
                if (exc != null) {
                    throw new f(exc);
                }
                obj = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // W0.h
    public final boolean e() {
        boolean z3;
        synchronized (this.f1914a) {
            z3 = this.f1916c;
        }
        return z3;
    }

    @Override // W0.h
    public final boolean f() {
        boolean z3;
        synchronized (this.f1914a) {
            try {
                z3 = false;
                if (this.f1916c && !this.f1917d && this.f1918f == null) {
                    z3 = true;
                }
            } finally {
            }
        }
        return z3;
    }

    public final q g(c cVar) {
        this.f1915b.e(new m(j.f1901a, cVar));
        p();
        return this;
    }

    public final q h(Executor executor, c cVar) {
        this.f1915b.e(new m(executor, cVar));
        p();
        return this;
    }

    public final q i(Executor executor, a aVar) {
        q qVar = new q();
        this.f1915b.e(new l(executor, aVar, qVar, 0));
        p();
        return qVar;
    }

    public final q j(Executor executor, a aVar) {
        q qVar = new q();
        this.f1915b.e(new l(executor, aVar, qVar, 1));
        p();
        return qVar;
    }

    public final q k(Executor executor, g gVar) {
        q qVar = new q();
        this.f1915b.e(new m(executor, gVar, qVar));
        p();
        return qVar;
    }

    public final void l(Exception exc) {
        G0.o.g(exc, "Exception must not be null");
        synchronized (this.f1914a) {
            o();
            this.f1916c = true;
            this.f1918f = exc;
        }
        this.f1915b.f(this);
    }

    public final void m(Object obj) {
        synchronized (this.f1914a) {
            o();
            this.f1916c = true;
            this.e = obj;
        }
        this.f1915b.f(this);
    }

    public final void n() {
        synchronized (this.f1914a) {
            try {
                if (this.f1916c) {
                    return;
                }
                this.f1916c = true;
                this.f1917d = true;
                this.f1915b.f(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o() {
        if (this.f1916c) {
            int i3 = K2.l.f1011f;
            if (!e()) {
                throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
            }
            Exception excB = b();
        }
    }

    public final void p() {
        synchronized (this.f1914a) {
            try {
                if (this.f1916c) {
                    this.f1915b.f(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
