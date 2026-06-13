package g2;

import com.google.firebase.messaging.FirebaseMessaging;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.HashMap;

/* JADX INFO: renamed from: g2.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0338e implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f3479f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m1.g f3480g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ W0.i f3481h;

    public /* synthetic */ RunnableC0338e(m1.g gVar, W0.i iVar, int i3) {
        this.f3479f = i3;
        this.f3480g = gVar;
        this.f3481h = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3479f) {
            case 0:
                FlutterFirebasePluginRegistry.lambda$getPluginConstantsForFirebaseApp$0(this.f3480g, this.f3481h);
                break;
            default:
                m1.g gVar = this.f3480g;
                W0.i iVar = this.f3481h;
                try {
                    HashMap map = new HashMap();
                    gVar.a();
                    if (gVar.f4864b.equals("[DEFAULT]")) {
                        map.put("AUTO_INIT_ENABLED", Boolean.valueOf(FirebaseMessaging.d().f3276f.b()));
                    }
                    iVar.b(map);
                } catch (Exception e) {
                    iVar.a(e);
                }
                break;
        }
    }
}
