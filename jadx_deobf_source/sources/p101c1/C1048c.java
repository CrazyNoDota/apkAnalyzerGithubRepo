package p101c1;

import java.util.Objects;
import p084X0.AbstractC0818b;

/* JADX INFO: renamed from: c1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1048c extends AbstractC0818b {

    /* JADX INFO: renamed from: b */
    public final int f2926b;

    /* JADX INFO: renamed from: c */
    public final C1047b f2927c;

    public C1048c(int i3, C1047b c1047b) {
        this.f2926b = i3;
        this.f2927c = c1047b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1048c)) {
            return false;
        }
        C1048c c1048c = (C1048c) obj;
        return c1048c.f2926b == this.f2926b && c1048c.f2927c == this.f2927c;
    }

    public final int hashCode() {
        return Objects.hash(C1048c.class, Integer.valueOf(this.f2926b), this.f2927c);
    }

    public final String toString() {
        return "AesSiv Parameters (variant: " + this.f2927c + ", " + this.f2926b + "-byte key)";
    }
}
