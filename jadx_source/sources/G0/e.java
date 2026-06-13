package G0;

import a.AbstractC0119a;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class e extends H0.a {
    public static final Parcelable.Creator<e> CREATOR = new D0.j(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f372d;
    public final long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f373f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f374g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f375h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f376i;

    public e(int i3, int i4, int i5, long j3, long j4, String str, String str2, int i6, int i7) {
        this.f369a = i3;
        this.f370b = i4;
        this.f371c = i5;
        this.f372d = j3;
        this.e = j4;
        this.f373f = str;
        this.f374g = str2;
        this.f375h = i6;
        this.f376i = i7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iG0 = AbstractC0119a.G0(parcel, 20293);
        AbstractC0119a.J0(parcel, 1, 4);
        parcel.writeInt(this.f369a);
        AbstractC0119a.J0(parcel, 2, 4);
        parcel.writeInt(this.f370b);
        AbstractC0119a.J0(parcel, 3, 4);
        parcel.writeInt(this.f371c);
        AbstractC0119a.J0(parcel, 4, 8);
        parcel.writeLong(this.f372d);
        AbstractC0119a.J0(parcel, 5, 8);
        parcel.writeLong(this.e);
        AbstractC0119a.D0(parcel, 6, this.f373f);
        AbstractC0119a.D0(parcel, 7, this.f374g);
        AbstractC0119a.J0(parcel, 8, 4);
        parcel.writeInt(this.f375h);
        AbstractC0119a.J0(parcel, 9, 4);
        parcel.writeInt(this.f376i);
        AbstractC0119a.I0(parcel, iG0);
    }
}
