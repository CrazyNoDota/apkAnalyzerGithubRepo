package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import p013D0.C0139j;
import p024G0.AbstractC0223o;
import p028H0.AbstractC0247a;
import p091a.AbstractC0872a;

/* JADX INFO: loaded from: classes.dex */
public final class Scope extends AbstractC0247a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new C0139j(2);

    /* JADX INFO: renamed from: a */
    public final int f2959a;

    /* JADX INFO: renamed from: b */
    public final String f2960b;

    public Scope(String str, int i3) {
        AbstractC0223o.m634d(str, "scopeUri must not be null or empty");
        this.f2959a = i3;
        this.f2960b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f2960b.equals(((Scope) obj).f2960b);
    }

    public final int hashCode() {
        return this.f2960b.hashCode();
    }

    public final String toString() {
        return this.f2960b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iM1620G0 = AbstractC0872a.m1620G0(parcel, 20293);
        AbstractC0872a.m1626J0(parcel, 1, 4);
        parcel.writeInt(this.f2959a);
        AbstractC0872a.m1614D0(parcel, 2, this.f2960b);
        AbstractC0872a.m1624I0(parcel, iM1620G0);
    }
}
