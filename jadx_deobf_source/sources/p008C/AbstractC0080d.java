package p008C;

import android.app.NotificationChannel;
import android.app.job.JobWorkItem;
import android.content.Intent;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import java.util.Locale;

/* JADX INFO: renamed from: C.d */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0080d {
    /* JADX INFO: renamed from: A */
    public static /* bridge */ /* synthetic */ boolean m316A(Drawable drawable) {
        return drawable instanceof AdaptiveIconDrawable;
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ NotificationChannel m319D(String str) {
        return new NotificationChannel("fcm_fallback_notification_channel", str, 3);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ NotificationChannel m324e(String str) {
        return new NotificationChannel("com.google.android.gms.availability", str, 4);
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ JobWorkItem m326g(Intent intent) {
        return new JobWorkItem(intent);
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ Locale.LanguageRange m336q(String str) {
        return new Locale.LanguageRange(str);
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ void m338s() {
    }
}
