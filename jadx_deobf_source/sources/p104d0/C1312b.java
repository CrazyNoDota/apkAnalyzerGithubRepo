package p104d0;

import android.graphics.Rect;
import p003A2.AbstractC0010h;
import p003A2.AbstractC0011i;

/* JADX INFO: renamed from: d0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1312b {

    /* JADX INFO: renamed from: a */
    public final int f3449a;

    /* JADX INFO: renamed from: b */
    public final int f3450b;

    /* JADX INFO: renamed from: c */
    public final int f3451c;

    /* JADX INFO: renamed from: d */
    public final int f3452d;

    public C1312b(Rect rect) {
        int i3 = rect.left;
        int i4 = rect.top;
        int i5 = rect.right;
        int i6 = rect.bottom;
        this.f3449a = i3;
        this.f3450b = i4;
        this.f3451c = i5;
        this.f3452d = i6;
        if (i3 > i5) {
            throw new IllegalArgumentException(AbstractC0010h.m16k("Left must be less than or equal to right, left: ", i3, ", right: ", i5).toString());
        }
        if (i4 > i6) {
            throw new IllegalArgumentException(AbstractC0010h.m16k("top must be less than or equal to bottom, top: ", i4, ", bottom: ", i6).toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m2973a() {
        return this.f3452d - this.f3450b;
    }

    /* JADX INFO: renamed from: b */
    public final int m2974b() {
        return this.f3451c - this.f3449a;
    }

    /* JADX INFO: renamed from: c */
    public final Rect m2975c() {
        return new Rect(this.f3449a, this.f3450b, this.f3451c, this.f3452d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C1312b.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC0011i.m24c(obj, "null cannot be cast to non-null type androidx.window.core.Bounds");
        C1312b c1312b = (C1312b) obj;
        return this.f3449a == c1312b.f3449a && this.f3450b == c1312b.f3450b && this.f3451c == c1312b.f3451c && this.f3452d == c1312b.f3452d;
    }

    public final int hashCode() {
        return (((((this.f3449a * 31) + this.f3450b) * 31) + this.f3451c) * 31) + this.f3452d;
    }

    public final String toString() {
        return C1312b.class.getSimpleName() + " { [" + this.f3449a + ',' + this.f3450b + ',' + this.f3451c + ',' + this.f3452d + "] }";
    }
}
