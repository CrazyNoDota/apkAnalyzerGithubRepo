package p115g2;

import com.google.firebase.messaging.FirebaseMessaging;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.HashMap;
import p081W0.C0805i;
import p137m1.C1825g;

/* JADX INFO: renamed from: g2.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1381e implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f3633f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C1825g f3634g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C0805i f3635h;

    public /* synthetic */ RunnableC1381e(C1825g c1825g, C0805i c0805i, int i3) {
        this.f3633f = i3;
        this.f3634g = c1825g;
        this.f3635h = c0805i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3633f) {
            case 0:
                FlutterFirebasePluginRegistry.lambda$getPluginConstantsForFirebaseApp$0(this.f3634g, this.f3635h);
                break;
            default:
                C1825g c1825g = this.f3634g;
                C0805i c0805i = this.f3635h;
                try {
                    HashMap map = new HashMap();
                    c1825g.m3742a();
                    if (c1825g.f5093b.equals("[DEFAULT]")) {
                        map.put("AUTO_INIT_ENABLED", Boolean.valueOf(FirebaseMessaging.m2958d().f3425f.m760b()));
                    }
                    c0805i.m1495b(map);
                } catch (Exception e) {
                    c0805i.m1494a(e);
                }
                break;
        }
    }
}
