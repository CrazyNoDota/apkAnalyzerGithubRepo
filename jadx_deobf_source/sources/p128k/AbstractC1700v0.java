package p128k;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p004B.AbstractC0024B;

/* JADX INFO: renamed from: k.v0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1700v0 {

    /* JADX INFO: renamed from: a */
    public static final Method f4702a;

    static {
        try {
            Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
            f4702a = declaredMethod;
            if (declaredMethod.isAccessible()) {
                return;
            }
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method computeFitSystemWindows. Oh well.");
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3608a(View view) {
        Field field = AbstractC0024B.f28a;
        return view.getLayoutDirection() == 1;
    }
}
