package p033I1;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.TimeUnit;
import p078V0.C0788a;

/* JADX INFO: renamed from: I1.P */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0284P {

    /* JADX INFO: renamed from: a */
    public static final long f601a = TimeUnit.MINUTES.toMillis(1);

    /* JADX INFO: renamed from: b */
    public static final Object f602b = new Object();

    /* JADX INFO: renamed from: c */
    public static C0788a f603c;

    /* JADX INFO: renamed from: a */
    public static void m735a(Context context) {
        if (f603c == null) {
            C0788a c0788a = new C0788a(context);
            f603c = c0788a;
            synchronized (c0788a.f1950a) {
                c0788a.f1956g = true;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m736b(Intent intent) {
        synchronized (f602b) {
            try {
                if (f603c != null && intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false)) {
                    intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                    f603c.m1473c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static ComponentName m737c(Context context, Intent intent) {
        synchronized (f602b) {
            try {
                m735a(context);
                boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                ComponentName componentNameStartService = context.startService(intent);
                if (componentNameStartService == null) {
                    return null;
                }
                if (!booleanExtra) {
                    f603c.m1471a(f601a);
                }
                return componentNameStartService;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
