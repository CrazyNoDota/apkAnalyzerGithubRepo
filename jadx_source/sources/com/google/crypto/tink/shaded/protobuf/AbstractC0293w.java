package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.C0146j;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0293w extends AbstractC0272a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC0293w> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected f0 unknownFields;

    public AbstractC0293w() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = f0.f3195f;
    }

    public static void g(AbstractC0293w abstractC0293w) throws C {
        if (!o(abstractC0293w, true)) {
            throw new C(new e0().getMessage());
        }
    }

    public static AbstractC0293w l(Class cls) {
        AbstractC0293w abstractC0293wA = defaultInstanceMap.get(cls);
        if (abstractC0293wA == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC0293wA = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (abstractC0293wA == null) {
            abstractC0293wA = ((AbstractC0293w) o0.b(cls)).a();
            if (abstractC0293wA == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, abstractC0293wA);
        }
        return abstractC0293wA;
    }

    public static Object n(Method method, AbstractC0272a abstractC0272a, Object... objArr) {
        try {
            return method.invoke(abstractC0272a, objArr);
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

    public static final boolean o(AbstractC0293w abstractC0293w, boolean z3) {
        byte bByteValue = ((Byte) abstractC0293w.k(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        Z z4 = Z.f3174c;
        z4.getClass();
        boolean zA = z4.a(abstractC0293w.getClass()).a(abstractC0293w);
        if (z3) {
            abstractC0293w.k(2);
        }
        return zA;
    }

    public static AbstractC0293w t(AbstractC0293w abstractC0293w, AbstractC0280i abstractC0280i, C0286o c0286o) throws C {
        C0279h c0279h = (C0279h) abstractC0280i;
        C0281j c0281jH = Z0.d.h(c0279h.f3202i, c0279h.l(), c0279h.size(), true);
        AbstractC0293w abstractC0293wU = u(abstractC0293w, c0281jH, c0286o);
        c0281jH.b(0);
        g(abstractC0293wU);
        return abstractC0293wU;
    }

    public static AbstractC0293w u(AbstractC0293w abstractC0293w, Z0.d dVar, C0286o c0286o) throws C {
        AbstractC0293w abstractC0293wS = abstractC0293w.s();
        try {
            Z z3 = Z.f3174c;
            z3.getClass();
            c0 c0VarA = z3.a(abstractC0293wS.getClass());
            C0146j c0146j = (C0146j) dVar.f2044b;
            if (c0146j == null) {
                c0146j = new C0146j(dVar, (byte) 0);
            }
            c0VarA.j(abstractC0293wS, c0146j, c0286o);
            c0VarA.d(abstractC0293wS);
            return abstractC0293wS;
        } catch (C e) {
            if (e.f3130f) {
                throw new C(e.getMessage(), e);
            }
            throw e;
        } catch (e0 e3) {
            throw new C(e3.getMessage());
        } catch (IOException e4) {
            if (e4.getCause() instanceof C) {
                throw ((C) e4.getCause());
            }
            throw new C(e4.getMessage(), e4);
        } catch (RuntimeException e5) {
            if (e5.getCause() instanceof C) {
                throw ((C) e5.getCause());
            }
            throw e5;
        }
    }

    public static void v(Class cls, AbstractC0293w abstractC0293w) {
        abstractC0293w.q();
        defaultInstanceMap.put(cls, abstractC0293w);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0272a
    public final int b(c0 c0Var) {
        int iE;
        int iE2;
        if (p()) {
            if (c0Var == null) {
                Z z3 = Z.f3174c;
                z3.getClass();
                iE2 = z3.a(getClass()).e(this);
            } else {
                iE2 = c0Var.e(this);
            }
            if (iE2 >= 0) {
                return iE2;
            }
            throw new IllegalStateException(A2.h.j("serialized size must be non-negative, was ", iE2));
        }
        int i3 = this.memoizedSerializedSize;
        if ((i3 & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i3 & Integer.MAX_VALUE;
        }
        if (c0Var == null) {
            Z z4 = Z.f3174c;
            z4.getClass();
            iE = z4.a(getClass()).e(this);
        } else {
            iE = c0Var.e(this);
        }
        w(iE);
        return iE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Z z3 = Z.f3174c;
        z3.getClass();
        return z3.a(getClass()).f(this, (AbstractC0293w) obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0272a
    public final void f(C0283l c0283l) {
        Z z3 = Z.f3174c;
        z3.getClass();
        c0 c0VarA = z3.a(getClass());
        L l3 = c0283l.f3224f;
        if (l3 == null) {
            l3 = new L(c0283l);
        }
        c0VarA.h(this, l3);
    }

    public final void h() {
        this.memoizedHashCode = 0;
    }

    public final int hashCode() {
        if (p()) {
            Z z3 = Z.f3174c;
            z3.getClass();
            return z3.a(getClass()).i(this);
        }
        if (this.memoizedHashCode == 0) {
            Z z4 = Z.f3174c;
            z4.getClass();
            this.memoizedHashCode = z4.a(getClass()).i(this);
        }
        return this.memoizedHashCode;
    }

    public final void i() {
        w(Integer.MAX_VALUE);
    }

    public final AbstractC0291u j() {
        return (AbstractC0291u) k(5);
    }

    public abstract Object k(int i3);

    @Override // com.google.crypto.tink.shaded.protobuf.Q
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final AbstractC0293w a() {
        return (AbstractC0293w) k(6);
    }

    public final boolean p() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void q() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0272a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public final AbstractC0291u d() {
        return (AbstractC0291u) k(5);
    }

    public final AbstractC0293w s() {
        return (AbstractC0293w) k(4);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = S.f3153a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        S.c(this, sb, 0);
        return sb.toString();
    }

    public final void w(int i3) {
        if (i3 < 0) {
            throw new IllegalStateException(A2.h.j("serialized size must be non-negative, was ", i3));
        }
        this.memoizedSerializedSize = (i3 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
    }

    public final AbstractC0291u x() {
        AbstractC0291u abstractC0291u = (AbstractC0291u) k(5);
        if (!abstractC0291u.f3250f.equals(this)) {
            abstractC0291u.e();
            AbstractC0291u.f(abstractC0291u.f3251g, this);
        }
        return abstractC0291u;
    }
}
