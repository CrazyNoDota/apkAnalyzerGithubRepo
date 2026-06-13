package p038J2;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;
import p003A2.AbstractC0011i;
import p074T2.AbstractC0776a;
import p150p2.C1945d;

/* JADX INFO: renamed from: J2.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0441d {
    private static volatile Choreographer choreographer;

    static {
        Object objM1445l;
        try {
            objM1445l = new C0440c(m910a(Looper.getMainLooper()));
        } catch (Throwable th) {
            objM1445l = AbstractC0776a.m1445l(th);
        }
        if (objM1445l instanceof C1945d) {
            objM1445l = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Handler m910a(Looper looper) throws IllegalAccessException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 28) {
            Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
            AbstractC0011i.m24c(objInvoke, "null cannot be cast to non-null type android.os.Handler");
            return (Handler) objInvoke;
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (NoSuchMethodException unused) {
            return new Handler(looper);
        }
    }
}
