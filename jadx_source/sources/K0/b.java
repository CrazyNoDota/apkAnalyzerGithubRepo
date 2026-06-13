package K0;

import G0.o;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f954a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean f956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Boolean f957d;
    public static Boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f958f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f959g;

    public static String a() throws Throwable {
        BufferedReader bufferedReader;
        if (f958f == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                f958f = Application.getProcessName();
            } else {
                int iMyPid = f959g;
                if (iMyPid == 0) {
                    iMyPid = Process.myPid();
                    f959g = iMyPid;
                }
                String strTrim = null;
                strTrim = null;
                strTrim = null;
                BufferedReader bufferedReader2 = null;
                if (iMyPid > 0) {
                    try {
                        String str = "/proc/" + iMyPid + "/cmdline";
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            bufferedReader = new BufferedReader(new FileReader(str));
                            try {
                                String line = bufferedReader.readLine();
                                o.f(line);
                                strTrim = line.trim();
                            } catch (IOException unused) {
                                if (bufferedReader != null) {
                                }
                                f958f = strTrim;
                                return f958f;
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader2 = bufferedReader;
                                if (bufferedReader2 != null) {
                                    try {
                                        bufferedReader2.close();
                                    } catch (IOException unused2) {
                                    }
                                }
                                throw th;
                            }
                        } finally {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        }
                    } catch (IOException unused3) {
                        bufferedReader = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        bufferedReader.close();
                    } catch (IOException unused4) {
                    }
                }
                f958f = strTrim;
            }
        }
        return f958f;
    }

    public static boolean b() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public static boolean c(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f955b == null) {
            f955b = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        f955b.booleanValue();
        if (f956c == null) {
            f956c = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        if (f956c.booleanValue()) {
            return !b() || Build.VERSION.SDK_INT >= 30;
        }
        return false;
    }
}
