package V1;

import R1.t;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1880f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e f1881g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f1882h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Handler f1883i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ t f1884j;

    public /* synthetic */ b(e eVar, Context context, Handler handler, t tVar, int i3) {
        this.f1880f = i3;
        this.f1881g = eVar;
        this.f1882h = context;
        this.f1883i = handler;
        this.f1884j = tVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1880f) {
            case 0:
                e eVar = this.f1881g;
                try {
                    Looper mainLooper = Looper.getMainLooper();
                    (Build.VERSION.SDK_INT >= 28 ? Handler.createAsync(mainLooper) : new Handler(mainLooper)).post(new b(eVar, this.f1882h, this.f1883i, this.f1884j, 1));
                    return;
                } catch (Exception e) {
                    Log.e("FlutterLoader", "Flutter initialization failed.", e);
                    throw new RuntimeException(e);
                }
            default:
                this.f1881g.a(this.f1882h.getApplicationContext(), null);
                this.f1883i.post(this.f1884j);
                return;
        }
    }
}
