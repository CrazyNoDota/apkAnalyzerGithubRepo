package i2;

import java.util.Objects;

/* JADX INFO: renamed from: i2.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0387q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Long f3679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EnumC0364A f3680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f3681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f3682d;
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f3683f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0387q.class != obj.getClass()) {
            return false;
        }
        C0387q c0387q = (C0387q) obj;
        return this.f3679a.equals(c0387q.f3679a) && this.f3680b.equals(c0387q.f3680b) && this.f3681c.equals(c0387q.f3681c) && this.f3682d.equals(c0387q.f3682d) && this.e.equals(c0387q.e) && this.f3683f.equals(c0387q.f3683f);
    }

    public final int hashCode() {
        return Objects.hash(this.f3679a, this.f3680b, this.f3681c, this.f3682d, this.e, this.f3683f);
    }
}
