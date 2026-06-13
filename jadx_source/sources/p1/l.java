package p1;

/* JADX INFO: loaded from: classes.dex */
public final class l implements B1.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f5148c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f5149a = f5148c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile B1.a f5150b;

    public l(B1.a aVar) {
        this.f5150b = aVar;
    }

    @Override // B1.a
    public final Object get() {
        Object obj = this.f5149a;
        Object obj2 = f5148c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.f5149a;
                    if (obj == obj2) {
                        obj = this.f5150b.get();
                        this.f5149a = obj;
                        this.f5150b = null;
                    }
                } finally {
                }
            }
        }
        return obj;
    }
}
