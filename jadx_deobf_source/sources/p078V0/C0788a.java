package p078V0;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.PowerManager;
import android.os.Process;
import android.os.SystemClock;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p009C0.RunnableC0097c;
import p024G0.AbstractC0223o;
import p028H0.C0248b;
import p039K0.AbstractC0444c;
import p039K0.AbstractC0445d;
import p039K0.C0442a;
import p046M0.C0512b;
import p065R0.C0647a;
import p155r.AbstractC2021v;
import p155r.C2022w;

/* JADX INFO: renamed from: V0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0788a {

    /* JADX INFO: renamed from: n */
    public static final long f1947n = TimeUnit.DAYS.toMillis(366);

    /* JADX INFO: renamed from: o */
    public static volatile ScheduledExecutorService f1948o = null;

    /* JADX INFO: renamed from: p */
    public static final Object f1949p = new Object();

    /* JADX INFO: renamed from: a */
    public final Object f1950a;

    /* JADX INFO: renamed from: b */
    public final PowerManager.WakeLock f1951b;

    /* JADX INFO: renamed from: c */
    public int f1952c;

    /* JADX INFO: renamed from: d */
    public ScheduledFuture f1953d;

    /* JADX INFO: renamed from: e */
    public long f1954e;

    /* JADX INFO: renamed from: f */
    public final HashSet f1955f;

    /* JADX INFO: renamed from: g */
    public boolean f1956g;

    /* JADX INFO: renamed from: h */
    public C0647a f1957h;

    /* JADX INFO: renamed from: i */
    public final C0442a f1958i;

    /* JADX INFO: renamed from: j */
    public final String f1959j;

    /* JADX INFO: renamed from: k */
    public final HashMap f1960k;

    /* JADX INFO: renamed from: l */
    public final AtomicInteger f1961l;

    /* JADX INFO: renamed from: m */
    public final ScheduledExecutorService f1962m;

    public C0788a(Context context) {
        boolean zBooleanValue;
        String packageName = context.getPackageName();
        this.f1950a = new Object();
        this.f1952c = 0;
        this.f1955f = new HashSet();
        this.f1956g = true;
        this.f1958i = C0442a.f997a;
        this.f1960k = new HashMap();
        this.f1961l = new AtomicInteger(0);
        AbstractC0223o.m634d("wake:com.google.firebase.iid.WakeLockHolder", "WakeLock: wakeLockName must not be empty");
        context.getApplicationContext();
        WorkSource workSource = null;
        this.f1957h = null;
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.f1959j = "wake:com.google.firebase.iid.WakeLockHolder";
        } else {
            this.f1959j = "wake:com.google.firebase.iid.WakeLockHolder".length() != 0 ? "*gcore*:".concat("wake:com.google.firebase.iid.WakeLockHolder") : new String("*gcore*:");
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            StringBuilder sb = new StringBuilder(29);
            sb.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new C0248b(sb.toString());
        }
        this.f1951b = powerManager.newWakeLock(1, "wake:com.google.firebase.iid.WakeLockHolder");
        Method method = AbstractC0445d.f1006a;
        synchronized (AbstractC0445d.class) {
            Boolean bool = AbstractC0445d.f1008c;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = ((Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", "android.permission.UPDATE_DEVICE_STATS")) ? context.checkPermission("android.permission.UPDATE_DEVICE_STATS", Process.myPid(), Process.myUid()) : AbstractC2021v.m3889a(new C2022w(context).f5569a) ? 0 : -1) == 0;
                AbstractC0445d.f1008c = Boolean.valueOf(zBooleanValue);
            }
        }
        if (zBooleanValue) {
            int i3 = AbstractC0444c.f1005a;
            packageName = packageName == null || packageName.trim().isEmpty() ? context.getPackageName() : packageName;
            if (context.getPackageManager() != null && packageName != null) {
                try {
                    ApplicationInfo applicationInfo = ((Context) C0512b.m1049a(context).f1015g).getPackageManager().getApplicationInfo(packageName, 0);
                    if (applicationInfo == null) {
                        Log.e("WorkSourceUtil", "Could not get applicationInfo from package: ".concat(packageName));
                    } else {
                        int i4 = applicationInfo.uid;
                        workSource = new WorkSource();
                        Method method2 = AbstractC0445d.f1007b;
                        if (method2 != null) {
                            try {
                                method2.invoke(workSource, Integer.valueOf(i4), packageName);
                            } catch (Exception e) {
                                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e);
                            }
                        } else {
                            Method method3 = AbstractC0445d.f1006a;
                            if (method3 != null) {
                                try {
                                    method3.invoke(workSource, Integer.valueOf(i4));
                                } catch (Exception e3) {
                                    Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e3);
                                }
                            }
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    Log.e("WorkSourceUtil", "Could not find package: ".concat(packageName));
                }
            }
            if (workSource != null) {
                try {
                    this.f1951b.setWorkSource(workSource);
                } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e4) {
                    Log.wtf("WakeLock", e4.toString());
                }
            }
        }
        ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = f1948o;
        if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
            synchronized (f1949p) {
                try {
                    scheduledExecutorServiceUnconfigurableScheduledExecutorService = f1948o;
                    if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
                        scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                        f1948o = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
                    }
                } finally {
                }
            }
        }
        this.f1962m = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
    }

    /* JADX INFO: renamed from: a */
    public final void m1471a(long j3) {
        this.f1961l.incrementAndGet();
        long jMax = Math.max(Math.min(Long.MAX_VALUE, f1947n), 1L);
        if (j3 > 0) {
            jMax = Math.min(j3, jMax);
        }
        synchronized (this.f1950a) {
            try {
                if (!m1472b()) {
                    this.f1957h = C0647a.f1522f;
                    this.f1951b.acquire();
                    this.f1958i.getClass();
                    SystemClock.elapsedRealtime();
                }
                this.f1952c++;
                if (this.f1956g) {
                    TextUtils.isEmpty(null);
                }
                C0789b c0789b = (C0789b) this.f1960k.get(null);
                if (c0789b == null) {
                    c0789b = new C0789b();
                    this.f1960k.put(null, c0789b);
                }
                c0789b.f1963a++;
                this.f1958i.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j4 = Long.MAX_VALUE - jElapsedRealtime > jMax ? jElapsedRealtime + jMax : Long.MAX_VALUE;
                if (j4 > this.f1954e) {
                    this.f1954e = j4;
                    ScheduledFuture scheduledFuture = this.f1953d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f1953d = this.f1962m.schedule(new RunnableC0097c(9, this), jMax, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m1472b() {
        boolean z3;
        synchronized (this.f1950a) {
            z3 = this.f1952c > 0;
        }
        return z3;
    }

    /* JADX INFO: renamed from: c */
    public final void m1473c() {
        if (this.f1961l.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.f1959j).concat(" release without a matched acquire!"));
        }
        synchronized (this.f1950a) {
            try {
                if (this.f1956g) {
                    TextUtils.isEmpty(null);
                }
                if (this.f1960k.containsKey(null)) {
                    C0789b c0789b = (C0789b) this.f1960k.get(null);
                    if (c0789b != null) {
                        int i3 = c0789b.f1963a - 1;
                        c0789b.f1963a = i3;
                        if (i3 == 0) {
                            this.f1960k.remove(null);
                        }
                    }
                } else {
                    Log.w("WakeLock", String.valueOf(this.f1959j).concat(" counter does not exist"));
                }
                m1475e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1474d() {
        HashSet hashSet = this.f1955f;
        if (hashSet.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        hashSet.clear();
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    /* JADX INFO: renamed from: e */
    public final void m1475e() {
        synchronized (this.f1950a) {
            try {
                if (m1472b()) {
                    if (this.f1956g) {
                        int i3 = this.f1952c - 1;
                        this.f1952c = i3;
                        if (i3 > 0) {
                            return;
                        }
                    } else {
                        this.f1952c = 0;
                    }
                    m1474d();
                    Iterator it = this.f1960k.values().iterator();
                    while (it.hasNext()) {
                        ((C0789b) it.next()).f1963a = 0;
                    }
                    this.f1960k.clear();
                    ScheduledFuture scheduledFuture = this.f1953d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                        this.f1953d = null;
                        this.f1954e = 0L;
                    }
                    if (this.f1951b.isHeld()) {
                        try {
                            try {
                                this.f1951b.release();
                                if (this.f1957h != null) {
                                    this.f1957h = null;
                                }
                            } catch (RuntimeException e) {
                                if (!e.getClass().equals(RuntimeException.class)) {
                                    throw e;
                                }
                                Log.e("WakeLock", String.valueOf(this.f1959j).concat(" failed to release!"), e);
                                if (this.f1957h != null) {
                                    this.f1957h = null;
                                }
                            }
                        } catch (Throwable th) {
                            if (this.f1957h != null) {
                                this.f1957h = null;
                            }
                            throw th;
                        }
                    } else {
                        Log.e("WakeLock", String.valueOf(this.f1959j).concat(" should be held!"));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
