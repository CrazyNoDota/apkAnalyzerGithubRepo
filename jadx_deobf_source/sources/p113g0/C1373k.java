package p113g0;

import android.graphics.Rect;
import p003A2.AbstractC0011i;
import p004B.C0044W;
import p104d0.C1312b;

/* JADX INFO: renamed from: g0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1373k {

    /* JADX INFO: renamed from: a */
    public final C1312b f3617a;

    /* JADX INFO: renamed from: b */
    public final C0044W f3618b;

    public C1373k(C1312b c1312b, C0044W c0044w) {
        AbstractC0011i.m26e(c0044w, "_windowInsetsCompat");
        this.f3617a = c1312b;
        this.f3618b = c0044w;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C1373k.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC0011i.m24c(obj, "null cannot be cast to non-null type androidx.window.layout.WindowMetrics");
        C1373k c1373k = (C1373k) obj;
        return AbstractC0011i.m22a(this.f3617a, c1373k.f3617a) && AbstractC0011i.m22a(this.f3618b, c1373k.f3618b);
    }

    public final int hashCode() {
        return this.f3618b.hashCode() + (this.f3617a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics( bounds=" + this.f3617a + ", windowInsetsCompat=" + this.f3618b + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1373k(Rect rect, C0044W c0044w) {
        this(new C1312b(rect), c0044w);
        AbstractC0011i.m26e(c0044w, "insets");
    }
}
