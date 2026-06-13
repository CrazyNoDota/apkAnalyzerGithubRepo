package i2;

import java.util.Objects;

/* JADX INFO: renamed from: i2.E, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0368E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EnumC0390t f3622c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0368E.class != obj.getClass()) {
            return false;
        }
        C0368E c0368e = (C0368E) obj;
        return this.f3620a.equals(c0368e.f3620a) && Objects.equals(this.f3621b, c0368e.f3621b) && this.f3622c.equals(c0368e.f3622c);
    }

    public final int hashCode() {
        return Objects.hash(this.f3620a, this.f3621b, this.f3622c);
    }
}
