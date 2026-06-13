package p155r;

import android.app.Notification;
import android.widget.RemoteViews;

/* JADX INFO: renamed from: r.q */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2016q {
    /* JADX INFO: renamed from: a */
    public static Notification.Action.Builder m3869a(Notification.Action.Builder builder, boolean z3) {
        return builder.setAllowGeneratedReplies(z3);
    }

    /* JADX INFO: renamed from: b */
    public static Notification.Builder m3870b(Notification.Builder builder, RemoteViews remoteViews) {
        return builder.setCustomBigContentView(remoteViews);
    }

    /* JADX INFO: renamed from: c */
    public static Notification.Builder m3871c(Notification.Builder builder, RemoteViews remoteViews) {
        return builder.setCustomContentView(remoteViews);
    }

    /* JADX INFO: renamed from: d */
    public static Notification.Builder m3872d(Notification.Builder builder, RemoteViews remoteViews) {
        return builder.setCustomHeadsUpContentView(remoteViews);
    }

    /* JADX INFO: renamed from: e */
    public static Notification.Builder m3873e(Notification.Builder builder, CharSequence[] charSequenceArr) {
        return builder.setRemoteInputHistory(charSequenceArr);
    }
}
