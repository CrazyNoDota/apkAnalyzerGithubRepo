package p071T;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p013D0.C0139j;

/* JADX INFO: renamed from: T.K */
/* JADX INFO: loaded from: classes.dex */
public final class C0730K implements Parcelable {
    public static final Parcelable.Creator<C0730K> CREATOR = new C0139j(14);

    /* JADX INFO: renamed from: a */
    public int f1780a;

    /* JADX INFO: renamed from: b */
    public int f1781b;

    /* JADX INFO: renamed from: c */
    public int f1782c;

    /* JADX INFO: renamed from: d */
    public int[] f1783d;

    /* JADX INFO: renamed from: e */
    public int f1784e;

    /* JADX INFO: renamed from: f */
    public int[] f1785f;

    /* JADX INFO: renamed from: g */
    public ArrayList f1786g;

    /* JADX INFO: renamed from: h */
    public boolean f1787h;

    /* JADX INFO: renamed from: i */
    public boolean f1788i;

    /* JADX INFO: renamed from: j */
    public boolean f1789j;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f1780a);
        parcel.writeInt(this.f1781b);
        parcel.writeInt(this.f1782c);
        if (this.f1782c > 0) {
            parcel.writeIntArray(this.f1783d);
        }
        parcel.writeInt(this.f1784e);
        if (this.f1784e > 0) {
            parcel.writeIntArray(this.f1785f);
        }
        parcel.writeInt(this.f1787h ? 1 : 0);
        parcel.writeInt(this.f1788i ? 1 : 0);
        parcel.writeInt(this.f1789j ? 1 : 0);
        parcel.writeList(this.f1786g);
    }
}
