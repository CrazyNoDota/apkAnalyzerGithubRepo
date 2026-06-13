package p063Q2;

import java.util.concurrent.atomic.AtomicReferenceArray;
import p052N2.AbstractC0573u;
import p157r2.InterfaceC2047i;

/* JADX INFO: renamed from: Q2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0632j extends AbstractC0573u {

    /* JADX INFO: renamed from: j */
    public final AtomicReferenceArray f1478j;

    public C0632j(long j3, C0632j c0632j, int i3) {
        super(j3, c0632j, i3);
        this.f1478j = new AtomicReferenceArray(AbstractC0631i.f1477f);
    }

    @Override // p052N2.AbstractC0573u
    /* JADX INFO: renamed from: f */
    public final int mo959f() {
        return AbstractC0631i.f1477f;
    }

    @Override // p052N2.AbstractC0573u
    /* JADX INFO: renamed from: g */
    public final void mo960g(int i3, InterfaceC2047i interfaceC2047i) {
        this.f1478j.set(i3, AbstractC0631i.f1476e);
        m1115h();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f1325h + ", hashCode=" + hashCode() + ']';
    }
}
