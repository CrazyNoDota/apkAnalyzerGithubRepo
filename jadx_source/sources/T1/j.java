package T1;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import n2.AbstractC0605a;

/* JADX INFO: loaded from: classes.dex */
public final class j implements b2.g, k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final FlutterJNI f1829f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f1830g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f1831h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f1832i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicBoolean f1833j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f1834k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1835l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final l f1836m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final WeakHashMap f1837n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C.k f1838o;

    public j(FlutterJNI flutterJNI) {
        C.k kVar = new C.k(16, false);
        kVar.f99g = (ExecutorService) C0.d.F().f117i;
        this.f1830g = new HashMap();
        this.f1831h = new HashMap();
        this.f1832i = new Object();
        this.f1833j = new AtomicBoolean(false);
        this.f1834k = new HashMap();
        this.f1835l = 1;
        this.f1836m = new l();
        this.f1837n = new WeakHashMap();
        this.f1829f = flutterJNI;
        this.f1838o = kVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T1.c] */
    public final void a(final String str, final f fVar, final ByteBuffer byteBuffer, final int i3, final long j3) {
        e eVar = fVar != null ? fVar.f1820b : null;
        String strA = AbstractC0605a.a("PlatformChannel ScheduleHandler on " + str);
        if (Build.VERSION.SDK_INT >= 29) {
            X.a.a(T2.a.T(strA), i3);
        } else {
            String strT = T2.a.T(strA);
            try {
                if (T2.a.f1842c == null) {
                    T2.a.f1842c = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
                }
                T2.a.f1842c.invoke(null, Long.valueOf(T2.a.f1840a), strT, Integer.valueOf(i3));
            } catch (Exception e) {
                T2.a.x("asyncTraceBegin", e);
            }
        }
        ?? r02 = new Runnable() { // from class: T1.c
            @Override // java.lang.Runnable
            public final void run() {
                long j4 = j3;
                FlutterJNI flutterJNI = this.f1810f.f1829f;
                StringBuilder sb = new StringBuilder("PlatformChannel ScheduleHandler on ");
                String str2 = str;
                sb.append(str2);
                String strA2 = AbstractC0605a.a(sb.toString());
                int i4 = Build.VERSION.SDK_INT;
                int i5 = i3;
                if (i4 >= 29) {
                    X.a.b(T2.a.T(strA2), i5);
                } else {
                    String strT2 = T2.a.T(strA2);
                    try {
                        if (T2.a.f1843d == null) {
                            T2.a.f1843d = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
                        }
                        T2.a.f1843d.invoke(null, Long.valueOf(T2.a.f1840a), strT2, Integer.valueOf(i5));
                    } catch (Exception e3) {
                        T2.a.x("asyncTraceEnd", e3);
                    }
                }
                try {
                    AbstractC0605a.b("DartMessenger#handleMessageFromDart on " + str2);
                    f fVar2 = fVar;
                    ByteBuffer byteBuffer2 = byteBuffer;
                    try {
                        if (fVar2 != null) {
                            try {
                                try {
                                    fVar2.f1819a.f(byteBuffer2, new g(flutterJNI, i5));
                                } catch (Exception e4) {
                                    Log.e("DartMessenger", "Uncaught exception in binary message listener", e4);
                                    flutterJNI.invokePlatformMessageEmptyResponseCallback(i5);
                                }
                            } catch (Error e5) {
                                Thread threadCurrentThread = Thread.currentThread();
                                if (threadCurrentThread.getUncaughtExceptionHandler() == null) {
                                    throw e5;
                                }
                                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, e5);
                            }
                        } else {
                            flutterJNI.invokePlatformMessageEmptyResponseCallback(i5);
                        }
                        if (byteBuffer2 != null && byteBuffer2.isDirect()) {
                            byteBuffer2.limit(0);
                        }
                        Trace.endSection();
                    } finally {
                    }
                } finally {
                    flutterJNI.cleanupMessageData(j4);
                }
            }
        };
        e eVar2 = eVar;
        if (eVar == null) {
            eVar2 = this.f1836m;
        }
        eVar2.a(r02);
    }

    @Override // b2.g
    public final void b(String str, b2.e eVar, G0.f fVar) {
        e eVar2;
        if (eVar == null) {
            synchronized (this.f1832i) {
                this.f1830g.remove(str);
            }
            return;
        }
        if (fVar != null) {
            eVar2 = (e) this.f1837n.get(fVar);
            if (eVar2 == null) {
                throw new IllegalArgumentException("Unrecognized TaskQueue, use BinaryMessenger to create your TaskQueue (ex makeBackgroundTaskQueue).");
            }
        } else {
            eVar2 = null;
        }
        synchronized (this.f1832i) {
            try {
                this.f1830g.put(str, new f(eVar, eVar2));
                List<d> list = (List) this.f1831h.remove(str);
                if (list == null) {
                    return;
                }
                for (d dVar : list) {
                    a(str, (f) this.f1830g.get(str), dVar.f1816a, dVar.f1817b, dVar.f1818c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // b2.g
    public final void e(String str, ByteBuffer byteBuffer) {
        s(str, byteBuffer, null);
    }

    @Override // b2.g
    public final G0.f m(b2.k kVar) {
        C.k kVar2 = this.f1838o;
        kVar2.getClass();
        i iVar = new i((ExecutorService) kVar2.f99g);
        G0.f fVar = new G0.f(9);
        this.f1837n.put(fVar, iVar);
        return fVar;
    }

    @Override // b2.g
    public final void s(String str, ByteBuffer byteBuffer, b2.f fVar) {
        AbstractC0605a.b("DartMessenger#send on " + str);
        try {
            int i3 = this.f1835l;
            this.f1835l = i3 + 1;
            if (fVar != null) {
                this.f1834k.put(Integer.valueOf(i3), fVar);
            }
            FlutterJNI flutterJNI = this.f1829f;
            if (byteBuffer == null) {
                flutterJNI.dispatchEmptyPlatformMessage(str, i3);
            } else {
                flutterJNI.dispatchPlatformMessage(str, byteBuffer, byteBuffer.position(), i3);
            }
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // b2.g
    public final void u(String str, b2.e eVar) {
        b(str, eVar, null);
    }
}
