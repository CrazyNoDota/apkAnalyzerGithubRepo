package p126j1;

import com.google.crypto.tink.shaded.protobuf.InterfaceC1301y;

/* JADX INFO: renamed from: j1.O */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1569O implements InterfaceC1301y {
    f4422g(0),
    f4423h(1),
    f4424i(2),
    f4425j(3),
    f4426k(4),
    f4427l(5),
    f4428m(-1);


    /* JADX INFO: renamed from: f */
    public final int f4430f;

    EnumC1569O(int i3) {
        this.f4430f = i3;
    }

    /* JADX INFO: renamed from: a */
    public final int m3358a() {
        if (this != f4428m) {
            return this.f4430f;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
