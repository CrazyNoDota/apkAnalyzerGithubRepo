package p155r;

import android.app.Notification;
import android.graphics.drawable.Icon;

/* JADX INFO: renamed from: r.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2008i {
    /* JADX INFO: renamed from: a */
    public static void m3838a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
        bigPictureStyle.bigPicture(icon);
    }

    /* JADX INFO: renamed from: b */
    public static void m3839b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
        bigPictureStyle.setContentDescription(charSequence);
    }

    /* JADX INFO: renamed from: c */
    public static void m3840c(Notification.BigPictureStyle bigPictureStyle, boolean z3) {
        bigPictureStyle.showBigPictureWhenCollapsed(z3);
    }
}
