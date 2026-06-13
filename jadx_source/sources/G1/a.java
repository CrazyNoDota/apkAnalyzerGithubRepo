package G1;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import m1.C0551b;
import s.c;
import x1.C0727a;
import x1.b;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SharedPreferences f435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f437d;

    public a(Context context, String str, b bVar) {
        Context contextA = c.a(context);
        this.f434a = contextA;
        SharedPreferences sharedPreferences = contextA.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f435b = sharedPreferences;
        this.f436c = bVar;
        this.f437d = sharedPreferences.contains("firebase_data_collection_default_enabled") ? sharedPreferences.getBoolean("firebase_data_collection_default_enabled", true) : a();
    }

    public final boolean a() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        Context context = this.f434a;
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

    public final synchronized void b(boolean z3) {
        if (this.f437d != z3) {
            this.f437d = z3;
            this.f436c.a(new C0727a(new C0551b(0)));
        }
    }
}
