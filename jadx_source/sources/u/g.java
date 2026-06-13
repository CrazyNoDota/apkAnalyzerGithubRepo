package u;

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
import t.C0681c;
import t.C0682d;

/* JADX INFO: loaded from: classes.dex */
public class g extends C0699e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Class f5430k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Constructor f5431l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Method f5432m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Method f5433n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Method f5434o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Method f5435p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Method f5436q;

    public g() throws NoSuchMethodException {
        Method methodW;
        Constructor<?> constructor;
        Method methodV;
        Method method;
        Method method2;
        Method method3;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            methodV = V(cls2);
            Class cls3 = Integer.TYPE;
            method = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method2 = cls2.getMethod("freeze", null);
            method3 = cls2.getMethod("abortCreation", null);
            methodW = W(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e.getClass().getName()), e);
            methodW = null;
            constructor = null;
            methodV = null;
            method = null;
            method2 = null;
            method3 = null;
        }
        this.f5430k = cls;
        this.f5431l = constructor;
        this.f5432m = methodV;
        this.f5433n = method;
        this.f5434o = method2;
        this.f5435p = method3;
        this.f5436q = methodW;
    }

    public static Method V(Class cls) {
        Class cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    public final void P(Object obj) {
        try {
            this.f5435p.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public final boolean Q(Context context, Object obj, String str, int i3, int i4, int i5, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f5432m.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface R(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f5430k, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f5436q.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean S(Object obj) {
        try {
            return ((Boolean) this.f5434o.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final boolean T() {
        Method method = this.f5432m;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return method != null;
    }

    public final Object U() {
        try {
            return this.f5431l.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public Method W(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // u.C0699e, M0.a
    public final Typeface f(Context context, C0681c c0681c, Resources resources, int i3) {
        if (!T()) {
            return super.f(context, c0681c, resources, i3);
        }
        Object objU = U();
        if (objU == null) {
            return null;
        }
        for (C0682d c0682d : c0681c.f5391a) {
            if (!Q(context, objU, c0682d.f5392a, c0682d.e, c0682d.f5393b, c0682d.f5394c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(c0682d.f5395d))) {
                P(objU);
                return null;
            }
        }
        if (S(objU)) {
            return R(objU);
        }
        return null;
    }

    @Override // u.C0699e, M0.a
    public final Typeface g(Context context, y.g[] gVarArr, int i3) {
        Typeface typefaceR;
        boolean zBooleanValue;
        if (gVarArr.length < 1) {
            return null;
        }
        if (!T()) {
            y.g gVarQ = q(gVarArr, i3);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(gVarQ.f5552a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(gVarQ.f5554c).setItalic(gVarQ.f5555d).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } finally {
                }
            } catch (IOException unused) {
                return null;
            }
        }
        HashMap map = new HashMap();
        for (y.g gVar : gVarArr) {
            if (gVar.e == 0) {
                Uri uri = gVar.f5552a;
                if (!map.containsKey(uri)) {
                    map.put(uri, T2.a.B(context, uri));
                }
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
        Object objU = U();
        if (objU == null) {
            return null;
        }
        int length = gVarArr.length;
        int i4 = 0;
        boolean z3 = false;
        while (i4 < length) {
            y.g gVar2 = gVarArr[i4];
            ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(gVar2.f5552a);
            if (byteBuffer != null) {
                try {
                    zBooleanValue = ((Boolean) this.f5433n.invoke(objU, byteBuffer, Integer.valueOf(gVar2.f5553b), null, Integer.valueOf(gVar2.f5554c), Integer.valueOf(gVar2.f5555d ? 1 : 0))).booleanValue();
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                    zBooleanValue = false;
                }
                if (!zBooleanValue) {
                    P(objU);
                    return null;
                }
                z3 = true;
            }
            i4++;
            z3 = z3;
        }
        if (!z3) {
            P(objU);
            return null;
        }
        if (S(objU) && (typefaceR = R(objU)) != null) {
            return Typeface.create(typefaceR, i3);
        }
        return null;
    }

    @Override // M0.a
    public final Typeface i(Context context, Resources resources, int i3, String str, int i4) {
        if (!T()) {
            return super.i(context, resources, i3, str, i4);
        }
        Object objU = U();
        if (objU == null) {
            return null;
        }
        if (!Q(context, objU, str, 0, -1, -1, null)) {
            P(objU);
            return null;
        }
        if (S(objU)) {
            return R(objU);
        }
        return null;
    }
}
