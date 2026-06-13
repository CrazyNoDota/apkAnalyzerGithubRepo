package M1;

import I1.C;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import b2.C0184a;
import b2.g;
import b2.m;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e implements m, X1.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0.d f1167f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f1168g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HandlerThread f1169h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Handler f1170i;

    public static String a(e eVar, C0184a c0184a) {
        eVar.getClass();
        Map map = (Map) c0184a.f2768h;
        a aVar = eVar.f1168g;
        return aVar.f1149c + "_" + ((String) map.get("key"));
    }

    @Override // X1.a
    public final void d(C c3) {
        if (this.f1167f != null) {
            this.f1169h.quitSafely();
            this.f1169h = null;
            this.f1167f.P(null);
            this.f1167f = null;
        }
        this.f1168g = null;
    }

    @Override // X1.a
    public final void g(C c3) {
        g gVar = (g) c3.f513g;
        try {
            this.f1168g = new a((Context) c3.f512f, new HashMap());
            HandlerThread handlerThread = new HandlerThread("com.it_nomads.fluttersecurestorage.worker");
            this.f1169h = handlerThread;
            handlerThread.start();
            this.f1170i = new Handler(this.f1169h.getLooper());
            C0.d dVar = new C0.d(gVar, "plugins.it_nomads.com/flutter_secure_storage");
            this.f1167f = dVar;
            dVar.P(this);
        } catch (Exception e) {
            Log.e("FlutterSecureStoragePl", "Registration failed", e);
        }
    }

    @Override // b2.m
    public final void h(C0184a c0184a, c cVar) {
        this.f1170i.post(new d(this, c0184a, new c(cVar)));
    }
}
