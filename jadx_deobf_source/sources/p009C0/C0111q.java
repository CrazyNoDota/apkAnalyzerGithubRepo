package p009C0;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.lang.ref.WeakReference;
import p033I1.RunnableC0272D;
import p046M0.C0512b;
import p128k.C1693s;

/* JADX INFO: renamed from: C0.q */
/* JADX INFO: loaded from: classes.dex */
public final class C0111q {

    /* JADX INFO: renamed from: a */
    public int f157a;

    /* JADX INFO: renamed from: b */
    public int f158b;

    /* JADX INFO: renamed from: c */
    public final Object f159c;

    public C0111q(Context context) {
        this.f158b = 0;
        this.f159c = context;
    }

    /* JADX INFO: renamed from: a */
    public void m461a() {
        new Handler(Looper.getMainLooper()).post(new RunnableC0272D(10, this));
    }

    /* JADX INFO: renamed from: b */
    public void m462b(Typeface typeface) {
        int i3;
        WeakReference weakReference = (WeakReference) this.f159c;
        C1693s c1693s = (C1693s) weakReference.get();
        if (c1693s == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 28 && (i3 = this.f157a) != -1) {
            typeface = Typeface.create(typeface, i3, (this.f158b & 2) != 0);
        }
        c1693s.f4665a.post(new RunnableC0104j(weakReference, 11, typeface));
    }

    /* JADX INFO: renamed from: c */
    public synchronized int m463c() {
        PackageInfo packageInfo;
        if (this.f157a == 0) {
            try {
                packageInfo = ((Context) C0512b.m1049a((Context) this.f159c).f1015g).getPackageManager().getPackageInfo("com.google.android.gms", 0);
            } catch (PackageManager.NameNotFoundException e) {
                Log.w("Metadata", "Failed to find package ".concat(e.toString()));
                packageInfo = null;
            }
            if (packageInfo != null) {
                this.f157a = packageInfo.versionCode;
            }
        }
        return this.f157a;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0052 A[Catch: all -> 0x0030, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x0027, B:14:0x0032, B:16:0x0039, B:18:0x004b, B:26:0x006c, B:21:0x0052, B:23:0x0065, B:29:0x0070, B:33:0x007f), top: B:38:0x0001 }] */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized int m464d() {
        /*
            r5 = this;
            monitor-enter(r5)
            int r0 = r5.f158b     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L7
            monitor-exit(r5)
            return r0
        L7:
            java.lang.Object r0 = r5.f159c     // Catch: java.lang.Throwable -> L30
            android.content.Context r0 = (android.content.Context) r0     // Catch: java.lang.Throwable -> L30
            android.content.pm.PackageManager r1 = r0.getPackageManager()     // Catch: java.lang.Throwable -> L30
            K1.c r0 = p046M0.C0512b.m1049a(r0)     // Catch: java.lang.Throwable -> L30
            java.lang.String r2 = "com.google.android.c2dm.permission.SEND"
            java.lang.String r3 = "com.google.android.gms"
            java.lang.Object r0 = r0.f1015g     // Catch: java.lang.Throwable -> L30
            android.content.Context r0 = (android.content.Context) r0     // Catch: java.lang.Throwable -> L30
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch: java.lang.Throwable -> L30
            int r0 = r0.checkPermission(r2, r3)     // Catch: java.lang.Throwable -> L30
            r2 = -1
            r3 = 0
            if (r0 != r2) goto L32
            java.lang.String r0 = "Metadata"
            java.lang.String r1 = "Google Play services missing or without correct permission."
            android.util.Log.e(r0, r1)     // Catch: java.lang.Throwable -> L30
            monitor-exit(r5)
            return r3
        L30:
            r0 = move-exception
            goto L83
        L32:
            boolean r0 = p039K0.AbstractC0443b.m912b()     // Catch: java.lang.Throwable -> L30
            r2 = 1
            if (r0 != 0) goto L52
            android.content.Intent r0 = new android.content.Intent     // Catch: java.lang.Throwable -> L30
            java.lang.String r4 = "com.google.android.c2dm.intent.REGISTER"
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L30
            java.lang.String r4 = "com.google.android.gms"
            r0.setPackage(r4)     // Catch: java.lang.Throwable -> L30
            java.util.List r0 = r1.queryIntentServices(r0, r3)     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L52
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L30
            if (r0 != 0) goto L52
            goto L6c
        L52:
            android.content.Intent r0 = new android.content.Intent     // Catch: java.lang.Throwable -> L30
            java.lang.String r4 = "com.google.iid.TOKEN_REQUEST"
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L30
            java.lang.String r4 = "com.google.android.gms"
            r0.setPackage(r4)     // Catch: java.lang.Throwable -> L30
            java.util.List r0 = r1.queryBroadcastReceivers(r0, r3)     // Catch: java.lang.Throwable -> L30
            r1 = 2
            if (r0 == 0) goto L70
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L30
            if (r0 != 0) goto L70
            r2 = r1
        L6c:
            r5.f158b = r2     // Catch: java.lang.Throwable -> L30
            monitor-exit(r5)
            return r2
        L70:
            java.lang.String r0 = "Metadata"
            java.lang.String r3 = "Failed to resolve IID implementation package, falling back"
            android.util.Log.w(r0, r3)     // Catch: java.lang.Throwable -> L30
            boolean r0 = p039K0.AbstractC0443b.m912b()     // Catch: java.lang.Throwable -> L30
            if (r2 == r0) goto L7e
            goto L7f
        L7e:
            r2 = r1
        L7f:
            r5.f158b = r2     // Catch: java.lang.Throwable -> L30
            monitor-exit(r5)
            return r2
        L83:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L30
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p009C0.C0111q.m464d():int");
    }

    public C0111q(C1693s c1693s, int i3, int i4) {
        this.f159c = new WeakReference(c1693s);
        this.f157a = i3;
        this.f158b = i4;
    }
}
