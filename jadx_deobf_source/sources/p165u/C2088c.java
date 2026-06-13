package p165u;

import android.graphics.Insets;

/* JADX INFO: renamed from: u.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2088c {

    /* JADX INFO: renamed from: e */
    public static final C2088c f5668e = new C2088c(0, 0, 0, 0);

    /* JADX INFO: renamed from: a */
    public final int f5669a;

    /* JADX INFO: renamed from: b */
    public final int f5670b;

    /* JADX INFO: renamed from: c */
    public final int f5671c;

    /* JADX INFO: renamed from: d */
    public final int f5672d;

    public C2088c(int i3, int i4, int i5, int i6) {
        this.f5669a = i3;
        this.f5670b = i4;
        this.f5671c = i5;
        this.f5672d = i6;
    }

    /* JADX INFO: renamed from: a */
    public static C2088c m3930a(int i3, int i4, int i5, int i6) {
        return (i3 == 0 && i4 == 0 && i5 == 0 && i6 == 0) ? f5668e : new C2088c(i3, i4, i5, i6);
    }

    /* JADX INFO: renamed from: b */
    public static C2088c m3931b(Insets insets) {
        return m3930a(insets.left, insets.top, insets.right, insets.bottom);
    }

    /* JADX INFO: renamed from: c */
    public final Insets m3932c() {
        return AbstractC2087b.m3929a(this.f5669a, this.f5670b, this.f5671c, this.f5672d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2088c.class != obj.getClass()) {
            return false;
        }
        C2088c c2088c = (C2088c) obj;
        return this.f5672d == c2088c.f5672d && this.f5669a == c2088c.f5669a && this.f5671c == c2088c.f5671c && this.f5670b == c2088c.f5670b;
    }

    public final int hashCode() {
        return (((((this.f5669a * 31) + this.f5670b) * 31) + this.f5671c) * 31) + this.f5672d;
    }

    public final String toString() {
        return "Insets{left=" + this.f5669a + ", top=" + this.f5670b + ", right=" + this.f5671c + ", bottom=" + this.f5672d + '}';
    }
}
