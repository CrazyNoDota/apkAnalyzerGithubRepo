package m2;

import android.view.View;

/* JADX INFO: renamed from: m2.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0595v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b2.r f5019a = b2.r.f2778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0577d f5020b;

    public C0595v(C0577d c0577d) {
        this.f5020b = c0577d;
    }

    public final io.flutter.plugin.platform.g a(Object obj) {
        if (((Integer) obj) == null) {
            throw new IllegalStateException("An identifier is required to retrieve a View instance.");
        }
        Object objE = this.f5020b.e(r0.intValue());
        if (objE instanceof io.flutter.plugin.platform.g) {
            return (io.flutter.plugin.platform.g) objE;
        }
        if (objE instanceof View) {
            return new C0594u((View) objE);
        }
        throw new IllegalStateException("Unable to find a PlatformView or View instance: " + obj + ", " + objE);
    }
}
