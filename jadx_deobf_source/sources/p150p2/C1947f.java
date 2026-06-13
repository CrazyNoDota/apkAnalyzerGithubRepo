package p150p2;

import java.io.Serializable;
import p003A2.AbstractC0011i;
import p003A2.AbstractC0012j;
import p184z2.InterfaceC2188a;

/* JADX INFO: renamed from: p2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1947f implements Serializable {

    /* JADX INFO: renamed from: f */
    public AbstractC0012j f5406f;

    /* JADX INFO: renamed from: g */
    public volatile Object f5407g = C1948g.f5409a;

    /* JADX INFO: renamed from: h */
    public final Object f5408h = this;

    /* JADX WARN: Multi-variable type inference failed */
    public C1947f(InterfaceC2188a interfaceC2188a) {
        this.f5406f = (AbstractC0012j) interfaceC2188a;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [A2.j, java.lang.Object, z2.a] */
    /* JADX INFO: renamed from: a */
    public final Object m3808a() {
        Object objMo901a;
        Object obj = this.f5407g;
        C1948g c1948g = C1948g.f5409a;
        if (obj != c1948g) {
            return obj;
        }
        synchronized (this.f5408h) {
            objMo901a = this.f5407g;
            if (objMo901a == c1948g) {
                ?? r1 = this.f5406f;
                AbstractC0011i.m23b(r1);
                objMo901a = r1.mo901a();
                this.f5407g = objMo901a;
                this.f5406f = null;
            }
        }
        return objMo901a;
    }

    public final String toString() {
        return this.f5407g != C1948g.f5409a ? String.valueOf(m3808a()) : "Lazy value not initialized yet.";
    }
}
