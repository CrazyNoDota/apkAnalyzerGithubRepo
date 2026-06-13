package V0;

import G0.o;
import K0.c;
import K0.d;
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
import r.v;
import r.w;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final long f1860n = TimeUnit.DAYS.toMillis(366);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static volatile ScheduledExecutorService f1861o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Object f1862p = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PowerManager.WakeLock f1864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ScheduledFuture f1866d;
    public long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet f1867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1868g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public R0.a f1869h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final K0.a f1870i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f1871j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f1872k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicInteger f1873l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ScheduledExecutorService f1874m;

    public a(Context context) {
        boolean zBooleanValue;
        String packageName = context.getPackageName();
        this.f1863a = new Object();
        this.f1865c = 0;
        this.f1867f = new HashSet();
        this.f1868g = true;
        this.f1870i = K0.a.f953a;
        this.f1872k = new HashMap();
        this.f1873l = new AtomicInteger(0);
        o.d("wake:com.google.firebase.iid.WakeLockHolder", "WakeLock: wakeLockName must not be empty");
        context.getApplicationContext();
        WorkSource workSource = null;
        this.f1869h = null;
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.f1871j = "wake:com.google.firebase.iid.WakeLockHolder";
        } else {
            this.f1871j = "wake:com.google.firebase.iid.WakeLockHolder".length() != 0 ? "*gcore*:".concat("wake:com.google.firebase.iid.WakeLockHolder") : new String("*gcore*:");
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            StringBuilder sb = new StringBuilder(29);
            sb.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new H0.b(sb.toString());
        }
        this.f1864b = powerManager.newWakeLock(1, "wake:com.google.firebase.iid.WakeLockHolder");
        Method method = d.f961a;
        synchronized (d.class) {
            Boolean bool = d.f963c;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = ((Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", "android.permission.UPDATE_DEVICE_STATS")) ? context.checkPermission("android.permission.UPDATE_DEVICE_STATS", Process.myPid(), Process.myUid()) : v.a(new w(context).f5320a) ? 0 : -1) == 0;
                d.f963c = Boolean.valueOf(zBooleanValue);
            }
        }
        if (zBooleanValue) {
            int i3 = c.f960a;
            packageName = packageName == null || packageName.trim().isEmpty() ? context.getPackageName() : packageName;
            if (context.getPackageManager() != null && packageName != null) {
                try {
                    ApplicationInfo applicationInfo = ((Context) M0.b.a(context).f970g).getPackageManager().getApplicationInfo(packageName, 0);
                    if (applicationInfo == null) {
                        Log.e("WorkSourceUtil", "Could not get applicationInfo from package: ".concat(packageName));
                    } else {
                        int i4 = applicationInfo.uid;
                        workSource = new WorkSource();
                        Method method2 = d.f962b;
                        if (method2 != null) {
                            try {
                                method2.invoke(workSource, Integer.valueOf(i4), packageName);
                            } catch (Exception e) {
                                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e);
                            }
                        } else {
                            Method method3 = d.f961a;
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
                    this.f1864b.setWorkSource(workSource);
                } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e4) {
                    Log.wtf("WakeLock", e4.toString());
                }
            }
        }
        ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = f1861o;
        if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
            synchronized (f1862p) {
                try {
                    scheduledExecutorServiceUnconfigurableScheduledExecutorService = f1861o;
                    if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
                        scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                        f1861o = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
                    }
                } finally {
                }
            }
        }
        this.f1874m = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
    }

    public final void a(long j3) {
        this.f1873l.incrementAndGet();
        long jMax = Math.max(Math.min(Long.MAX_VALUE, f1860n), 1L);
        if (j3 > 0) {
            jMax = Math.min(j3, jMax);
        }
        synchronized (this.f1863a) {
            try {
                if (!b()) {
                    this.f1869h = R0.a.f1460f;
                    this.f1864b.acquire();
                    this.f1870i.getClass();
                    SystemClock.elapsedRealtime();
                }
                this.f1865c++;
                if (this.f1868g) {
                    TextUtils.isEmpty(null);
                }
                b bVar = (b) this.f1872k.get(null);
                if (bVar == null) {
                    bVar = new b();
                    this.f1872k.put(null, bVar);
                }
                bVar.f1875a++;
                this.f1870i.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j4 = Long.MAX_VALUE - jElapsedRealtime > jMax ? jElapsedRealtime + jMax : Long.MAX_VALUE;
                if (j4 > this.e) {
                    this.e = j4;
                    ScheduledFuture scheduledFuture = this.f1866d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f1866d = this.f1874m.schedule(new C0.c(9, this), jMax, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b() {
        boolean z3;
        synchronized (this.f1863a) {
            z3 = this.f1865c > 0;
        }
        return z3;
    }

    public final void c() {
        if (this.f1873l.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.f1871j).concat(" release without a matched acquire!"));
        }
        synchronized (this.f1863a) {
            try {
                if (this.f1868g) {
                    TextUtils.isEmpty(null);
                }
                if (this.f1872k.containsKey(null)) {
                    b bVar = (b) this.f1872k.get(null);
                    if (bVar != null) {
                        int i3 = bVar.f1875a - 1;
                        bVar.f1875a = i3;
                        if (i3 == 0) {
                            this.f1872k.remove(null);
                        }
                    }
                } else {
                    Log.w("WakeLock", String.valueOf(this.f1871j).concat(" counter does not exist"));
                }
                e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        HashSet hashSet = this.f1867f;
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

    public final void e() {
        synchronized (this.f1863a) {
            try {
                if (b()) {
                    if (this.f1868g) {
                        int i3 = this.f1865c - 1;
                        this.f1865c = i3;
                        if (i3 > 0) {
                            return;
                        }
                    } else {
                        this.f1865c = 0;
                    }
                    d();
                    Iterator it = this.f1872k.values().iterator();
                    while (it.hasNext()) {
                        ((b) it.next()).f1875a = 0;
                    }
                    this.f1872k.clear();
                    ScheduledFuture scheduledFuture = this.f1866d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                        this.f1866d = null;
                        this.e = 0L;
                    }
                    if (this.f1864b.isHeld()) {
                        try {
                            try {
                                this.f1864b.release();
                                if (this.f1869h != null) {
                                    this.f1869h = null;
                                }
                            } catch (RuntimeException e) {
                                if (!e.getClass().equals(RuntimeException.class)) {
                                    throw e;
                                }
                                Log.e("WakeLock", String.valueOf(this.f1871j).concat(" failed to release!"), e);
                                if (this.f1869h != null) {
                                    this.f1869h = null;
                                }
                            }
                        } catch (Throwable th) {
                            if (this.f1869h != null) {
                                this.f1869h = null;
                            }
                            throw th;
                        }
                    } else {
                        Log.e("WakeLock", String.valueOf(this.f1871j).concat(" should be held!"));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
