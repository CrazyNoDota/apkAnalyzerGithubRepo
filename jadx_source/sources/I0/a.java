package I0;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public final class a implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f481b;

    public a(IBinder iBinder, String str) {
        this.f480a = iBinder;
        this.f481b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f480a;
    }
}
