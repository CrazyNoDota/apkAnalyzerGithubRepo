package p071T;

import android.os.Parcel;
import android.os.Parcelable;
import p013D0.C0139j;

/* JADX INFO: renamed from: T.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0747m implements Parcelable {
    public static final Parcelable.Creator<C0747m> CREATOR = new C0139j(12);

    /* JADX INFO: renamed from: a */
    public int f1861a;

    /* JADX INFO: renamed from: b */
    public int f1862b;

    /* JADX INFO: renamed from: c */
    public boolean f1863c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f1861a);
        parcel.writeInt(this.f1862b);
        parcel.writeInt(this.f1863c ? 1 : 0);
    }
}
