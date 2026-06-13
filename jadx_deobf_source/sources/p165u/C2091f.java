package p165u;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import p046M0.AbstractC0511a;
import p074T2.AbstractC0776a;
import p143o.C1901k;
import p178y.C2153g;

/* JADX INFO: renamed from: u.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2091f extends AbstractC0511a {

    /* JADX INFO: renamed from: f */
    public static final Class f5680f;

    /* JADX INFO: renamed from: g */
    public static final Constructor f5681g;

    /* JADX INFO: renamed from: h */
    public static final Method f5682h;

    /* JADX INFO: renamed from: i */
    public static final Method f5683i;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi24Impl", e.getClass().getName(), e);
            cls = null;
            method = null;
            method2 = null;
        }
        f5681g = constructor;
        f5680f = cls;
        f5682h = method2;
        f5683i = method;
    }

    /* JADX INFO: renamed from: N */
    public static boolean m3937N(Object obj, ByteBuffer byteBuffer, int i3, int i4, boolean z3) {
        try {
            return ((Boolean) f5682h.invoke(obj, byteBuffer, Integer.valueOf(i3), null, Integer.valueOf(i4), Boolean.valueOf(z3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: O */
    public static Typeface m3938O(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f5680f, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f5683i.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x005b A[SYNTHETIC] */
    @Override // p046M0.AbstractC0511a
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Typeface mo1041f(android.content.Context r17, p161t.C2067c r18, android.content.res.Resources r19, int r20) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.reflect.InvocationTargetException {
        /*
            r16 = this;
            r1 = 0
            java.lang.reflect.Constructor r0 = p165u.C2091f.f5681g     // Catch: java.lang.Throwable -> L9
            java.lang.Object r0 = r0.newInstance(r1)     // Catch: java.lang.Throwable -> L9
            r2 = r0
            goto La
        L9:
            r2 = r1
        La:
            if (r2 != 0) goto Ld
            return r1
        Ld:
            r0 = r18
            t.d[] r3 = r0.f5643a
            int r4 = r3.length
            r0 = 0
            r5 = r0
        L14:
            if (r5 >= r4) goto L71
            r6 = r3[r5]
            int r0 = r6.f5649f
            java.io.File r7 = p074T2.AbstractC0776a.m1456w(r17)
            if (r7 != 0) goto L24
            r8 = r19
        L22:
            r0 = r1
            goto L59
        L24:
            r8 = r19
            boolean r0 = p074T2.AbstractC0776a.m1442i(r7, r8, r0)     // Catch: java.lang.Throwable -> L6c
            if (r0 != 0) goto L30
            r7.delete()
            goto L22
        L30:
            java.io.FileInputStream r9 = new java.io.FileInputStream     // Catch: java.io.IOException -> L55 java.lang.Throwable -> L6c
            r9.<init>(r7)     // Catch: java.io.IOException -> L55 java.lang.Throwable -> L6c
            java.nio.channels.FileChannel r10 = r9.getChannel()     // Catch: java.lang.Throwable -> L49
            long r14 = r10.size()     // Catch: java.lang.Throwable -> L49
            java.nio.channels.FileChannel$MapMode r11 = java.nio.channels.FileChannel.MapMode.READ_ONLY     // Catch: java.lang.Throwable -> L49
            r12 = 0
            java.nio.MappedByteBuffer r0 = r10.map(r11, r12, r14)     // Catch: java.lang.Throwable -> L49
            r9.close()     // Catch: java.io.IOException -> L55 java.lang.Throwable -> L6c
            goto L56
        L49:
            r0 = move-exception
            r10 = r0
            r9.close()     // Catch: java.lang.Throwable -> L4f
            goto L54
        L4f:
            r0 = move-exception
            r9 = r0
            r10.addSuppressed(r9)     // Catch: java.io.IOException -> L55 java.lang.Throwable -> L6c
        L54:
            throw r10     // Catch: java.io.IOException -> L55 java.lang.Throwable -> L6c
        L55:
            r0 = r1
        L56:
            r7.delete()
        L59:
            if (r0 != 0) goto L5c
            return r1
        L5c:
            int r7 = r6.f5645b
            boolean r9 = r6.f5646c
            int r6 = r6.f5648e
            boolean r0 = m3937N(r2, r0, r6, r7, r9)
            if (r0 != 0) goto L69
            return r1
        L69:
            int r5 = r5 + 1
            goto L14
        L6c:
            r0 = move-exception
            r7.delete()
            throw r0
        L71:
            android.graphics.Typeface r0 = m3938O(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p165u.C2091f.mo1041f(android.content.Context, t.c, android.content.res.Resources, int):android.graphics.Typeface");
    }

    @Override // p046M0.AbstractC0511a
    /* JADX INFO: renamed from: g */
    public final Typeface mo1042g(Context context, C2153g[] c2153gArr, int i3) {
        Object objNewInstance;
        try {
            objNewInstance = f5681g.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        C1901k c1901k = new C1901k();
        for (C2153g c2153g : c2153gArr) {
            Uri uri = c2153g.f5813a;
            ByteBuffer byteBufferM1408B = (ByteBuffer) c1901k.getOrDefault(uri, null);
            if (byteBufferM1408B == null) {
                byteBufferM1408B = AbstractC0776a.m1408B(context, uri);
                c1901k.put(uri, byteBufferM1408B);
            }
            if (byteBufferM1408B == null) {
                return null;
            }
            if (!m3937N(objNewInstance, byteBufferM1408B, c2153g.f5814b, c2153g.f5815c, c2153g.f5816d)) {
                return null;
            }
        }
        Typeface typefaceM3938O = m3938O(objNewInstance);
        if (typefaceM3938O == null) {
            return null;
        }
        return Typeface.create(typefaceM3938O, i3);
    }
}
