package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.g1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0215g1 implements InterfaceC0262w1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0215g1 f3013b = new C0215g1(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3014a;

    public /* synthetic */ C0215g1(int i3) {
        this.f3014a = i3;
    }

    public static final C0256u1 c(Object obj, Object obj2) {
        C0256u1 c0256u1B = (C0256u1) obj;
        C0256u1 c0256u1 = (C0256u1) obj2;
        if (!c0256u1.isEmpty()) {
            if (!c0256u1B.f3092f) {
                c0256u1B = c0256u1B.b();
            }
            c0256u1B.f();
            if (!c0256u1.isEmpty()) {
                c0256u1B.putAll(c0256u1);
            }
        }
        return c0256u1B;
    }

    public static void d(Object obj) {
        J1 j12 = ((AbstractC0221i1) obj).zzc;
        if (j12.e) {
            j12.e = false;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC0262w1
    public E1 a(Class cls) {
        switch (this.f3014a) {
            case 0:
                if (!AbstractC0221i1.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (E1) AbstractC0221i1.h(cls.asSubclass(AbstractC0221i1.class)).d(3);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC0262w1
    public boolean b(Class cls) {
        switch (this.f3014a) {
            case 0:
                return AbstractC0221i1.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
