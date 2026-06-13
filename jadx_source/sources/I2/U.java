package I2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class U extends a0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f675h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(Q q3) {
        super(true);
        boolean z3 = true;
        H(q3);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a0.f691g;
        InterfaceC0053i interfaceC0053i = (InterfaceC0053i) atomicReferenceFieldUpdater.get(this);
        C0054j c0054j = interfaceC0053i instanceof C0054j ? (C0054j) interfaceC0053i : null;
        if (c0054j == null) {
            z3 = false;
            break;
        }
        a0 a0VarN = c0054j.n();
        while (!a0VarN.B()) {
            InterfaceC0053i interfaceC0053i2 = (InterfaceC0053i) atomicReferenceFieldUpdater.get(a0VarN);
            C0054j c0054j2 = interfaceC0053i2 instanceof C0054j ? (C0054j) interfaceC0053i2 : null;
            if (c0054j2 == null) {
                z3 = false;
                break;
            }
            a0VarN = c0054j2.n();
        }
        this.f675h = z3;
    }

    @Override // I2.a0
    public final boolean B() {
        return this.f675h;
    }

    @Override // I2.a0
    public final boolean C() {
        return true;
    }
}
