package r;

import I1.C;
import android.app.Notification;

/* JADX INFO: renamed from: r.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0662k extends P.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CharSequence f5300b;

    @Override // P.b
    public final void a(C c3) {
        new Notification.BigTextStyle((Notification.Builder) c3.f513g).setBigContentTitle(null).bigText(this.f5300b);
    }

    @Override // P.b
    public final String d() {
        return "androidx.core.app.NotificationCompat$BigTextStyle";
    }
}
