package p021F0;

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
import p013D0.C0130a;
import p013D0.C0133d;
import p024G0.C0216h;
import p024G0.C0233y;
import p032I0.C0267c;
import p039K0.AbstractC0443b;
import p046M0.AbstractC0511a;
import p054O0.AbstractC0598d;
import p054O0.HandlerC0599e;
import p143o.C1893c;
import p183z1.C2186g;

/* JADX INFO: renamed from: F0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0169d implements Handler.Callback {

    /* JADX INFO: renamed from: o */
    public static final Status f282o = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);

    /* JADX INFO: renamed from: p */
    public static final Status f283p = new Status(4, "The user must be signed in to make this API call.", null, null);

    /* JADX INFO: renamed from: q */
    public static final Object f284q = new Object();

    /* JADX INFO: renamed from: r */
    public static C0169d f285r;

    /* JADX INFO: renamed from: a */
    public long f286a;

    /* JADX INFO: renamed from: b */
    public boolean f287b;

    /* JADX INFO: renamed from: c */
    public C0216h f288c;

    /* JADX INFO: renamed from: d */
    public C0267c f289d;

    /* JADX INFO: renamed from: e */
    public final Context f290e;

    /* JADX INFO: renamed from: f */
    public final C0133d f291f;

    /* JADX INFO: renamed from: g */
    public final C2186g f292g;

    /* JADX INFO: renamed from: h */
    public final AtomicInteger f293h;

    /* JADX INFO: renamed from: i */
    public final AtomicInteger f294i;

    /* JADX INFO: renamed from: j */
    public final ConcurrentHashMap f295j;

    /* JADX INFO: renamed from: k */
    public final C1893c f296k;

    /* JADX INFO: renamed from: l */
    public final C1893c f297l;

    /* JADX INFO: renamed from: m */
    public final HandlerC0599e f298m;

    /* JADX INFO: renamed from: n */
    public volatile boolean f299n;

    public C0169d(Context context, Looper looper) {
        C0133d c0133d = C0133d.f206c;
        this.f286a = 10000L;
        this.f287b = false;
        this.f293h = new AtomicInteger(1);
        this.f294i = new AtomicInteger(0);
        this.f295j = new ConcurrentHashMap(5, 0.75f, 1);
        this.f296k = new C1893c(0);
        this.f297l = new C1893c(0);
        this.f299n = true;
        this.f290e = context;
        HandlerC0599e handlerC0599e = new HandlerC0599e(looper, this);
        Looper.getMainLooper();
        this.f298m = handlerC0599e;
        this.f291f = c0133d;
        this.f292g = new C2186g(11);
        PackageManager packageManager = context.getPackageManager();
        if (AbstractC0443b.f1002e == null) {
            AbstractC0443b.f1002e = Boolean.valueOf(AbstractC0443b.m912b() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (AbstractC0443b.f1002e.booleanValue()) {
            this.f299n = false;
        }
        handlerC0599e.sendMessage(handlerC0599e.obtainMessage(6));
    }

    /* JADX INFO: renamed from: b */
    public static Status m543b(C0166a c0166a, C0130a c0130a) {
        return new Status(17, "API: " + ((String) c0166a.f275b.f5877h) + " is not available on this device. Connection failed with: " + String.valueOf(c0130a), c0130a.f197c, c0130a);
    }

    /* JADX INFO: renamed from: d */
    public static C0169d m544d(Context context) {
        C0169d c0169d;
        HandlerThread handlerThread;
        synchronized (f284q) {
            if (f285r == null) {
                synchronized (C0233y.f455g) {
                    try {
                        handlerThread = C0233y.f457i;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            C0233y.f457i = handlerThread2;
                            handlerThread2.start();
                            handlerThread = C0233y.f457i;
                        }
                    } finally {
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = C0133d.f205b;
                f285r = new C0169d(applicationContext, looper);
            }
            c0169d = f285r;
        }
        return c0169d;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m545a(C0130a c0130a, int i3) {
        boolean zBooleanValue;
        PendingIntent activity;
        Boolean bool;
        C0133d c0133d = this.f291f;
        Context context = this.f290e;
        c0133d.getClass();
        synchronized (AbstractC0511a.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = AbstractC0511a.f1189a;
            if (context2 == null || (bool = AbstractC0511a.f1190b) == null || context2 != applicationContext) {
                AbstractC0511a.f1190b = null;
                if (AbstractC0443b.m912b()) {
                    AbstractC0511a.f1190b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
                } else {
                    try {
                        context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                        AbstractC0511a.f1190b = Boolean.TRUE;
                    } catch (ClassNotFoundException unused) {
                        AbstractC0511a.f1190b = Boolean.FALSE;
                    }
                }
                AbstractC0511a.f1189a = applicationContext;
                zBooleanValue = AbstractC0511a.f1190b.booleanValue();
            } else {
                zBooleanValue = bool.booleanValue();
            }
        }
        if (zBooleanValue) {
            return false;
        }
        int i4 = c0130a.f196b;
        if (i4 == 0 || (activity = c0130a.f197c) == null) {
            Intent intentM486a = c0133d.m486a(i4, context, null);
            activity = intentM486a != null ? PendingIntent.getActivity(context, 0, intentM486a, 201326592) : null;
        }
        if (activity == null) {
            return false;
        }
        int i5 = c0130a.f196b;
        int i6 = GoogleApiActivity.f2957g;
        Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
        intent.putExtra("pending_intent", activity);
        intent.putExtra("failing_client_id", i3);
        intent.putExtra("notify_manager", true);
        c0133d.m484f(context, i5, PendingIntent.getActivity(context, 0, intent, AbstractC0598d.f1388a | 134217728));
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final C0176k m546c(C0267c c0267c) {
        ConcurrentHashMap concurrentHashMap = this.f295j;
        C0166a c0166a = c0267c.f519e;
        C0176k c0176k = (C0176k) concurrentHashMap.get(c0166a);
        if (c0176k == null) {
            c0176k = new C0176k(this, c0267c);
            concurrentHashMap.put(c0166a, c0176k);
        }
        if (c0176k.f304b.mo513l()) {
            this.f297l.add(c0166a);
        }
        c0176k.m557m();
        return c0176k;
    }

    /* JADX INFO: renamed from: e */
    public final void m547e(C0130a c0130a, int i3) {
        if (m545a(c0130a, i3)) {
            return;
        }
        HandlerC0599e handlerC0599e = this.f298m;
        handlerC0599e.sendMessage(handlerC0599e.obtainMessage(5, i3, 0, c0130a));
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
        throw new UnsupportedOperationException("Method not decompiled: p021F0.C0169d.handleMessage(android.os.Message):boolean");
    }
}
