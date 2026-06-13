package N2;

import I2.h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import r2.InterfaceC0675i;

/* JADX INFO: renamed from: N2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0095a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f1233a = new w("NO_DECISION");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w f1234b = new w("CLOSED");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w f1235c = new w("UNDEFINED");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w f1236d = new w("REUSABLE_CLAIMED");
    public static final w e = new w("CONDITION_FALSE");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final w f1237f = new w("NO_THREAD_ELEMENTS");

    public static final H0.b a(z2.l lVar, Object obj, H0.b bVar) {
        try {
            lVar.j(obj);
        } catch (Throwable th) {
            if (bVar == null || bVar.getCause() == th) {
                return new H0.b("Exception in undelivered element handler for " + obj, th);
            }
            M0.a.a(bVar, th);
        }
        return bVar;
    }

    public static final Object b(u uVar, long j3, z2.p pVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            if (uVar.f1273h >= j3 && !uVar.c()) {
                return uVar;
            }
            Object obj = d.f1240f.get(uVar);
            w wVar = f1234b;
            if (obj == wVar) {
                return wVar;
            }
            u uVar2 = (u) ((d) obj);
            if (uVar2 == null) {
                uVar2 = (u) pVar.i(Long.valueOf(uVar.f1273h + 1), uVar);
                do {
                    atomicReferenceFieldUpdater = d.f1240f;
                    if (atomicReferenceFieldUpdater.compareAndSet(uVar, null, uVar2)) {
                        if (uVar.c()) {
                            uVar.d();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(uVar) == null);
            }
            uVar = uVar2;
        }
    }

    public static final u c(Object obj) {
        if (obj != f1234b) {
            return (u) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    public static final void d(Throwable th, InterfaceC0675i interfaceC0675i) {
        Throwable runtimeException;
        Iterator it = f.f1243a.iterator();
        while (it.hasNext()) {
            try {
                ((J2.b) it.next()).g(th, interfaceC0675i);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    M0.a.a(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            M0.a.a(th, new g(interfaceC0675i));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static final boolean e(Object obj) {
        return obj == f1234b;
    }

    public static final Object f(Object obj, Object obj2) {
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

    public static final void g(InterfaceC0675i interfaceC0675i, Object obj) {
        if (obj == f1237f) {
            return;
        }
        if (!(obj instanceof A)) {
            Object objE = interfaceC0675i.e(null, y.f1279i);
            A2.i.c(objE, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            A2.h.o(objE);
            throw null;
        }
        A a3 = (A) obj;
        h0[] h0VarArr = a3.f1232b;
        int length = h0VarArr.length - 1;
        if (length < 0) {
            return;
        }
        h0 h0Var = h0VarArr[length];
        A2.i.b(null);
        Object obj2 = a3.f1231a[length];
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a5 A[Catch: all -> 0x0084, DONT_GENERATE, TryCatch #2 {all -> 0x0084, blocks: (B:20:0x005f, B:22:0x006d, B:24:0x0073, B:37:0x00a8, B:27:0x0086, B:29:0x0094, B:34:0x009f, B:36:0x00a5, B:42:0x00b5, B:45:0x00be, B:44:0x00bb, B:32:0x009a), top: B:57:0x005f, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void h(r2.InterfaceC0670d r8, java.lang.Object r9, z2.l r10) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: N2.AbstractC0095a.h(r2.d, java.lang.Object, z2.l):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006b A[PHI: r18
      0x006b: PHI (r18v2 long) = (r18v1 long), (r18v4 long) binds: [B:28:0x005d, B:32:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long j(java.lang.String r22, long r23, long r25, long r27) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: N2.AbstractC0095a.j(java.lang.String, long, long, long):long");
    }

    public static int k(String str, int i3, int i4, int i5, int i6) {
        if ((i6 & 4) != 0) {
            i4 = 1;
        }
        if ((i6 & 8) != 0) {
            i5 = Integer.MAX_VALUE;
        }
        return (int) j(str, i3, i4, i5);
    }

    public static final Object l(InterfaceC0675i interfaceC0675i) {
        Object objE = interfaceC0675i.e(0, y.f1278h);
        A2.i.b(objE);
        return objE;
    }

    public static final Object m(InterfaceC0675i interfaceC0675i, Object obj) {
        if (obj == null) {
            obj = l(interfaceC0675i);
        }
        if (obj == 0) {
            return f1237f;
        }
        if (obj instanceof Integer) {
            return interfaceC0675i.e(new A(((Number) obj).intValue(), interfaceC0675i), y.f1280j);
        }
        A2.h.o(obj);
        throw null;
    }
}
