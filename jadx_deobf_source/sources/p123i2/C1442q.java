package p123i2;

import java.util.Objects;

/* JADX INFO: renamed from: i2.q */
/* JADX INFO: loaded from: classes.dex */
public final class C1442q {

    /* JADX INFO: renamed from: a */
    public Long f3842a;

    /* JADX INFO: renamed from: b */
    public EnumC1419A f3843b;

    /* JADX INFO: renamed from: c */
    public Long f3844c;

    /* JADX INFO: renamed from: d */
    public String f3845d;

    /* JADX INFO: renamed from: e */
    public String f3846e;

    /* JADX INFO: renamed from: f */
    public String f3847f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1442q.class != obj.getClass()) {
            return false;
        }
        C1442q c1442q = (C1442q) obj;
        return this.f3842a.equals(c1442q.f3842a) && this.f3843b.equals(c1442q.f3843b) && this.f3844c.equals(c1442q.f3844c) && this.f3845d.equals(c1442q.f3845d) && this.f3846e.equals(c1442q.f3846e) && this.f3847f.equals(c1442q.f3847f);
    }

    public final int hashCode() {
        return Objects.hash(this.f3842a, this.f3843b, this.f3844c, this.f3845d, this.f3846e, this.f3847f);
    }
}
