package com.google.android.gms.internal.play_billing;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0207e implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f2992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2993b;

    public AbstractC0207e(IBinder iBinder, String str) {
        this.f2992a = iBinder;
        this.f2993b = str;
    }

    public final Parcel a() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f2993b);
        return parcelObtain;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f2992a;
    }

    public final Parcel b(Parcel parcel, int i3) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f2992a.transact(i3, parcel, parcelObtain, 0);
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

    public final void c(Parcel parcel, int i3) {
        try {
            this.f2992a.transact(i3, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
