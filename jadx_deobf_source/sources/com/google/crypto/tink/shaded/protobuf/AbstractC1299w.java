package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.C0936j;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p003A2.AbstractC0010h;
import p090Z0.AbstractC0870d;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1299w extends AbstractC1259a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC1299w> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected C1270f0 unknownFields;

    public AbstractC1299w() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = C1270f0.f3338f;
    }

    /* JADX INFO: renamed from: g */
    public static void m2920g(AbstractC1299w abstractC1299w) throws C1236C {
        if (!m2923o(abstractC1299w, true)) {
            throw new C1236C(new C1268e0().getMessage());
        }
    }

    /* JADX INFO: renamed from: l */
    public static AbstractC1299w m2921l(Class cls) {
        AbstractC1299w abstractC1299wMo2678a = defaultInstanceMap.get(cls);
        if (abstractC1299wMo2678a == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC1299wMo2678a = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (abstractC1299wMo2678a == null) {
            abstractC1299wMo2678a = ((AbstractC1299w) AbstractC1288o0.m2886b(cls)).mo2678a();
            if (abstractC1299wMo2678a == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, abstractC1299wMo2678a);
        }
        return abstractC1299wMo2678a;
    }

    /* JADX INFO: renamed from: n */
    public static Object m2922n(Method method, AbstractC1259a abstractC1259a, Object... objArr) {
        try {
            return method.invoke(abstractC1259a, objArr);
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

    /* JADX INFO: renamed from: o */
    public static final boolean m2923o(AbstractC1299w abstractC1299w, boolean z3) {
        byte bByteValue = ((Byte) abstractC1299w.mo2930k(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        C1258Z c1258z = C1258Z.f3317c;
        c1258z.getClass();
        boolean zMo2711a = c1258z.m2734a(abstractC1299w.getClass()).mo2711a(abstractC1299w);
        if (z3) {
            abstractC1299w.mo2930k(2);
        }
        return zMo2711a;
    }

    /* JADX INFO: renamed from: t */
    public static AbstractC1299w m2924t(AbstractC1299w abstractC1299w, AbstractC1275i abstractC1275i, C1287o c1287o) throws C1236C {
        C1273h c1273h = (C1273h) abstractC1275i;
        C1277j c1277jM1575h = AbstractC0870d.m1575h(c1273h.f3346i, c1273h.mo2803l(), c1273h.size(), true);
        AbstractC1299w abstractC1299wM2925u = m2925u(abstractC1299w, c1277jM1575h, c1287o);
        c1277jM1575h.mo1584b(0);
        m2920g(abstractC1299wM2925u);
        return abstractC1299wM2925u;
    }

    /* JADX INFO: renamed from: u */
    public static AbstractC1299w m2925u(AbstractC1299w abstractC1299w, AbstractC0870d abstractC0870d, C1287o c1287o) throws C1236C {
        AbstractC1299w abstractC1299wM2935s = abstractC1299w.m2935s();
        try {
            C1258Z c1258z = C1258Z.f3317c;
            c1258z.getClass();
            InterfaceC1264c0 interfaceC1264c0M2734a = c1258z.m2734a(abstractC1299wM2935s.getClass());
            C0936j c0936j = (C0936j) abstractC0870d.f2143b;
            if (c0936j == null) {
                c0936j = new C0936j(abstractC0870d, (byte) 0);
            }
            interfaceC1264c0M2734a.mo2720j(abstractC1299wM2935s, c0936j, c1287o);
            interfaceC1264c0M2734a.mo2714d(abstractC1299wM2935s);
            return abstractC1299wM2935s;
        } catch (C1236C e) {
            if (e.f3272f) {
                throw new C1236C(e.getMessage(), e);
            }
            throw e;
        } catch (C1268e0 e3) {
            throw new C1236C(e3.getMessage());
        } catch (IOException e4) {
            if (e4.getCause() instanceof C1236C) {
                throw ((C1236C) e4.getCause());
            }
            throw new C1236C(e4.getMessage(), e4);
        } catch (RuntimeException e5) {
            if (e5.getCause() instanceof C1236C) {
                throw ((C1236C) e5.getCause());
            }
            throw e5;
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m2926v(Class cls, AbstractC1299w abstractC1299w) {
        abstractC1299w.m2933q();
        defaultInstanceMap.put(cls, abstractC1299w);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1259a
    /* JADX INFO: renamed from: b */
    public final int mo2735b(InterfaceC1264c0 interfaceC1264c0) {
        int iMo2715e;
        int iMo2715e2;
        if (m2932p()) {
            if (interfaceC1264c0 == null) {
                C1258Z c1258z = C1258Z.f3317c;
                c1258z.getClass();
                iMo2715e2 = c1258z.m2734a(getClass()).mo2715e(this);
            } else {
                iMo2715e2 = interfaceC1264c0.mo2715e(this);
            }
            if (iMo2715e2 >= 0) {
                return iMo2715e2;
            }
            throw new IllegalStateException(AbstractC0010h.m15j("serialized size must be non-negative, was ", iMo2715e2));
        }
        int i3 = this.memoizedSerializedSize;
        if ((i3 & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i3 & Integer.MAX_VALUE;
        }
        if (interfaceC1264c0 == null) {
            C1258Z c1258z2 = C1258Z.f3317c;
            c1258z2.getClass();
            iMo2715e = c1258z2.m2734a(getClass()).mo2715e(this);
        } else {
            iMo2715e = interfaceC1264c0.mo2715e(this);
        }
        m2936w(iMo2715e);
        return iMo2715e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1258Z c1258z = C1258Z.f3317c;
        c1258z.getClass();
        return c1258z.m2734a(getClass()).mo2716f(this, (AbstractC1299w) obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1259a
    /* JADX INFO: renamed from: f */
    public final void mo2739f(C1281l c1281l) {
        C1258Z c1258z = C1258Z.f3317c;
        c1258z.getClass();
        InterfaceC1264c0 interfaceC1264c0M2734a = c1258z.m2734a(getClass());
        C1245L c1245l = c1281l.f3370f;
        if (c1245l == null) {
            c1245l = new C1245L(c1281l);
        }
        interfaceC1264c0M2734a.mo2718h(this, c1245l);
    }

    /* JADX INFO: renamed from: h */
    public final void m2927h() {
        this.memoizedHashCode = 0;
    }

    public final int hashCode() {
        if (m2932p()) {
            C1258Z c1258z = C1258Z.f3317c;
            c1258z.getClass();
            return c1258z.m2734a(getClass()).mo2719i(this);
        }
        if (this.memoizedHashCode == 0) {
            C1258Z c1258z2 = C1258Z.f3317c;
            c1258z2.getClass();
            this.memoizedHashCode = c1258z2.m2734a(getClass()).mo2719i(this);
        }
        return this.memoizedHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final void m2928i() {
        m2936w(Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: j */
    public final AbstractC1297u m2929j() {
        return (AbstractC1297u) mo2930k(5);
    }

    /* JADX INFO: renamed from: k */
    public abstract Object mo2930k(int i3);

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1250Q
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final AbstractC1299w mo2678a() {
        return (AbstractC1299w) mo2930k(6);
    }

    /* JADX INFO: renamed from: p */
    public final boolean m2932p() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    /* JADX INFO: renamed from: q */
    public final void m2933q() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1259a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public final AbstractC1297u mo2737d() {
        return (AbstractC1297u) mo2930k(5);
    }

    /* JADX INFO: renamed from: s */
    public final AbstractC1299w m2935s() {
        return (AbstractC1299w) mo2930k(4);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = AbstractC1251S.f3295a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        AbstractC1251S.m2681c(this, sb, 0);
        return sb.toString();
    }

    /* JADX INFO: renamed from: w */
    public final void m2936w(int i3) {
        if (i3 < 0) {
            throw new IllegalStateException(AbstractC0010h.m15j("serialized size must be non-negative, was ", i3));
        }
        this.memoizedSerializedSize = (i3 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
    }

    /* JADX INFO: renamed from: x */
    public final AbstractC1297u m2937x() {
        AbstractC1297u abstractC1297u = (AbstractC1297u) mo2930k(5);
        if (!abstractC1297u.f3397f.equals(this)) {
            abstractC1297u.m2919e();
            AbstractC1297u.m2915f(abstractC1297u.f3398g, this);
        }
        return abstractC1297u;
    }
}
