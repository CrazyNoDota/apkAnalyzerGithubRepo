package d;

import A2.i;
import D0.j;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Parcelable {
    public static final Parcelable.Creator<f> CREATOR = new j(17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IntentSender f3295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Intent f3296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3298d;

    public f(IntentSender intentSender, Intent intent, int i3, int i4) {
        i.e(intentSender, "intentSender");
        this.f3295a = intentSender;
        this.f3296b = intent;
        this.f3297c = i3;
        this.f3298d = i4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        i.e(parcel, "dest");
        parcel.writeParcelable(this.f3295a, i3);
        parcel.writeParcelable(this.f3296b, i3);
        parcel.writeInt(this.f3297c);
        parcel.writeInt(this.f3298d);
    }
}
