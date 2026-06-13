package p039K0;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import p024G0.AbstractC0223o;

/* JADX INFO: renamed from: K0.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0443b {

    /* JADX INFO: renamed from: a */
    public static final char[] f998a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: b */
    public static Boolean f999b;

    /* JADX INFO: renamed from: c */
    public static Boolean f1000c;

    /* JADX INFO: renamed from: d */
    public static Boolean f1001d;

    /* JADX INFO: renamed from: e */
    public static Boolean f1002e;

    /* JADX INFO: renamed from: f */
    public static String f1003f;

    /* JADX INFO: renamed from: g */
    public static int f1004g;

    /* JADX INFO: renamed from: a */
    public static String m911a() throws Throwable {
        BufferedReader bufferedReader;
        if (f1003f == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                f1003f = Application.getProcessName();
            } else {
                int iMyPid = f1004g;
                if (iMyPid == 0) {
                    iMyPid = Process.myPid();
                    f1004g = iMyPid;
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
                                AbstractC0223o.m636f(line);
                                strTrim = line.trim();
                            } catch (IOException unused) {
                                if (bufferedReader != null) {
                                }
                                f1003f = strTrim;
                                return f1003f;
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
                f1003f = strTrim;
            }
        }
        return f1003f;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m912b() {
        return Build.VERSION.SDK_INT >= 26;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m913c(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f999b == null) {
            f999b = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        f999b.booleanValue();
        if (f1000c == null) {
            f1000c = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        if (f1000c.booleanValue()) {
            return !m912b() || Build.VERSION.SDK_INT >= 30;
        }
        return false;
    }
}
