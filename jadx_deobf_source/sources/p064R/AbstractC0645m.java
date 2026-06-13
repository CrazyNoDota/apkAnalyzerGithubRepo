package p064R;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.File;
import java.io.IOException;
import p013D0.C0136g;
import p147p.AbstractFutureC1920g;
import p147p.C1921h;

/* JADX INFO: renamed from: R.m */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0645m {

    /* JADX INFO: renamed from: a */
    public static final C1921h f1516a = new C1921h();

    /* JADX INFO: renamed from: b */
    public static final Object f1517b = new Object();

    /* JADX INFO: renamed from: c */
    public static C0136g f1518c = null;

    /* JADX INFO: renamed from: a */
    public static long m1211a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? AbstractC0643k.m1208a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    /* JADX INFO: renamed from: b */
    public static C0136g m1212b() {
        C0136g c0136g = new C0136g(6);
        f1518c = c0136g;
        C1921h c1921h = f1516a;
        c1921h.getClass();
        if (AbstractFutureC1920g.f5340k.mo1692c(c1921h, null, c0136g)) {
            AbstractFutureC1920g.m3786d(c1921h);
        }
        return f1518c;
    }

    /* JADX INFO: renamed from: c */
    public static void m1213c(Context context, boolean z3) {
        C0644l c0644lM1209a;
        int i3;
        if (z3 || f1518c == null) {
            synchronized (f1517b) {
                if (!z3) {
                    try {
                        if (f1518c != null) {
                            return;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 28 && i4 != 30) {
                    File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length = file.length();
                    int i5 = 0;
                    boolean z4 = file.exists() && length > 0;
                    File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    long length2 = file2.length();
                    boolean z5 = file2.exists() && length2 > 0;
                    try {
                        long jM1211a = m1211a(context);
                        File file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            try {
                                c0644lM1209a = C0644l.m1209a(file3);
                            } catch (IOException unused) {
                                m1212b();
                                return;
                            }
                        } else {
                            c0644lM1209a = null;
                        }
                        if (c0644lM1209a != null && c0644lM1209a.f1514c == jM1211a && (i3 = c0644lM1209a.f1513b) != 2) {
                            i5 = i3;
                        } else if (z4) {
                            i5 = 1;
                        } else if (z5) {
                            i5 = 2;
                        }
                        if (z3 && z5 && i5 != 1) {
                            i5 = 2;
                        }
                        C0644l c0644l = new C0644l(1, (c0644lM1209a == null || c0644lM1209a.f1513b != 2 || i5 != 1 || length >= c0644lM1209a.f1515d) ? i5 : 3, jM1211a, length2);
                        if (c0644lM1209a == null || !c0644lM1209a.equals(c0644l)) {
                            try {
                                c0644l.m1210b(file3);
                            } catch (IOException unused2) {
                            }
                        }
                        m1212b();
                        return;
                    } catch (PackageManager.NameNotFoundException unused3) {
                        m1212b();
                        return;
                    }
                }
                m1212b();
            }
        }
    }
}
