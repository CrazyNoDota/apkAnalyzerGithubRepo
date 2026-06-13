package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.Parcel;
import p136m0.BinderC1813u;
import p136m0.BinderC1814v;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1136b extends AbstractC1148e implements InterfaceC1144d {
    /* JADX INFO: renamed from: d */
    public final int m2418d(int i3, String str, String str2, Bundle bundle) {
        Parcel parcelM2455a = m2455a();
        parcelM2455a.writeInt(i3);
        parcelM2455a.writeString(str);
        parcelM2455a.writeString(str2);
        int i4 = AbstractC1152f.f3144a;
        parcelM2455a.writeInt(1);
        bundle.writeToParcel(parcelM2455a, 0);
        Parcel parcelM2456b = m2456b(parcelM2455a, 10);
        int i5 = parcelM2456b.readInt();
        parcelM2456b.recycle();
        return i5;
    }

    /* JADX INFO: renamed from: e */
    public final Bundle m2419e(String str, String str2, Bundle bundle) {
        Parcel parcelM2455a = m2455a();
        parcelM2455a.writeInt(9);
        parcelM2455a.writeString(str);
        parcelM2455a.writeString(str2);
        int i3 = AbstractC1152f.f3144a;
        parcelM2455a.writeInt(1);
        bundle.writeToParcel(parcelM2455a, 0);
        Parcel parcelM2456b = m2456b(parcelM2455a, 902);
        Bundle bundle2 = (Bundle) AbstractC1152f.m2459a(parcelM2456b, Bundle.CREATOR);
        parcelM2456b.recycle();
        return bundle2;
    }

    /* JADX INFO: renamed from: f */
    public final Bundle m2420f(String str, String str2, Bundle bundle) {
        Parcel parcelM2455a = m2455a();
        parcelM2455a.writeInt(9);
        parcelM2455a.writeString(str);
        parcelM2455a.writeString(str2);
        int i3 = AbstractC1152f.f3144a;
        parcelM2455a.writeInt(1);
        bundle.writeToParcel(parcelM2455a, 0);
        Parcel parcelM2456b = m2456b(parcelM2455a, 12);
        Bundle bundle2 = (Bundle) AbstractC1152f.m2459a(parcelM2456b, Bundle.CREATOR);
        parcelM2456b.recycle();
        return bundle2;
    }

    /* JADX INFO: renamed from: g */
    public final Bundle m2421g(String str, String str2, String str3) {
        Parcel parcelM2455a = m2455a();
        parcelM2455a.writeInt(3);
        parcelM2455a.writeString(str);
        parcelM2455a.writeString(str2);
        parcelM2455a.writeString(str3);
        parcelM2455a.writeString(null);
        Parcel parcelM2456b = m2456b(parcelM2455a, 3);
        Bundle bundle = (Bundle) AbstractC1152f.m2459a(parcelM2456b, Bundle.CREATOR);
        parcelM2456b.recycle();
        return bundle;
    }

    /* JADX INFO: renamed from: h */
    public final Bundle m2422h(int i3, String str, String str2, String str3, Bundle bundle) {
        Parcel parcelM2455a = m2455a();
        parcelM2455a.writeInt(i3);
        parcelM2455a.writeString(str);
        parcelM2455a.writeString(str2);
        parcelM2455a.writeString(str3);
        parcelM2455a.writeString(null);
        int i4 = AbstractC1152f.f3144a;
        parcelM2455a.writeInt(1);
        bundle.writeToParcel(parcelM2455a, 0);
        Parcel parcelM2456b = m2456b(parcelM2455a, 8);
        Bundle bundle2 = (Bundle) AbstractC1152f.m2459a(parcelM2456b, Bundle.CREATOR);
        parcelM2456b.recycle();
        return bundle2;
    }

    /* JADX INFO: renamed from: i */
    public final Bundle m2423i(String str, String str2, String str3, Bundle bundle) {
        Parcel parcelM2455a = m2455a();
        parcelM2455a.writeInt(6);
        parcelM2455a.writeString(str);
        parcelM2455a.writeString(str2);
        parcelM2455a.writeString(str3);
        int i3 = AbstractC1152f.f3144a;
        parcelM2455a.writeInt(1);
        bundle.writeToParcel(parcelM2455a, 0);
        Parcel parcelM2456b = m2456b(parcelM2455a, 9);
        Bundle bundle2 = (Bundle) AbstractC1152f.m2459a(parcelM2456b, Bundle.CREATOR);
        parcelM2456b.recycle();
        return bundle2;
    }

    /* JADX INFO: renamed from: j */
    public final Bundle m2424j(String str, String str2, String str3) {
        Parcel parcelM2455a = m2455a();
        parcelM2455a.writeInt(3);
        parcelM2455a.writeString(str);
        parcelM2455a.writeString(str2);
        parcelM2455a.writeString(str3);
        Parcel parcelM2456b = m2456b(parcelM2455a, 4);
        Bundle bundle = (Bundle) AbstractC1152f.m2459a(parcelM2456b, Bundle.CREATOR);
        parcelM2456b.recycle();
        return bundle;
    }

    /* JADX INFO: renamed from: k */
    public final Bundle m2425k(int i3, String str, String str2, String str3, Bundle bundle) {
        Parcel parcelM2455a = m2455a();
        parcelM2455a.writeInt(i3);
        parcelM2455a.writeString(str);
        parcelM2455a.writeString(str2);
        parcelM2455a.writeString(str3);
        int i4 = AbstractC1152f.f3144a;
        parcelM2455a.writeInt(1);
        bundle.writeToParcel(parcelM2455a, 0);
        Parcel parcelM2456b = m2456b(parcelM2455a, 11);
        Bundle bundle2 = (Bundle) AbstractC1152f.m2459a(parcelM2456b, Bundle.CREATOR);
        parcelM2456b.recycle();
        return bundle2;
    }

    /* JADX INFO: renamed from: l */
    public final Bundle m2426l(int i3, String str, String str2, Bundle bundle, Bundle bundle2) {
        Parcel parcelM2455a = m2455a();
        parcelM2455a.writeInt(i3);
        parcelM2455a.writeString(str);
        parcelM2455a.writeString(str2);
        int i4 = AbstractC1152f.f3144a;
        parcelM2455a.writeInt(1);
        bundle.writeToParcel(parcelM2455a, 0);
        parcelM2455a.writeInt(1);
        bundle2.writeToParcel(parcelM2455a, 0);
        Parcel parcelM2456b = m2456b(parcelM2455a, 901);
        Bundle bundle3 = (Bundle) AbstractC1152f.m2459a(parcelM2456b, Bundle.CREATOR);
        parcelM2456b.recycle();
        return bundle3;
    }

    /* JADX INFO: renamed from: m */
    public final void m2427m(String str, Bundle bundle, BinderC1813u binderC1813u) {
        Parcel parcelM2455a = m2455a();
        parcelM2455a.writeInt(21);
        parcelM2455a.writeString(str);
        int i3 = AbstractC1152f.f3144a;
        parcelM2455a.writeInt(1);
        bundle.writeToParcel(parcelM2455a, 0);
        parcelM2455a.writeStrongBinder(binderC1813u);
        m2457c(parcelM2455a, 1501);
    }

    /* JADX INFO: renamed from: n */
    public final void m2428n(String str, Bundle bundle, BinderC1814v binderC1814v) {
        Parcel parcelM2455a = m2455a();
        parcelM2455a.writeInt(21);
        parcelM2455a.writeString(str);
        int i3 = AbstractC1152f.f3144a;
        parcelM2455a.writeInt(1);
        bundle.writeToParcel(parcelM2455a, 0);
        parcelM2455a.writeStrongBinder(binderC1814v);
        m2457c(parcelM2455a, 1601);
    }

    /* JADX INFO: renamed from: o */
    public final void m2429o(String str, Bundle bundle, BinderC1813u binderC1813u) {
        Parcel parcelM2455a = m2455a();
        parcelM2455a.writeInt(18);
        parcelM2455a.writeString(str);
        int i3 = AbstractC1152f.f3144a;
        parcelM2455a.writeInt(1);
        bundle.writeToParcel(parcelM2455a, 0);
        parcelM2455a.writeStrongBinder(binderC1813u);
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f3133a.transact(1301, parcelM2455a, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcelM2455a.recycle();
            parcelObtain.recycle();
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m2430p(String str, Bundle bundle, BinderC1813u binderC1813u) {
        Parcel parcelM2455a = m2455a();
        parcelM2455a.writeInt(21);
        parcelM2455a.writeString(str);
        int i3 = AbstractC1152f.f3144a;
        parcelM2455a.writeInt(1);
        bundle.writeToParcel(parcelM2455a, 0);
        parcelM2455a.writeStrongBinder(binderC1813u);
        m2457c(parcelM2455a, 1401);
    }
}
