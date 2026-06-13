package p023G;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import p013D0.C0139j;

/* JADX INFO: renamed from: G.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0202j extends View.BaseSavedState {
    public static final Parcelable.Creator<C0202j> CREATOR = new C0139j(4);

    /* JADX INFO: renamed from: a */
    public int f365a;

    public final String toString() {
        return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f365a + "}";
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        parcel.writeInt(this.f365a);
    }
}
