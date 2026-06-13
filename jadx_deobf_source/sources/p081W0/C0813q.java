package p081W0;

import java.io.IOException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import p021F0.C0186u;
import p024G0.AbstractC0223o;
import p041K2.C0460l;

/* JADX INFO: renamed from: W0.q */
/* JADX INFO: loaded from: classes.dex */
public final class C0813q extends AbstractC0804h {

    /* JADX INFO: renamed from: a */
    public final Object f2004a = new Object();

    /* JADX INFO: renamed from: b */
    public final C0186u f2005b = new C0186u();

    /* JADX INFO: renamed from: c */
    public boolean f2006c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f2007d;

    /* JADX INFO: renamed from: e */
    public Object f2008e;

    /* JADX INFO: renamed from: f */
    public Exception f2009f;

    @Override // p081W0.AbstractC0804h
    /* JADX INFO: renamed from: a */
    public final C0813q mo1488a(Executor executor, InterfaceC0801e interfaceC0801e) {
        this.f2005b.m575e(new C0809m(executor, interfaceC0801e));
        m1509p();
        return this;
    }

    @Override // p081W0.AbstractC0804h
    /* JADX INFO: renamed from: b */
    public final Exception mo1489b() {
        Exception exc;
        synchronized (this.f2004a) {
            exc = this.f2009f;
        }
        return exc;
    }

    @Override // p081W0.AbstractC0804h
    /* JADX INFO: renamed from: c */
    public final Object mo1490c() {
        Object obj;
        synchronized (this.f2004a) {
            try {
                if (!this.f2006c) {
                    throw new IllegalStateException("Task is not yet complete");
                }
                if (this.f2007d) {
                    throw new CancellationException("Task is already canceled.");
                }
                Exception exc = this.f2009f;
                if (exc != null) {
                    throw new C0802f(exc);
                }
                obj = this.f2008e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // p081W0.AbstractC0804h
    /* JADX INFO: renamed from: d */
    public final Object mo1491d() {
        Object obj;
        synchronized (this.f2004a) {
            try {
                if (!this.f2006c) {
                    throw new IllegalStateException("Task is not yet complete");
                }
                if (this.f2007d) {
                    throw new CancellationException("Task is already canceled.");
                }
                if (IOException.class.isInstance(this.f2009f)) {
                    throw ((Throwable) IOException.class.cast(this.f2009f));
                }
                Exception exc = this.f2009f;
                if (exc != null) {
                    throw new C0802f(exc);
                }
                obj = this.f2008e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // p081W0.AbstractC0804h
    /* JADX INFO: renamed from: e */
    public final boolean mo1492e() {
        boolean z3;
        synchronized (this.f2004a) {
            z3 = this.f2006c;
        }
        return z3;
    }

    @Override // p081W0.AbstractC0804h
    /* JADX INFO: renamed from: f */
    public final boolean mo1493f() {
        boolean z3;
        synchronized (this.f2004a) {
            try {
                z3 = false;
                if (this.f2006c && !this.f2007d && this.f2009f == null) {
                    z3 = true;
                }
            } finally {
            }
        }
        return z3;
    }

    /* JADX INFO: renamed from: g */
    public final C0813q m1500g(InterfaceC0799c interfaceC0799c) {
        this.f2005b.m575e(new C0809m(AbstractC0806j.f1991a, interfaceC0799c));
        m1509p();
        return this;
    }

    /* JADX INFO: renamed from: h */
    public final C0813q m1501h(Executor executor, InterfaceC0799c interfaceC0799c) {
        this.f2005b.m575e(new C0809m(executor, interfaceC0799c));
        m1509p();
        return this;
    }

    /* JADX INFO: renamed from: i */
    public final C0813q m1502i(Executor executor, InterfaceC0797a interfaceC0797a) {
        C0813q c0813q = new C0813q();
        this.f2005b.m575e(new C0808l(executor, interfaceC0797a, c0813q, 0));
        m1509p();
        return c0813q;
    }

    /* JADX INFO: renamed from: j */
    public final C0813q m1503j(Executor executor, InterfaceC0797a interfaceC0797a) {
        C0813q c0813q = new C0813q();
        this.f2005b.m575e(new C0808l(executor, interfaceC0797a, c0813q, 1));
        m1509p();
        return c0813q;
    }

    /* JADX INFO: renamed from: k */
    public final C0813q m1504k(Executor executor, InterfaceC0803g interfaceC0803g) {
        C0813q c0813q = new C0813q();
        this.f2005b.m575e(new C0809m(executor, interfaceC0803g, c0813q));
        m1509p();
        return c0813q;
    }

    /* JADX INFO: renamed from: l */
    public final void m1505l(Exception exc) {
        AbstractC0223o.m637g(exc, "Exception must not be null");
        synchronized (this.f2004a) {
            m1508o();
            this.f2006c = true;
            this.f2009f = exc;
        }
        this.f2005b.m576f(this);
    }

    /* JADX INFO: renamed from: m */
    public final void m1506m(Object obj) {
        synchronized (this.f2004a) {
            m1508o();
            this.f2006c = true;
            this.f2008e = obj;
        }
        this.f2005b.m576f(this);
    }

    /* JADX INFO: renamed from: n */
    public final void m1507n() {
        synchronized (this.f2004a) {
            try {
                if (this.f2006c) {
                    return;
                }
                this.f2006c = true;
                this.f2007d = true;
                this.f2005b.m576f(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m1508o() {
        if (this.f2006c) {
            int i3 = C0460l.f1057f;
            if (!mo1492e()) {
                throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
            }
            Exception excMo1489b = mo1489b();
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m1509p() {
        synchronized (this.f2004a) {
            try {
                if (this.f2006c) {
                    this.f2005b.m576f(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
