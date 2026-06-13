package t2;

import A2.i;
import I2.C0050f;
import N2.AbstractC0095a;
import N2.h;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import k.X;
import r2.C0671e;
import r2.InterfaceC0670d;
import r2.InterfaceC0673g;
import r2.InterfaceC0675i;
import s2.EnumC0678a;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements InterfaceC0670d, c, Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC0670d f5408f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final InterfaceC0675i f5409g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient InterfaceC0670d f5410h;

    public b(InterfaceC0670d interfaceC0670d, InterfaceC0675i interfaceC0675i) {
        this.f5408f = interfaceC0670d;
        this.f5409g = interfaceC0675i;
    }

    public InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public StackTraceElement e() {
        int iIntValue;
        String strC;
        d dVar = (d) getClass().getAnnotation(d.class);
        String str = null;
        if (dVar == null) {
            return null;
        }
        int iV = dVar.v();
        if (iV > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + iV + ". Please update the Kotlin standard library.").toString());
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
        int i3 = iIntValue >= 0 ? dVar.l()[iIntValue] : -1;
        X x2 = e.f5412b;
        X x3 = e.f5411a;
        if (x2 == null) {
            try {
                X x4 = new X(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                e.f5412b = x4;
                x2 = x4;
            } catch (Exception unused2) {
                e.f5412b = x3;
                x2 = x3;
            }
        }
        if (x2 != x3) {
            Method method = x2.f4337a;
            Object objInvoke = method != null ? method.invoke(getClass(), null) : null;
            if (objInvoke != null) {
                Method method2 = x2.f4338b;
                Object objInvoke2 = method2 != null ? method2.invoke(objInvoke, null) : null;
                if (objInvoke2 != null) {
                    Method method3 = x2.f4339c;
                    Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
                    if (objInvoke3 instanceof String) {
                        str = (String) objInvoke3;
                    }
                }
            }
        }
        if (str == null) {
            strC = dVar.c();
        } else {
            strC = str + '/' + dVar.c();
        }
        return new StackTraceElement(strC, dVar.m(), dVar.f(), i3);
    }

    public c g() {
        InterfaceC0670d interfaceC0670d = this.f5408f;
        if (interfaceC0670d instanceof c) {
            return (c) interfaceC0670d;
        }
        return null;
    }

    @Override // r2.InterfaceC0670d
    public InterfaceC0675i h() {
        InterfaceC0675i interfaceC0675i = this.f5409g;
        i.b(interfaceC0675i);
        return interfaceC0675i;
    }

    public abstract Object l(Object obj);

    @Override // r2.InterfaceC0670d
    public final void m(Object obj) {
        InterfaceC0670d interfaceC0670d = this;
        while (true) {
            b bVar = (b) interfaceC0670d;
            InterfaceC0670d interfaceC0670d2 = bVar.f5408f;
            i.b(interfaceC0670d2);
            try {
                obj = bVar.l(obj);
                if (obj == EnumC0678a.f5389f) {
                    return;
                }
            } catch (Throwable th) {
                obj = T2.a.l(th);
            }
            bVar.n();
            if (!(interfaceC0670d2 instanceof b)) {
                interfaceC0670d2.m(obj);
                return;
            }
            interfaceC0670d = interfaceC0670d2;
        }
    }

    public void n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        InterfaceC0670d interfaceC0670d = this.f5410h;
        if (interfaceC0670d != null && interfaceC0670d != this) {
            InterfaceC0673g interfaceC0673gN = h().n(C0671e.f5372f);
            i.b(interfaceC0673gN);
            h hVar = (h) interfaceC0670d;
            do {
                atomicReferenceFieldUpdater = h.f1245m;
            } while (atomicReferenceFieldUpdater.get(hVar) == AbstractC0095a.f1236d);
            Object obj = atomicReferenceFieldUpdater.get(hVar);
            C0050f c0050f = obj instanceof C0050f ? (C0050f) obj : null;
            if (c0050f != null) {
                c0050f.r();
            }
        }
        this.f5410h = C0694a.f5407f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object objE = e();
        if (objE == null) {
            objE = getClass().getName();
        }
        sb.append(objE);
        return sb.toString();
    }

    public b(InterfaceC0670d interfaceC0670d) {
        this(interfaceC0670d, interfaceC0670d != null ? interfaceC0670d.h() : null);
    }
}
