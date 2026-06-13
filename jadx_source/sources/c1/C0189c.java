package c1;

import java.util.Objects;

/* JADX INFO: renamed from: c1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0189c extends X0.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0188b f2792c;

    public C0189c(int i3, C0188b c0188b) {
        this.f2791b = i3;
        this.f2792c = c0188b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0189c)) {
            return false;
        }
        C0189c c0189c = (C0189c) obj;
        return c0189c.f2791b == this.f2791b && c0189c.f2792c == this.f2792c;
    }

    public final int hashCode() {
        return Objects.hash(C0189c.class, Integer.valueOf(this.f2791b), this.f2792c);
    }

    public final String toString() {
        return "AesSiv Parameters (variant: " + this.f2792c + ", " + this.f2791b + "-byte key)";
    }
}
