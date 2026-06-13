package I2;

import p2.C0638h;

/* JADX INFO: loaded from: classes.dex */
public final class E implements d0, z2.l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final D f658f;

    public E(D d3) {
        this.f658f = d3;
    }

    public final void b(Throwable th) {
        this.f658f.c();
    }

    @Override // z2.l
    public final /* bridge */ /* synthetic */ Object j(Object obj) {
        b((Throwable) obj);
        return C0638h.f5170a;
    }

    public final String toString() {
        return "DisposeOnCancel[" + this.f658f + ']';
    }
}
