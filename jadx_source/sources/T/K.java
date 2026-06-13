package T;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class K implements Parcelable {
    public static final Parcelable.Creator<K> CREATOR = new D0.j(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f1706d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f1707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f1708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1709h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1710i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1711j;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f1703a);
        parcel.writeInt(this.f1704b);
        parcel.writeInt(this.f1705c);
        if (this.f1705c > 0) {
            parcel.writeIntArray(this.f1706d);
        }
        parcel.writeInt(this.e);
        if (this.e > 0) {
            parcel.writeIntArray(this.f1707f);
        }
        parcel.writeInt(this.f1709h ? 1 : 0);
        parcel.writeInt(this.f1710i ? 1 : 0);
        parcel.writeInt(this.f1711j ? 1 : 0);
        parcel.writeList(this.f1708g);
    }
}
