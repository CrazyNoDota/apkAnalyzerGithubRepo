package p032I0;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: I0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0265a implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f512a;

    /* JADX INFO: renamed from: b */
    public final String f513b;

    public C0265a(IBinder iBinder, String str) {
        this.f512a = iBinder;
        this.f513b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f512a;
    }
}
