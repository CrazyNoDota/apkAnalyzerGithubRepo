package p115g2;

import com.google.firebase.messaging.FirebaseMessaging;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import p046M0.AbstractC0511a;
import p081W0.C0805i;

/* JADX INFO: renamed from: g2.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1380d implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f3631f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C0805i f3632g;

    public /* synthetic */ RunnableC1380d(C0805i c0805i, int i3) {
        this.f3631f = i3;
        this.f3632g = c0805i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3631f) {
            case 0:
                FlutterFirebasePluginRegistry.lambda$didReinitializeFirebaseCore$1(this.f3632g);
                break;
            case 1:
                this.f3632g.m1495b(null);
                break;
            default:
                C0805i c0805i = this.f3632g;
                try {
                    AbstractC0511a.m1024b(FirebaseMessaging.m2958d().m2961b());
                    c0805i.m1495b(null);
                } catch (Exception e) {
                    c0805i.m1494a(e);
                }
                break;
        }
    }
}
