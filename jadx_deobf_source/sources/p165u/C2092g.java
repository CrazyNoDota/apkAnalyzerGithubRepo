package p165u;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p074T2.AbstractC0776a;
import p161t.C2067c;
import p161t.C2068d;
import p178y.C2153g;

/* JADX INFO: renamed from: u.g */
/* JADX INFO: loaded from: classes.dex */
public class C2092g extends C2090e {

    /* JADX INFO: renamed from: k */
    public final Class f5684k;

    /* JADX INFO: renamed from: l */
    public final Constructor f5685l;

    /* JADX INFO: renamed from: m */
    public final Method f5686m;

    /* JADX INFO: renamed from: n */
    public final Method f5687n;

    /* JADX INFO: renamed from: o */
    public final Method f5688o;

    /* JADX INFO: renamed from: p */
    public final Method f5689p;

    /* JADX INFO: renamed from: q */
    public final Method f5690q;

    public C2092g() throws NoSuchMethodException {
        Method methodMo3946W;
        Constructor<?> constructor;
        Method methodM3939V;
        Method method;
        Method method2;
        Method method3;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            methodM3939V = m3939V(cls2);
            Class cls3 = Integer.TYPE;
            method = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method2 = cls2.getMethod("freeze", null);
            method3 = cls2.getMethod("abortCreation", null);
            methodMo3946W = mo3946W(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e.getClass().getName()), e);
            methodMo3946W = null;
            constructor = null;
            methodM3939V = null;
            method = null;
            method2 = null;
            method3 = null;
        }
        this.f5684k = cls;
        this.f5685l = constructor;
        this.f5686m = methodM3939V;
        this.f5687n = method;
        this.f5688o = method2;
        this.f5689p = method3;
        this.f5690q = methodMo3946W;
    }

    /* JADX INFO: renamed from: V */
    public static Method m3939V(Class cls) {
        Class cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    /* JADX INFO: renamed from: P */
    public final void m3940P(Object obj) {
        try {
            this.f5689p.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m3941Q(Context context, Object obj, String str, int i3, int i4, int i5, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f5686m.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: R */
    public Typeface mo3942R(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f5684k, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f5690q.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: S */
    public final boolean m3943S(Object obj) {
        try {
            return ((Boolean) this.f5688o.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: T */
    public final boolean m3944T() {
        Method method = this.f5686m;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return method != null;
    }

    /* JADX INFO: renamed from: U */
    public final Object m3945U() {
        try {
            return this.f5685l.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: W */
    public Method mo3946W(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // p165u.C2090e, p046M0.AbstractC0511a
    /* JADX INFO: renamed from: f */
    public final Typeface mo1041f(Context context, C2067c c2067c, Resources resources, int i3) {
        if (!m3944T()) {
            return super.mo1041f(context, c2067c, resources, i3);
        }
        Object objM3945U = m3945U();
        if (objM3945U == null) {
            return null;
        }
        for (C2068d c2068d : c2067c.f5643a) {
            if (!m3941Q(context, objM3945U, c2068d.f5644a, c2068d.f5648e, c2068d.f5645b, c2068d.f5646c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(c2068d.f5647d))) {
                m3940P(objM3945U);
                return null;
            }
        }
        if (m3943S(objM3945U)) {
            return mo3942R(objM3945U);
        }
        return null;
    }

    @Override // p165u.C2090e, p046M0.AbstractC0511a
    /* JADX INFO: renamed from: g */
    public final Typeface mo1042g(Context context, C2153g[] c2153gArr, int i3) {
        Typeface typefaceMo3942R;
        boolean zBooleanValue;
        if (c2153gArr.length < 1) {
            return null;
        }
        if (!m3944T()) {
            C2153g c2153gMo1047q = mo1047q(c2153gArr, i3);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(c2153gMo1047q.f5813a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(c2153gMo1047q.f5815c).setItalic(c2153gMo1047q.f5816d).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } finally {
                }
            } catch (IOException unused) {
                return null;
            }
        }
        HashMap map = new HashMap();
        for (C2153g c2153g : c2153gArr) {
            if (c2153g.f5817e == 0) {
                Uri uri = c2153g.f5813a;
                if (!map.containsKey(uri)) {
                    map.put(uri, AbstractC0776a.m1408B(context, uri));
                }
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
        Object objM3945U = m3945U();
        if (objM3945U == null) {
            return null;
        }
        int length = c2153gArr.length;
        int i4 = 0;
        boolean z3 = false;
        while (i4 < length) {
            C2153g c2153g2 = c2153gArr[i4];
            ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(c2153g2.f5813a);
            if (byteBuffer != null) {
                try {
                    zBooleanValue = ((Boolean) this.f5687n.invoke(objM3945U, byteBuffer, Integer.valueOf(c2153g2.f5814b), null, Integer.valueOf(c2153g2.f5815c), Integer.valueOf(c2153g2.f5816d ? 1 : 0))).booleanValue();
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                    zBooleanValue = false;
                }
                if (!zBooleanValue) {
                    m3940P(objM3945U);
                    return null;
                }
                z3 = true;
            }
            i4++;
            z3 = z3;
        }
        if (!z3) {
            m3940P(objM3945U);
            return null;
        }
        if (m3943S(objM3945U) && (typefaceMo3942R = mo3942R(objM3945U)) != null) {
            return Typeface.create(typefaceMo3942R, i3);
        }
        return null;
    }

    @Override // p046M0.AbstractC0511a
    /* JADX INFO: renamed from: i */
    public final Typeface mo1044i(Context context, Resources resources, int i3, String str, int i4) {
        if (!m3944T()) {
            return super.mo1044i(context, resources, i3, str, i4);
        }
        Object objM3945U = m3945U();
        if (objM3945U == null) {
            return null;
        }
        if (!m3941Q(context, objM3945U, str, 0, -1, -1, null)) {
            m3940P(objM3945U);
            return null;
        }
        if (m3943S(objM3945U)) {
            return mo3942R(objM3945U);
        }
        return null;
    }
}
