package j1;

import com.google.crypto.tink.shaded.protobuf.InterfaceC0295y;

/* JADX INFO: loaded from: classes.dex */
public enum Z implements InterfaceC0295y {
    f4241g(0),
    f4242h(1),
    f4243i(2),
    f4244j(3),
    f4245k(-1);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4247f;

    Z(int i3) {
        this.f4247f = i3;
    }

    public final int a() {
        if (this != f4245k) {
            return this.f4247f;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
