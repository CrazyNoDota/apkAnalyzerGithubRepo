package p033I1;

import android.content.Context;
import android.content.pm.PackageInfo;
import p137m1.C1825g;
import p137m1.C1826h;

/* JADX INFO: renamed from: I1.x */
/* JADX INFO: loaded from: classes.dex */
public final class C0311x {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f684a;

    /* JADX INFO: renamed from: b */
    public final Context f685b;

    /* JADX INFO: renamed from: c */
    public String f686c;

    /* JADX INFO: renamed from: d */
    public String f687d;

    /* JADX INFO: renamed from: e */
    public int f688e;

    /* JADX INFO: renamed from: f */
    public int f689f = 0;

    public /* synthetic */ C0311x(Context context, int i3) {
        this.f684a = i3;
        this.f685b = context;
    }

    /* JADX INFO: renamed from: b */
    public static String m763b(C1825g c1825g) {
        c1825g.m3742a();
        C1826h c1826h = c1825g.f5094c;
        String str = c1826h.f5106e;
        if (str != null) {
            return str;
        }
        c1825g.m3742a();
        String str2 = c1826h.f5103b;
        if (!str2.startsWith("1:")) {
            return str2;
        }
        String[] strArrSplit = str2.split(":");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            return null;
        }
        return str3;
    }

    /* JADX INFO: renamed from: c */
    public static String m764c(C1825g c1825g) {
        c1825g.m3742a();
        C1826h c1826h = c1825g.f5094c;
        String str = c1826h.f5106e;
        if (str != null) {
            return str;
        }
        c1825g.m3742a();
        String str2 = c1826h.f5103b;
        if (!str2.startsWith("1:")) {
            return str2;
        }
        String[] strArrSplit = str2.split(":");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            return null;
        }
        return str3;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized String m765a() {
        int i3 = this.f684a;
        synchronized (this) {
            switch (i3) {
                case 0:
                    try {
                        if (this.f686c == null) {
                            m768f();
                        }
                        return this.f686c;
                    } finally {
                    }
                default:
                    try {
                        if (this.f686c == null) {
                            m768f();
                        }
                        return this.f686c;
                    } finally {
                    }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0040, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0041, code lost:
    
        android.util.Log.w("FirebaseMessaging", "Failed to find package " + r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0011, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0012, code lost:
    
        r3 = java.lang.String.valueOf(r3);
        r1 = new java.lang.StringBuilder(r3.length() + 23);
        r1.append("Failed to find package ");
        r1.append(r3);
        android.util.Log.w("FirebaseInstanceId", r1.toString());
     */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.content.pm.PackageInfo m766d(java.lang.String r3) {
        /*
            r2 = this;
            int r0 = r2.f684a
            switch(r0) {
                case 0: goto L34;
                default: goto L5;
            }
        L5:
            android.content.Context r0 = r2.f685b     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L11
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L11
            r1 = 0
            android.content.pm.PackageInfo r3 = r0.getPackageInfo(r3, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L11
            goto L33
        L11:
            r3 = move-exception
            java.lang.String r3 = java.lang.String.valueOf(r3)
            int r0 = r3.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = r0 + 23
            r1.<init>(r0)
            java.lang.String r0 = "Failed to find package "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = "FirebaseInstanceId"
            java.lang.String r0 = r1.toString()
            android.util.Log.w(r3, r0)
            r3 = 0
        L33:
            return r3
        L34:
            android.content.Context r0 = r2.f685b     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L40
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L40
            r1 = 0
            android.content.pm.PackageInfo r3 = r0.getPackageInfo(r3, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L40
            goto L55
        L40:
            r3 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Failed to find package "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "FirebaseMessaging"
            android.util.Log.w(r0, r3)
            r3 = 0
        L55:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p033I1.C0311x.m766d(java.lang.String):android.content.pm.PackageInfo");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004a A[Catch: all -> 0x0025, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:8:0x000a, B:10:0x001b, B:15:0x0027, B:17:0x002d, B:19:0x003f, B:21:0x0045, B:24:0x004a, B:26:0x005d, B:28:0x0063, B:31:0x0068, B:33:0x0075, B:35:0x007a, B:34:0x0078), top: B:43:0x0001 }] */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m767e() {
        /*
            r5 = this;
            monitor-enter(r5)
            int r0 = r5.f689f     // Catch: java.lang.Throwable -> L25
            r1 = 1
            r2 = 0
            if (r0 == 0) goto La
            monitor-exit(r5)
            goto L7d
        La:
            android.content.Context r0 = r5.f685b     // Catch: java.lang.Throwable -> L25
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch: java.lang.Throwable -> L25
            java.lang.String r3 = "com.google.android.c2dm.permission.SEND"
            java.lang.String r4 = "com.google.android.gms"
            int r3 = r0.checkPermission(r3, r4)     // Catch: java.lang.Throwable -> L25
            r4 = -1
            if (r3 != r4) goto L27
            java.lang.String r0 = "FirebaseMessaging"
            java.lang.String r3 = "Google Play services missing or without correct permission."
            android.util.Log.e(r0, r3)     // Catch: java.lang.Throwable -> L25
            monitor-exit(r5)
            r0 = r2
            goto L7d
        L25:
            r0 = move-exception
            goto L82
        L27:
            boolean r3 = p039K0.AbstractC0443b.m912b()     // Catch: java.lang.Throwable -> L25
            if (r3 != 0) goto L4a
            android.content.Intent r3 = new android.content.Intent     // Catch: java.lang.Throwable -> L25
            java.lang.String r4 = "com.google.android.c2dm.intent.REGISTER"
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L25
            java.lang.String r4 = "com.google.android.gms"
            r3.setPackage(r4)     // Catch: java.lang.Throwable -> L25
            java.util.List r3 = r0.queryIntentServices(r3, r2)     // Catch: java.lang.Throwable -> L25
            if (r3 == 0) goto L4a
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L25
            if (r3 <= 0) goto L4a
            r5.f689f = r1     // Catch: java.lang.Throwable -> L25
            monitor-exit(r5)
            r0 = r1
            goto L7d
        L4a:
            android.content.Intent r3 = new android.content.Intent     // Catch: java.lang.Throwable -> L25
            java.lang.String r4 = "com.google.iid.TOKEN_REQUEST"
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L25
            java.lang.String r4 = "com.google.android.gms"
            r3.setPackage(r4)     // Catch: java.lang.Throwable -> L25
            java.util.List r0 = r0.queryBroadcastReceivers(r3, r2)     // Catch: java.lang.Throwable -> L25
            r3 = 2
            if (r0 == 0) goto L68
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L25
            if (r0 <= 0) goto L68
            r5.f689f = r3     // Catch: java.lang.Throwable -> L25
            monitor-exit(r5)
            r0 = r3
            goto L7d
        L68:
            java.lang.String r0 = "FirebaseMessaging"
            java.lang.String r4 = "Failed to resolve IID implementation package, falling back"
            android.util.Log.w(r0, r4)     // Catch: java.lang.Throwable -> L25
            boolean r0 = p039K0.AbstractC0443b.m912b()     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L78
            r5.f689f = r3     // Catch: java.lang.Throwable -> L25
            goto L7a
        L78:
            r5.f689f = r1     // Catch: java.lang.Throwable -> L25
        L7a:
            int r0 = r5.f689f     // Catch: java.lang.Throwable -> L25
            monitor-exit(r5)
        L7d:
            if (r0 == 0) goto L80
            goto L81
        L80:
            r1 = r2
        L81:
            return r1
        L82:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L25
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p033I1.C0311x.m767e():boolean");
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m768f() {
        int i3 = this.f684a;
        synchronized (this) {
            switch (i3) {
                case 0:
                    PackageInfo packageInfoM766d = m766d(this.f685b.getPackageName());
                    if (packageInfoM766d != null) {
                        this.f686c = Integer.toString(packageInfoM766d.versionCode);
                        this.f687d = packageInfoM766d.versionName;
                        break;
                    }
                    return;
                default:
                    PackageInfo packageInfoM766d2 = m766d(this.f685b.getPackageName());
                    if (packageInfoM766d2 != null) {
                        this.f686c = Integer.toString(packageInfoM766d2.versionCode);
                        this.f687d = packageInfoM766d2.versionName;
                        break;
                    }
                    return;
            }
        }
    }
}
