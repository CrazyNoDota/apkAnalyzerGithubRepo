package I1;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.firebase.messaging.FirebaseMessaging;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f641d;
    public final Object e;

    public v(String str, String str2, String str3, String str4, boolean z3) {
        this.f639b = str == null ? "libapp.so" : str;
        this.f640c = str2 == null ? "flutter_assets" : str2;
        this.e = str4;
        this.f641d = str3 == null ? "" : str3;
        this.f638a = z3;
    }

    public synchronized void a() {
        try {
            if (this.f638a) {
                return;
            }
            Boolean boolC = c();
            this.f641d = boolC;
            if (boolC == null) {
                u uVar = new u(this);
                this.f640c = uVar;
                ((p1.j) ((x1.c) this.f639b)).b(uVar);
            }
            this.f638a = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean b() {
        boolean z3;
        boolean zBooleanValue;
        try {
            a();
            Boolean bool = (Boolean) this.f641d;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                m1.g gVar = ((FirebaseMessaging) this.e).f3272a;
                gVar.a();
                G1.a aVar = (G1.a) gVar.f4868g.get();
                synchronized (aVar) {
                    z3 = aVar.f437d;
                }
                zBooleanValue = z3;
            }
        } catch (Throwable th) {
            throw th;
        }
        return zBooleanValue;
    }

    public Boolean c() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        m1.g gVar = ((FirebaseMessaging) this.e).f3272a;
        gVar.a();
        Context context = gVar.f4863a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
        if (sharedPreferences.contains("auto_init")) {
            return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public v(FirebaseMessaging firebaseMessaging, x1.c cVar) {
        this.e = firebaseMessaging;
        this.f639b = cVar;
    }
}
