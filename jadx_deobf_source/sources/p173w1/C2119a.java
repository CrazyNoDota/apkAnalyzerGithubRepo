package p173w1;

/* JADX INFO: renamed from: w1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2119a implements InterfaceC2123e {

    /* JADX INFO: renamed from: a */
    public final int f5740a;

    public C2119a(int i3) {
        this.f5740a = i3;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return InterfaceC2123e.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterfaceC2123e)) {
            return false;
        }
        C2119a c2119a = (C2119a) ((InterfaceC2123e) obj);
        if (this.f5740a == c2119a.f5740a) {
            Object obj2 = EnumC2122d.f5742f;
            c2119a.getClass();
            if (obj2.equals(obj2)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (14552422 ^ this.f5740a) + (EnumC2122d.f5742f.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f5740a + "intEncoding=" + EnumC2122d.f5742f + ')';
    }
}
