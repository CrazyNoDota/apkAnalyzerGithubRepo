package h2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;

/* JADX INFO: renamed from: h2.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0352i extends o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f3539d;
    public final PowerManager.WakeLock e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final PowerManager.WakeLock f3540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3542h;

    public C0352i(Context context, ComponentName componentName) {
        super(componentName);
        this.f3539d = context.getApplicationContext();
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
        this.e = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
        PowerManager.WakeLock wakeLockNewWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
        this.f3540f = wakeLockNewWakeLock2;
        wakeLockNewWakeLock2.setReferenceCounted(false);
    }

    @Override // h2.o
    public final void a(Intent intent) {
        Intent intent2 = new Intent(intent);
        intent2.setComponent(this.f3552a);
        if (this.f3539d.startService(intent2) != null) {
            synchronized (this) {
                try {
                    if (!this.f3541g) {
                        this.f3541g = true;
                        if (!this.f3542h) {
                            this.e.acquire(60000L);
                        }
                    }
                } finally {
                }
            }
        }
    }

    @Override // h2.o
    public final void c() {
        synchronized (this) {
            try {
                if (this.f3542h) {
                    if (this.f3541g) {
                        this.e.acquire(60000L);
                    }
                    this.f3542h = false;
                    this.f3540f.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // h2.o
    public final void d() {
        synchronized (this) {
            try {
                if (!this.f3542h) {
                    this.f3542h = true;
                    this.f3540f.acquire(600000L);
                    this.e.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // h2.o
    public final void e() {
        synchronized (this) {
            this.f3541g = false;
        }
    }
}
