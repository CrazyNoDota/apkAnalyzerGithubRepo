package r;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NotificationManager f5320a;

    static {
        new HashSet();
    }

    public w(Context context) {
        this.f5320a = (NotificationManager) context.getSystemService("notification");
    }
}
