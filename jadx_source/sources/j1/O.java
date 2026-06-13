package j1;

import com.google.crypto.tink.shaded.protobuf.InterfaceC0295y;

/* JADX INFO: loaded from: classes.dex */
public enum O implements InterfaceC0295y {
    f4224g(0),
    f4225h(1),
    f4226i(2),
    f4227j(3),
    f4228k(4),
    f4229l(5),
    f4230m(-1);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4232f;

    O(int i3) {
        this.f4232f = i3;
    }

    public final int a() {
        if (this != f4230m) {
            return this.f4232f;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
