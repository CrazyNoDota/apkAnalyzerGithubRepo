package d;

import D0.j;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: d.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0297a implements Parcelable {
    public static final Parcelable.Creator<C0297a> CREATOR = new j(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Intent f3287b;

    public C0297a(int i3, Intent intent) {
        this.f3286a = i3;
        this.f3287b = intent;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActivityResult{resultCode=");
        int i3 = this.f3286a;
        sb.append(i3 != -1 ? i3 != 0 ? String.valueOf(i3) : "RESULT_CANCELED" : "RESULT_OK");
        sb.append(", data=");
        sb.append(this.f3287b);
        sb.append('}');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f3286a);
        Intent intent = this.f3287b;
        parcel.writeInt(intent == null ? 0 : 1);
        if (intent != null) {
            intent.writeToParcel(parcel, i3);
        }
    }

    public C0297a(Parcel parcel) {
        this.f3286a = parcel.readInt();
        this.f3287b = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }
}
