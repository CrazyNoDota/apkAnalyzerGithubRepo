package u;

import android.graphics.Insets;

/* JADX INFO: renamed from: u.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0697c {
    public static final C0697c e = new C0697c(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5418d;

    public C0697c(int i3, int i4, int i5, int i6) {
        this.f5415a = i3;
        this.f5416b = i4;
        this.f5417c = i5;
        this.f5418d = i6;
    }

    public static C0697c a(int i3, int i4, int i5, int i6) {
        return (i3 == 0 && i4 == 0 && i5 == 0 && i6 == 0) ? e : new C0697c(i3, i4, i5, i6);
    }

    public static C0697c b(Insets insets) {
        return a(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets c() {
        return AbstractC0696b.a(this.f5415a, this.f5416b, this.f5417c, this.f5418d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0697c.class != obj.getClass()) {
            return false;
        }
        C0697c c0697c = (C0697c) obj;
        return this.f5418d == c0697c.f5418d && this.f5415a == c0697c.f5415a && this.f5417c == c0697c.f5417c && this.f5416b == c0697c.f5416b;
    }

    public final int hashCode() {
        return (((((this.f5415a * 31) + this.f5416b) * 31) + this.f5417c) * 31) + this.f5418d;
    }

    public final String toString() {
        return "Insets{left=" + this.f5415a + ", top=" + this.f5416b + ", right=" + this.f5417c + ", bottom=" + this.f5418d + '}';
    }
}
