package p164t2;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p003A2.AbstractC0011i;
import p034I2.C0349f;
import p052N2.AbstractC0553a;
import p052N2.C0560h;
import p074T2.AbstractC0776a;
import p128k.C1654X;
import p157r2.C2043e;
import p157r2.InterfaceC2042d;
import p157r2.InterfaceC2045g;
import p157r2.InterfaceC2047i;
import p160s2.EnumC2064a;

/* JADX INFO: renamed from: t2.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2081b implements InterfaceC2042d, InterfaceC2082c, Serializable {

    /* JADX INFO: renamed from: f */
    public final InterfaceC2042d f5661f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC2047i f5662g;

    /* JADX INFO: renamed from: h */
    public transient InterfaceC2042d f5663h;

    public AbstractC2081b(InterfaceC2042d interfaceC2042d, InterfaceC2047i interfaceC2047i) {
        this.f5661f = interfaceC2042d;
        this.f5662g = interfaceC2047i;
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    /* JADX INFO: renamed from: e */
    public StackTraceElement mo1068e() {
        int iIntValue;
        String strM3922c;
        InterfaceC2083d interfaceC2083d = (InterfaceC2083d) getClass().getAnnotation(InterfaceC2083d.class);
        String str = null;
        if (interfaceC2083d == null) {
            return null;
        }
        int iM3926v = interfaceC2083d.m3926v();
        if (iM3926v > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + iM3926v + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i3 = iIntValue >= 0 ? interfaceC2083d.m3924l()[iIntValue] : -1;
        C1654X c1654x = AbstractC2084e.f5665b;
        C1654X c1654x2 = AbstractC2084e.f5664a;
        if (c1654x == null) {
            try {
                C1654X c1654x3 = new C1654X(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                AbstractC2084e.f5665b = c1654x3;
                c1654x = c1654x3;
            } catch (Exception unused2) {
                AbstractC2084e.f5665b = c1654x2;
                c1654x = c1654x2;
            }
        }
        if (c1654x != c1654x2) {
            Method method = c1654x.f4538a;
            Object objInvoke = method != null ? method.invoke(getClass(), null) : null;
            if (objInvoke != null) {
                Method method2 = c1654x.f4539b;
                Object objInvoke2 = method2 != null ? method2.invoke(objInvoke, null) : null;
                if (objInvoke2 != null) {
                    Method method3 = c1654x.f4540c;
                    Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
                    if (objInvoke3 instanceof String) {
                        str = (String) objInvoke3;
                    }
                }
            }
        }
        if (str == null) {
            strM3922c = interfaceC2083d.m3922c();
        } else {
            strM3922c = str + '/' + interfaceC2083d.m3922c();
        }
        return new StackTraceElement(strM3922c, interfaceC2083d.m3925m(), interfaceC2083d.m3923f(), i3);
    }

    /* JADX INFO: renamed from: g */
    public InterfaceC2082c mo851g() {
        InterfaceC2042d interfaceC2042d = this.f5661f;
        if (interfaceC2042d instanceof InterfaceC2082c) {
            return (InterfaceC2082c) interfaceC2042d;
        }
        return null;
    }

    @Override // p157r2.InterfaceC2042d
    /* JADX INFO: renamed from: h */
    public InterfaceC2047i mo809h() {
        InterfaceC2047i interfaceC2047i = this.f5662g;
        AbstractC0011i.m23b(interfaceC2047i);
        return interfaceC2047i;
    }

    /* JADX INFO: renamed from: l */
    public abstract Object mo884l(Object obj);

    @Override // p157r2.InterfaceC2042d
    /* JADX INFO: renamed from: m */
    public final void mo811m(Object obj) {
        InterfaceC2042d interfaceC2042d = this;
        while (true) {
            AbstractC2081b abstractC2081b = (AbstractC2081b) interfaceC2042d;
            InterfaceC2042d interfaceC2042d2 = abstractC2081b.f5661f;
            AbstractC0011i.m23b(interfaceC2042d2);
            try {
                obj = abstractC2081b.mo884l(obj);
                if (obj == EnumC2064a.f5641f) {
                    return;
                }
            } catch (Throwable th) {
                obj = AbstractC0776a.m1445l(th);
            }
            abstractC2081b.m3921n();
            if (!(interfaceC2042d2 instanceof AbstractC2081b)) {
                interfaceC2042d2.mo811m(obj);
                return;
            }
            interfaceC2042d = interfaceC2042d2;
        }
    }

    /* JADX INFO: renamed from: n */
    public void m3921n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        InterfaceC2042d interfaceC2042d = this.f5663h;
        if (interfaceC2042d != null && interfaceC2042d != this) {
            InterfaceC2045g interfaceC2045gMo832n = mo809h().mo832n(C2043e.f5624f);
            AbstractC0011i.m23b(interfaceC2045gMo832n);
            C0560h c0560h = (C0560h) interfaceC2042d;
            do {
                atomicReferenceFieldUpdater = C0560h.f1296m;
            } while (atomicReferenceFieldUpdater.get(c0560h) == AbstractC0553a.f1286d);
            Object obj = atomicReferenceFieldUpdater.get(c0560h);
            C0349f c0349f = obj instanceof C0349f ? (C0349f) obj : null;
            if (c0349f != null) {
                c0349f.m856r();
            }
        }
        this.f5663h = C2080a.f5660f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object objMo1068e = mo1068e();
        if (objMo1068e == null) {
            objMo1068e = getClass().getName();
        }
        sb.append(objMo1068e);
        return sb.toString();
    }

    public AbstractC2081b(InterfaceC2042d interfaceC2042d) {
        this(interfaceC2042d, interfaceC2042d != null ? interfaceC2042d.mo809h() : null);
    }
}
