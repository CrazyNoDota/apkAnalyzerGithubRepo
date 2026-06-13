package X0;

import b2.C0184a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0272a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0280i;
import com.google.crypto.tink.shaded.protobuf.C;
import com.google.crypto.tink.shaded.protobuf.C0279h;
import e1.AbstractC0315d;
import e1.C0314c;
import g1.C0333a;
import j1.Y;
import j1.a0;
import j1.b0;
import j1.r0;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReference f1950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f1951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f1952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f1953d;

    static {
        Logger.getLogger(n.class.getName());
        f1950a = new AtomicReference(new e());
        f1951b = new ConcurrentHashMap();
        f1952c = new ConcurrentHashMap();
        new ConcurrentHashMap();
        f1953d = new ConcurrentHashMap();
    }

    public static synchronized void a(String str, Map map, boolean z3) {
        if (z3) {
            try {
                ConcurrentHashMap concurrentHashMap = f1952c;
                if (concurrentHashMap.containsKey(str) && !((Boolean) concurrentHashMap.get(str)).booleanValue()) {
                    throw new GeneralSecurityException("New keys are already disallowed for key type " + str);
                }
            } finally {
            }
        }
        if (z3) {
            if (((e) f1950a.get()).f1934a.containsKey(str)) {
                for (Map.Entry entry : map.entrySet()) {
                    if (!f1953d.containsKey(entry.getKey())) {
                        throw new GeneralSecurityException("Attempted to register a new key template " + ((String) entry.getKey()) + " from an existing key manager of type " + str);
                    }
                }
            } else {
                for (Map.Entry entry2 : map.entrySet()) {
                    if (f1953d.containsKey(entry2.getKey())) {
                        throw new GeneralSecurityException("Attempted overwrite of a registered key template " + ((String) entry2.getKey()));
                    }
                }
            }
        }
    }

    public static Object b(b bVar, Class cls) {
        C0333a c0333a;
        e1.m mVar = (e1.m) e1.g.f3341b.f3342a.get();
        mVar.getClass();
        e1.l lVar = new e1.l(bVar.getClass(), cls);
        HashMap map = mVar.f3351a;
        if (!map.containsKey(lVar)) {
            throw new GeneralSecurityException("No PrimitiveConstructor for " + lVar + " available");
        }
        switch (((e1.k) map.get(lVar)).f3348b.f63f) {
            case 20:
                c0333a = new C0333a();
                if (!A2.h.d(1)) {
                    throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
                }
                return c0333a;
            default:
                c0333a = new C0333a();
                if (!A2.h.e(2)) {
                    throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
                }
                return c0333a;
        }
    }

    public static Object c(String str, AbstractC0280i abstractC0280i, Class cls) {
        e eVar = (e) f1950a.get();
        eVar.getClass();
        d dVarA = eVar.a(str);
        boolean zContains = ((Map) dVarA.f1932a.f3337c).keySet().contains(cls);
        AbstractC0315d abstractC0315d = dVarA.f1932a;
        if (!zContains) {
            StringBuilder sb = new StringBuilder("Primitive type ");
            sb.append(cls.getName());
            sb.append(" not supported by key manager of type ");
            sb.append(abstractC0315d.getClass());
            sb.append(", supported primitives: ");
            Set<Class> setKeySet = ((Map) abstractC0315d.f3337c).keySet();
            StringBuilder sb2 = new StringBuilder();
            boolean z3 = true;
            for (Class cls2 : setKeySet) {
                if (!z3) {
                    sb2.append(", ");
                }
                sb2.append(cls2.getCanonicalName());
                z3 = false;
            }
            sb.append(sb2.toString());
            throw new GeneralSecurityException(sb.toString());
        }
        try {
            if (!((Map) abstractC0315d.f3337c).keySet().contains(cls) && !Void.class.equals(cls)) {
                throw new IllegalArgumentException("Given internalKeyMananger " + abstractC0315d.toString() + " does not support primitive class " + cls.getName());
            }
            try {
                AbstractC0272a abstractC0272aP = abstractC0315d.p(abstractC0280i);
                if (Void.class.equals(cls)) {
                    throw new GeneralSecurityException("Cannot create a primitive for Void");
                }
                abstractC0315d.r(abstractC0272aP);
                return abstractC0315d.m(abstractC0272aP, cls);
            } catch (C e) {
                throw new GeneralSecurityException("Failures parsing proto of type ".concat(((Class) abstractC0315d.f3335a).getName()), e);
            }
        } catch (IllegalArgumentException e3) {
            throw new GeneralSecurityException("Primitive type not supported", e3);
        }
    }

    public static Object d(String str, byte[] bArr) {
        C0279h c0279h = AbstractC0280i.f3204g;
        return c(str, AbstractC0280i.i(bArr, 0, bArr.length), a.class);
    }

    public static synchronized Y e(b0 b0Var) {
        f fVar;
        AbstractC0315d abstractC0315d = ((e) f1950a.get()).a(b0Var.D()).f1932a;
        fVar = new f(abstractC0315d, (Class) abstractC0315d.f3336b);
        if (!((Boolean) f1952c.get(b0Var.D())).booleanValue()) {
            throw new GeneralSecurityException("newKey-operation not permitted for key type " + b0Var.D());
        }
        return fVar.e(b0Var.E());
    }

    public static synchronized void f(AbstractC0315d abstractC0315d, boolean z3) {
        try {
            AtomicReference atomicReference = f1950a;
            e eVar = new e((e) atomicReference.get());
            eVar.b(abstractC0315d);
            String strL = abstractC0315d.l();
            a(strL, z3 ? abstractC0315d.n().j() : Collections.emptyMap(), z3);
            if (!((e) atomicReference.get()).f1934a.containsKey(strL)) {
                f1951b.put(strL, new o());
                if (z3) {
                    g(strL, abstractC0315d.n().j());
                }
            }
            f1952c.put(strL, Boolean.valueOf(z3));
            atomicReference.set(eVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void g(String str, Map map) {
        r0 r0Var;
        for (Map.Entry entry : map.entrySet()) {
            ConcurrentHashMap concurrentHashMap = f1953d;
            String str2 = (String) entry.getKey();
            byte[] bArrE = ((C0314c) entry.getValue()).f3333a.e();
            int i3 = ((C0314c) entry.getValue()).f3334b;
            a0 a0VarF = b0.F();
            a0VarF.e();
            b0.y((b0) a0VarF.f3251g, str);
            C0279h c0279hI = AbstractC0280i.i(bArrE, 0, bArrE.length);
            a0VarF.e();
            b0.z((b0) a0VarF.f3251g, c0279hI);
            int iB = M.j.b(i3);
            if (iB == 0) {
                r0Var = r0.f4249h;
            } else if (iB == 1) {
                r0Var = r0.f4250i;
            } else if (iB == 2) {
                r0Var = r0.f4251j;
            } else {
                if (iB != 3) {
                    throw new IllegalArgumentException("Unknown output prefix type");
                }
                r0Var = r0.f4252k;
            }
            a0VarF.e();
            b0.A((b0) a0VarF.f3251g, r0Var);
            concurrentHashMap.put(str2, new g((b0) a0VarF.b()));
        }
    }

    public static synchronized void h(m mVar) {
        e1.g gVar = e1.g.f3341b;
        synchronized (gVar) {
            C0184a c0184a = new C0184a((e1.m) gVar.f3342a.get());
            c0184a.y(mVar);
            gVar.f3342a.set(new e1.m(c0184a));
        }
    }
}
