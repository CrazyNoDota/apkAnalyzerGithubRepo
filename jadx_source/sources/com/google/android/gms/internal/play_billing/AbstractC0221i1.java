package com.google.android.gms.internal.play_billing;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.i1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0221i1 extends U0 {
    private static final Map zzb = new ConcurrentHashMap();
    protected J1 zzc;
    private int zzd;

    public AbstractC0221i1() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = J1.f2894f;
    }

    public static AbstractC0221i1 h(Class cls) {
        Map map = zzb;
        AbstractC0221i1 abstractC0221i1 = (AbstractC0221i1) map.get(cls);
        if (abstractC0221i1 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC0221i1 = (AbstractC0221i1) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (abstractC0221i1 == null) {
            abstractC0221i1 = (AbstractC0221i1) ((AbstractC0221i1) O1.h(cls)).d(6);
            if (abstractC0221i1 == null) {
                throw new IllegalStateException();
            }
            map.put(cls, abstractC0221i1);
        }
        return abstractC0221i1;
    }

    public static Object i(Method method, U0 u02, Object... objArr) {
        try {
            return method.invoke(u02, objArr);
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

    public static void k(Class cls, AbstractC0221i1 abstractC0221i1) {
        abstractC0221i1.j();
        zzb.put(cls, abstractC0221i1);
    }

    public static final boolean m(AbstractC0221i1 abstractC0221i1, boolean z3) {
        byte bByteValue = ((Byte) abstractC0221i1.d(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zG = C1.f2859c.a(abstractC0221i1.getClass()).g(abstractC0221i1);
        if (z3) {
            abstractC0221i1.d(2);
        }
        return zG;
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    public final int a(F1 f12) {
        if (c()) {
            int iE = f12.e(this);
            if (iE >= 0) {
                return iE;
            }
            throw new IllegalStateException(A2.h.j("serialized size must be non-negative, was ", iE));
        }
        int i3 = this.zzd & Integer.MAX_VALUE;
        if (i3 != Integer.MAX_VALUE) {
            return i3;
        }
        int iE2 = f12.e(this);
        if (iE2 < 0) {
            throw new IllegalStateException(A2.h.j("serialized size must be non-negative, was ", iE2));
        }
        this.zzd = (this.zzd & Integer.MIN_VALUE) | iE2;
        return iE2;
    }

    public final boolean c() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public abstract Object d(int i3);

    public final int e() {
        int iE;
        if (c()) {
            iE = C1.f2859c.a(getClass()).e(this);
            if (iE < 0) {
                throw new IllegalStateException(A2.h.j("serialized size must be non-negative, was ", iE));
            }
        } else {
            iE = this.zzd & Integer.MAX_VALUE;
            if (iE == Integer.MAX_VALUE) {
                iE = C1.f2859c.a(getClass()).e(this);
                if (iE < 0) {
                    throw new IllegalStateException(A2.h.j("serialized size must be non-negative, was ", iE));
                }
                this.zzd = (this.zzd & Integer.MIN_VALUE) | iE;
            }
        }
        return iE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return C1.f2859c.a(getClass()).a(this, (AbstractC0221i1) obj);
    }

    public final AbstractC0218h1 f() {
        return (AbstractC0218h1) d(5);
    }

    public final AbstractC0218h1 g() {
        AbstractC0218h1 abstractC0218h1 = (AbstractC0218h1) d(5);
        if (!abstractC0218h1.f3020f.equals(this)) {
            if (!abstractC0218h1.f3021g.c()) {
                AbstractC0221i1 abstractC0221i1 = (AbstractC0221i1) abstractC0218h1.f3020f.d(4);
                C1.f2859c.a(abstractC0221i1.getClass()).f(abstractC0221i1, abstractC0218h1.f3021g);
                abstractC0218h1.f3021g = abstractC0221i1;
            }
            AbstractC0221i1 abstractC0221i12 = abstractC0218h1.f3021g;
            C1.f2859c.a(abstractC0221i12.getClass()).f(abstractC0221i12, this);
        }
        return abstractC0218h1;
    }

    public final int hashCode() {
        if (c()) {
            return C1.f2859c.a(getClass()).h(this);
        }
        int i3 = this.zza;
        if (i3 != 0) {
            return i3;
        }
        int iH = C1.f2859c.a(getClass()).h(this);
        this.zza = iH;
        return iH;
    }

    public final void j() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final void l() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = AbstractC0265x1.f3111a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        AbstractC0265x1.c(this, sb, 0);
        return sb.toString();
    }
}
