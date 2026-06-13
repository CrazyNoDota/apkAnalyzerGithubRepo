package j1;

import com.google.crypto.tink.shaded.protobuf.InterfaceC0295y;

/* JADX INFO: loaded from: classes.dex */
public enum r0 implements InterfaceC0295y {
    f4248g(0),
    f4249h(1),
    f4250i(2),
    f4251j(3),
    f4252k(4),
    f4253l(-1);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4255f;

    r0(int i3) {
        this.f4255f = i3;
    }

    public static r0 a(int i3) {
        if (i3 == 0) {
            return f4248g;
        }
        if (i3 == 1) {
            return f4249h;
        }
        if (i3 == 2) {
            return f4250i;
        }
        if (i3 == 3) {
            return f4251j;
        }
        if (i3 != 4) {
            return null;
        }
        return f4252k;
    }

    public final int b() {
        if (this != f4253l) {
            return this.f4255f;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
