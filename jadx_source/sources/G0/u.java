package G0;

import a.AbstractC0119a;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class u extends H0.a {
    public static final Parcelable.Creator<u> CREATOR = new D0.j(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bundle f410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public D0.c[] f411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f413d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iG0 = AbstractC0119a.G0(parcel, 20293);
        AbstractC0119a.A0(parcel, 1, this.f410a);
        AbstractC0119a.E0(parcel, 2, this.f411b, i3);
        AbstractC0119a.J0(parcel, 3, 4);
        parcel.writeInt(this.f412c);
        AbstractC0119a.C0(parcel, 4, this.f413d, i3);
        AbstractC0119a.I0(parcel, iG0);
    }
}
