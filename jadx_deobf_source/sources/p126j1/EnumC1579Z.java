package p126j1;

import com.google.crypto.tink.shaded.protobuf.InterfaceC1301y;

/* JADX INFO: renamed from: j1.Z */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1579Z implements InterfaceC1301y {
    f4439g(0),
    f4440h(1),
    f4441i(2),
    f4442j(3),
    f4443k(-1);


    /* JADX INFO: renamed from: f */
    public final int f4445f;

    EnumC1579Z(int i3) {
        this.f4445f = i3;
    }

    /* JADX INFO: renamed from: a */
    public final int m3389a() {
        if (this != f4443k) {
            return this.f4445f;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
