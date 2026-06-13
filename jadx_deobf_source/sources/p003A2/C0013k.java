package p003A2;

/* JADX INFO: renamed from: A2.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0013k implements InterfaceC0006d {

    /* JADX INFO: renamed from: a */
    public final Class f17a;

    public C0013k(Class cls) {
        this.f17a = cls;
    }

    @Override // p003A2.InterfaceC0006d
    /* JADX INFO: renamed from: a */
    public final Class mo3a() {
        return this.f17a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0013k) {
            if (AbstractC0011i.m22a(this.f17a, ((C0013k) obj).f17a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f17a.hashCode();
    }

    public final String toString() {
        return this.f17a.toString() + " (Kotlin reflection is not available)";
    }
}
