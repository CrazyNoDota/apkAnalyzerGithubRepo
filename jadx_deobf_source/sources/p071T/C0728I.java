package p071T;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p013D0.C0139j;

/* JADX INFO: renamed from: T.I */
/* JADX INFO: loaded from: classes.dex */
public final class C0728I implements Parcelable {
    public static final Parcelable.Creator<C0728I> CREATOR = new C0139j(13);

    /* JADX INFO: renamed from: a */
    public int f1775a;

    /* JADX INFO: renamed from: b */
    public int f1776b;

    /* JADX INFO: renamed from: c */
    public int[] f1777c;

    /* JADX INFO: renamed from: d */
    public boolean f1778d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f1775a + ", mGapDir=" + this.f1776b + ", mHasUnwantedGapAfter=" + this.f1778d + ", mGapPerSpan=" + Arrays.toString(this.f1777c) + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f1775a);
        parcel.writeInt(this.f1776b);
        parcel.writeInt(this.f1778d ? 1 : 0);
        int[] iArr = this.f1777c;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.f1777c);
        }
    }
}
