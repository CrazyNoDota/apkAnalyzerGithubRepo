package p183z1;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p043L0.ThreadFactoryC0478a;

/* JADX INFO: renamed from: z1.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2181b {
    /* JADX INFO: renamed from: a */
    public static ThreadPoolExecutor m4024a() {
        return new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC0478a("firebase-iid-executor"));
    }
}
