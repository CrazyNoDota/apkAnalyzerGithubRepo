package androidx.versionedparcelable;

import D0.j;
import Z.b;
import Z.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new j(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f2691a;

    public ParcelImpl(Parcel parcel) {
        this.f2691a = new b(parcel).g();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        new b(parcel).i(this.f2691a);
    }
}
