package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class D implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K[] f2395a;

    @Override // androidx.datastore.preferences.protobuf.K
    public final boolean a(Class cls) {
        for (K k3 : this.f2395a) {
            if (k3.a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.K
    public final U b(Class cls) {
        for (K k3 : this.f2395a) {
            if (k3.a(cls)) {
                return k3.b(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
