package m1;

import G0.o;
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
import o.C0609b;
import o.C0617j;
import p1.C0630a;
import p1.l;
import q1.k;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Object f4861k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0609b f4862l = new C0609b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f4865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p1.e f4866d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l f4868g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final B1.a f4869h;
    public final AtomicBoolean e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f4867f = new AtomicBoolean();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f4870i = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CopyOnWriteArrayList f4871j = new CopyOnWriteArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
    public g(Context context, String str, h hVar) {
        ?? arrayList;
        int i3 = 2;
        int i4 = 0;
        this.f4863a = context;
        o.c(str);
        this.f4864b = str;
        this.f4865c = hVar;
        C0550a c0550a = FirebaseInitProvider.f3284f;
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
            arrayList2.add(new C1.b(1, (String) it.next()));
        }
        Trace.endSection();
        Trace.beginSection("Runtime");
        k kVar = k.f5276f;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        arrayList3.addAll(arrayList2);
        arrayList3.add(new C1.b(i3, new FirebaseCommonRegistrar()));
        arrayList3.add(new C1.b(i3, new ExecutorsRegistrar()));
        arrayList4.add(C0630a.c(context, Context.class, new Class[0]));
        arrayList4.add(C0630a.c(this, g.class, new Class[0]));
        arrayList4.add(C0630a.c(hVar, h.class, new Class[0]));
        G0.f fVar = new G0.f(3);
        if (x.e.a(context) && FirebaseInitProvider.f3285g.get()) {
            arrayList4.add(C0630a.c(c0550a, C0550a.class, new Class[0]));
        }
        p1.e eVar = new p1.e(arrayList3, arrayList4, fVar);
        this.f4866d = eVar;
        Trace.endSection();
        this.f4868g = new l(new C0552c(this, i4, context));
        this.f4869h = eVar.c(y1.c.class);
        C0553d c0553d = new C0553d(this);
        a();
        if (this.e.get()) {
            F0.c.f258j.f259f.get();
        }
        this.f4870i.add(c0553d);
        Trace.endSection();
    }

    public static ArrayList c() {
        ArrayList arrayList = new ArrayList();
        synchronized (f4861k) {
            try {
                for (g gVar : (C0617j) f4862l.values()) {
                    gVar.a();
                    arrayList.add(gVar.f4864b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static g d() {
        g gVar;
        synchronized (f4861k) {
            try {
                gVar = (g) f4862l.getOrDefault("[DEFAULT]", null);
                if (gVar == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + K0.b.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                ((y1.c) gVar.f4869h.get()).c();
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    public static g e(String str) {
        g gVar;
        String str2;
        synchronized (f4861k) {
            try {
                gVar = (g) f4862l.getOrDefault(str.trim(), null);
                if (gVar == null) {
                    ArrayList arrayListC = c();
                    if (arrayListC.isEmpty()) {
                        str2 = "";
                    } else {
                        str2 = "Available app names: " + TextUtils.join(", ", arrayListC);
                    }
                    throw new IllegalStateException("FirebaseApp with name " + str + " doesn't exist. " + str2);
                }
                ((y1.c) gVar.f4869h.get()).c();
            } finally {
            }
        }
        return gVar;
    }

    public static g h(Context context) {
        synchronized (f4861k) {
            try {
                if (f4862l.containsKey("[DEFAULT]")) {
                    return d();
                }
                h hVarA = h.a(context);
                if (hVarA == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return i(context, "[DEFAULT]", hVarA);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static g i(Context context, String str, h hVar) {
        g gVar;
        AtomicReference atomicReference = C0554e.f4858a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = C0554e.f4858a;
            if (atomicReference2.get() == null) {
                C0554e c0554e = new C0554e();
                while (true) {
                    if (atomicReference2.compareAndSet(null, c0554e)) {
                        F0.c.a(application);
                        F0.c cVar = F0.c.f258j;
                        cVar.getClass();
                        synchronized (cVar) {
                            cVar.f261h.add(c0554e);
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
        synchronized (f4861k) {
            C0609b c0609b = f4862l;
            String str2 = "FirebaseApp name " + strTrim + " already exists!";
            if (c0609b.containsKey(strTrim)) {
                throw new IllegalStateException(String.valueOf(str2));
            }
            o.g(context, "Application context cannot be null.");
            gVar = new g(context, strTrim, hVar);
            c0609b.put(strTrim, gVar);
        }
        gVar.g();
        return gVar;
    }

    public final void a() {
        if (this.f4867f.get()) {
            throw new IllegalStateException("FirebaseApp was deleted");
        }
    }

    public final void b() {
        if (this.f4867f.compareAndSet(false, true)) {
            synchronized (f4861k) {
                f4862l.remove(this.f4864b);
            }
            Iterator it = this.f4871j.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        gVar.a();
        return this.f4864b.equals(gVar.f4864b);
    }

    public final String f() {
        StringBuilder sb = new StringBuilder();
        a();
        byte[] bytes = this.f4864b.getBytes(Charset.defaultCharset());
        sb.append(bytes == null ? null : Base64.encodeToString(bytes, 11));
        sb.append("+");
        a();
        byte[] bytes2 = this.f4865c.f4873b.getBytes(Charset.defaultCharset());
        sb.append(bytes2 != null ? Base64.encodeToString(bytes2, 11) : null);
        return sb.toString();
    }

    public final void g() {
        HashMap map;
        if (!x.e.a(this.f4863a)) {
            StringBuilder sb = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb.append(this.f4864b);
            Log.i("FirebaseApp", sb.toString());
            Context context = this.f4863a;
            AtomicReference atomicReference = f.f4859b;
            if (atomicReference.get() == null) {
                f fVar = new f(context);
                while (!atomicReference.compareAndSet(null, fVar)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(fVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                return;
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
        a();
        sb2.append(this.f4864b);
        Log.i("FirebaseApp", sb2.toString());
        p1.e eVar = this.f4866d;
        a();
        boolean zEquals = "[DEFAULT]".equals(this.f4864b);
        AtomicReference atomicReference2 = eVar.f5135f;
        Boolean boolValueOf = Boolean.valueOf(zEquals);
        while (true) {
            if (atomicReference2.compareAndSet(null, boolValueOf)) {
                synchronized (eVar) {
                    map = new HashMap(eVar.f5131a);
                }
                eVar.g(map, zEquals);
                break;
            } else if (atomicReference2.get() != null) {
                break;
            }
        }
        ((y1.c) this.f4869h.get()).c();
    }

    public final int hashCode() {
        return this.f4864b.hashCode();
    }

    public final void j(boolean z3) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator it = this.f4870i.iterator();
        while (it.hasNext()) {
            g gVar = ((C0553d) it.next()).f4857a;
            if (z3) {
                gVar.getClass();
            } else {
                ((y1.c) gVar.f4869h.get()).c();
            }
        }
    }

    public final void k(Boolean bool) {
        a();
        G1.a aVar = (G1.a) this.f4868g.get();
        synchronized (aVar) {
            try {
                if (bool == null) {
                    aVar.f435b.edit().remove("firebase_data_collection_default_enabled").apply();
                    aVar.b(aVar.a());
                } else {
                    boolean zEquals = Boolean.TRUE.equals(bool);
                    aVar.f435b.edit().putBoolean("firebase_data_collection_default_enabled", zEquals).apply();
                    aVar.b(zEquals);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        z1.g gVar = new z1.g((Object) this);
        gVar.l(this.f4864b, "name");
        gVar.l(this.f4865c, "options");
        return gVar.toString();
    }
}
