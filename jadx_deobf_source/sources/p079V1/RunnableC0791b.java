package p079V1;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import p066R1.RunnableC0673t;

/* JADX INFO: renamed from: V1.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0791b implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f1968f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C0794e f1969g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Context f1970h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ Handler f1971i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ RunnableC0673t f1972j;

    public /* synthetic */ RunnableC0791b(C0794e c0794e, Context context, Handler handler, RunnableC0673t runnableC0673t, int i3) {
        this.f1968f = i3;
        this.f1969g = c0794e;
        this.f1970h = context;
        this.f1971i = handler;
        this.f1972j = runnableC0673t;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1968f) {
            case 0:
                C0794e c0794e = this.f1969g;
                try {
                    Looper mainLooper = Looper.getMainLooper();
                    (Build.VERSION.SDK_INT >= 28 ? Handler.createAsync(mainLooper) : new Handler(mainLooper)).post(new RunnableC0791b(c0794e, this.f1970h, this.f1971i, this.f1972j, 1));
                    return;
                } catch (Exception e) {
                    Log.e("FlutterLoader", "Flutter initialization failed.", e);
                    throw new RuntimeException(e);
                }
            default:
                this.f1969g.m1479a(this.f1970h.getApplicationContext(), null);
                this.f1971i.post(this.f1972j);
                return;
        }
    }
}
