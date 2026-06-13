package p032I0;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.internal.AbstractC1054a;
import p009C0.C0098d;
import p013D0.C0132c;
import p021F0.C0176k;
import p024G0.C0217i;
import p054O0.AbstractC0597c;

/* JADX INFO: renamed from: I0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0268d extends AbstractC1054a {

    /* JADX INFO: renamed from: y */
    public final C0217i f523y;

    public C0268d(Context context, Looper looper, C0098d c0098d, C0217i c0217i, C0176k c0176k, C0176k c0176k2) {
        super(context, looper, 270, c0098d, c0176k, c0176k2);
        this.f523y = c0217i;
    }

    @Override // p017E0.InterfaceC0150a
    /* JADX INFO: renamed from: n */
    public final int mo514n() {
        return 203400000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1054a
    /* JADX INFO: renamed from: o */
    public final IInterface mo676o(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof C0265a ? (C0265a) iInterfaceQueryLocalInterface : new C0265a(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    @Override // com.google.android.gms.common.internal.AbstractC1054a
    /* JADX INFO: renamed from: p */
    public final C0132c[] mo677p() {
        return AbstractC0597c.f1387b;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1054a
    /* JADX INFO: renamed from: q */
    public final Bundle mo678q() {
        this.f523y.getClass();
        return new Bundle();
    }

    @Override // com.google.android.gms.common.internal.AbstractC1054a
    /* JADX INFO: renamed from: r */
    public final String mo679r() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC1054a
    /* JADX INFO: renamed from: s */
    public final String mo680s() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC1054a
    /* JADX INFO: renamed from: t */
    public final boolean mo681t() {
        return true;
    }
}
