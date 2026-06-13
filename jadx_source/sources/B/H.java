package B;

import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public abstract class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Field f31a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Field f32b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Field f33c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f34d;

    static {
        try {
            Field declaredField = View.class.getDeclaredField("mAttachInfo");
            f31a = declaredField;
            declaredField.setAccessible(true);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            Field declaredField2 = cls.getDeclaredField("mStableInsets");
            f32b = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = cls.getDeclaredField("mContentInsets");
            f33c = declaredField3;
            declaredField3.setAccessible(true);
            f34d = true;
        } catch (ReflectiveOperationException e) {
            Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e.getMessage(), e);
        }
    }
}
