package G0;

import a.AbstractC0119a;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class g extends H0.a {
    public static final Parcelable.Creator<g> CREATOR = new D0.j(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f384d;
    public final int e;

    public g(int i3, boolean z3, boolean z4, int i4, int i5) {
        this.f381a = i3;
        this.f382b = z3;
        this.f383c = z4;
        this.f384d = i4;
        this.e = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iG0 = AbstractC0119a.G0(parcel, 20293);
        AbstractC0119a.J0(parcel, 1, 4);
        parcel.writeInt(this.f381a);
        AbstractC0119a.J0(parcel, 2, 4);
        parcel.writeInt(this.f382b ? 1 : 0);
        AbstractC0119a.J0(parcel, 3, 4);
        parcel.writeInt(this.f383c ? 1 : 0);
        AbstractC0119a.J0(parcel, 4, 4);
        parcel.writeInt(this.f384d);
        AbstractC0119a.J0(parcel, 5, 4);
        parcel.writeInt(this.e);
        AbstractC0119a.I0(parcel, iG0);
    }
}
