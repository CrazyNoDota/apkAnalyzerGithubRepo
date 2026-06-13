package p052N2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p003A2.AbstractC0010h;
import p003A2.AbstractC0011i;
import p028H0.C0248b;
import p034I2.InterfaceC0354h0;
import p038J2.C0439b;
import p046M0.AbstractC0511a;
import p157r2.InterfaceC2047i;
import p184z2.InterfaceC2199l;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: N2.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0553a {

    /* JADX INFO: renamed from: a */
    public static final C0575w f1283a = new C0575w("NO_DECISION");

    /* JADX INFO: renamed from: b */
    public static final C0575w f1284b = new C0575w("CLOSED");

    /* JADX INFO: renamed from: c */
    public static final C0575w f1285c = new C0575w("UNDEFINED");

    /* JADX INFO: renamed from: d */
    public static final C0575w f1286d = new C0575w("REUSABLE_CLAIMED");

    /* JADX INFO: renamed from: e */
    public static final C0575w f1287e = new C0575w("CONDITION_FALSE");

    /* JADX INFO: renamed from: f */
    public static final C0575w f1288f = new C0575w("NO_THREAD_ELEMENTS");

    /* JADX INFO: renamed from: a */
    public static final C0248b m1080a(InterfaceC2199l interfaceC2199l, Object obj, C0248b c0248b) {
        try {
            interfaceC2199l.mo32j(obj);
        } catch (Throwable th) {
            if (c0248b == null || c0248b.getCause() == th) {
                return new C0248b("Exception in undelivered element handler for " + obj, th);
            }
            AbstractC0511a.m1023a(c0248b, th);
        }
        return c0248b;
    }

    /* JADX INFO: renamed from: b */
    public static final Object m1081b(AbstractC0573u abstractC0573u, long j3, InterfaceC2203p interfaceC2203p) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            if (abstractC0573u.f1325h >= j3 && !abstractC0573u.mo1096c()) {
                return abstractC0573u;
            }
            Object obj = AbstractC0556d.f1291f.get(abstractC0573u);
            C0575w c0575w = f1284b;
            if (obj == c0575w) {
                return c0575w;
            }
            AbstractC0573u abstractC0573u2 = (AbstractC0573u) ((AbstractC0556d) obj);
            if (abstractC0573u2 == null) {
                abstractC0573u2 = (AbstractC0573u) interfaceC2203p.mo664i(Long.valueOf(abstractC0573u.f1325h + 1), abstractC0573u);
                do {
                    atomicReferenceFieldUpdater = AbstractC0556d.f1291f;
                    if (atomicReferenceFieldUpdater.compareAndSet(abstractC0573u, null, abstractC0573u2)) {
                        if (abstractC0573u.mo1096c()) {
                            abstractC0573u.m1097d();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(abstractC0573u) == null);
            }
            abstractC0573u = abstractC0573u2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final AbstractC0573u m1082c(Object obj) {
        if (obj != f1284b) {
            return (AbstractC0573u) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    /* JADX INFO: renamed from: d */
    public static final void m1083d(Throwable th, InterfaceC2047i interfaceC2047i) {
        Throwable runtimeException;
        Iterator it = AbstractC0558f.f1294a.iterator();
        while (it.hasNext()) {
            try {
                ((C0439b) it.next()).m909g(th, interfaceC2047i);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    AbstractC0511a.m1023a(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            AbstractC0511a.m1023a(th, new C0559g(interfaceC2047i));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m1084e(Object obj) {
        return obj == f1284b;
    }

    /* JADX INFO: renamed from: f */
    public static final Object m1085f(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public static final void m1086g(InterfaceC2047i interfaceC2047i, Object obj) {
        if (obj == f1288f) {
            return;
        }
        if (!(obj instanceof C0552A)) {
            Object objMo831e = interfaceC2047i.mo831e(null, C0577y.f1331i);
            AbstractC0011i.m24c(objMo831e, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            AbstractC0010h.m20o(objMo831e);
            throw null;
        }
        C0552A c0552a = (C0552A) obj;
        InterfaceC0354h0[] interfaceC0354h0Arr = c0552a.f1282b;
        int length = interfaceC0354h0Arr.length - 1;
        if (length < 0) {
            return;
        }
        InterfaceC0354h0 interfaceC0354h0 = interfaceC0354h0Arr[length];
        AbstractC0011i.m23b(null);
        Object obj2 = c0552a.f1281a[length];
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a5 A[Catch: all -> 0x0084, DONT_GENERATE, TryCatch #2 {all -> 0x0084, blocks: (B:20:0x005f, B:22:0x006d, B:24:0x0073, B:37:0x00a8, B:27:0x0086, B:29:0x0094, B:34:0x009f, B:36:0x00a5, B:42:0x00b5, B:45:0x00be, B:44:0x00bb, B:32:0x009a), top: B:57:0x005f, inners: #0 }] */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1087h(p157r2.InterfaceC2042d r8, java.lang.Object r9, p184z2.InterfaceC2199l r10) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p052N2.AbstractC0553a.m1087h(r2.d, java.lang.Object, z2.l):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006b A[PHI: r18
      0x006b: PHI (r18v2 long) = (r18v1 long), (r18v4 long) binds: [B:28:0x005d, B:32:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0083  */
    /* JADX INFO: renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long m1089j(java.lang.String r22, long r23, long r25, long r27) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p052N2.AbstractC0553a.m1089j(java.lang.String, long, long, long):long");
    }

    /* JADX INFO: renamed from: k */
    public static int m1090k(String str, int i3, int i4, int i5, int i6) {
        if ((i6 & 4) != 0) {
            i4 = 1;
        }
        if ((i6 & 8) != 0) {
            i5 = Integer.MAX_VALUE;
        }
        return (int) m1089j(str, i3, i4, i5);
    }

    /* JADX INFO: renamed from: l */
    public static final Object m1091l(InterfaceC2047i interfaceC2047i) {
        Object objMo831e = interfaceC2047i.mo831e(0, C0577y.f1330h);
        AbstractC0011i.m23b(objMo831e);
        return objMo831e;
    }

    /* JADX INFO: renamed from: m */
    public static final Object m1092m(InterfaceC2047i interfaceC2047i, Object obj) {
        if (obj == null) {
            obj = m1091l(interfaceC2047i);
        }
        if (obj == 0) {
            return f1288f;
        }
        if (obj instanceof Integer) {
            return interfaceC2047i.mo831e(new C0552A(((Number) obj).intValue(), interfaceC2047i), C0577y.f1332j);
        }
        AbstractC0010h.m20o(obj);
        throw null;
    }
}
