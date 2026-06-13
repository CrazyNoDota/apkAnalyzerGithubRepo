package p150p2;

import java.io.Serializable;
import p003A2.AbstractC0011i;

/* JADX INFO: renamed from: p2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1945d implements Serializable {

    /* JADX INFO: renamed from: f */
    public final Throwable f5405f;

    public C1945d(Throwable th) {
        AbstractC0011i.m26e(th, "exception");
        this.f5405f = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1945d) {
            if (AbstractC0011i.m22a(this.f5405f, ((C1945d) obj).f5405f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f5405f.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f5405f + ')';
    }
}
