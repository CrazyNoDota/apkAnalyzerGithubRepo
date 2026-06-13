package g2;

import I1.C;

/* JADX INFO: loaded from: classes.dex */
public interface i {
    static void b(b2.g gVar, C0336c c0336c) {
        j jVar = j.f3487d;
        C c3 = new C(gVar, "dev.flutter.pigeon.FirebaseCoreHostApi.initializeApp", (b2.l) jVar, (G0.f) null);
        if (c0336c != null) {
            c3.p(new C0339f(c0336c, 3));
        } else {
            c3.p(null);
        }
        C c4 = new C(gVar, "dev.flutter.pigeon.FirebaseCoreHostApi.initializeCore", (b2.l) jVar, (G0.f) null);
        if (c0336c != null) {
            c4.p(new C0339f(c0336c, 4));
        } else {
            c4.p(null);
        }
        C c5 = new C(gVar, "dev.flutter.pigeon.FirebaseCoreHostApi.optionsFromResource", (b2.l) jVar, (G0.f) null);
        if (c0336c != null) {
            c5.p(new C0339f(c0336c, 5));
        } else {
            c5.p(null);
        }
    }
}
