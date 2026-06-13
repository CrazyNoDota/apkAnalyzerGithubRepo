package p113g0;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.WindowManager;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import p003A2.AbstractC0011i;
import p004B.AbstractC0052e;
import p004B.C0031I;
import p004B.C0033K;
import p004B.C0034L;
import p004B.C0044W;
import p104d0.C1312b;
import p129k0.C1705a;
import p154q2.C1985a;

/* JADX INFO: renamed from: g0.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1375m implements InterfaceC1374l {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f3620b = 0;

    static {
        new ArrayList(new C1985a(new Integer[]{1, 2, 4, 8, 16, 32, 64, 128}, true));
    }

    /* JADX INFO: renamed from: a */
    public static C1373k m3045a(Activity activity) throws Exception {
        Rect rect;
        C0044W c0044wMo55b;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            rect = ((WindowManager) activity.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds();
            AbstractC0011i.m25d(rect, "wm.currentWindowMetrics.bounds");
        } else if (i3 >= 29) {
            Configuration configuration = activity.getResources().getConfiguration();
            try {
                Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(configuration);
                Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                AbstractC0011i.m24c(objInvoke, "null cannot be cast to non-null type android.graphics.Rect");
                rect = new Rect((Rect) objInvoke);
            } catch (IllegalAccessException e) {
                Log.w("m", e);
                rect = m3046b(activity);
            } catch (NoSuchFieldException e3) {
                Log.w("m", e3);
                rect = m3046b(activity);
            } catch (NoSuchMethodException e4) {
                Log.w("m", e4);
                rect = m3046b(activity);
            } catch (InvocationTargetException e5) {
                Log.w("m", e5);
                rect = m3046b(activity);
            }
        } else if (i3 >= 28) {
            rect = m3046b(activity);
        } else {
            rect = new Rect();
            Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
            defaultDisplay.getRectSize(rect);
            if (!activity.isInMultiWindowMode()) {
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                Resources resources = activity.getResources();
                int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
                int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
                int i4 = rect.bottom + dimensionPixelSize;
                if (i4 == point.y) {
                    rect.bottom = i4;
                } else {
                    int i5 = rect.right + dimensionPixelSize;
                    if (i5 == point.x) {
                        rect.right = i5;
                    }
                }
            }
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 30) {
            c0044wMo55b = (i6 >= 30 ? new C0034L() : i6 >= 29 ? new C0033K() : new C0031I()).mo55b();
            AbstractC0011i.m25d(c0044wMo55b, "{\n            WindowInse…ilder().build()\n        }");
        } else {
            if (i6 < 30) {
                throw new Exception("Incompatible SDK version");
            }
            c0044wMo55b = C1705a.f4720a.m3618a(activity);
        }
        return new C1373k(new C1312b(rect), c0044wMo55b);
    }

    /* JADX INFO: renamed from: b */
    public static Rect m3046b(Activity activity) {
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        DisplayCutout displayCutoutM170j = null;
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (activity.isInMultiWindowMode()) {
                Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                AbstractC0011i.m24c(objInvoke, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) objInvoke);
            } else {
                Object objInvoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                AbstractC0011i.m24c(objInvoke2, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) objInvoke2);
            }
        } catch (IllegalAccessException e) {
            Log.w("m", e);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        } catch (NoSuchFieldException e3) {
            Log.w("m", e3);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        } catch (NoSuchMethodException e4) {
            Log.w("m", e4);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        } catch (InvocationTargetException e5) {
            Log.w("m", e5);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        AbstractC0011i.m25d(defaultDisplay, "currentDisplay");
        defaultDisplay.getRealSize(point);
        if (!activity.isInMultiWindowMode()) {
            Resources resources = activity.getResources();
            int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
            int i3 = rect.bottom + dimensionPixelSize;
            if (i3 == point.y) {
                rect.bottom = i3;
            } else {
                int i4 = rect.right + dimensionPixelSize;
                if (i4 == point.x) {
                    rect.right = i4;
                } else if (rect.left == dimensionPixelSize) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !activity.isInMultiWindowMode()) {
            try {
                Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
                constructor.setAccessible(true);
                Object objNewInstance = constructor.newInstance(null);
                Method declaredMethod = defaultDisplay.getClass().getDeclaredMethod("getDisplayInfo", objNewInstance.getClass());
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(defaultDisplay, objNewInstance);
                Field declaredField2 = objNewInstance.getClass().getDeclaredField("displayCutout");
                declaredField2.setAccessible(true);
                Object obj2 = declaredField2.get(objNewInstance);
                if (AbstractC0052e.m184x(obj2)) {
                    displayCutoutM170j = AbstractC0052e.m170j(obj2);
                }
            } catch (ClassNotFoundException e6) {
                Log.w("m", e6);
            } catch (IllegalAccessException e7) {
                Log.w("m", e7);
            } catch (InstantiationException e8) {
                Log.w("m", e8);
            } catch (NoSuchFieldException e9) {
                Log.w("m", e9);
            } catch (NoSuchMethodException e10) {
                Log.w("m", e10);
            } catch (InvocationTargetException e11) {
                Log.w("m", e11);
            }
            if (displayCutoutM170j != null) {
                if (rect.left == displayCutoutM170j.getSafeInsetLeft()) {
                    rect.left = 0;
                }
                if (point.x - rect.right == displayCutoutM170j.getSafeInsetRight()) {
                    rect.right = displayCutoutM170j.getSafeInsetRight() + rect.right;
                }
                if (rect.top == displayCutoutM170j.getSafeInsetTop()) {
                    rect.top = 0;
                }
                if (point.y - rect.bottom == displayCutoutM170j.getSafeInsetBottom()) {
                    rect.bottom = displayCutoutM170j.getSafeInsetBottom() + rect.bottom;
                }
            }
        }
        return rect;
    }
}
