package p064R;

import android.content.Context;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: R.g */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0639g implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f1509f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Context f1510g;

    public /* synthetic */ RunnableC0639g(Context context, int i3) {
        this.f1509f = i3;
        this.f1510g = context;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.f1509f) {
            case 0:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new RunnableC0639g(this.f1510g, 1));
                break;
            default:
                AbstractC0638f.m1203s(this.f1510g, new ExecutorC0636d(), AbstractC0638f.f1499a, false);
                break;
        }
    }
}
