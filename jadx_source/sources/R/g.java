package R;

import android.content.Context;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f1448g;

    public /* synthetic */ g(Context context, int i3) {
        this.f1447f = i3;
        this.f1448g = context;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.f1447f) {
            case 0:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new g(this.f1448g, 1));
                break;
            default:
                f.s(this.f1448g, new d(), f.f1438a, false);
                break;
        }
    }
}
