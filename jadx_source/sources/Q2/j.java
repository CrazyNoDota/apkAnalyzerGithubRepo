package Q2;

import N2.u;
import java.util.concurrent.atomic.AtomicReferenceArray;
import r2.InterfaceC0675i;

/* JADX INFO: loaded from: classes.dex */
public final class j extends u {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicReferenceArray f1419j;

    public j(long j3, j jVar, int i3) {
        super(j3, jVar, i3);
        this.f1419j = new AtomicReferenceArray(i.f1418f);
    }

    @Override // N2.u
    public final int f() {
        return i.f1418f;
    }

    @Override // N2.u
    public final void g(int i3, InterfaceC0675i interfaceC0675i) {
        this.f1419j.set(i3, i.e);
        h();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f1273h + ", hashCode=" + hashCode() + ']';
    }
}
