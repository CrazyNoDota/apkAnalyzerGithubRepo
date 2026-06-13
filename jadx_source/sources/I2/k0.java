package I2;

import N2.AbstractC0095a;
import p2.C0633c;
import r2.C0671e;
import r2.InterfaceC0670d;
import r2.InterfaceC0675i;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends N2.t {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ThreadLocal f707j;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public k0(InterfaceC0675i interfaceC0675i, t2.f fVar) {
        l0 l0Var = l0.f708f;
        super(fVar, interfaceC0675i.n(l0Var) == null ? interfaceC0675i.d(l0Var) : interfaceC0675i);
        this.f707j = new ThreadLocal();
        InterfaceC0675i interfaceC0675i2 = fVar.f5409g;
        A2.i.b(interfaceC0675i2);
        if (interfaceC0675i2.n(C0671e.f5372f) instanceof AbstractC0062s) {
            return;
        }
        Object objM = AbstractC0095a.m(interfaceC0675i, null);
        AbstractC0095a.g(interfaceC0675i, objM);
        Y(interfaceC0675i, objM);
    }

    public final boolean X() {
        boolean z3 = this.threadLocalIsSet && this.f707j.get() == null;
        this.f707j.remove();
        return !z3;
    }

    public final void Y(InterfaceC0675i interfaceC0675i, Object obj) {
        this.threadLocalIsSet = true;
        this.f707j.set(new C0633c(interfaceC0675i, obj));
    }

    @Override // N2.t, I2.a0
    public final void r(Object obj) {
        if (this.threadLocalIsSet) {
            C0633c c0633c = (C0633c) this.f707j.get();
            if (c0633c != null) {
                AbstractC0095a.g((InterfaceC0675i) c0633c.f5163f, c0633c.f5164g);
            }
            this.f707j.remove();
        }
        Object objH = AbstractC0066w.h(obj);
        InterfaceC0670d interfaceC0670d = this.f1271i;
        InterfaceC0675i interfaceC0675iH = interfaceC0670d.h();
        Object objM = AbstractC0095a.m(interfaceC0675iH, null);
        k0 k0VarM = objM != AbstractC0095a.f1237f ? AbstractC0066w.m(interfaceC0670d, interfaceC0675iH, objM) : null;
        try {
            this.f1271i.m(objH);
        } finally {
            if (k0VarM == null || k0VarM.X()) {
                AbstractC0095a.g(interfaceC0675iH, objM);
            }
        }
    }
}
