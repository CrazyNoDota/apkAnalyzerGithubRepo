package w1;

/* JADX INFO: renamed from: w1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0713a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5482a;

    public C0713a(int i3) {
        this.f5482a = i3;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return e.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        C0713a c0713a = (C0713a) ((e) obj);
        if (this.f5482a == c0713a.f5482a) {
            Object obj2 = d.f5484f;
            c0713a.getClass();
            if (obj2.equals(obj2)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (14552422 ^ this.f5482a) + (d.f5484f.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f5482a + "intEncoding=" + d.f5484f + ')';
    }
}
