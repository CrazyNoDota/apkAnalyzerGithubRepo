package p081W0;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import p043L0.RunnableC0479b;
import p054O0.HandlerC0599e;

/* JADX INFO: renamed from: W0.p */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC0812p implements Executor {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f2002f;

    /* JADX INFO: renamed from: g */
    public final Object f2003g;

    public /* synthetic */ ExecutorC0812p(int i3, Object obj) {
        this.f2002f = i3;
        this.f2003g = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f2002f) {
            case 0:
                ((HandlerC0599e) this.f2003g).post(runnable);
                return;
            case 1:
                ((ExecutorService) this.f2003g).execute(new RunnableC0479b(runnable, 2));
                return;
            default:
                runnable.getClass();
                Handler handler = (Handler) this.f2003g;
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
        }
    }

    public ExecutorC0812p() {
        this.f2002f = 0;
        HandlerC0599e handlerC0599e = new HandlerC0599e(Looper.getMainLooper());
        Looper.getMainLooper();
        this.f2003g = handlerC0599e;
    }
}
