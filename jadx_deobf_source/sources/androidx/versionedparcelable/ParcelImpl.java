package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import p013D0.C0139j;
import p089Z.C0865b;
import p089Z.InterfaceC0866c;

/* JADX INFO: loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new C0139j(15);

    /* JADX INFO: renamed from: a */
    public final InterfaceC0866c f2822a;

    public ParcelImpl(Parcel parcel) {
        this.f2822a = new C0865b(parcel).m1564g();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        new C0865b(parcel).m1566i(this.f2822a);
    }
}
