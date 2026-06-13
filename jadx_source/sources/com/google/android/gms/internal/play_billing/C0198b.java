package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0198b extends AbstractC0207e implements InterfaceC0204d {
    public final int d(int i3, String str, String str2, Bundle bundle) {
        Parcel parcelA = a();
        parcelA.writeInt(i3);
        parcelA.writeString(str);
        parcelA.writeString(str2);
        int i4 = AbstractC0210f.f3003a;
        parcelA.writeInt(1);
        bundle.writeToParcel(parcelA, 0);
        Parcel parcelB = b(parcelA, 10);
        int i5 = parcelB.readInt();
        parcelB.recycle();
        return i5;
    }

    public final Bundle e(String str, String str2, Bundle bundle) {
        Parcel parcelA = a();
        parcelA.writeInt(9);
        parcelA.writeString(str);
        parcelA.writeString(str2);
        int i3 = AbstractC0210f.f3003a;
        parcelA.writeInt(1);
        bundle.writeToParcel(parcelA, 0);
        Parcel parcelB = b(parcelA, 902);
        Bundle bundle2 = (Bundle) AbstractC0210f.a(parcelB, Bundle.CREATOR);
        parcelB.recycle();
        return bundle2;
    }

    public final Bundle f(String str, String str2, Bundle bundle) {
        Parcel parcelA = a();
        parcelA.writeInt(9);
        parcelA.writeString(str);
        parcelA.writeString(str2);
        int i3 = AbstractC0210f.f3003a;
        parcelA.writeInt(1);
        bundle.writeToParcel(parcelA, 0);
        Parcel parcelB = b(parcelA, 12);
        Bundle bundle2 = (Bundle) AbstractC0210f.a(parcelB, Bundle.CREATOR);
        parcelB.recycle();
        return bundle2;
    }

    public final Bundle g(String str, String str2, String str3) {
        Parcel parcelA = a();
        parcelA.writeInt(3);
        parcelA.writeString(str);
        parcelA.writeString(str2);
        parcelA.writeString(str3);
        parcelA.writeString(null);
        Parcel parcelB = b(parcelA, 3);
        Bundle bundle = (Bundle) AbstractC0210f.a(parcelB, Bundle.CREATOR);
        parcelB.recycle();
        return bundle;
    }

    public final Bundle h(int i3, String str, String str2, String str3, Bundle bundle) {
        Parcel parcelA = a();
        parcelA.writeInt(i3);
        parcelA.writeString(str);
        parcelA.writeString(str2);
        parcelA.writeString(str3);
        parcelA.writeString(null);
        int i4 = AbstractC0210f.f3003a;
        parcelA.writeInt(1);
        bundle.writeToParcel(parcelA, 0);
        Parcel parcelB = b(parcelA, 8);
        Bundle bundle2 = (Bundle) AbstractC0210f.a(parcelB, Bundle.CREATOR);
        parcelB.recycle();
        return bundle2;
    }

    public final Bundle i(String str, String str2, String str3, Bundle bundle) {
        Parcel parcelA = a();
        parcelA.writeInt(6);
        parcelA.writeString(str);
        parcelA.writeString(str2);
        parcelA.writeString(str3);
        int i3 = AbstractC0210f.f3003a;
        parcelA.writeInt(1);
        bundle.writeToParcel(parcelA, 0);
        Parcel parcelB = b(parcelA, 9);
        Bundle bundle2 = (Bundle) AbstractC0210f.a(parcelB, Bundle.CREATOR);
        parcelB.recycle();
        return bundle2;
    }

    public final Bundle j(String str, String str2, String str3) {
        Parcel parcelA = a();
        parcelA.writeInt(3);
        parcelA.writeString(str);
        parcelA.writeString(str2);
        parcelA.writeString(str3);
        Parcel parcelB = b(parcelA, 4);
        Bundle bundle = (Bundle) AbstractC0210f.a(parcelB, Bundle.CREATOR);
        parcelB.recycle();
        return bundle;
    }

    public final Bundle k(int i3, String str, String str2, String str3, Bundle bundle) {
        Parcel parcelA = a();
        parcelA.writeInt(i3);
        parcelA.writeString(str);
        parcelA.writeString(str2);
        parcelA.writeString(str3);
        int i4 = AbstractC0210f.f3003a;
        parcelA.writeInt(1);
        bundle.writeToParcel(parcelA, 0);
        Parcel parcelB = b(parcelA, 11);
        Bundle bundle2 = (Bundle) AbstractC0210f.a(parcelB, Bundle.CREATOR);
        parcelB.recycle();
        return bundle2;
    }

    public final Bundle l(int i3, String str, String str2, Bundle bundle, Bundle bundle2) {
        Parcel parcelA = a();
        parcelA.writeInt(i3);
        parcelA.writeString(str);
        parcelA.writeString(str2);
        int i4 = AbstractC0210f.f3003a;
        parcelA.writeInt(1);
        bundle.writeToParcel(parcelA, 0);
        parcelA.writeInt(1);
        bundle2.writeToParcel(parcelA, 0);
        Parcel parcelB = b(parcelA, 901);
        Bundle bundle3 = (Bundle) AbstractC0210f.a(parcelB, Bundle.CREATOR);
        parcelB.recycle();
        return bundle3;
    }

    public final void m(String str, Bundle bundle, m0.u uVar) {
        Parcel parcelA = a();
        parcelA.writeInt(21);
        parcelA.writeString(str);
        int i3 = AbstractC0210f.f3003a;
        parcelA.writeInt(1);
        bundle.writeToParcel(parcelA, 0);
        parcelA.writeStrongBinder(uVar);
        c(parcelA, 1501);
    }

    public final void n(String str, Bundle bundle, m0.v vVar) {
        Parcel parcelA = a();
        parcelA.writeInt(21);
        parcelA.writeString(str);
        int i3 = AbstractC0210f.f3003a;
        parcelA.writeInt(1);
        bundle.writeToParcel(parcelA, 0);
        parcelA.writeStrongBinder(vVar);
        c(parcelA, 1601);
    }

    public final void o(String str, Bundle bundle, m0.u uVar) {
        Parcel parcelA = a();
        parcelA.writeInt(18);
        parcelA.writeString(str);
        int i3 = AbstractC0210f.f3003a;
        parcelA.writeInt(1);
        bundle.writeToParcel(parcelA, 0);
        parcelA.writeStrongBinder(uVar);
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f2992a.transact(1301, parcelA, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcelA.recycle();
            parcelObtain.recycle();
        }
    }

    public final void p(String str, Bundle bundle, m0.u uVar) {
        Parcel parcelA = a();
        parcelA.writeInt(21);
        parcelA.writeString(str);
        int i3 = AbstractC0210f.f3003a;
        parcelA.writeInt(1);
        bundle.writeToParcel(parcelA, 0);
        parcelA.writeStrongBinder(uVar);
        c(parcelA, 1401);
    }
}
