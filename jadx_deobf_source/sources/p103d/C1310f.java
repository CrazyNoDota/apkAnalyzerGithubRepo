package p103d;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import p003A2.AbstractC0011i;
import p013D0.C0139j;

/* JADX INFO: renamed from: d.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1310f implements Parcelable {
    public static final Parcelable.Creator<C1310f> CREATOR = new C0139j(17);

    /* JADX INFO: renamed from: a */
    public final IntentSender f3444a;

    /* JADX INFO: renamed from: b */
    public final Intent f3445b;

    /* JADX INFO: renamed from: c */
    public final int f3446c;

    /* JADX INFO: renamed from: d */
    public final int f3447d;

    public C1310f(IntentSender intentSender, Intent intent, int i3, int i4) {
        AbstractC0011i.m26e(intentSender, "intentSender");
        this.f3444a = intentSender;
        this.f3445b = intent;
        this.f3446c = i3;
        this.f3447d = i4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        AbstractC0011i.m26e(parcel, "dest");
        parcel.writeParcelable(this.f3444a, i3);
        parcel.writeParcelable(this.f3445b, i3);
        parcel.writeInt(this.f3446c);
        parcel.writeInt(this.f3447d);
    }
}
