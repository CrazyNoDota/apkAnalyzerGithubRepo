package p162t0;

import p146o2.InterfaceC1913a;

/* JADX INFO: renamed from: t0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2071a implements InterfaceC1913a {

    /* JADX INFO: renamed from: h */
    public static final Object f5655h = new Object();

    /* JADX INFO: renamed from: f */
    public volatile InterfaceC2072b f5656f;

    /* JADX INFO: renamed from: g */
    public volatile Object f5657g;

    /* JADX INFO: renamed from: a */
    public static InterfaceC1913a m3914a(InterfaceC2072b interfaceC2072b) {
        if (interfaceC2072b instanceof C2071a) {
            return interfaceC2072b;
        }
        C2071a c2071a = new C2071a();
        c2071a.f5657g = f5655h;
        c2071a.f5656f = interfaceC2072b;
        return c2071a;
    }

    @Override // p146o2.InterfaceC1913a
    public final Object get() {
        Object obj = this.f5657g;
        Object obj2 = f5655h;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.f5657g;
                    if (obj == obj2) {
                        obj = this.f5656f.get();
                        Object obj3 = this.f5657g;
                        if (obj3 != obj2 && obj3 != obj) {
                            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + obj + ". This is likely due to a circular dependency.");
                        }
                        this.f5657g = obj;
                        this.f5656f = null;
                    }
                } finally {
                }
            }
        }
        return obj;
    }
}
