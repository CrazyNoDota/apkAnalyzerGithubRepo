package p1;

import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import q1.ThreadFactoryC0641a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements B1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5129a;

    @Override // B1.a
    public final Object get() {
        switch (this.f5129a) {
            case 0:
                return Collections.emptySet();
            case 1:
                return null;
            case 2:
                l lVar = ExecutorsRegistrar.f3252a;
                StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
                int i3 = Build.VERSION.SDK_INT;
                builderDetectNetwork.detectResourceMismatches();
                if (i3 >= 26) {
                    builderDetectNetwork.detectUnbufferedIo();
                }
                return new q1.g(Executors.newFixedThreadPool(4, new ThreadFactoryC0641a("Firebase Background", 10, builderDetectNetwork.penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.f3255d.get());
            case 3:
                l lVar2 = ExecutorsRegistrar.f3252a;
                return new q1.g(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new ThreadFactoryC0641a("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.f3255d.get());
            case 4:
                l lVar3 = ExecutorsRegistrar.f3252a;
                return new q1.g(Executors.newCachedThreadPool(new ThreadFactoryC0641a("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.f3255d.get());
            default:
                l lVar4 = ExecutorsRegistrar.f3252a;
                return Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC0641a("Firebase Scheduler", 0, null));
        }
    }
}
