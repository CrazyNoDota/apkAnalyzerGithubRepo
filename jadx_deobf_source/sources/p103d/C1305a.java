package p103d;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import p013D0.C0139j;

/* JADX INFO: renamed from: d.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1305a implements Parcelable {
    public static final Parcelable.Creator<C1305a> CREATOR = new C0139j(16);

    /* JADX INFO: renamed from: a */
    public final int f3435a;

    /* JADX INFO: renamed from: b */
    public final Intent f3436b;

    public C1305a(int i3, Intent intent) {
        this.f3435a = i3;
        this.f3436b = intent;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActivityResult{resultCode=");
        int i3 = this.f3435a;
        sb.append(i3 != -1 ? i3 != 0 ? String.valueOf(i3) : "RESULT_CANCELED" : "RESULT_OK");
        sb.append(", data=");
        sb.append(this.f3436b);
        sb.append('}');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f3435a);
        Intent intent = this.f3436b;
        parcel.writeInt(intent == null ? 0 : 1);
        if (intent != null) {
            intent.writeToParcel(parcel, i3);
        }
    }

    public C1305a(Parcel parcel) {
        this.f3435a = parcel.readInt();
        this.f3436b = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }
}
