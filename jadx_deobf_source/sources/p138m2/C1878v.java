package p138m2;

import android.view.View;
import io.flutter.plugin.platform.InterfaceC1485g;
import p098b2.C1041r;

/* JADX INFO: renamed from: m2.v */
/* JADX INFO: loaded from: classes.dex */
public final class C1878v {

    /* JADX INFO: renamed from: a */
    public final C1041r f5252a = C1041r.f2913a;

    /* JADX INFO: renamed from: b */
    public final C1858d f5253b;

    public C1878v(C1858d c1858d) {
        this.f5253b = c1858d;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC1485g m3759a(Object obj) {
        if (((Integer) obj) == null) {
            throw new IllegalStateException("An identifier is required to retrieve a View instance.");
        }
        Object objM3755e = this.f5253b.m3755e(r0.intValue());
        if (objM3755e instanceof InterfaceC1485g) {
            return (InterfaceC1485g) objM3755e;
        }
        if (objM3755e instanceof View) {
            return new C1877u((View) objM3755e);
        }
        throw new IllegalStateException("Unable to find a PlatformView or View instance: " + obj + ", " + objM3755e);
    }
}
