package p165u;

import android.graphics.Typeface;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: u.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2093h extends C2092g {
    @Override // p165u.C2092g
    /* JADX INFO: renamed from: R */
    public final Typeface mo3942R(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f5684k, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f5690q.invoke(null, objNewInstance, "sans-serif", -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // p165u.C2092g
    /* JADX INFO: renamed from: W */
    public final Method mo3946W(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, String.class, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
