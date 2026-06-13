package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.g1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1158g1 implements InterfaceC1222w1 {

    /* JADX INFO: renamed from: b */
    public static final C1158g1 f3154b = new C1158g1(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3155a;

    public /* synthetic */ C1158g1(int i3) {
        this.f3155a = i3;
    }

    /* JADX INFO: renamed from: c */
    public static final C1214u1 m2506c(Object obj, Object obj2) {
        C1214u1 c1214u1M2592b = (C1214u1) obj;
        C1214u1 c1214u1 = (C1214u1) obj2;
        if (!c1214u1.isEmpty()) {
            if (!c1214u1M2592b.f3233f) {
                c1214u1M2592b = c1214u1M2592b.m2592b();
            }
            c1214u1M2592b.m2595f();
            if (!c1214u1.isEmpty()) {
                c1214u1M2592b.putAll(c1214u1);
            }
        }
        return c1214u1M2592b;
    }

    /* JADX INFO: renamed from: d */
    public static void m2507d(Object obj) {
        C1084J1 c1084j1 = ((AbstractC1166i1) obj).zzc;
        if (c1084j1.f3037e) {
            c1084j1.f3037e = false;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1222w1
    /* JADX INFO: renamed from: a */
    public C1069E1 mo2508a(Class cls) {
        switch (this.f3155a) {
            case 0:
                if (!AbstractC1166i1.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (C1069E1) AbstractC1166i1.m2516h(cls.asSubclass(AbstractC1166i1.class)).mo2354d(3);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1222w1
    /* JADX INFO: renamed from: b */
    public boolean mo2509b(Class cls) {
        switch (this.f3155a) {
            case 0:
                return AbstractC1166i1.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
