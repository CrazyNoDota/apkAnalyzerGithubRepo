package A2;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements F2.a, Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient F2.a f3f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f4g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Class f5h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f6i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f7j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f8k;

    public c(Object obj, Class cls, String str, String str2, boolean z3) {
        this.f4g = obj;
        this.f5h = cls;
        this.f6i = str;
        this.f7j = str2;
        this.f8k = z3;
    }

    public abstract F2.a b();

    public final d c() {
        Class cls = this.f5h;
        if (!this.f8k) {
            return r.a(cls);
        }
        r.f23a.getClass();
        return new k(cls);
    }
}
