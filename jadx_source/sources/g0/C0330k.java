package g0;

import B.W;
import android.graphics.Rect;
import d0.C0299b;

/* JADX INFO: renamed from: g0.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0330k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0299b f3463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W f3464b;

    public C0330k(C0299b c0299b, W w) {
        A2.i.e(w, "_windowInsetsCompat");
        this.f3463a = c0299b;
        this.f3464b = w;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C0330k.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        A2.i.c(obj, "null cannot be cast to non-null type androidx.window.layout.WindowMetrics");
        C0330k c0330k = (C0330k) obj;
        return A2.i.a(this.f3463a, c0330k.f3463a) && A2.i.a(this.f3464b, c0330k.f3464b);
    }

    public final int hashCode() {
        return this.f3464b.hashCode() + (this.f3463a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics( bounds=" + this.f3463a + ", windowInsetsCompat=" + this.f3464b + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0330k(Rect rect, W w) {
        this(new C0299b(rect), w);
        A2.i.e(w, "insets");
    }
}
