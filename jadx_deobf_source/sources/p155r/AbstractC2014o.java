package p155r;

import android.app.Notification;
import android.media.AudioAttributes;
import android.net.Uri;

/* JADX INFO: renamed from: r.o */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2014o {
    /* JADX INFO: renamed from: a */
    public static Notification.Builder m3860a(Notification.Builder builder, String str) {
        return builder.addPerson(str);
    }

    /* JADX INFO: renamed from: b */
    public static Notification.Builder m3861b(Notification.Builder builder, String str) {
        return builder.setCategory(str);
    }

    /* JADX INFO: renamed from: c */
    public static Notification.Builder m3862c(Notification.Builder builder, int i3) {
        return builder.setColor(i3);
    }

    /* JADX INFO: renamed from: d */
    public static Notification.Builder m3863d(Notification.Builder builder, Notification notification) {
        return builder.setPublicVersion(notification);
    }

    /* JADX INFO: renamed from: e */
    public static Notification.Builder m3864e(Notification.Builder builder, Uri uri, Object obj) {
        return builder.setSound(uri, (AudioAttributes) obj);
    }

    /* JADX INFO: renamed from: f */
    public static Notification.Builder m3865f(Notification.Builder builder, int i3) {
        return builder.setVisibility(i3);
    }
}
