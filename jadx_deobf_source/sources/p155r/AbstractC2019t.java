package p155r;

import android.app.Notification;
import android.content.LocusId;

/* JADX INFO: renamed from: r.t */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2019t {
    /* JADX INFO: renamed from: a */
    public static Notification.Builder m3883a(Notification.Builder builder, boolean z3) {
        return builder.setAllowSystemGeneratedContextualActions(z3);
    }

    /* JADX INFO: renamed from: b */
    public static Notification.Builder m3884b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
        return builder.setBubbleMetadata(bubbleMetadata);
    }

    /* JADX INFO: renamed from: c */
    public static Notification.Action.Builder m3885c(Notification.Action.Builder builder, boolean z3) {
        return builder.setContextual(z3);
    }

    /* JADX INFO: renamed from: d */
    public static Notification.Builder m3886d(Notification.Builder builder, Object obj) {
        return builder.setLocusId((LocusId) obj);
    }
}
