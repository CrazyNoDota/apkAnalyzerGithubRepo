package p115g2;

import p024G0.C0214f;
import p033I1.C0271C;
import p098b2.C1041r;
import p098b2.InterfaceC1030g;
import p098b2.InterfaceC1035l;

/* JADX INFO: renamed from: g2.h */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1384h {
    /* JADX INFO: renamed from: a */
    static void m3050a(InterfaceC1030g interfaceC1030g, C1379c c1379c) {
        C0271C c0271c = new C0271C(interfaceC1030g, "dev.flutter.pigeon.FirebaseAppHostApi.setAutomaticDataCollectionEnabled", (InterfaceC1035l) new C1041r(), (C0214f) null);
        if (c1379c != null) {
            c0271c.m700p(new C1382f(c1379c, 0));
        } else {
            c0271c.m700p(null);
        }
        C0271C c0271c2 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.FirebaseAppHostApi.setAutomaticResourceManagementEnabled", (InterfaceC1035l) new C1041r(), (C0214f) null);
        if (c1379c != null) {
            c0271c2.m700p(new C1382f(c1379c, 1));
        } else {
            c0271c2.m700p(null);
        }
        C0271C c0271c3 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.FirebaseAppHostApi.delete", (InterfaceC1035l) new C1041r(), (C0214f) null);
        if (c1379c != null) {
            c0271c3.m700p(new C1382f(c1379c, 2));
        } else {
            c0271c3.m700p(null);
        }
    }
}
