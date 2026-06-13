package p084X0;

import com.google.crypto.tink.shaded.protobuf.AbstractC1259a;
import com.google.crypto.tink.shaded.protobuf.AbstractC1275i;
import com.google.crypto.tink.shaded.protobuf.C1236C;
import com.google.crypto.tink.shaded.protobuf.C1273h;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;
import p003A2.AbstractC0010h;
import p045M.AbstractC0509j;
import p098b2.C1024a;
import p108e1.AbstractC1328d;
import p108e1.C1327c;
import p108e1.C1331g;
import p108e1.C1335k;
import p108e1.C1336l;
import p108e1.C1337m;
import p114g1.C1376a;
import p126j1.C1578Y;
import p126j1.C1581a0;
import p126j1.C1583b0;
import p126j1.EnumC1615r0;

/* JADX INFO: renamed from: X0.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0830n {

    /* JADX INFO: renamed from: a */
    public static final AtomicReference f2043a;

    /* JADX INFO: renamed from: b */
    public static final ConcurrentHashMap f2044b;

    /* JADX INFO: renamed from: c */
    public static final ConcurrentHashMap f2045c;

    /* JADX INFO: renamed from: d */
    public static final ConcurrentHashMap f2046d;

    static {
        Logger.getLogger(AbstractC0830n.class.getName());
        f2043a = new AtomicReference(new C0821e());
        f2044b = new ConcurrentHashMap();
        f2045c = new ConcurrentHashMap();
        new ConcurrentHashMap();
        f2046d = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m1533a(String str, Map map, boolean z3) {
        if (z3) {
            try {
                ConcurrentHashMap concurrentHashMap = f2045c;
                if (concurrentHashMap.containsKey(str) && !((Boolean) concurrentHashMap.get(str)).booleanValue()) {
                    throw new GeneralSecurityException("New keys are already disallowed for key type " + str);
                }
            } finally {
            }
        }
        if (z3) {
            if (((C0821e) f2043a.get()).f2025a.containsKey(str)) {
                for (Map.Entry entry : map.entrySet()) {
                    if (!f2046d.containsKey(entry.getKey())) {
                        throw new GeneralSecurityException("Attempted to register a new key template " + ((String) entry.getKey()) + " from an existing key manager of type " + str);
                    }
                }
            } else {
                for (Map.Entry entry2 : map.entrySet()) {
                    if (f2046d.containsKey(entry2.getKey())) {
                        throw new GeneralSecurityException("Attempted overwrite of a registered key template " + ((String) entry2.getKey()));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static Object m1534b(AbstractC0818b abstractC0818b, Class cls) {
        C1376a c1376a;
        C1337m c1337m = (C1337m) C1331g.f3490b.f3491a.get();
        c1337m.getClass();
        C1336l c1336l = new C1336l(abstractC0818b.getClass(), cls);
        HashMap map = c1337m.f3500a;
        if (!map.containsKey(c1336l)) {
            throw new GeneralSecurityException("No PrimitiveConstructor for " + c1336l + " available");
        }
        switch (((C1335k) map.get(c1336l)).f3497b.f67f) {
            case 20:
                c1376a = new C1376a();
                if (!AbstractC0010h.m9d(1)) {
                    throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
                }
                return c1376a;
            default:
                c1376a = new C1376a();
                if (!AbstractC0010h.m10e(2)) {
                    throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
                }
                return c1376a;
        }
    }

    /* JADX INFO: renamed from: c */
    public static Object m1535c(String str, AbstractC1275i abstractC1275i, Class cls) {
        C0821e c0821e = (C0821e) f2043a.get();
        c0821e.getClass();
        C0820d c0820dM1519a = c0821e.m1519a(str);
        boolean zContains = ((Map) c0820dM1519a.f2023a.f3486c).keySet().contains(cls);
        AbstractC1328d abstractC1328d = c0820dM1519a.f2023a;
        if (!zContains) {
            StringBuilder sb = new StringBuilder("Primitive type ");
            sb.append(cls.getName());
            sb.append(" not supported by key manager of type ");
            sb.append(abstractC1328d.getClass());
            sb.append(", supported primitives: ");
            Set<Class> setKeySet = ((Map) abstractC1328d.f3486c).keySet();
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
            if (!((Map) abstractC1328d.f3486c).keySet().contains(cls) && !Void.class.equals(cls)) {
                throw new IllegalArgumentException("Given internalKeyMananger " + abstractC1328d.toString() + " does not support primitive class " + cls.getName());
            }
            try {
                AbstractC1259a abstractC1259aMo1552p = abstractC1328d.mo1552p(abstractC1275i);
                if (Void.class.equals(cls)) {
                    throw new GeneralSecurityException("Cannot create a primitive for Void");
                }
                abstractC1328d.mo1553r(abstractC1259aMo1552p);
                return abstractC1328d.m2997m(abstractC1259aMo1552p, cls);
            } catch (C1236C e) {
                throw new GeneralSecurityException("Failures parsing proto of type ".concat(((Class) abstractC1328d.f3484a).getName()), e);
            }
        } catch (IllegalArgumentException e3) {
            throw new GeneralSecurityException("Primitive type not supported", e3);
        }
    }

    /* JADX INFO: renamed from: d */
    public static Object m1536d(String str, byte[] bArr) {
        C1273h c1273h = AbstractC1275i.f3348g;
        return m1535c(str, AbstractC1275i.m2809i(bArr, 0, bArr.length), InterfaceC0817a.class);
    }

    /* JADX INFO: renamed from: e */
    public static synchronized C1578Y m1537e(C1583b0 c1583b0) {
        C0822f c0822f;
        AbstractC1328d abstractC1328d = ((C0821e) f2043a.get()).m1519a(c1583b0.m3404D()).f2023a;
        c0822f = new C0822f(abstractC1328d, (Class) abstractC1328d.f3485b);
        if (!((Boolean) f2045c.get(c1583b0.m3404D())).booleanValue()) {
            throw new GeneralSecurityException("newKey-operation not permitted for key type " + c1583b0.m3404D());
        }
        return c0822f.m1526e(c1583b0.m3405E());
    }

    /* JADX INFO: renamed from: f */
    public static synchronized void m1538f(AbstractC1328d abstractC1328d, boolean z3) {
        try {
            AtomicReference atomicReference = f2043a;
            C0821e c0821e = new C0821e((C0821e) atomicReference.get());
            c0821e.m1520b(abstractC1328d);
            String strMo1549l = abstractC1328d.mo1549l();
            m1533a(strMo1549l, z3 ? abstractC1328d.mo1550n().mo1154j() : Collections.emptyMap(), z3);
            if (!((C0821e) atomicReference.get()).f2025a.containsKey(strMo1549l)) {
                f2044b.put(strMo1549l, new C0831o());
                if (z3) {
                    m1539g(strMo1549l, abstractC1328d.mo1550n().mo1154j());
                }
            }
            f2045c.put(strMo1549l, Boolean.valueOf(z3));
            atomicReference.set(c0821e);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m1539g(String str, Map map) {
        EnumC1615r0 enumC1615r0;
        for (Map.Entry entry : map.entrySet()) {
            ConcurrentHashMap concurrentHashMap = f2046d;
            String str2 = (String) entry.getKey();
            byte[] bArrM2738e = ((C1327c) entry.getValue()).f3482a.m2738e();
            int i3 = ((C1327c) entry.getValue()).f3483b;
            C1581a0 c1581a0M3400F = C1583b0.m3400F();
            c1581a0M3400F.m2919e();
            C1583b0.m3401y((C1583b0) c1581a0M3400F.f3398g, str);
            C1273h c1273hM2809i = AbstractC1275i.m2809i(bArrM2738e, 0, bArrM2738e.length);
            c1581a0M3400F.m2919e();
            C1583b0.m3402z((C1583b0) c1581a0M3400F.f3398g, c1273hM2809i);
            int iM989b = AbstractC0509j.m989b(i3);
            if (iM989b == 0) {
                enumC1615r0 = EnumC1615r0.f4447h;
            } else if (iM989b == 1) {
                enumC1615r0 = EnumC1615r0.f4448i;
            } else if (iM989b == 2) {
                enumC1615r0 = EnumC1615r0.f4449j;
            } else {
                if (iM989b != 3) {
                    throw new IllegalArgumentException("Unknown output prefix type");
                }
                enumC1615r0 = EnumC1615r0.f4450k;
            }
            c1581a0M3400F.m2919e();
            C1583b0.m3398A((C1583b0) c1581a0M3400F.f3398g, enumC1615r0);
            concurrentHashMap.put(str2, new C0823g((C1583b0) c1581a0M3400F.m2916b()));
        }
    }

    /* JADX INFO: renamed from: h */
    public static synchronized void m1540h(InterfaceC0829m interfaceC0829m) {
        C1331g c1331g = C1331g.f3490b;
        synchronized (c1331g) {
            C1024a c1024a = new C1024a((C1337m) c1331g.f3491a.get());
            c1024a.m2235y(interfaceC0829m);
            c1331g.f3491a.set(new C1337m(c1024a));
        }
    }
}
