package androidx.datastore.preferences.protobuf;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p003A2.AbstractC0010h;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.v */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0957v extends AbstractC0918a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC0957v> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected C0923c0 unknownFields;

    public AbstractC0957v() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = C0923c0.f2575f;
    }

    /* JADX INFO: renamed from: f */
    public static AbstractC0957v m2098f(Class cls) {
        AbstractC0957v abstractC0957v = defaultInstanceMap.get(cls);
        if (abstractC0957v == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC0957v = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (abstractC0957v == null) {
            abstractC0957v = (AbstractC0957v) ((AbstractC0957v) AbstractC0935i0.m1987d(cls)).mo982e(6);
            if (abstractC0957v == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, abstractC0957v);
        }
        return abstractC0957v;
    }

    /* JADX INFO: renamed from: g */
    public static Object m2099g(Method method, AbstractC0918a abstractC0918a, Object... objArr) {
        try {
            return method.invoke(abstractC0918a, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m2100h(AbstractC0957v abstractC0957v, boolean z3) {
        byte bByteValue = ((Byte) abstractC0957v.mo982e(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        C0910S c0910s = C0910S.f2545c;
        c0910s.getClass();
        boolean zMo1845a = c0910s.m1867a(abstractC0957v.getClass()).mo1845a(abstractC0957v);
        if (z3) {
            abstractC0957v.mo982e(2);
        }
        return zMo1845a;
    }

    /* JADX INFO: renamed from: l */
    public static void m2101l(Class cls, AbstractC0957v abstractC0957v) {
        abstractC0957v.m2105j();
        defaultInstanceMap.put(cls, abstractC0957v);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0918a
    /* JADX INFO: renamed from: a */
    public final int mo1929a(InterfaceC0913V interfaceC0913V) {
        int iMo1852h;
        int iMo1852h2;
        if (m2104i()) {
            if (interfaceC0913V == null) {
                C0910S c0910s = C0910S.f2545c;
                c0910s.getClass();
                iMo1852h2 = c0910s.m1867a(getClass()).mo1852h(this);
            } else {
                iMo1852h2 = interfaceC0913V.mo1852h(this);
            }
            if (iMo1852h2 >= 0) {
                return iMo1852h2;
            }
            throw new IllegalStateException(AbstractC0010h.m15j("serialized size must be non-negative, was ", iMo1852h2));
        }
        int i3 = this.memoizedSerializedSize;
        if ((i3 & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i3 & Integer.MAX_VALUE;
        }
        if (interfaceC0913V == null) {
            C0910S c0910s2 = C0910S.f2545c;
            c0910s2.getClass();
            iMo1852h = c0910s2.m1867a(getClass()).mo1852h(this);
        } else {
            iMo1852h = interfaceC0913V.mo1852h(this);
        }
        m2107m(iMo1852h);
        return iMo1852h;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0918a
    /* JADX INFO: renamed from: b */
    public final void mo1930b(C0940l c0940l) {
        C0910S c0910s = C0910S.f2545c;
        c0910s.getClass();
        InterfaceC0913V interfaceC0913VM1867a = c0910s.m1867a(getClass());
        C0897E c0897e = c0940l.f2624a;
        if (c0897e == null) {
            c0897e = new C0897E(c0940l);
        }
        interfaceC0913VM1867a.mo1850f(this, c0897e);
    }

    /* JADX INFO: renamed from: c */
    public final void m2102c() {
        this.memoizedHashCode = 0;
    }

    /* JADX INFO: renamed from: d */
    public final void m2103d() {
        m2107m(Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: e */
    public abstract Object mo982e(int i3);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C0910S c0910s = C0910S.f2545c;
        c0910s.getClass();
        return c0910s.m1867a(getClass()).mo1853i(this, (AbstractC0957v) obj);
    }

    public final int hashCode() {
        if (m2104i()) {
            C0910S c0910s = C0910S.f2545c;
            c0910s.getClass();
            return c0910s.m1867a(getClass()).mo1851g(this);
        }
        if (this.memoizedHashCode == 0) {
            C0910S c0910s2 = C0910S.f2545c;
            c0910s2.getClass();
            this.memoizedHashCode = c0910s2.m1867a(getClass()).mo1851g(this);
        }
        return this.memoizedHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m2104i() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    /* JADX INFO: renamed from: j */
    public final void m2105j() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: k */
    public final AbstractC0957v m2106k() {
        return (AbstractC0957v) mo982e(4);
    }

    /* JADX INFO: renamed from: m */
    public final void m2107m(int i3) {
        if (i3 < 0) {
            throw new IllegalStateException(AbstractC0010h.m15j("serialized size must be non-negative, was ", i3));
        }
        this.memoizedSerializedSize = (i3 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = AbstractC0904L.f2524a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        AbstractC0904L.m1826c(this, sb, 0);
        return sb.toString();
    }
}
