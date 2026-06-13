package p081W0;

import java.util.concurrent.Executor;
import p009C0.RunnableC0104j;
import p024G0.AbstractC0223o;

/* JADX INFO: renamed from: W0.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0809m implements InterfaceC0810n, InterfaceC0801e, InterfaceC0800d, InterfaceC0798b {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f1998f;

    /* JADX INFO: renamed from: g */
    public final Object f1999g;

    /* JADX INFO: renamed from: h */
    public final Executor f2000h;

    /* JADX INFO: renamed from: i */
    public final Object f2001i;

    public C0809m(ExecutorC0811o executorC0811o, InterfaceC0798b interfaceC0798b) {
        this.f1998f = 0;
        this.f1999g = new Object();
        this.f2000h = executorC0811o;
        this.f2001i = interfaceC0798b;
    }

    /* JADX INFO: renamed from: c */
    private final void m1499c(AbstractC0804h abstractC0804h) {
        if (abstractC0804h.mo1493f() || ((C0813q) abstractC0804h).f2007d) {
            return;
        }
        synchronized (this.f1999g) {
            try {
                if (((InterfaceC0800d) this.f2001i) == null) {
                    return;
                }
                ((ExecutorC0811o) this.f2000h).getClass();
                synchronized (this.f1999g) {
                    try {
                        InterfaceC0800d interfaceC0800d = (InterfaceC0800d) this.f2001i;
                        if (interfaceC0800d != null) {
                            Exception excMo1489b = abstractC0804h.mo1489b();
                            AbstractC0223o.m636f(excMo1489b);
                            interfaceC0800d.mo1487d(excMo1489b);
                        }
                    } finally {
                    }
                }
            } finally {
            }
        }
    }

    @Override // p081W0.InterfaceC0810n
    /* JADX INFO: renamed from: a */
    public final void mo1498a(AbstractC0804h abstractC0804h) {
        switch (this.f1998f) {
            case 0:
                if (((C0813q) abstractC0804h).f2007d) {
                    synchronized (this.f1999g) {
                        try {
                            if (((InterfaceC0798b) this.f2001i) != null) {
                                ((ExecutorC0811o) this.f2000h).getClass();
                                synchronized (this.f1999g) {
                                    try {
                                        InterfaceC0798b interfaceC0798b = (InterfaceC0798b) this.f2001i;
                                        if (interfaceC0798b != null) {
                                            interfaceC0798b.mo1486b();
                                        }
                                    } finally {
                                    }
                                    break;
                                }
                            }
                        } finally {
                        }
                    }
                    return;
                }
                return;
            case 1:
                synchronized (this.f1999g) {
                    break;
                }
                this.f2000h.execute(new RunnableC0104j(this, abstractC0804h, 6, false));
                return;
            case 2:
                m1499c(abstractC0804h);
                return;
            case 3:
                if (abstractC0804h.mo1493f()) {
                    synchronized (this.f1999g) {
                        try {
                            if (((InterfaceC0801e) this.f2001i) != null) {
                                this.f2000h.execute(new RunnableC0104j(this, abstractC0804h, 7, false));
                            }
                        } finally {
                        }
                    }
                    return;
                }
                return;
            default:
                this.f2000h.execute(new RunnableC0104j(this, abstractC0804h, 8, false));
                return;
        }
    }

    @Override // p081W0.InterfaceC0798b
    /* JADX INFO: renamed from: b */
    public void mo1486b() {
        ((C0813q) this.f2001i).m1507n();
    }

    @Override // p081W0.InterfaceC0800d
    /* JADX INFO: renamed from: d */
    public void mo1487d(Exception exc) {
        ((C0813q) this.f2001i).m1505l(exc);
    }

    @Override // p081W0.InterfaceC0801e
    /* JADX INFO: renamed from: p */
    public void mo758p(Object obj) {
        ((C0813q) this.f2001i).m1506m(obj);
    }

    public C0809m(ExecutorC0811o executorC0811o, InterfaceC0800d interfaceC0800d) {
        this.f1998f = 2;
        this.f1999g = new Object();
        this.f2000h = executorC0811o;
        this.f2001i = interfaceC0800d;
    }

    public C0809m(Executor executor, InterfaceC0799c interfaceC0799c) {
        this.f1998f = 1;
        this.f1999g = new Object();
        this.f2000h = executor;
        this.f2001i = interfaceC0799c;
    }

    public C0809m(Executor executor, InterfaceC0801e interfaceC0801e) {
        this.f1998f = 3;
        this.f1999g = new Object();
        this.f2000h = executor;
        this.f2001i = interfaceC0801e;
    }

    public C0809m(Executor executor, InterfaceC0803g interfaceC0803g, C0813q c0813q) {
        this.f1998f = 4;
        this.f2000h = executor;
        this.f1999g = interfaceC0803g;
        this.f2001i = c0813q;
    }
}
