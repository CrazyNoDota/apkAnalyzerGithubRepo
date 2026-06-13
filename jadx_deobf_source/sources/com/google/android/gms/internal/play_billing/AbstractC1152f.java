package com.google.android.gms.internal.play_billing;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;
import p003A2.AbstractC0010h;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1152f {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f3144a = 0;

    static {
        AbstractC1152f.class.getClassLoader();
    }

    /* JADX INFO: renamed from: a */
    public static Parcelable m2459a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }

    /* JADX INFO: renamed from: b */
    public static void m2460b(Parcel parcel) {
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(AbstractC0010h.m15j("Parcel data not fully consumed, unread size: ", iDataAvail));
        }
    }
}
