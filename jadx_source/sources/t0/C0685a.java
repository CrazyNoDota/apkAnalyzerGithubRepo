package t0;

/* JADX INFO: renamed from: t0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0685a implements o2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f5402h = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile InterfaceC0686b f5403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile Object f5404g;

    public static o2.a a(InterfaceC0686b interfaceC0686b) {
        if (interfaceC0686b instanceof C0685a) {
            return interfaceC0686b;
        }
        C0685a c0685a = new C0685a();
        c0685a.f5404g = f5402h;
        c0685a.f5403f = interfaceC0686b;
        return c0685a;
    }

    @Override // o2.a
    public final Object get() {
        Object obj = this.f5404g;
        Object obj2 = f5402h;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.f5404g;
                    if (obj == obj2) {
                        obj = this.f5403f.get();
                        Object obj3 = this.f5404g;
                        if (obj3 != obj2 && obj3 != obj) {
                            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + obj + ". This is likely due to a circular dependency.");
                        }
                        this.f5404g = obj;
                        this.f5403f = null;
                    }
                } finally {
                }
            }
        }
        return obj;
    }
}
