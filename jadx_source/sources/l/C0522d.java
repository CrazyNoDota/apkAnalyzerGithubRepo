package l;

import a.AbstractC0119a;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: l.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0522d extends AbstractC0119a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4670a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Handler f4671b;

    public C0522d() {
        Executors.newFixedThreadPool(4, new ThreadFactoryC0520b());
    }

    public static Handler K0(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return AbstractC0521c.a(looper);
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
