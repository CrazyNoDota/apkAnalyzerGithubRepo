package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.t */
/* JADX INFO: loaded from: classes.dex */
public final class C1296t implements InterfaceC1249P {

    /* JADX INFO: renamed from: b */
    public static final C1296t f3395b = new C1296t(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3396a;

    public /* synthetic */ C1296t(int i3) {
        this.f3396a = i3;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1249P
    /* JADX INFO: renamed from: a */
    public final boolean mo2650a(Class cls) {
        switch (this.f3396a) {
            case 0:
                return AbstractC1299w.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1249P
    /* JADX INFO: renamed from: b */
    public final C1262b0 mo2651b(Class cls) {
        switch (this.f3396a) {
            case 0:
                if (!AbstractC1299w.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (C1262b0) AbstractC1299w.m2921l(cls.asSubclass(AbstractC1299w.class)).mo2930k(3);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
