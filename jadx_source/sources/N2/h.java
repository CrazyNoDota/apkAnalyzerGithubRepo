package N2;

import I2.AbstractC0062s;
import I2.AbstractC0066w;
import I2.B;
import I2.C0058n;
import I2.C0059o;
import I2.I;
import I2.i0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p2.AbstractC0635e;
import q2.C0643b;
import r2.InterfaceC0670d;
import r2.InterfaceC0675i;

/* JADX INFO: loaded from: classes.dex */
public final class h extends B implements t2.c, InterfaceC0670d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1245m = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_reusableCancellableContinuation");
    private volatile Object _reusableCancellableContinuation;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AbstractC0062s f1246i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final t2.b f1247j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f1248k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f1249l;

    public h(AbstractC0062s abstractC0062s, t2.b bVar) {
        super(-1);
        this.f1246i = abstractC0062s;
        this.f1247j = bVar;
        this.f1248k = AbstractC0095a.f1235c;
        this.f1249l = AbstractC0095a.l(bVar.h());
    }

    @Override // I2.B
    public final void b(Object obj, CancellationException cancellationException) {
        if (obj instanceof C0059o) {
            ((C0059o) obj).f716b.j(cancellationException);
        }
    }

    @Override // t2.c
    public final t2.c g() {
        t2.b bVar = this.f1247j;
        if (bVar != null) {
            return bVar;
        }
        return null;
    }

    @Override // r2.InterfaceC0670d
    public final InterfaceC0675i h() {
        return this.f1247j.h();
    }

    @Override // I2.B
    public final Object j() {
        Object obj = this.f1248k;
        this.f1248k = AbstractC0095a.f1235c;
        return obj;
    }

    @Override // r2.InterfaceC0670d
    public final void m(Object obj) {
        t2.b bVar = this.f1247j;
        InterfaceC0675i interfaceC0675iH = bVar.h();
        Throwable thA = AbstractC0635e.a(obj);
        Object c0058n = thA == null ? obj : new C0058n(thA, false);
        AbstractC0062s abstractC0062s = this.f1246i;
        if (abstractC0062s.h()) {
            this.f1248k = c0058n;
            this.f655h = 0;
            abstractC0062s.g(interfaceC0675iH, this);
            return;
        }
        I iA = i0.a();
        if (iA.f664h >= 4294967296L) {
            this.f1248k = c0058n;
            this.f655h = 0;
            C0643b c0643b = iA.f666j;
            if (c0643b == null) {
                c0643b = new C0643b();
                iA.f666j = c0643b;
            }
            c0643b.addLast(this);
            return;
        }
        iA.k(true);
        try {
            InterfaceC0675i interfaceC0675iH2 = bVar.h();
            Object objM = AbstractC0095a.m(interfaceC0675iH2, this.f1249l);
            try {
                bVar.m(obj);
                while (iA.m()) {
                }
            } finally {
                AbstractC0095a.g(interfaceC0675iH2, objM);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f1246i + ", " + AbstractC0066w.k(this.f1247j) + ']';
    }

    @Override // I2.B
    public final InterfaceC0670d c() {
        return this;
    }
}
