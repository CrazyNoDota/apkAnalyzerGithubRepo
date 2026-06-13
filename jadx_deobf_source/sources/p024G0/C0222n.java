package p024G0;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p013D0.C0139j;

/* JADX INFO: renamed from: G0.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0222n implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f428a;

    public C0222n(IBinder iBinder) {
        this.f428a = iBinder;
    }

    /* JADX INFO: renamed from: a */
    public final void m630a(BinderC0225q binderC0225q, C0211c c0211c) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder(binderC0225q);
            parcelObtain.writeInt(1);
            C0139j.m495a(c0211c, parcelObtain, 0);
            this.f428a.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f428a;
    }
}
