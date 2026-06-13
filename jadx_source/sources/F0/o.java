package F0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class o extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z1.g f301b;

    public o(z1.g gVar) {
        this.f301b = gVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            ((C0.c) this.f301b.f5613h).getClass();
            throw null;
        }
    }
}
