package p052N2;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p034I2.AbstractC0315B;
import p034I2.AbstractC0322I;
import p034I2.AbstractC0356i0;
import p034I2.AbstractC0370s;
import p034I2.AbstractC0374w;
import p034I2.C0365n;
import p034I2.C0366o;
import p150p2.AbstractC1946e;
import p154q2.C1986b;
import p157r2.InterfaceC2042d;
import p157r2.InterfaceC2047i;
import p164t2.AbstractC2081b;
import p164t2.InterfaceC2082c;

/* JADX INFO: renamed from: N2.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0560h extends AbstractC0315B implements InterfaceC2082c, InterfaceC2042d {

    /* JADX INFO: renamed from: m */
    public static final AtomicReferenceFieldUpdater f1296m = AtomicReferenceFieldUpdater.newUpdater(C0560h.class, Object.class, "_reusableCancellableContinuation");
    private volatile Object _reusableCancellableContinuation;

    /* JADX INFO: renamed from: i */
    public final AbstractC0370s f1297i;

    /* JADX INFO: renamed from: j */
    public final AbstractC2081b f1298j;

    /* JADX INFO: renamed from: k */
    public Object f1299k;

    /* JADX INFO: renamed from: l */
    public final Object f1300l;

    public C0560h(AbstractC0370s abstractC0370s, AbstractC2081b abstractC2081b) {
        super(-1);
        this.f1297i = abstractC0370s;
        this.f1298j = abstractC2081b;
        this.f1299k = AbstractC0553a.f1285c;
        this.f1300l = AbstractC0553a.m1091l(abstractC2081b.mo809h());
    }

    @Override // p034I2.AbstractC0315B
    /* JADX INFO: renamed from: b */
    public final void mo771b(Object obj, CancellationException cancellationException) {
        if (obj instanceof C0366o) {
            ((C0366o) obj).f758b.mo32j(cancellationException);
        }
    }

    @Override // p164t2.InterfaceC2082c
    /* JADX INFO: renamed from: g */
    public final InterfaceC2082c mo851g() {
        AbstractC2081b abstractC2081b = this.f1298j;
        if (abstractC2081b != null) {
            return abstractC2081b;
        }
        return null;
    }

    @Override // p157r2.InterfaceC2042d
    /* JADX INFO: renamed from: h */
    public final InterfaceC2047i mo809h() {
        return this.f1298j.mo809h();
    }

    @Override // p034I2.AbstractC0315B
    /* JADX INFO: renamed from: j */
    public final Object mo776j() {
        Object obj = this.f1299k;
        this.f1299k = AbstractC0553a.f1285c;
        return obj;
    }

    @Override // p157r2.InterfaceC2042d
    /* JADX INFO: renamed from: m */
    public final void mo811m(Object obj) {
        AbstractC2081b abstractC2081b = this.f1298j;
        InterfaceC2047i interfaceC2047iMo809h = abstractC2081b.mo809h();
        Throwable thM3807a = AbstractC1946e.m3807a(obj);
        Object c0365n = thM3807a == null ? obj : new C0365n(thM3807a, false);
        AbstractC0370s abstractC0370s = this.f1297i;
        if (abstractC0370s.mo868h()) {
            this.f1299k = c0365n;
            this.f695h = 0;
            abstractC0370s.mo781g(interfaceC2047iMo809h, this);
            return;
        }
        AbstractC0322I abstractC0322IM863a = AbstractC0356i0.m863a();
        if (abstractC0322IM863a.f704h >= 4294967296L) {
            this.f1299k = c0365n;
            this.f695h = 0;
            C1986b c1986b = abstractC0322IM863a.f706j;
            if (c1986b == null) {
                c1986b = new C1986b();
                abstractC0322IM863a.f706j = c1986b;
            }
            c1986b.addLast(this);
            return;
        }
        abstractC0322IM863a.m787k(true);
        try {
            InterfaceC2047i interfaceC2047iMo809h2 = abstractC2081b.mo809h();
            Object objM1092m = AbstractC0553a.m1092m(interfaceC2047iMo809h2, this.f1300l);
            try {
                abstractC2081b.mo811m(obj);
                while (abstractC0322IM863a.m788m()) {
                }
            } finally {
                AbstractC0553a.m1086g(interfaceC2047iMo809h2, objM1092m);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f1297i + ", " + AbstractC0374w.m879k(this.f1298j) + ']';
    }

    @Override // p034I2.AbstractC0315B
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo772c() {
        return this;
    }
}
