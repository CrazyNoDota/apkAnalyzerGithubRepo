package p126j1;

import com.google.crypto.tink.shaded.protobuf.InterfaceC1301y;

/* JADX INFO: renamed from: j1.r0 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1615r0 implements InterfaceC1301y {
    f4446g(0),
    f4447h(1),
    f4448i(2),
    f4449j(3),
    f4450k(4),
    f4451l(-1);


    /* JADX INFO: renamed from: f */
    public final int f4453f;

    EnumC1615r0(int i3) {
        this.f4453f = i3;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC1615r0 m3505a(int i3) {
        if (i3 == 0) {
            return f4446g;
        }
        if (i3 == 1) {
            return f4447h;
        }
        if (i3 == 2) {
            return f4448i;
        }
        if (i3 == 3) {
            return f4449j;
        }
        if (i3 != 4) {
            return null;
        }
        return f4450k;
    }

    /* JADX INFO: renamed from: b */
    public final int m3506b() {
        if (this != f4451l) {
            return this.f4453f;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
