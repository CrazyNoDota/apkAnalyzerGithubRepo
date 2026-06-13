package W0;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Executor {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f1913g;

    public /* synthetic */ p(int i3, Object obj) {
        this.f1912f = i3;
        this.f1913g = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f1912f) {
            case 0:
                ((O0.e) this.f1913g).post(runnable);
                return;
            case 1:
                ((ExecutorService) this.f1913g).execute(new L0.b(runnable, 2));
                return;
            default:
                runnable.getClass();
                Handler handler = (Handler) this.f1913g;
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
        }
    }

    public p() {
        this.f1912f = 0;
        O0.e eVar = new O0.e(Looper.getMainLooper());
        Looper.getMainLooper();
        this.f1913g = eVar;
    }
}
