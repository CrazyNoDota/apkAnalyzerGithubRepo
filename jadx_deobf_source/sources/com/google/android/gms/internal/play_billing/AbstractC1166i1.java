package com.google.android.gms.internal.play_billing;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p003A2.AbstractC0010h;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.i1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1166i1 extends AbstractC1115U0 {
    private static final Map zzb = new ConcurrentHashMap();
    protected C1084J1 zzc;
    private int zzd;

    public AbstractC1166i1() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = C1084J1.f3032f;
    }

    /* JADX INFO: renamed from: h */
    public static AbstractC1166i1 m2516h(Class cls) {
        Map map = zzb;
        AbstractC1166i1 abstractC1166i1 = (AbstractC1166i1) map.get(cls);
        if (abstractC1166i1 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC1166i1 = (AbstractC1166i1) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (abstractC1166i1 == null) {
            abstractC1166i1 = (AbstractC1166i1) ((AbstractC1166i1) AbstractC1099O1.m2362h(cls)).mo2354d(6);
            if (abstractC1166i1 == null) {
                throw new IllegalStateException();
            }
            map.put(cls, abstractC1166i1);
        }
        return abstractC1166i1;
    }

    /* JADX INFO: renamed from: i */
    public static Object m2517i(Method method, AbstractC1115U0 abstractC1115U0, Object... objArr) {
        try {
            return method.invoke(abstractC1115U0, objArr);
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

    /* JADX INFO: renamed from: k */
    public static void m2518k(Class cls, AbstractC1166i1 abstractC1166i1) {
        abstractC1166i1.m2524j();
        zzb.put(cls, abstractC1166i1);
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m2519m(AbstractC1166i1 abstractC1166i1, boolean z3) {
        byte bByteValue = ((Byte) abstractC1166i1.mo2354d(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zMo2302g = C1063C1.f2997c.m2282a(abstractC1166i1.getClass()).mo2302g(abstractC1166i1);
        if (z3) {
            abstractC1166i1.mo2354d(2);
        }
        return zMo2302g;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1115U0
    /* JADX INFO: renamed from: a */
    public final int mo2392a(InterfaceC1072F1 interfaceC1072F1) {
        if (m2520c()) {
            int iMo2300e = interfaceC1072F1.mo2300e(this);
            if (iMo2300e >= 0) {
                return iMo2300e;
            }
            throw new IllegalStateException(AbstractC0010h.m15j("serialized size must be non-negative, was ", iMo2300e));
        }
        int i3 = this.zzd & Integer.MAX_VALUE;
        if (i3 != Integer.MAX_VALUE) {
            return i3;
        }
        int iMo2300e2 = interfaceC1072F1.mo2300e(this);
        if (iMo2300e2 < 0) {
            throw new IllegalStateException(AbstractC0010h.m15j("serialized size must be non-negative, was ", iMo2300e2));
        }
        this.zzd = (this.zzd & Integer.MIN_VALUE) | iMo2300e2;
        return iMo2300e2;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m2520c() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    /* JADX INFO: renamed from: d */
    public abstract Object mo2354d(int i3);

    /* JADX INFO: renamed from: e */
    public final int m2521e() {
        int iMo2300e;
        if (m2520c()) {
            iMo2300e = C1063C1.f2997c.m2282a(getClass()).mo2300e(this);
            if (iMo2300e < 0) {
                throw new IllegalStateException(AbstractC0010h.m15j("serialized size must be non-negative, was ", iMo2300e));
            }
        } else {
            iMo2300e = this.zzd & Integer.MAX_VALUE;
            if (iMo2300e == Integer.MAX_VALUE) {
                iMo2300e = C1063C1.f2997c.m2282a(getClass()).mo2300e(this);
                if (iMo2300e < 0) {
                    throw new IllegalStateException(AbstractC0010h.m15j("serialized size must be non-negative, was ", iMo2300e));
                }
                this.zzd = (this.zzd & Integer.MIN_VALUE) | iMo2300e;
            }
        }
        return iMo2300e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return C1063C1.f2997c.m2282a(getClass()).mo2296a(this, (AbstractC1166i1) obj);
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC1162h1 m2522f() {
        return (AbstractC1162h1) mo2354d(5);
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC1162h1 m2523g() {
        AbstractC1162h1 abstractC1162h1 = (AbstractC1162h1) mo2354d(5);
        if (!abstractC1162h1.f3161f.equals(this)) {
            if (!abstractC1162h1.f3162g.m2520c()) {
                AbstractC1166i1 abstractC1166i1 = (AbstractC1166i1) abstractC1162h1.f3161f.mo2354d(4);
                C1063C1.f2997c.m2282a(abstractC1166i1.getClass()).mo2301f(abstractC1166i1, abstractC1162h1.f3162g);
                abstractC1162h1.f3162g = abstractC1166i1;
            }
            AbstractC1166i1 abstractC1166i12 = abstractC1162h1.f3162g;
            C1063C1.f2997c.m2282a(abstractC1166i12.getClass()).mo2301f(abstractC1166i12, this);
        }
        return abstractC1162h1;
    }

    public final int hashCode() {
        if (m2520c()) {
            return C1063C1.f2997c.m2282a(getClass()).mo2303h(this);
        }
        int i3 = this.zza;
        if (i3 != 0) {
            return i3;
        }
        int iMo2303h = C1063C1.f2997c.m2282a(getClass()).mo2303h(this);
        this.zza = iMo2303h;
        return iMo2303h;
    }

    /* JADX INFO: renamed from: j */
    public final void m2524j() {
        this.zzd &= Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: l */
    public final void m2525l() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = AbstractC1226x1.f3252a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        AbstractC1226x1.m2605c(this, sb, 0);
        return sb.toString();
    }
}
