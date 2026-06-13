package p021F0;

import java.util.Arrays;
import p013D0.C0132c;
import p024G0.AbstractC0223o;
import p183z1.C2186g;

/* JADX INFO: renamed from: F0.l */
/* JADX INFO: loaded from: classes.dex */
public final class C0177l {

    /* JADX INFO: renamed from: a */
    public final C0166a f314a;

    /* JADX INFO: renamed from: b */
    public final C0132c f315b;

    public /* synthetic */ C0177l(C0166a c0166a, C0132c c0132c) {
        this.f314a = c0166a;
        this.f315b = c0132c;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof C0177l)) {
            C0177l c0177l = (C0177l) obj;
            if (AbstractC0223o.m638h(this.f314a, c0177l.f314a) && AbstractC0223o.m638h(this.f315b, c0177l.f315b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f314a, this.f315b});
    }

    public final String toString() {
        C2186g c2186g = new C2186g(this);
        c2186g.m4040l(this.f314a, "key");
        c2186g.m4040l(this.f315b, "feature");
        return c2186g.toString();
    }
}
