package p033I1;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.firebase.messaging.FirebaseMessaging;
import p025G1.C0235a;
import p137m1.C1825g;
import p149p1.C1934j;
import p177x1.InterfaceC2146c;

/* JADX INFO: renamed from: I1.v */
/* JADX INFO: loaded from: classes.dex */
public final class C0309v {

    /* JADX INFO: renamed from: a */
    public boolean f676a;

    /* JADX INFO: renamed from: b */
    public final Object f677b;

    /* JADX INFO: renamed from: c */
    public Object f678c;

    /* JADX INFO: renamed from: d */
    public Object f679d;

    /* JADX INFO: renamed from: e */
    public final Object f680e;

    public C0309v(String str, String str2, String str3, String str4, boolean z3) {
        this.f677b = str == null ? "libapp.so" : str;
        this.f678c = str2 == null ? "flutter_assets" : str2;
        this.f680e = str4;
        this.f679d = str3 == null ? "" : str3;
        this.f676a = z3;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m759a() {
        try {
            if (this.f676a) {
                return;
            }
            Boolean boolM761c = m761c();
            this.f679d = boolM761c;
            if (boolM761c == null) {
                C0308u c0308u = new C0308u(this);
                this.f678c = c0308u;
                ((C1934j) ((InterfaceC2146c) this.f677b)).m3804b(c0308u);
            }
            this.f676a = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized boolean m760b() {
        boolean z3;
        boolean zBooleanValue;
        try {
            m759a();
            Boolean bool = (Boolean) this.f679d;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                C1825g c1825g = ((FirebaseMessaging) this.f680e).f3420a;
                c1825g.m3742a();
                C0235a c0235a = (C0235a) c1825g.f5098g.get();
                synchronized (c0235a) {
                    z3 = c0235a.f469d;
                }
                zBooleanValue = z3;
            }
        } catch (Throwable th) {
            throw th;
        }
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: c */
    public Boolean m761c() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        C1825g c1825g = ((FirebaseMessaging) this.f680e).f3420a;
        c1825g.m3742a();
        Context context = c1825g.f5092a;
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

    public C0309v(FirebaseMessaging firebaseMessaging, InterfaceC2146c interfaceC2146c) {
        this.f680e = firebaseMessaging;
        this.f677b = interfaceC2146c;
    }
}
