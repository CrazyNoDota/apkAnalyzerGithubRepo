package p155r;

import android.app.Notification;

/* JADX INFO: renamed from: r.u */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2020u {
    /* JADX INFO: renamed from: a */
    public static Notification.Action.Builder m3887a(Notification.Action.Builder builder, boolean z3) {
        return builder.setAuthenticationRequired(z3);
    }

    /* JADX INFO: renamed from: b */
    public static Notification.Builder m3888b(Notification.Builder builder, int i3) {
        return builder.setForegroundServiceBehavior(i3);
    }
}
