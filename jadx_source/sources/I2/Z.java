package I2;

import N2.AbstractC0095a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class Z extends N2.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V f686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b0 f687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f688d;
    public final /* synthetic */ M e;

    public Z(V v3, a0 a0Var, M m3) {
        this.f688d = a0Var;
        this.e = m3;
        this.f686b = v3;
    }

    @Override // N2.b
    public final void b(Object obj, Object obj2) {
        N2.k kVar = (N2.k) obj;
        boolean z3 = obj2 == null;
        N2.k kVar2 = this.f686b;
        N2.k kVar3 = z3 ? kVar2 : this.f687c;
        if (kVar3 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = N2.k.f1255f;
            while (!atomicReferenceFieldUpdater.compareAndSet(kVar, this, kVar3)) {
                if (atomicReferenceFieldUpdater.get(kVar) != this) {
                    return;
                }
            }
            if (z3) {
                N2.k kVar4 = this.f687c;
                A2.i.b(kVar4);
                kVar2.h(kVar4);
            }
        }
    }

    @Override // N2.b
    public final N2.w c(Object obj) {
        if (this.f688d.E() == this.e) {
            return null;
        }
        return AbstractC0095a.e;
    }
}
