package p155r;

import android.app.Notification;
import p033I1.C0271C;
import p056P.AbstractC0602b;

/* JADX INFO: renamed from: r.k */
/* JADX INFO: loaded from: classes.dex */
public final class C2010k extends AbstractC0602b {

    /* JADX INFO: renamed from: b */
    public CharSequence f5548b;

    @Override // p056P.AbstractC0602b
    /* JADX INFO: renamed from: a */
    public final void mo1146a(C0271C c0271c) {
        new Notification.BigTextStyle((Notification.Builder) c0271c.f547g).setBigContentTitle(null).bigText(this.f5548b);
    }

    @Override // p056P.AbstractC0602b
    /* JADX INFO: renamed from: d */
    public final String mo1148d() {
        return "androidx.core.app.NotificationCompat$BigTextStyle";
    }
}
