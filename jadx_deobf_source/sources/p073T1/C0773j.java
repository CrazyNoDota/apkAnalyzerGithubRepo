package p073T1;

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
import p008C.C0087k;
import p009C0.C0098d;
import p024G0.C0214f;
import p074T2.AbstractC0776a;
import p083X.AbstractC0816a;
import p098b2.C1034k;
import p098b2.InterfaceC1028e;
import p098b2.InterfaceC1029f;
import p098b2.InterfaceC1030g;
import p142n2.AbstractC1888a;

/* JADX INFO: renamed from: T1.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0773j implements InterfaceC1030g, InterfaceC0774k {

    /* JADX INFO: renamed from: f */
    public final FlutterJNI f1915f;

    /* JADX INFO: renamed from: g */
    public final HashMap f1916g;

    /* JADX INFO: renamed from: h */
    public final HashMap f1917h;

    /* JADX INFO: renamed from: i */
    public final Object f1918i;

    /* JADX INFO: renamed from: j */
    public final AtomicBoolean f1919j;

    /* JADX INFO: renamed from: k */
    public final HashMap f1920k;

    /* JADX INFO: renamed from: l */
    public int f1921l;

    /* JADX INFO: renamed from: m */
    public final C0775l f1922m;

    /* JADX INFO: renamed from: n */
    public final WeakHashMap f1923n;

    /* JADX INFO: renamed from: o */
    public final C0087k f1924o;

    public C0773j(FlutterJNI flutterJNI) {
        C0087k c0087k = new C0087k(16, false);
        c0087k.f107g = (ExecutorService) C0098d.m407F().f126i;
        this.f1916g = new HashMap();
        this.f1917h = new HashMap();
        this.f1918i = new Object();
        this.f1919j = new AtomicBoolean(false);
        this.f1920k = new HashMap();
        this.f1921l = 1;
        this.f1922m = new C0775l();
        this.f1923n = new WeakHashMap();
        this.f1915f = flutterJNI;
        this.f1924o = c0087k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T1.c] */
    /* JADX INFO: renamed from: a */
    public final void m1406a(final String str, final C0769f c0769f, final ByteBuffer byteBuffer, final int i3, final long j3) {
        InterfaceC0768e interfaceC0768e = c0769f != null ? c0769f.f1906b : null;
        String strM3763a = AbstractC1888a.m3763a("PlatformChannel ScheduleHandler on " + str);
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC0816a.m1511a(AbstractC0776a.m1424T(strM3763a), i3);
        } else {
            String strM1424T = AbstractC0776a.m1424T(strM3763a);
            try {
                if (AbstractC0776a.f1928c == null) {
                    AbstractC0776a.f1928c = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
                }
                AbstractC0776a.f1928c.invoke(null, Long.valueOf(AbstractC0776a.f1926a), strM1424T, Integer.valueOf(i3));
            } catch (Exception e) {
                AbstractC0776a.m1457x("asyncTraceBegin", e);
            }
        }
        ?? r02 = new Runnable() { // from class: T1.c
            @Override // java.lang.Runnable
            public final void run() {
                long j4 = j3;
                FlutterJNI flutterJNI = this.f1896f.f1915f;
                StringBuilder sb = new StringBuilder("PlatformChannel ScheduleHandler on ");
                String str2 = str;
                sb.append(str2);
                String strM3763a2 = AbstractC1888a.m3763a(sb.toString());
                int i4 = Build.VERSION.SDK_INT;
                int i5 = i3;
                if (i4 >= 29) {
                    AbstractC0816a.m1512b(AbstractC0776a.m1424T(strM3763a2), i5);
                } else {
                    String strM1424T2 = AbstractC0776a.m1424T(strM3763a2);
                    try {
                        if (AbstractC0776a.f1929d == null) {
                            AbstractC0776a.f1929d = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
                        }
                        AbstractC0776a.f1929d.invoke(null, Long.valueOf(AbstractC0776a.f1926a), strM1424T2, Integer.valueOf(i5));
                    } catch (Exception e3) {
                        AbstractC0776a.m1457x("asyncTraceEnd", e3);
                    }
                }
                try {
                    AbstractC1888a.m3764b("DartMessenger#handleMessageFromDart on " + str2);
                    C0769f c0769f2 = c0769f;
                    ByteBuffer byteBuffer2 = byteBuffer;
                    try {
                        if (c0769f2 != null) {
                            try {
                                try {
                                    c0769f2.f1905a.mo383f(byteBuffer2, new C0770g(flutterJNI, i5));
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
        InterfaceC0768e interfaceC0768e2 = interfaceC0768e;
        if (interfaceC0768e == null) {
            interfaceC0768e2 = this.f1922m;
        }
        interfaceC0768e2.mo1404a(r02);
    }

    @Override // p098b2.InterfaceC1030g
    /* JADX INFO: renamed from: b */
    public final void mo920b(String str, InterfaceC1028e interfaceC1028e, C0214f c0214f) {
        InterfaceC0768e interfaceC0768e;
        if (interfaceC1028e == null) {
            synchronized (this.f1918i) {
                this.f1916g.remove(str);
            }
            return;
        }
        if (c0214f != null) {
            interfaceC0768e = (InterfaceC0768e) this.f1923n.get(c0214f);
            if (interfaceC0768e == null) {
                throw new IllegalArgumentException("Unrecognized TaskQueue, use BinaryMessenger to create your TaskQueue (ex makeBackgroundTaskQueue).");
            }
        } else {
            interfaceC0768e = null;
        }
        synchronized (this.f1918i) {
            try {
                this.f1916g.put(str, new C0769f(interfaceC1028e, interfaceC0768e));
                List<C0767d> list = (List) this.f1917h.remove(str);
                if (list == null) {
                    return;
                }
                for (C0767d c0767d : list) {
                    m1406a(str, (C0769f) this.f1916g.get(str), c0767d.f1902a, c0767d.f1903b, c0767d.f1904c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p098b2.InterfaceC1030g
    /* JADX INFO: renamed from: e */
    public final void mo921e(String str, ByteBuffer byteBuffer) {
        mo923s(str, byteBuffer, null);
    }

    @Override // p098b2.InterfaceC1030g
    /* JADX INFO: renamed from: m */
    public final C0214f mo922m(C1034k c1034k) {
        C0087k c0087k = this.f1924o;
        c0087k.getClass();
        C0772i c0772i = new C0772i((ExecutorService) c0087k.f107g);
        C0214f c0214f = new C0214f(9);
        this.f1923n.put(c0214f, c0772i);
        return c0214f;
    }

    @Override // p098b2.InterfaceC1030g
    /* JADX INFO: renamed from: s */
    public final void mo923s(String str, ByteBuffer byteBuffer, InterfaceC1029f interfaceC1029f) {
        AbstractC1888a.m3764b("DartMessenger#send on " + str);
        try {
            int i3 = this.f1921l;
            this.f1921l = i3 + 1;
            if (interfaceC1029f != null) {
                this.f1920k.put(Integer.valueOf(i3), interfaceC1029f);
            }
            FlutterJNI flutterJNI = this.f1915f;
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

    @Override // p098b2.InterfaceC1030g
    /* JADX INFO: renamed from: u */
    public final void mo925u(String str, InterfaceC1028e interfaceC1028e) {
        mo920b(str, interfaceC1028e, null);
    }
}
