package T;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: T.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0114m implements Parcelable {
    public static final Parcelable.Creator<C0114m> CREATOR = new D0.j(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1778c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f1776a);
        parcel.writeInt(this.f1777b);
        parcel.writeInt(this.f1778c ? 1 : 0);
    }
}
