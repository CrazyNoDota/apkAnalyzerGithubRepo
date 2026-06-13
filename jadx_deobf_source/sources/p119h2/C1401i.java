package p119h2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;

/* JADX INFO: renamed from: h2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1401i extends AbstractC1407o {

    /* JADX INFO: renamed from: d */
    public final Context f3694d;

    /* JADX INFO: renamed from: e */
    public final PowerManager.WakeLock f3695e;

    /* JADX INFO: renamed from: f */
    public final PowerManager.WakeLock f3696f;

    /* JADX INFO: renamed from: g */
    public boolean f3697g;

    /* JADX INFO: renamed from: h */
    public boolean f3698h;

    public C1401i(Context context, ComponentName componentName) {
        super(componentName);
        this.f3694d = context.getApplicationContext();
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
        this.f3695e = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
        PowerManager.WakeLock wakeLockNewWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
        this.f3696f = wakeLockNewWakeLock2;
        wakeLockNewWakeLock2.setReferenceCounted(false);
    }

    @Override // p119h2.AbstractC1407o
    /* JADX INFO: renamed from: a */
    public final void mo3056a(Intent intent) {
        Intent intent2 = new Intent(intent);
        intent2.setComponent(this.f3709a);
        if (this.f3694d.startService(intent2) != null) {
            synchronized (this) {
                try {
                    if (!this.f3697g) {
                        this.f3697g = true;
                        if (!this.f3698h) {
                            this.f3695e.acquire(60000L);
                        }
                    }
                } finally {
                }
            }
        }
    }

    @Override // p119h2.AbstractC1407o
    /* JADX INFO: renamed from: c */
    public final void mo3057c() {
        synchronized (this) {
            try {
                if (this.f3698h) {
                    if (this.f3697g) {
                        this.f3695e.acquire(60000L);
                    }
                    this.f3698h = false;
                    this.f3696f.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p119h2.AbstractC1407o
    /* JADX INFO: renamed from: d */
    public final void mo3058d() {
        synchronized (this) {
            try {
                if (!this.f3698h) {
                    this.f3698h = true;
                    this.f3696f.acquire(600000L);
                    this.f3695e.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p119h2.AbstractC1407o
    /* JADX INFO: renamed from: e */
    public final void mo3059e() {
        synchronized (this) {
            this.f3697g = false;
        }
    }
}
