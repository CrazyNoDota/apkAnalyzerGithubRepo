package p155r;

import android.app.Notification;
import android.content.Context;

/* JADX INFO: renamed from: r.r */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2017r {
    /* JADX INFO: renamed from: a */
    public static Notification.Builder m3874a(Context context, String str) {
        return new Notification.Builder(context, str);
    }

    /* JADX INFO: renamed from: b */
    public static Notification.Builder m3875b(Notification.Builder builder, int i3) {
        return builder.setBadgeIconType(i3);
    }

    /* JADX INFO: renamed from: c */
    public static Notification.Builder m3876c(Notification.Builder builder, boolean z3) {
        return builder.setColorized(z3);
    }

    /* JADX INFO: renamed from: d */
    public static Notification.Builder m3877d(Notification.Builder builder, int i3) {
        return builder.setGroupAlertBehavior(i3);
    }

    /* JADX INFO: renamed from: e */
    public static Notification.Builder m3878e(Notification.Builder builder, CharSequence charSequence) {
        return builder.setSettingsText(charSequence);
    }

    /* JADX INFO: renamed from: f */
    public static Notification.Builder m3879f(Notification.Builder builder, String str) {
        return builder.setShortcutId(str);
    }

    /* JADX INFO: renamed from: g */
    public static Notification.Builder m3880g(Notification.Builder builder, long j3) {
        return builder.setTimeoutAfter(j3);
    }
}
