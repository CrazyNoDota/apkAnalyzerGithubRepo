package F0;

import G0.y;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import o.C0610c;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Handler.Callback {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Status f263o = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Status f264p = new Status(4, "The user must be signed in to make this API call.", null, null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Object f265q = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static d f266r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public G0.h f269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public I0.c f270d;
    public final Context e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final D0.d f271f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z1.g f272g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicInteger f273h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicInteger f274i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ConcurrentHashMap f275j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0610c f276k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0610c f277l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final O0.e f278m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile boolean f279n;

    public d(Context context, Looper looper) {
        D0.d dVar = D0.d.f193c;
        this.f267a = 10000L;
        this.f268b = false;
        this.f273h = new AtomicInteger(1);
        this.f274i = new AtomicInteger(0);
        this.f275j = new ConcurrentHashMap(5, 0.75f, 1);
        this.f276k = new C0610c(0);
        this.f277l = new C0610c(0);
        this.f279n = true;
        this.e = context;
        O0.e eVar = new O0.e(looper, this);
        Looper.getMainLooper();
        this.f278m = eVar;
        this.f271f = dVar;
        this.f272g = new z1.g(11);
        PackageManager packageManager = context.getPackageManager();
        if (K0.b.e == null) {
            K0.b.e = Boolean.valueOf(K0.b.b() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (K0.b.e.booleanValue()) {
            this.f279n = false;
        }
        eVar.sendMessage(eVar.obtainMessage(6));
    }

    public static Status b(a aVar, D0.a aVar2) {
        return new Status(17, "API: " + ((String) aVar.f256b.f5613h) + " is not available on this device. Connection failed with: " + String.valueOf(aVar2), aVar2.f184c, aVar2);
    }

    public static d d(Context context) {
        d dVar;
        HandlerThread handlerThread;
        synchronized (f265q) {
            if (f266r == null) {
                synchronized (y.f424g) {
                    try {
                        handlerThread = y.f426i;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            y.f426i = handlerThread2;
                            handlerThread2.start();
                            handlerThread = y.f426i;
                        }
                    } finally {
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = D0.d.f192b;
                f266r = new d(applicationContext, looper);
            }
            dVar = f266r;
        }
        return dVar;
    }

    public final boolean a(D0.a aVar, int i3) {
        boolean zBooleanValue;
        PendingIntent activity;
        Boolean bool;
        D0.d dVar = this.f271f;
        Context context = this.e;
        dVar.getClass();
        synchronized (M0.a.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = M0.a.f1141a;
            if (context2 == null || (bool = M0.a.f1142b) == null || context2 != applicationContext) {
                M0.a.f1142b = null;
                if (K0.b.b()) {
                    M0.a.f1142b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
                } else {
                    try {
                        context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                        M0.a.f1142b = Boolean.TRUE;
                    } catch (ClassNotFoundException unused) {
                        M0.a.f1142b = Boolean.FALSE;
                    }
                }
                M0.a.f1141a = applicationContext;
                zBooleanValue = M0.a.f1142b.booleanValue();
            } else {
                zBooleanValue = bool.booleanValue();
            }
        }
        if (zBooleanValue) {
            return false;
        }
        int i4 = aVar.f183b;
        if (i4 == 0 || (activity = aVar.f184c) == null) {
            Intent intentA = dVar.a(i4, context, null);
            activity = intentA != null ? PendingIntent.getActivity(context, 0, intentA, 201326592) : null;
        }
        if (activity == null) {
            return false;
        }
        int i5 = aVar.f183b;
        int i6 = GoogleApiActivity.f2821g;
        Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
        intent.putExtra("pending_intent", activity);
        intent.putExtra("failing_client_id", i3);
        intent.putExtra("notify_manager", true);
        dVar.f(context, i5, PendingIntent.getActivity(context, 0, intent, O0.d.f1334a | 134217728));
        return true;
    }

    public final k c(I0.c cVar) {
        ConcurrentHashMap concurrentHashMap = this.f275j;
        a aVar = cVar.e;
        k kVar = (k) concurrentHashMap.get(aVar);
        if (kVar == null) {
            kVar = new k(this, cVar);
            concurrentHashMap.put(aVar, kVar);
        }
        if (kVar.f284b.l()) {
            this.f277l.add(aVar);
        }
        kVar.m();
        return kVar;
    }

    public final void e(D0.a aVar, int i3) {
        if (a(aVar, i3)) {
            return;
        }
        O0.e eVar = this.f278m;
        eVar.sendMessage(eVar.obtainMessage(5, i3, 0, aVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0126  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleMessage(android.os.Message r15) {
        /*
            Method dump skipped, instruction units count: 1144
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F0.d.handleMessage(android.os.Message):boolean");
    }
}
