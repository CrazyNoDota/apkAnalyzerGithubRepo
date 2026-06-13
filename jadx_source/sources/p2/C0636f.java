package p2;

import A2.i;
import A2.j;
import java.io.Serializable;

/* JADX INFO: renamed from: p2.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0636f implements Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public j f5166f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile Object f5167g = C0637g.f5169a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f5168h = this;

    /* JADX WARN: Multi-variable type inference failed */
    public C0636f(z2.a aVar) {
        this.f5166f = (j) aVar;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [A2.j, java.lang.Object, z2.a] */
    public final Object a() {
        Object objA;
        Object obj = this.f5167g;
        C0637g c0637g = C0637g.f5169a;
        if (obj != c0637g) {
            return obj;
        }
        synchronized (this.f5168h) {
            objA = this.f5167g;
            if (objA == c0637g) {
                ?? r1 = this.f5166f;
                i.b(r1);
                objA = r1.a();
                this.f5167g = objA;
                this.f5166f = null;
            }
        }
        return objA;
    }

    public final String toString() {
        return this.f5167g != C0637g.f5169a ? String.valueOf(a()) : "Lazy value not initialized yet.";
    }
}
