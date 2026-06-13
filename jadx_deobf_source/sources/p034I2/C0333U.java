package p034I2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: I2.U */
/* JADX INFO: loaded from: classes.dex */
public class C0333U extends C0340a0 {

    /* JADX INFO: renamed from: h */
    public final boolean f715h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0333U(InterfaceC0330Q interfaceC0330Q) {
        super(true);
        boolean z3 = true;
        m819H(interfaceC0330Q);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0340a0.f732g;
        InterfaceC0355i interfaceC0355i = (InterfaceC0355i) atomicReferenceFieldUpdater.get(this);
        C0357j c0357j = interfaceC0355i instanceof C0357j ? (C0357j) interfaceC0355i : null;
        if (c0357j == null) {
            z3 = false;
            break;
        }
        C0340a0 c0340a0M794n = c0357j.m794n();
        while (!c0340a0M794n.mo792B()) {
            InterfaceC0355i interfaceC0355i2 = (InterfaceC0355i) atomicReferenceFieldUpdater.get(c0340a0M794n);
            C0357j c0357j2 = interfaceC0355i2 instanceof C0357j ? (C0357j) interfaceC0355i2 : null;
            if (c0357j2 == null) {
                z3 = false;
                break;
            }
            c0340a0M794n = c0357j2.m794n();
        }
        this.f715h = z3;
    }

    @Override // p034I2.C0340a0
    /* JADX INFO: renamed from: B */
    public final boolean mo792B() {
        return this.f715h;
    }

    @Override // p034I2.C0340a0
    /* JADX INFO: renamed from: C */
    public final boolean mo793C() {
        return true;
    }
}
