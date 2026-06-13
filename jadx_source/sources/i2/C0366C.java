package i2;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: i2.C, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0366C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f3614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f3615d;
    public List e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0383m f3616f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0366C.class != obj.getClass()) {
            return false;
        }
        C0366C c0366c = (C0366C) obj;
        return this.f3612a.equals(c0366c.f3612a) && Objects.equals(this.f3613b, c0366c.f3613b) && this.f3614c.equals(c0366c.f3614c) && this.f3615d.equals(c0366c.f3615d) && this.e.equals(c0366c.e) && Objects.equals(this.f3616f, c0366c.f3616f);
    }

    public final int hashCode() {
        return Objects.hash(this.f3612a, this.f3613b, this.f3614c, this.f3615d, this.e, this.f3616f);
    }
}
