package androidx.datastore.preferences.protobuf;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0157v extends AbstractC0137a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC0157v> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected c0 unknownFields;

    public AbstractC0157v() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = c0.f2456f;
    }

    public static AbstractC0157v f(Class cls) {
        AbstractC0157v abstractC0157v = defaultInstanceMap.get(cls);
        if (abstractC0157v == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC0157v = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (abstractC0157v == null) {
            abstractC0157v = (AbstractC0157v) ((AbstractC0157v) i0.d(cls)).e(6);
            if (abstractC0157v == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, abstractC0157v);
        }
        return abstractC0157v;
    }

    public static Object g(Method method, AbstractC0137a abstractC0137a, Object... objArr) {
        try {
            return method.invoke(abstractC0137a, objArr);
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

    public static final boolean h(AbstractC0157v abstractC0157v, boolean z3) {
        byte bByteValue = ((Byte) abstractC0157v.e(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        S s3 = S.f2426c;
        s3.getClass();
        boolean zA = s3.a(abstractC0157v.getClass()).a(abstractC0157v);
        if (z3) {
            abstractC0157v.e(2);
        }
        return zA;
    }

    public static void l(Class cls, AbstractC0157v abstractC0157v) {
        abstractC0157v.j();
        defaultInstanceMap.put(cls, abstractC0157v);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0137a
    public final int a(V v3) {
        int iH;
        int iH2;
        if (i()) {
            if (v3 == null) {
                S s3 = S.f2426c;
                s3.getClass();
                iH2 = s3.a(getClass()).h(this);
            } else {
                iH2 = v3.h(this);
            }
            if (iH2 >= 0) {
                return iH2;
            }
            throw new IllegalStateException(A2.h.j("serialized size must be non-negative, was ", iH2));
        }
        int i3 = this.memoizedSerializedSize;
        if ((i3 & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i3 & Integer.MAX_VALUE;
        }
        if (v3 == null) {
            S s4 = S.f2426c;
            s4.getClass();
            iH = s4.a(getClass()).h(this);
        } else {
            iH = v3.h(this);
        }
        m(iH);
        return iH;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0137a
    public final void b(C0148l c0148l) {
        S s3 = S.f2426c;
        s3.getClass();
        V vA = s3.a(getClass());
        E e = c0148l.f2500a;
        if (e == null) {
            e = new E(c0148l);
        }
        vA.f(this, e);
    }

    public final void c() {
        this.memoizedHashCode = 0;
    }

    public final void d() {
        m(Integer.MAX_VALUE);
    }

    public abstract Object e(int i3);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        S s3 = S.f2426c;
        s3.getClass();
        return s3.a(getClass()).i(this, (AbstractC0157v) obj);
    }

    public final int hashCode() {
        if (i()) {
            S s3 = S.f2426c;
            s3.getClass();
            return s3.a(getClass()).g(this);
        }
        if (this.memoizedHashCode == 0) {
            S s4 = S.f2426c;
            s4.getClass();
            this.memoizedHashCode = s4.a(getClass()).g(this);
        }
        return this.memoizedHashCode;
    }

    public final boolean i() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void j() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final AbstractC0157v k() {
        return (AbstractC0157v) e(4);
    }

    public final void m(int i3) {
        if (i3 < 0) {
            throw new IllegalStateException(A2.h.j("serialized size must be non-negative, was ", i3));
        }
        this.memoizedSerializedSize = (i3 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = L.f2406a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        L.c(this, sb, 0);
        return sb.toString();
    }
}
