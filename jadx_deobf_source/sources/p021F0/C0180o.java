package p021F0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import p009C0.RunnableC0097c;
import p183z1.C2186g;

/* JADX INFO: renamed from: F0.o */
/* JADX INFO: loaded from: classes.dex */
public final class C0180o extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public Context f322a;

    /* JADX INFO: renamed from: b */
    public final C2186g f323b;

    public C0180o(C2186g c2186g) {
        this.f323b = c2186g;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            ((RunnableC0097c) this.f323b.f5877h).getClass();
            throw null;
        }
    }
}
