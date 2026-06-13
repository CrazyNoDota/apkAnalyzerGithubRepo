package g2;

import com.google.firebase.messaging.FirebaseMessaging;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;

/* JADX INFO: renamed from: g2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0337d implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f3477f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ W0.i f3478g;

    public /* synthetic */ RunnableC0337d(W0.i iVar, int i3) {
        this.f3477f = i3;
        this.f3478g = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3477f) {
            case 0:
                FlutterFirebasePluginRegistry.lambda$didReinitializeFirebaseCore$1(this.f3478g);
                break;
            case 1:
                this.f3478g.b(null);
                break;
            default:
                W0.i iVar = this.f3478g;
                try {
                    M0.a.b(FirebaseMessaging.d().b());
                    iVar.b(null);
                } catch (Exception e) {
                    iVar.a(e);
                }
                break;
        }
    }
}
