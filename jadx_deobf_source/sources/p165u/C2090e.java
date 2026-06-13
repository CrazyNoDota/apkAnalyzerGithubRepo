package p165u;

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
import p046M0.AbstractC0511a;
import p074T2.AbstractC0776a;
import p161t.C2067c;
import p161t.C2068d;
import p178y.C2153g;

/* JADX INFO: renamed from: u.e */
/* JADX INFO: loaded from: classes.dex */
public class C2090e extends AbstractC0511a {

    /* JADX INFO: renamed from: f */
    public static Class f5675f = null;

    /* JADX INFO: renamed from: g */
    public static Constructor f5676g = null;

    /* JADX INFO: renamed from: h */
    public static Method f5677h = null;

    /* JADX INFO: renamed from: i */
    public static Method f5678i = null;

    /* JADX INFO: renamed from: j */
    public static boolean f5679j = false;

    /* JADX INFO: renamed from: N */
    public static boolean m3935N(Object obj, String str, int i3, boolean z3) throws NoSuchMethodException {
        m3936O();
        try {
            return ((Boolean) f5677h.invoke(obj, str, Integer.valueOf(i3), Boolean.valueOf(z3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: O */
    public static void m3936O() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f5679j) {
            return;
        }
        f5679j = true;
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
        f5676g = constructor;
        f5675f = cls;
        f5677h = method2;
        f5678i = method;
    }

    @Override // p046M0.AbstractC0511a
    /* JADX INFO: renamed from: f */
    public Typeface mo1041f(Context context, C2067c c2067c, Resources resources, int i3) throws NoSuchMethodException {
        m3936O();
        try {
            Object objNewInstance = f5676g.newInstance(null);
            for (C2068d c2068d : c2067c.f5643a) {
                File fileM1456w = AbstractC0776a.m1456w(context);
                if (fileM1456w == null) {
                    return null;
                }
                try {
                    if (!AbstractC0776a.m1442i(fileM1456w, resources, c2068d.f5649f)) {
                        return null;
                    }
                    if (!m3935N(objNewInstance, fileM1456w.getPath(), c2068d.f5645b, c2068d.f5646c)) {
                        return null;
                    }
                    fileM1456w.delete();
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    fileM1456w.delete();
                }
            }
            m3936O();
            try {
                Object objNewInstance2 = Array.newInstance((Class<?>) f5675f, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) f5678i.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // p046M0.AbstractC0511a
    /* JADX INFO: renamed from: g */
    public Typeface mo1042g(Context context, C2153g[] c2153gArr, int i3) {
        String str;
        if (c2153gArr.length < 1) {
            return null;
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(mo1047q(c2153gArr, i3).f5813a, "r", null);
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
                    Typeface typefaceMo1043h = mo1043h(context, fileInputStream);
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceMo1043h;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused2) {
            return null;
        }
    }
}
