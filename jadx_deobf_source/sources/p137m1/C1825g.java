package p137m1;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p006B1.InterfaceC0075a;
import p010C1.C0114b;
import p021F0.ComponentCallbacks2C0168c;
import p024G0.AbstractC0223o;
import p024G0.C0214f;
import p025G1.C0235a;
import p039K0.AbstractC0443b;
import p143o.C1892b;
import p143o.C1900j;
import p149p1.C1925a;
import p149p1.C1929e;
import p149p1.C1936l;
import p153q1.EnumC1984k;
import p175x.AbstractC2132e;
import p180y1.C2168c;
import p183z1.C2186g;

/* JADX INFO: renamed from: m1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1825g {

    /* JADX INFO: renamed from: k */
    public static final Object f5090k = new Object();

    /* JADX INFO: renamed from: l */
    public static final C1892b f5091l = new C1892b();

    /* JADX INFO: renamed from: a */
    public final Context f5092a;

    /* JADX INFO: renamed from: b */
    public final String f5093b;

    /* JADX INFO: renamed from: c */
    public final C1826h f5094c;

    /* JADX INFO: renamed from: d */
    public final C1929e f5095d;

    /* JADX INFO: renamed from: g */
    public final C1936l f5098g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC0075a f5099h;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f5096e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f5097f = new AtomicBoolean();

    /* JADX INFO: renamed from: i */
    public final CopyOnWriteArrayList f5100i = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: j */
    public final CopyOnWriteArrayList f5101j = new CopyOnWriteArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
    public C1825g(Context context, String str, C1826h c1826h) {
        ?? arrayList;
        int i3 = 2;
        int i4 = 0;
        this.f5092a = context;
        AbstractC0223o.m633c(str);
        this.f5093b = str;
        this.f5094c = c1826h;
        C1819a c1819a = FirebaseInitProvider.f3433f;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList arrayList2 = new ArrayList();
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) ComponentDiscoveryService.class), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", ComponentDiscoveryService.class + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.emptyList();
        } else {
            arrayList = new ArrayList();
            for (String str2 : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str2)) && str2.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str2.substring(31));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new C0114b(1, (String) it.next()));
        }
        Trace.endSection();
        Trace.beginSection("Runtime");
        EnumC1984k enumC1984k = EnumC1984k.f5523f;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        arrayList3.addAll(arrayList2);
        arrayList3.add(new C0114b(i3, new FirebaseCommonRegistrar()));
        arrayList3.add(new C0114b(i3, new ExecutorsRegistrar()));
        arrayList4.add(C1925a.m3797c(context, Context.class, new Class[0]));
        arrayList4.add(C1925a.m3797c(this, C1825g.class, new Class[0]));
        arrayList4.add(C1925a.m3797c(c1826h, C1826h.class, new Class[0]));
        C0214f c0214f = new C0214f(3);
        if (AbstractC2132e.m3983a(context) && FirebaseInitProvider.f3434g.get()) {
            arrayList4.add(C1925a.m3797c(c1819a, C1819a.class, new Class[0]));
        }
        C1929e c1929e = new C1929e(arrayList3, arrayList4, c0214f);
        this.f5095d = c1929e;
        Trace.endSection();
        this.f5098g = new C1936l(new C1821c(this, i4, context));
        this.f5099h = c1929e.mo3012c(C2168c.class);
        C1822d c1822d = new C1822d(this);
        m3742a();
        if (this.f5096e.get()) {
            ComponentCallbacks2C0168c.f277j.f278f.get();
        }
        this.f5100i.add(c1822d);
        Trace.endSection();
    }

    /* JADX INFO: renamed from: c */
    public static ArrayList m3737c() {
        ArrayList arrayList = new ArrayList();
        synchronized (f5090k) {
            try {
                for (C1825g c1825g : (C1900j) f5091l.values()) {
                    c1825g.m3742a();
                    arrayList.add(c1825g.f5093b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static C1825g m3738d() {
        C1825g c1825g;
        synchronized (f5090k) {
            try {
                c1825g = (C1825g) f5091l.getOrDefault("[DEFAULT]", null);
                if (c1825g == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + AbstractC0443b.m911a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                ((C2168c) c1825g.f5099h.get()).m4000c();
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1825g;
    }

    /* JADX INFO: renamed from: e */
    public static C1825g m3739e(String str) {
        C1825g c1825g;
        String str2;
        synchronized (f5090k) {
            try {
                c1825g = (C1825g) f5091l.getOrDefault(str.trim(), null);
                if (c1825g == null) {
                    ArrayList arrayListM3737c = m3737c();
                    if (arrayListM3737c.isEmpty()) {
                        str2 = "";
                    } else {
                        str2 = "Available app names: " + TextUtils.join(", ", arrayListM3737c);
                    }
                    throw new IllegalStateException("FirebaseApp with name " + str + " doesn't exist. " + str2);
                }
                ((C2168c) c1825g.f5099h.get()).m4000c();
            } finally {
            }
        }
        return c1825g;
    }

    /* JADX INFO: renamed from: h */
    public static C1825g m3740h(Context context) {
        synchronized (f5090k) {
            try {
                if (f5091l.containsKey("[DEFAULT]")) {
                    return m3738d();
                }
                C1826h c1826hM3748a = C1826h.m3748a(context);
                if (c1826hM3748a == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return m3741i(context, "[DEFAULT]", c1826hM3748a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static C1825g m3741i(Context context, String str, C1826h c1826h) {
        C1825g c1825g;
        AtomicReference atomicReference = C1823e.f5087a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = C1823e.f5087a;
            if (atomicReference2.get() == null) {
                C1823e c1823e = new C1823e();
                while (true) {
                    if (atomicReference2.compareAndSet(null, c1823e)) {
                        ComponentCallbacks2C0168c.m541a(application);
                        ComponentCallbacks2C0168c componentCallbacks2C0168c = ComponentCallbacks2C0168c.f277j;
                        componentCallbacks2C0168c.getClass();
                        synchronized (componentCallbacks2C0168c) {
                            componentCallbacks2C0168c.f280h.add(c1823e);
                        }
                        break;
                    }
                    if (atomicReference2.get() != null) {
                        break;
                    }
                }
            }
        }
        String strTrim = str.trim();
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f5090k) {
            C1892b c1892b = f5091l;
            String str2 = "FirebaseApp name " + strTrim + " already exists!";
            if (c1892b.containsKey(strTrim)) {
                throw new IllegalStateException(String.valueOf(str2));
            }
            AbstractC0223o.m637g(context, "Application context cannot be null.");
            c1825g = new C1825g(context, strTrim, c1826h);
            c1892b.put(strTrim, c1825g);
        }
        c1825g.m3745g();
        return c1825g;
    }

    /* JADX INFO: renamed from: a */
    public final void m3742a() {
        if (this.f5097f.get()) {
            throw new IllegalStateException("FirebaseApp was deleted");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3743b() {
        if (this.f5097f.compareAndSet(false, true)) {
            synchronized (f5090k) {
                f5091l.remove(this.f5093b);
            }
            Iterator it = this.f5101j.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1825g)) {
            return false;
        }
        C1825g c1825g = (C1825g) obj;
        c1825g.m3742a();
        return this.f5093b.equals(c1825g.f5093b);
    }

    /* JADX INFO: renamed from: f */
    public final String m3744f() {
        StringBuilder sb = new StringBuilder();
        m3742a();
        byte[] bytes = this.f5093b.getBytes(Charset.defaultCharset());
        sb.append(bytes == null ? null : Base64.encodeToString(bytes, 11));
        sb.append("+");
        m3742a();
        byte[] bytes2 = this.f5094c.f5103b.getBytes(Charset.defaultCharset());
        sb.append(bytes2 != null ? Base64.encodeToString(bytes2, 11) : null);
        return sb.toString();
    }

    /* JADX INFO: renamed from: g */
    public final void m3745g() {
        HashMap map;
        if (!AbstractC2132e.m3983a(this.f5092a)) {
            StringBuilder sb = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            m3742a();
            sb.append(this.f5093b);
            Log.i("FirebaseApp", sb.toString());
            Context context = this.f5092a;
            AtomicReference atomicReference = C1824f.f5088b;
            if (atomicReference.get() == null) {
                C1824f c1824f = new C1824f(context);
                while (!atomicReference.compareAndSet(null, c1824f)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(c1824f, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                return;
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
        m3742a();
        sb2.append(this.f5093b);
        Log.i("FirebaseApp", sb2.toString());
        C1929e c1929e = this.f5095d;
        m3742a();
        boolean zEquals = "[DEFAULT]".equals(this.f5093b);
        AtomicReference atomicReference2 = c1929e.f5375f;
        Boolean boolValueOf = Boolean.valueOf(zEquals);
        while (true) {
            if (atomicReference2.compareAndSet(null, boolValueOf)) {
                synchronized (c1929e) {
                    map = new HashMap(c1929e.f5370a);
                }
                c1929e.m3798g(map, zEquals);
                break;
            } else if (atomicReference2.get() != null) {
                break;
            }
        }
        ((C2168c) this.f5099h.get()).m4000c();
    }

    public final int hashCode() {
        return this.f5093b.hashCode();
    }

    /* JADX INFO: renamed from: j */
    public final void m3746j(boolean z3) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator it = this.f5100i.iterator();
        while (it.hasNext()) {
            C1825g c1825g = ((C1822d) it.next()).f5086a;
            if (z3) {
                c1825g.getClass();
            } else {
                ((C2168c) c1825g.f5099h.get()).m4000c();
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m3747k(Boolean bool) {
        m3742a();
        C0235a c0235a = (C0235a) this.f5098g.get();
        synchronized (c0235a) {
            try {
                if (bool == null) {
                    c0235a.f467b.edit().remove("firebase_data_collection_default_enabled").apply();
                    c0235a.m657b(c0235a.m656a());
                } else {
                    boolean zEquals = Boolean.TRUE.equals(bool);
                    c0235a.f467b.edit().putBoolean("firebase_data_collection_default_enabled", zEquals).apply();
                    c0235a.m657b(zEquals);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        C2186g c2186g = new C2186g((Object) this);
        c2186g.m4040l(this.f5093b, "name");
        c2186g.m4040l(this.f5094c, "options");
        return c2186g.toString();
    }
}
