package p132l;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executors;
import p091a.AbstractC0872a;

/* JADX INFO: renamed from: l.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1766d extends AbstractC0872a {

    /* JADX INFO: renamed from: a */
    public final Object f4887a = new Object();

    /* JADX INFO: renamed from: b */
    public volatile Handler f4888b;

    public C1766d() {
        Executors.newFixedThreadPool(4, new ThreadFactoryC1764b());
    }

    /* JADX INFO: renamed from: K0 */
    public static Handler m3667K0(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return AbstractC1765c.m3666a(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }
}
