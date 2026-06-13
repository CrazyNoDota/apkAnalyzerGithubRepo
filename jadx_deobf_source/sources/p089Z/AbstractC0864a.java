package p089Z;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p143o.C1892b;

/* JADX INFO: renamed from: Z.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0864a {

    /* JADX INFO: renamed from: a */
    public final C1892b f2126a;

    /* JADX INFO: renamed from: b */
    public final C1892b f2127b;

    /* JADX INFO: renamed from: c */
    public final C1892b f2128c;

    public AbstractC0864a(C1892b c1892b, C1892b c1892b2, C1892b c1892b3) {
        this.f2126a = c1892b;
        this.f2127b = c1892b2;
        this.f2128c = c1892b3;
    }

    /* JADX INFO: renamed from: a */
    public abstract C0865b mo1558a();

    /* JADX INFO: renamed from: b */
    public final Class m1559b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        C1892b c1892b = this.f2128c;
        Class cls2 = (Class) c1892b.getOrDefault(name, null);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        c1892b.put(cls.getName(), cls3);
        return cls3;
    }

    /* JADX INFO: renamed from: c */
    public final Method m1560c(String str) throws NoSuchMethodException {
        C1892b c1892b = this.f2126a;
        Method method = (Method) c1892b.getOrDefault(str, null);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, AbstractC0864a.class.getClassLoader()).getDeclaredMethod("read", AbstractC0864a.class);
        c1892b.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: d */
    public final Method m1561d(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        C1892b c1892b = this.f2127b;
        Method method = (Method) c1892b.getOrDefault(name, null);
        if (method != null) {
            return method;
        }
        Class clsM1559b = m1559b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsM1559b.getDeclaredMethod("write", cls, AbstractC0864a.class);
        c1892b.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo1562e(int i3);

    /* JADX INFO: renamed from: f */
    public final Parcelable m1563f(Parcelable parcelable, int i3) {
        if (!mo1562e(i3)) {
            return parcelable;
        }
        return ((C0865b) this).f2130e.readParcelable(C0865b.class.getClassLoader());
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC0866c m1564g() {
        String string = ((C0865b) this).f2130e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (InterfaceC0866c) m1560c(string).invoke(null, mo1558a());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e3);
        } catch (NoSuchMethodException e4) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e4);
        } catch (InvocationTargetException e5) {
            if (e5.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e5.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e5);
        }
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo1565h(int i3);

    /* JADX INFO: renamed from: i */
    public final void m1566i(InterfaceC0866c interfaceC0866c) {
        if (interfaceC0866c == null) {
            ((C0865b) this).f2130e.writeString(null);
            return;
        }
        try {
            ((C0865b) this).f2130e.writeString(m1559b(interfaceC0866c.getClass()).getName());
            C0865b c0865bMo1558a = mo1558a();
            try {
                m1561d(interfaceC0866c.getClass()).invoke(null, interfaceC0866c, c0865bMo1558a);
                int i3 = c0865bMo1558a.f2134i;
                if (i3 >= 0) {
                    int i4 = c0865bMo1558a.f2129d.get(i3);
                    Parcel parcel = c0865bMo1558a.f2130e;
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i4);
                    parcel.writeInt(iDataPosition - i4);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e3) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e3);
            } catch (NoSuchMethodException e4) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e4);
            } catch (InvocationTargetException e5) {
                if (!(e5.getCause() instanceof RuntimeException)) {
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e5);
                }
                throw ((RuntimeException) e5.getCause());
            }
        } catch (ClassNotFoundException e6) {
            throw new RuntimeException(interfaceC0866c.getClass().getSimpleName().concat(" does not have a Parcelizer"), e6);
        }
    }
}
