package u;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import t.C0681c;
import t.C0682d;

/* JADX INFO: renamed from: u.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0699e extends M0.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Class f5421f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Constructor f5422g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Method f5423h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Method f5424i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static boolean f5425j = false;

    public static boolean N(Object obj, String str, int i3, boolean z3) throws NoSuchMethodException {
        O();
        try {
            return ((Boolean) f5423h.invoke(obj, str, Integer.valueOf(i3), Boolean.valueOf(z3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    public static void O() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f5425j) {
            return;
        }
        f5425j = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi21Impl", e.getClass().getName(), e);
            method = null;
            cls = null;
            method2 = null;
        }
        f5422g = constructor;
        f5421f = cls;
        f5423h = method2;
        f5424i = method;
    }

    @Override // M0.a
    public Typeface f(Context context, C0681c c0681c, Resources resources, int i3) throws NoSuchMethodException {
        O();
        try {
            Object objNewInstance = f5422g.newInstance(null);
            for (C0682d c0682d : c0681c.f5391a) {
                File fileW = T2.a.w(context);
                if (fileW == null) {
                    return null;
                }
                try {
                    if (!T2.a.i(fileW, resources, c0682d.f5396f)) {
                        return null;
                    }
                    if (!N(objNewInstance, fileW.getPath(), c0682d.f5393b, c0682d.f5394c)) {
                        return null;
                    }
                    fileW.delete();
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    fileW.delete();
                }
            }
            O();
            try {
                Object objNewInstance2 = Array.newInstance((Class<?>) f5421f, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) f5424i.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // M0.a
    public Typeface g(Context context, y.g[] gVarArr, int i3) {
        String str;
        if (gVarArr.length < 1) {
            return null;
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(q(gVarArr, i3).f5552a, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                try {
                    str = Os.readlink("/proc/self/fd/" + parcelFileDescriptorOpenFileDescriptor.getFd());
                } catch (ErrnoException unused) {
                }
                File file = OsConstants.S_ISREG(Os.stat(str).st_mode) ? new File(str) : null;
                if (file != null && file.canRead()) {
                    Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceCreateFromFile;
                }
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    Typeface typefaceH = h(context, fileInputStream);
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceH;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused2) {
            return null;
        }
    }
}
