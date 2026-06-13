package p025G1;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import p137m1.C1820b;
import p158s.AbstractC2051c;
import p177x1.C2144a;
import p177x1.InterfaceC2145b;

/* JADX INFO: renamed from: G1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0235a {

    /* JADX INFO: renamed from: a */
    public final Context f466a;

    /* JADX INFO: renamed from: b */
    public final SharedPreferences f467b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2145b f468c;

    /* JADX INFO: renamed from: d */
    public boolean f469d;

    public C0235a(Context context, String str, InterfaceC2145b interfaceC2145b) {
        Context contextM3905a = AbstractC2051c.m3905a(context);
        this.f466a = contextM3905a;
        SharedPreferences sharedPreferences = contextM3905a.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f467b = sharedPreferences;
        this.f468c = interfaceC2145b;
        this.f469d = sharedPreferences.contains("firebase_data_collection_default_enabled") ? sharedPreferences.getBoolean("firebase_data_collection_default_enabled", true) : m656a();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m656a() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        Context context = this.f466a;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_data_collection_default_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m657b(boolean z3) {
        if (this.f469d != z3) {
            this.f469d = z3;
            this.f468c.mo3803a(new C2144a(new C1820b(0)));
        }
    }
}
