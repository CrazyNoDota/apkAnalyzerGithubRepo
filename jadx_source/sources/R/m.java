package R;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p.h f1454a = new p.h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f1455b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static D0.g f1456c = null;

    public static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? k.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    public static D0.g b() {
        D0.g gVar = new D0.g(6);
        f1456c = gVar;
        p.h hVar = f1454a;
        hVar.getClass();
        if (p.g.f5104k.c(hVar, null, gVar)) {
            p.g.d(hVar);
        }
        return f1456c;
    }

    public static void c(Context context, boolean z3) {
        l lVarA;
        int i3;
        if (z3 || f1456c == null) {
            synchronized (f1455b) {
                if (!z3) {
                    try {
                        if (f1456c != null) {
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
                        long jA = a(context);
                        File file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            try {
                                lVarA = l.a(file3);
                            } catch (IOException unused) {
                                b();
                                return;
                            }
                        } else {
                            lVarA = null;
                        }
                        if (lVarA != null && lVarA.f1452c == jA && (i3 = lVarA.f1451b) != 2) {
                            i5 = i3;
                        } else if (z4) {
                            i5 = 1;
                        } else if (z5) {
                            i5 = 2;
                        }
                        if (z3 && z5 && i5 != 1) {
                            i5 = 2;
                        }
                        l lVar = new l(1, (lVarA == null || lVarA.f1451b != 2 || i5 != 1 || length >= lVarA.f1453d) ? i5 : 3, jA, length2);
                        if (lVarA == null || !lVarA.equals(lVar)) {
                            try {
                                lVar.b(file3);
                            } catch (IOException unused2) {
                            }
                        }
                        b();
                        return;
                    } catch (PackageManager.NameNotFoundException unused3) {
                        b();
                        return;
                    }
                }
                b();
            }
        }
    }
}
