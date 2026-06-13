package p013D0;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import p054O0.HandlerC0599e;

/* JADX INFO: renamed from: D0.i */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC0138i extends HandlerC0599e {

    /* JADX INFO: renamed from: a */
    public final Context f213a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0133d f214b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC0138i(C0133d c0133d, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), 0);
        this.f214b = c0133d;
        this.f213a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i3 = message.what;
        if (i3 != 1) {
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i3);
            return;
        }
        int i4 = AbstractC0134e.f207a;
        C0133d c0133d = this.f214b;
        Context context = this.f213a;
        int iM487b = c0133d.m487b(context, i4);
        int i5 = AbstractC0135f.f210c;
        if (iM487b == 1 || iM487b == 2 || iM487b == 3 || iM487b == 9) {
            Intent intentM486a = c0133d.m486a(iM487b, context, "n");
            c0133d.m484f(context, iM487b, intentM486a == null ? null : PendingIntent.getActivity(context, 0, intentM486a, 201326592));
        }
    }
}
