package com.google.android.gms.internal.play_billing;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1148e implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f3133a;

    /* JADX INFO: renamed from: b */
    public final String f3134b;

    public AbstractC1148e(IBinder iBinder, String str) {
        this.f3133a = iBinder;
        this.f3134b = str;
    }

    /* JADX INFO: renamed from: a */
    public final Parcel m2455a() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f3134b);
        return parcelObtain;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3133a;
    }

    /* JADX INFO: renamed from: b */
    public final Parcel m2456b(Parcel parcel, int i3) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f3133a.transact(i3, parcel, parcelObtain, 0);
                parcelObtain.readException();
                return parcelObtain;
            } catch (RuntimeException e) {
                parcelObtain.recycle();
                throw e;
            }
        } finally {
            parcel.recycle();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m2457c(Parcel parcel, int i3) {
        try {
            this.f3133a.transact(i3, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
