package d0;

import android.graphics.Rect;

/* JADX INFO: renamed from: d0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0299b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3303d;

    public C0299b(Rect rect) {
        int i3 = rect.left;
        int i4 = rect.top;
        int i5 = rect.right;
        int i6 = rect.bottom;
        this.f3300a = i3;
        this.f3301b = i4;
        this.f3302c = i5;
        this.f3303d = i6;
        if (i3 > i5) {
            throw new IllegalArgumentException(A2.h.k("Left must be less than or equal to right, left: ", i3, ", right: ", i5).toString());
        }
        if (i4 > i6) {
            throw new IllegalArgumentException(A2.h.k("top must be less than or equal to bottom, top: ", i4, ", bottom: ", i6).toString());
        }
    }

    public final int a() {
        return this.f3303d - this.f3301b;
    }

    public final int b() {
        return this.f3302c - this.f3300a;
    }

    public final Rect c() {
        return new Rect(this.f3300a, this.f3301b, this.f3302c, this.f3303d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C0299b.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        A2.i.c(obj, "null cannot be cast to non-null type androidx.window.core.Bounds");
        C0299b c0299b = (C0299b) obj;
        return this.f3300a == c0299b.f3300a && this.f3301b == c0299b.f3301b && this.f3302c == c0299b.f3302c && this.f3303d == c0299b.f3303d;
    }

    public final int hashCode() {
        return (((((this.f3300a * 31) + this.f3301b) * 31) + this.f3302c) * 31) + this.f3303d;
    }

    public final String toString() {
        return C0299b.class.getSimpleName() + " { [" + this.f3300a + ',' + this.f3301b + ',' + this.f3302c + ',' + this.f3303d + "] }";
    }
}
