package I0;

import F0.k;
import G0.i;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class d extends com.google.android.gms.common.internal.a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final i f490y;

    public d(Context context, Looper looper, C0.d dVar, i iVar, k kVar, k kVar2) {
        super(context, looper, 270, dVar, kVar, kVar2);
        this.f490y = iVar;
    }

    @Override // E0.a
    public final int n() {
        return 203400000;
    }

    @Override // com.google.android.gms.common.internal.a
    public final IInterface o(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new a(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    @Override // com.google.android.gms.common.internal.a
    public final D0.c[] p() {
        return O0.c.f1333b;
    }

    @Override // com.google.android.gms.common.internal.a
    public final Bundle q() {
        this.f490y.getClass();
        return new Bundle();
    }

    @Override // com.google.android.gms.common.internal.a
    public final String r() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String s() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // com.google.android.gms.common.internal.a
    public final boolean t() {
        return true;
    }
}
