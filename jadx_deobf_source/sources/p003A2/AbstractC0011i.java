package p003A2;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import p028H0.C0248b;
import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: A2.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0011i {

    /* JADX INFO: renamed from: a */
    public static final Object[] f15a = new Object[0];

    /* JADX INFO: renamed from: a */
    public static boolean m22a(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* JADX INFO: renamed from: b */
    public static void m23b(Object obj) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException();
        m27f(nullPointerException, AbstractC0011i.class.getName());
        throw nullPointerException;
    }

    /* JADX INFO: renamed from: c */
    public static void m24c(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str);
        m27f(nullPointerException, AbstractC0011i.class.getName());
        throw nullPointerException;
    }

    /* JADX INFO: renamed from: d */
    public static void m25d(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str.concat(" must not be null"));
        m27f(nullPointerException, AbstractC0011i.class.getName());
        throw nullPointerException;
    }

    /* JADX INFO: renamed from: e */
    public static void m26e(Object obj, String str) {
        if (obj == null) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = AbstractC0011i.class.getName();
            int i3 = 0;
            while (!stackTrace[i3].getClassName().equals(name)) {
                i3++;
            }
            while (stackTrace[i3].getClassName().equals(name)) {
                i3++;
            }
            StackTraceElement stackTraceElement = stackTrace[i3];
            NullPointerException nullPointerException = new NullPointerException("Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str);
            m27f(nullPointerException, AbstractC0011i.class.getName());
            throw nullPointerException;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m27f(RuntimeException runtimeException, String str) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i3 = -1;
        for (int i4 = 0; i4 < length; i4++) {
            if (str.equals(stackTrace[i4].getClassName())) {
                i3 = i4;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i3 + 1, length));
    }

    /* JADX INFO: renamed from: g */
    public static void m28g(String str) {
        C0248b c0248b = new C0248b(AbstractC1664d0.m3552b("lateinit property ", str, " has not been initialized"));
        m27f(c0248b, AbstractC0011i.class.getName());
        throw c0248b;
    }

    /* JADX INFO: renamed from: h */
    public static final Object[] m29h(Collection collection) {
        int size = collection.size();
        Object[] objArr = f15a;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArrCopyOf = new Object[size];
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            objArrCopyOf[i3] = it.next();
            if (i4 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i5 = ((i4 * 3) + 1) >>> 1;
                if (i5 <= i4) {
                    i5 = 2147483645;
                    if (i4 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i5);
                m25d(objArrCopyOf, "copyOf(...)");
            } else if (!it.hasNext()) {
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i4);
                m25d(objArrCopyOf2, "copyOf(...)");
                return objArrCopyOf2;
            }
            i3 = i4;
        }
    }

    /* JADX INFO: renamed from: i */
    public static final Object[] m30i(Collection collection, Object[] objArr) {
        Object[] objArrCopyOf;
        objArr.getClass();
        int size = collection.size();
        int i3 = 0;
        if (size == 0) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        if (size <= objArr.length) {
            objArrCopyOf = objArr;
        } else {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
            m24c(objNewInstance, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf = (Object[]) objNewInstance;
        }
        while (true) {
            int i4 = i3 + 1;
            objArrCopyOf[i3] = it.next();
            if (i4 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i5 = ((i4 * 3) + 1) >>> 1;
                if (i5 <= i4) {
                    i5 = 2147483645;
                    if (i4 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i5);
                m25d(objArrCopyOf, "copyOf(...)");
            } else if (!it.hasNext()) {
                if (objArrCopyOf == objArr) {
                    objArr[i4] = null;
                    return objArr;
                }
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i4);
                m25d(objArrCopyOf2, "copyOf(...)");
                return objArrCopyOf2;
            }
            i3 = i4;
        }
    }
}
