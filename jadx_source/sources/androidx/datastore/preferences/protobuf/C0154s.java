package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0154s implements K {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0154s f2534b = new C0154s(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2535a;

    public /* synthetic */ C0154s(int i3) {
        this.f2535a = i3;
    }

    @Override // androidx.datastore.preferences.protobuf.K
    public final boolean a(Class cls) {
        switch (this.f2535a) {
            case 0:
                return AbstractC0157v.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.K
    public final U b(Class cls) {
        switch (this.f2535a) {
            case 0:
                if (!AbstractC0157v.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (U) AbstractC0157v.f(cls.asSubclass(AbstractC0157v.class)).e(3);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
