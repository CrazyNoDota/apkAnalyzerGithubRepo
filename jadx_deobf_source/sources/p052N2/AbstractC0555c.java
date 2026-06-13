package p052N2;

import java.lang.reflect.Method;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: renamed from: N2.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0555c {

    /* JADX INFO: renamed from: a */
    public static final Method f1290a;

    static {
        Method method;
        try {
            method = ScheduledThreadPoolExecutor.class.getMethod("setRemoveOnCancelPolicy", Boolean.TYPE);
        } catch (Throwable unused) {
            method = null;
        }
        f1290a = method;
    }
}
