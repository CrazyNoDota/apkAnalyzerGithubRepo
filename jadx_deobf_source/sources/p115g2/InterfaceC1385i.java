package p115g2;

import p024G0.C0214f;
import p033I1.C0271C;
import p098b2.InterfaceC1030g;
import p098b2.InterfaceC1035l;

/* JADX INFO: renamed from: g2.i */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1385i {
    /* JADX INFO: renamed from: b */
    static void m3051b(InterfaceC1030g interfaceC1030g, C1379c c1379c) {
        C1386j c1386j = C1386j.f3641d;
        C0271C c0271c = new C0271C(interfaceC1030g, "dev.flutter.pigeon.FirebaseCoreHostApi.initializeApp", (InterfaceC1035l) c1386j, (C0214f) null);
        if (c1379c != null) {
            c0271c.m700p(new C1382f(c1379c, 3));
        } else {
            c0271c.m700p(null);
        }
        C0271C c0271c2 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.FirebaseCoreHostApi.initializeCore", (InterfaceC1035l) c1386j, (C0214f) null);
        if (c1379c != null) {
            c0271c2.m700p(new C1382f(c1379c, 4));
        } else {
            c0271c2.m700p(null);
        }
        C0271C c0271c3 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.FirebaseCoreHostApi.optionsFromResource", (InterfaceC1035l) c1386j, (C0214f) null);
        if (c1379c != null) {
            c0271c3.m700p(new C1382f(c1379c, 5));
        } else {
            c0271c3.m700p(null);
        }
    }
}
