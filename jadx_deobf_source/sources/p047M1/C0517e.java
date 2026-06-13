package p047M1;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import p009C0.C0098d;
import p033I1.C0271C;
import p085X1.InterfaceC0833a;
import p098b2.C1024a;
import p098b2.InterfaceC1030g;
import p098b2.InterfaceC1036m;

/* JADX INFO: renamed from: M1.e */
/* JADX INFO: loaded from: classes.dex */
public class C0517e implements InterfaceC1036m, InterfaceC0833a {

    /* JADX INFO: renamed from: f */
    public C0098d f1217f;

    /* JADX INFO: renamed from: g */
    public C0513a f1218g;

    /* JADX INFO: renamed from: h */
    public HandlerThread f1219h;

    /* JADX INFO: renamed from: i */
    public Handler f1220i;

    /* JADX INFO: renamed from: a */
    public static String m1063a(C0517e c0517e, C1024a c1024a) {
        c0517e.getClass();
        Map map = (Map) c1024a.f2903h;
        C0513a c0513a = c0517e.f1218g;
        return c0513a.f1198c + "_" + ((String) map.get("key"));
    }

    @Override // p085X1.InterfaceC0833a
    /* JADX INFO: renamed from: d */
    public final void mo1064d(C0271C c0271c) {
        if (this.f1217f != null) {
            this.f1219h.quitSafely();
            this.f1219h = null;
            this.f1217f.m423P(null);
            this.f1217f = null;
        }
        this.f1218g = null;
    }

    @Override // p085X1.InterfaceC0833a
    /* JADX INFO: renamed from: g */
    public final void mo1065g(C0271C c0271c) {
        InterfaceC1030g interfaceC1030g = (InterfaceC1030g) c0271c.f547g;
        try {
            this.f1218g = new C0513a((Context) c0271c.f546f, new HashMap());
            HandlerThread handlerThread = new HandlerThread("com.it_nomads.fluttersecurestorage.worker");
            this.f1219h = handlerThread;
            handlerThread.start();
            this.f1220i = new Handler(this.f1219h.getLooper());
            C0098d c0098d = new C0098d(interfaceC1030g, "plugins.it_nomads.com/flutter_secure_storage");
            this.f1217f = c0098d;
            c0098d.m423P(this);
        } catch (Exception e) {
            Log.e("FlutterSecureStoragePl", "Registration failed", e);
        }
    }

    @Override // p098b2.InterfaceC1036m
    /* JADX INFO: renamed from: h */
    public final void mo385h(C1024a c1024a, C0515c c0515c) {
        this.f1220i.post(new RunnableC0516d(this, c1024a, new C0515c(c0515c)));
    }
}
