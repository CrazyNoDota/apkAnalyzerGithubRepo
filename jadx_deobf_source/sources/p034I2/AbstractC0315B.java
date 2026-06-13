package p034I2;

import java.util.concurrent.CancellationException;
import p003A2.AbstractC0011i;
import p046M0.AbstractC0511a;
import p052N2.AbstractC0553a;
import p052N2.C0560h;
import p059P2.AbstractC0616k;
import p059P2.AbstractRunnableC0613h;
import p059P2.C0614i;
import p074T2.AbstractC0776a;
import p150p2.AbstractC1946e;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p157r2.InterfaceC2047i;
import p164t2.AbstractC2081b;

/* JADX INFO: renamed from: I2.B */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0315B extends AbstractRunnableC0613h {

    /* JADX INFO: renamed from: h */
    public int f695h;

    public AbstractC0315B(int i3) {
        super(0L, AbstractC0616k.f1436g);
        this.f695h = i3;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo771b(Object obj, CancellationException cancellationException);

    /* JADX INFO: renamed from: c */
    public abstract InterfaceC2042d mo772c();

    /* JADX INFO: renamed from: d */
    public Throwable mo773d(Object obj) {
        C0365n c0365n = obj instanceof C0365n ? (C0365n) obj : null;
        if (c0365n != null) {
            return c0365n.f756a;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final void m775i(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            AbstractC0511a.m1023a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        AbstractC0011i.m23b(th);
        AbstractC0374w.m872d(new C0373v("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th), mo772c().mo809h());
    }

    /* JADX INFO: renamed from: j */
    public abstract Object mo776j();

    @Override // java.lang.Runnable
    public final void run() {
        Object objM1445l = C1949h.f5410a;
        C0614i c0614i = this.f1427g;
        try {
            InterfaceC2042d interfaceC2042dMo772c = mo772c();
            AbstractC0011i.m24c(interfaceC2042dMo772c, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            C0560h c0560h = (C0560h) interfaceC2042dMo772c;
            AbstractC2081b abstractC2081b = c0560h.f1298j;
            Object obj = c0560h.f1300l;
            InterfaceC2047i interfaceC2047iMo809h = abstractC2081b.mo809h();
            Object objM1092m = AbstractC0553a.m1092m(interfaceC2047iMo809h, obj);
            C0360k0 c0360k0M881m = objM1092m != AbstractC0553a.f1288f ? AbstractC0374w.m881m(abstractC2081b, interfaceC2047iMo809h, objM1092m) : null;
            try {
                InterfaceC2047i interfaceC2047iMo809h2 = abstractC2081b.mo809h();
                Object objMo776j = mo776j();
                Throwable thMo773d = mo773d(objMo776j);
                InterfaceC0330Q interfaceC0330Q = (thMo773d == null && AbstractC0374w.m874f(this.f695h)) ? (InterfaceC0330Q) interfaceC2047iMo809h2.mo832n(C0371t.f767g) : null;
                if (interfaceC0330Q != null && !interfaceC0330Q.mo791b()) {
                    CancellationException cancellationExceptionM815A = ((C0340a0) interfaceC0330Q).m815A();
                    mo771b(objMo776j, cancellationExceptionM815A);
                    abstractC2081b.mo811m(AbstractC0776a.m1445l(cancellationExceptionM815A));
                } else if (thMo773d != null) {
                    abstractC2081b.mo811m(AbstractC0776a.m1445l(thMo773d));
                } else {
                    abstractC2081b.mo811m(mo774e(objMo776j));
                }
                if (c0360k0M881m == null || c0360k0M881m.m864X()) {
                    AbstractC0553a.m1086g(interfaceC2047iMo809h, objM1092m);
                }
                try {
                    c0614i.getClass();
                } catch (Throwable th) {
                    objM1445l = AbstractC0776a.m1445l(th);
                }
                m775i(null, AbstractC1946e.m3807a(objM1445l));
            } catch (Throwable th2) {
                if (c0360k0M881m == null || c0360k0M881m.m864X()) {
                    AbstractC0553a.m1086g(interfaceC2047iMo809h, objM1092m);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                c0614i.getClass();
            } catch (Throwable th4) {
                objM1445l = AbstractC0776a.m1445l(th4);
            }
            m775i(th3, AbstractC1946e.m3807a(objM1445l));
        }
    }

    /* JADX INFO: renamed from: e */
    public Object mo774e(Object obj) {
        return obj;
    }
}
