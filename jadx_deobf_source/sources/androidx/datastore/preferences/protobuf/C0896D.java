package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.D */
/* JADX INFO: loaded from: classes.dex */
public final class C0896D implements InterfaceC0903K {

    /* JADX INFO: renamed from: a */
    public InterfaceC0903K[] f2513a;

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0903K
    /* JADX INFO: renamed from: a */
    public final boolean mo1799a(Class cls) {
        for (InterfaceC0903K interfaceC0903K : this.f2513a) {
            if (interfaceC0903K.mo1799a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0903K
    /* JADX INFO: renamed from: b */
    public final C0912U mo1800b(Class cls) {
        for (InterfaceC0903K interfaceC0903K : this.f2513a) {
            if (interfaceC0903K.mo1799a(cls)) {
                return interfaceC0903K.mo1800b(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
