package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0290t implements P {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0290t f3248b = new C0290t(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3249a;

    public /* synthetic */ C0290t(int i3) {
        this.f3249a = i3;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.P
    public final boolean a(Class cls) {
        switch (this.f3249a) {
            case 0:
                return AbstractC0293w.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.P
    public final b0 b(Class cls) {
        switch (this.f3249a) {
            case 0:
                if (!AbstractC0293w.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (b0) AbstractC0293w.l(cls.asSubclass(AbstractC0293w.class)).k(3);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
