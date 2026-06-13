package p149p1;

import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p006B1.InterfaceC0075a;
import p153q1.ScheduledExecutorServiceC1980g;
import p153q1.ThreadFactoryC1974a;

/* JADX INFO: renamed from: p1.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1928d implements InterfaceC0075a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5368a;

    @Override // p006B1.InterfaceC0075a
    public final Object get() {
        switch (this.f5368a) {
            case 0:
                return Collections.emptySet();
            case 1:
                return null;
            case 2:
                C1936l c1936l = ExecutorsRegistrar.f3399a;
                StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
                int i3 = Build.VERSION.SDK_INT;
                builderDetectNetwork.detectResourceMismatches();
                if (i3 >= 26) {
                    builderDetectNetwork.detectUnbufferedIo();
                }
                return new ScheduledExecutorServiceC1980g(Executors.newFixedThreadPool(4, new ThreadFactoryC1974a("Firebase Background", 10, builderDetectNetwork.penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.f3402d.get());
            case 3:
                C1936l c1936l2 = ExecutorsRegistrar.f3399a;
                return new ScheduledExecutorServiceC1980g(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new ThreadFactoryC1974a("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.f3402d.get());
            case 4:
                C1936l c1936l3 = ExecutorsRegistrar.f3399a;
                return new ScheduledExecutorServiceC1980g(Executors.newCachedThreadPool(new ThreadFactoryC1974a("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.f3402d.get());
            default:
                C1936l c1936l4 = ExecutorsRegistrar.f3399a;
                return Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC1974a("Firebase Scheduler", 0, null));
        }
    }
}
