package p118h1;

import java.util.Objects;
import p084X0.C0822f;

/* JADX INFO: renamed from: h1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1392b {

    /* JADX INFO: renamed from: a */
    public final C0822f f3663a;

    /* JADX INFO: renamed from: b */
    public final int f3664b;

    /* JADX INFO: renamed from: c */
    public final String f3665c;

    /* JADX INFO: renamed from: d */
    public final String f3666d;

    public C1392b(C0822f c0822f, int i3, String str, String str2) {
        this.f3663a = c0822f;
        this.f3664b = i3;
        this.f3665c = str;
        this.f3666d = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1392b)) {
            return false;
        }
        C1392b c1392b = (C1392b) obj;
        return this.f3663a == c1392b.f3663a && this.f3664b == c1392b.f3664b && this.f3665c.equals(c1392b.f3665c) && this.f3666d.equals(c1392b.f3666d);
    }

    public final int hashCode() {
        return Objects.hash(this.f3663a, Integer.valueOf(this.f3664b), this.f3665c, this.f3666d);
    }

    public final String toString() {
        return "(status=" + this.f3663a + ", keyId=" + this.f3664b + ", keyType='" + this.f3665c + "', keyPrefix='" + this.f3666d + "')";
    }
}
