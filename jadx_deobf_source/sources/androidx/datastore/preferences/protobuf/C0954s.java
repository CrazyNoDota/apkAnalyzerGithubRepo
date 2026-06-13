package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s */
/* JADX INFO: loaded from: classes.dex */
public final class C0954s implements InterfaceC0903K {

    /* JADX INFO: renamed from: b */
    public static final C0954s f2659b = new C0954s(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2660a;

    public /* synthetic */ C0954s(int i3) {
        this.f2660a = i3;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0903K
    /* JADX INFO: renamed from: a */
    public final boolean mo1799a(Class cls) {
        switch (this.f2660a) {
            case 0:
                return AbstractC0957v.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0903K
    /* JADX INFO: renamed from: b */
    public final C0912U mo1800b(Class cls) {
        switch (this.f2660a) {
            case 0:
                if (!AbstractC0957v.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (C0912U) AbstractC0957v.m2098f(cls.asSubclass(AbstractC0957v.class)).mo982e(3);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
