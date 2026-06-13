package com.google.android.gms.common.api;

import D0.j;
import G0.o;
import H0.a;
import a.AbstractC0119a;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class Scope extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new j(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2824b;

    public Scope(String str, int i3) {
        o.d(str, "scopeUri must not be null or empty");
        this.f2823a = i3;
        this.f2824b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f2824b.equals(((Scope) obj).f2824b);
    }

    public final int hashCode() {
        return this.f2824b.hashCode();
    }

    public final String toString() {
        return this.f2824b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iG0 = AbstractC0119a.G0(parcel, 20293);
        AbstractC0119a.J0(parcel, 1, 4);
        parcel.writeInt(this.f2823a);
        AbstractC0119a.D0(parcel, 2, this.f2824b);
        AbstractC0119a.I0(parcel, iG0);
    }
}
