package p128k;

import android.os.Parcel;
import android.os.Parcelable;
import p031I.AbstractC0264c;
import p031I.C0263b;

/* JADX INFO: renamed from: k.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1660b0 extends AbstractC0264c {
    public static final Parcelable.Creator<C1660b0> CREATOR = new C0263b(2);

    /* JADX INFO: renamed from: c */
    public boolean f4543c;

    public C1660b0(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f4543c = ((Boolean) parcel.readValue(null)).booleanValue();
    }

    public final String toString() {
        return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f4543c + "}";
    }

    @Override // p031I.AbstractC0264c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        parcel.writeValue(Boolean.valueOf(this.f4543c));
    }
}
