package g2;

import I1.C;
import b2.r;

/* JADX INFO: loaded from: classes.dex */
public interface h {
    static void a(b2.g gVar, C0336c c0336c) {
        C c3 = new C(gVar, "dev.flutter.pigeon.FirebaseAppHostApi.setAutomaticDataCollectionEnabled", (b2.l) new r(), (G0.f) null);
        if (c0336c != null) {
            c3.p(new C0339f(c0336c, 0));
        } else {
            c3.p(null);
        }
        C c4 = new C(gVar, "dev.flutter.pigeon.FirebaseAppHostApi.setAutomaticResourceManagementEnabled", (b2.l) new r(), (G0.f) null);
        if (c0336c != null) {
            c4.p(new C0339f(c0336c, 1));
        } else {
            c4.p(null);
        }
        C c5 = new C(gVar, "dev.flutter.pigeon.FirebaseAppHostApi.delete", (b2.l) new r(), (G0.f) null);
        if (c0336c != null) {
            c5.p(new C0339f(c0336c, 2));
        } else {
            c5.p(null);
        }
    }
}
