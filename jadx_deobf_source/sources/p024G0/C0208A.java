package p024G0;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p061Q0.AbstractC0621a;

/* JADX INFO: renamed from: G0.A */
/* JADX INFO: loaded from: classes.dex */
public final class C0208A implements InterfaceC0212d, IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f372a;

    public C0208A(IBinder iBinder) {
        this.f372a = iBinder;
    }

    /* JADX INFO: renamed from: a */
    public final Account m610a() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IAccountAccessor");
        parcelObtain = Parcel.obtain();
        try {
            this.f372a.transact(2, parcelObtain, parcelObtain, 0);
            parcelObtain.readException();
            parcelObtain.recycle();
            return (Account) AbstractC0621a.m1175a(parcelObtain, Account.CREATOR);
        } catch (RuntimeException e) {
            throw e;
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f372a;
    }
}
