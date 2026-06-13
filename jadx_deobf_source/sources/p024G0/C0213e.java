package p024G0;

import android.os.Parcel;
import android.os.Parcelable;
import p013D0.C0139j;
import p028H0.AbstractC0247a;
import p091a.AbstractC0872a;

/* JADX INFO: renamed from: G0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0213e extends AbstractC0247a {
    public static final Parcelable.Creator<C0213e> CREATOR = new C0139j(6);

    /* JADX INFO: renamed from: a */
    public final int f396a;

    /* JADX INFO: renamed from: b */
    public final int f397b;

    /* JADX INFO: renamed from: c */
    public final int f398c;

    /* JADX INFO: renamed from: d */
    public final long f399d;

    /* JADX INFO: renamed from: e */
    public final long f400e;

    /* JADX INFO: renamed from: f */
    public final String f401f;

    /* JADX INFO: renamed from: g */
    public final String f402g;

    /* JADX INFO: renamed from: h */
    public final int f403h;

    /* JADX INFO: renamed from: i */
    public final int f404i;

    public C0213e(int i3, int i4, int i5, long j3, long j4, String str, String str2, int i6, int i7) {
        this.f396a = i3;
        this.f397b = i4;
        this.f398c = i5;
        this.f399d = j3;
        this.f400e = j4;
        this.f401f = str;
        this.f402g = str2;
        this.f403h = i6;
        this.f404i = i7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iM1620G0 = AbstractC0872a.m1620G0(parcel, 20293);
        AbstractC0872a.m1626J0(parcel, 1, 4);
        parcel.writeInt(this.f396a);
        AbstractC0872a.m1626J0(parcel, 2, 4);
        parcel.writeInt(this.f397b);
        AbstractC0872a.m1626J0(parcel, 3, 4);
        parcel.writeInt(this.f398c);
        AbstractC0872a.m1626J0(parcel, 4, 8);
        parcel.writeLong(this.f399d);
        AbstractC0872a.m1626J0(parcel, 5, 8);
        parcel.writeLong(this.f400e);
        AbstractC0872a.m1614D0(parcel, 6, this.f401f);
        AbstractC0872a.m1614D0(parcel, 7, this.f402g);
        AbstractC0872a.m1626J0(parcel, 8, 4);
        parcel.writeInt(this.f403h);
        AbstractC0872a.m1626J0(parcel, 9, 4);
        parcel.writeInt(this.f404i);
        AbstractC0872a.m1624I0(parcel, iM1620G0);
    }
}
