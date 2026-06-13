package p013D0;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import p003A2.AbstractC0011i;
import p023G.C0202j;
import p024G0.C0210b;
import p024G0.C0211c;
import p024G0.C0213e;
import p024G0.C0215g;
import p024G0.C0216h;
import p024G0.C0229u;
import p033I1.C0270B;
import p045M.C0510k;
import p071T.C0728I;
import p071T.C0730K;
import p071T.C0747m;
import p074T2.AbstractC0776a;
import p091a.AbstractC0872a;
import p103d.C1305a;
import p103d.C1310f;

/* JADX INFO: renamed from: D0.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0139j implements Parcelable.Creator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f215a;

    public /* synthetic */ C0139j(int i3) {
        this.f215a = i3;
    }

    /* JADX INFO: renamed from: a */
    public static void m495a(C0211c c0211c, Parcel parcel, int i3) {
        int iM1620G0 = AbstractC0872a.m1620G0(parcel, 20293);
        int i4 = c0211c.f382a;
        AbstractC0872a.m1626J0(parcel, 1, 4);
        parcel.writeInt(i4);
        AbstractC0872a.m1626J0(parcel, 2, 4);
        parcel.writeInt(c0211c.f383b);
        AbstractC0872a.m1626J0(parcel, 3, 4);
        parcel.writeInt(c0211c.f384c);
        AbstractC0872a.m1614D0(parcel, 4, c0211c.f385d);
        IBinder iBinder = c0211c.f386e;
        if (iBinder != null) {
            int iM1620G02 = AbstractC0872a.m1620G0(parcel, 5);
            parcel.writeStrongBinder(iBinder);
            AbstractC0872a.m1624I0(parcel, iM1620G02);
        }
        AbstractC0872a.m1616E0(parcel, 6, c0211c.f387f, i3);
        AbstractC0872a.m1609A0(parcel, 7, c0211c.f388g);
        AbstractC0872a.m1612C0(parcel, 8, c0211c.f389h, i3);
        AbstractC0872a.m1616E0(parcel, 10, c0211c.f390i, i3);
        AbstractC0872a.m1616E0(parcel, 11, c0211c.f391j, i3);
        AbstractC0872a.m1626J0(parcel, 12, 4);
        parcel.writeInt(c0211c.f392k ? 1 : 0);
        AbstractC0872a.m1626J0(parcel, 13, 4);
        parcel.writeInt(c0211c.f393l);
        boolean z3 = c0211c.f394m;
        AbstractC0872a.m1626J0(parcel, 14, 4);
        parcel.writeInt(z3 ? 1 : 0);
        AbstractC0872a.m1614D0(parcel, 15, c0211c.f395n);
        AbstractC0872a.m1624I0(parcel, iM1620G0);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f215a) {
            case 0:
                int iM1425U = AbstractC0776a.m1425U(parcel);
                PendingIntent pendingIntent = null;
                int iM1413G = 0;
                int iM1413G2 = 0;
                String strM1447n = null;
                while (parcel.dataPosition() < iM1425U) {
                    int i3 = parcel.readInt();
                    char c3 = (char) i3;
                    if (c3 == 1) {
                        iM1413G = AbstractC0776a.m1413G(parcel, i3);
                    } else if (c3 == 2) {
                        iM1413G2 = AbstractC0776a.m1413G(parcel, i3);
                    } else if (c3 == 3) {
                        pendingIntent = (PendingIntent) AbstractC0776a.m1446m(parcel, i3, PendingIntent.CREATOR);
                    } else if (c3 != 4) {
                        AbstractC0776a.m1420P(parcel, i3);
                    } else {
                        strM1447n = AbstractC0776a.m1447n(parcel, i3);
                    }
                }
                AbstractC0776a.m1451r(parcel, iM1425U);
                return new C0130a(iM1413G, iM1413G2, pendingIntent, strM1447n);
            case 1:
                int iM1425U2 = AbstractC0776a.m1425U(parcel);
                long j3 = -1;
                int iM1413G3 = 0;
                String strM1447n2 = null;
                while (parcel.dataPosition() < iM1425U2) {
                    int i4 = parcel.readInt();
                    char c4 = (char) i4;
                    if (c4 == 1) {
                        strM1447n2 = AbstractC0776a.m1447n(parcel, i4);
                    } else if (c4 == 2) {
                        iM1413G3 = AbstractC0776a.m1413G(parcel, i4);
                    } else if (c4 != 3) {
                        AbstractC0776a.m1420P(parcel, i4);
                    } else {
                        AbstractC0776a.m1436c0(parcel, i4, 8);
                        j3 = parcel.readLong();
                    }
                }
                AbstractC0776a.m1451r(parcel, iM1425U2);
                return new C0132c(j3, strM1447n2, iM1413G3);
            case 2:
                int iM1425U3 = AbstractC0776a.m1425U(parcel);
                String strM1447n3 = null;
                int iM1413G4 = 0;
                while (parcel.dataPosition() < iM1425U3) {
                    int i5 = parcel.readInt();
                    char c5 = (char) i5;
                    if (c5 == 1) {
                        iM1413G4 = AbstractC0776a.m1413G(parcel, i5);
                    } else if (c5 != 2) {
                        AbstractC0776a.m1420P(parcel, i5);
                    } else {
                        strM1447n3 = AbstractC0776a.m1447n(parcel, i5);
                    }
                }
                AbstractC0776a.m1451r(parcel, iM1425U3);
                return new Scope(strM1447n3, iM1413G4);
            case 3:
                int iM1425U4 = AbstractC0776a.m1425U(parcel);
                String strM1447n4 = null;
                C0130a c0130a = null;
                int iM1413G5 = 0;
                PendingIntent pendingIntent2 = null;
                while (parcel.dataPosition() < iM1425U4) {
                    int i6 = parcel.readInt();
                    char c6 = (char) i6;
                    if (c6 == 1) {
                        iM1413G5 = AbstractC0776a.m1413G(parcel, i6);
                    } else if (c6 == 2) {
                        strM1447n4 = AbstractC0776a.m1447n(parcel, i6);
                    } else if (c6 == 3) {
                        pendingIntent2 = (PendingIntent) AbstractC0776a.m1446m(parcel, i6, PendingIntent.CREATOR);
                    } else if (c6 != 4) {
                        AbstractC0776a.m1420P(parcel, i6);
                    } else {
                        c0130a = (C0130a) AbstractC0776a.m1446m(parcel, i6, C0130a.CREATOR);
                    }
                }
                AbstractC0776a.m1451r(parcel, iM1425U4);
                return new Status(iM1413G5, strM1447n4, pendingIntent2, c0130a);
            case 4:
                C0202j c0202j = new C0202j(parcel);
                c0202j.f365a = parcel.readInt();
                return c0202j;
            case 5:
                int iM1425U5 = AbstractC0776a.m1425U(parcel);
                int iM1413G6 = 0;
                while (true) {
                    ArrayList arrayListCreateTypedArrayList = null;
                    while (parcel.dataPosition() < iM1425U5) {
                        int i7 = parcel.readInt();
                        char c7 = (char) i7;
                        if (c7 == 1) {
                            iM1413G6 = AbstractC0776a.m1413G(parcel, i7);
                        } else if (c7 != 2) {
                            AbstractC0776a.m1420P(parcel, i7);
                        } else {
                            Parcelable.Creator<C0213e> creator = C0213e.CREATOR;
                            int iM1414H = AbstractC0776a.m1414H(parcel, i7);
                            int iDataPosition = parcel.dataPosition();
                            if (iM1414H == 0) {
                            }
                            arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
                            parcel.setDataPosition(iDataPosition + iM1414H);
                        }
                        break;
                    }
                    AbstractC0776a.m1451r(parcel, iM1425U5);
                    return new C0216h(iM1413G6, arrayListCreateTypedArrayList);
                }
                break;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                int iM1425U6 = AbstractC0776a.m1425U(parcel);
                int iM1413G7 = -1;
                int iM1413G8 = 0;
                int iM1413G9 = 0;
                int iM1413G10 = 0;
                int iM1413G11 = 0;
                String strM1447n5 = null;
                String strM1447n6 = null;
                long j4 = 0;
                long j5 = 0;
                while (parcel.dataPosition() < iM1425U6) {
                    int i8 = parcel.readInt();
                    switch ((char) i8) {
                        case 1:
                            iM1413G8 = AbstractC0776a.m1413G(parcel, i8);
                            break;
                        case 2:
                            iM1413G9 = AbstractC0776a.m1413G(parcel, i8);
                            break;
                        case 3:
                            iM1413G10 = AbstractC0776a.m1413G(parcel, i8);
                            break;
                        case 4:
                            AbstractC0776a.m1436c0(parcel, i8, 8);
                            j4 = parcel.readLong();
                            break;
                        case 5:
                            AbstractC0776a.m1436c0(parcel, i8, 8);
                            j5 = parcel.readLong();
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            strM1447n5 = AbstractC0776a.m1447n(parcel, i8);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            strM1447n6 = AbstractC0776a.m1447n(parcel, i8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            iM1413G11 = AbstractC0776a.m1413G(parcel, i8);
                            break;
                        case '\t':
                            iM1413G7 = AbstractC0776a.m1413G(parcel, i8);
                            break;
                        default:
                            AbstractC0776a.m1420P(parcel, i8);
                            break;
                    }
                }
                AbstractC0776a.m1451r(parcel, iM1425U6);
                return new C0213e(iM1413G8, iM1413G9, iM1413G10, j4, j5, strM1447n5, strM1447n6, iM1413G11, iM1413G7);
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                int iM1425U7 = AbstractC0776a.m1425U(parcel);
                int iM1413G12 = 0;
                boolean zM1411E = false;
                boolean zM1411E2 = false;
                int iM1413G13 = 0;
                int iM1413G14 = 0;
                while (parcel.dataPosition() < iM1425U7) {
                    int i9 = parcel.readInt();
                    char c8 = (char) i9;
                    if (c8 == 1) {
                        iM1413G12 = AbstractC0776a.m1413G(parcel, i9);
                    } else if (c8 == 2) {
                        zM1411E = AbstractC0776a.m1411E(parcel, i9);
                    } else if (c8 == 3) {
                        zM1411E2 = AbstractC0776a.m1411E(parcel, i9);
                    } else if (c8 == 4) {
                        iM1413G13 = AbstractC0776a.m1413G(parcel, i9);
                    } else if (c8 != 5) {
                        AbstractC0776a.m1420P(parcel, i9);
                    } else {
                        iM1413G14 = AbstractC0776a.m1413G(parcel, i9);
                    }
                }
                AbstractC0776a.m1451r(parcel, iM1425U7);
                return new C0215g(iM1413G12, zM1411E, zM1411E2, iM1413G13, iM1413G14);
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                int iM1425U8 = AbstractC0776a.m1425U(parcel);
                Bundle bundleM1444k = null;
                C0210b c0210b = null;
                int iM1413G15 = 0;
                C0132c[] c0132cArr = null;
                while (parcel.dataPosition() < iM1425U8) {
                    int i10 = parcel.readInt();
                    char c9 = (char) i10;
                    if (c9 == 1) {
                        bundleM1444k = AbstractC0776a.m1444k(parcel, i10);
                    } else if (c9 == 2) {
                        c0132cArr = (C0132c[]) AbstractC0776a.m1448o(parcel, i10, C0132c.CREATOR);
                    } else if (c9 == 3) {
                        iM1413G15 = AbstractC0776a.m1413G(parcel, i10);
                    } else if (c9 != 4) {
                        AbstractC0776a.m1420P(parcel, i10);
                    } else {
                        c0210b = (C0210b) AbstractC0776a.m1446m(parcel, i10, C0210b.CREATOR);
                    }
                }
                AbstractC0776a.m1451r(parcel, iM1425U8);
                C0229u c0229u = new C0229u();
                c0229u.f440a = bundleM1444k;
                c0229u.f441b = c0132cArr;
                c0229u.f442c = iM1413G15;
                c0229u.f443d = c0210b;
                return c0229u;
            case 9:
                int iM1425U9 = AbstractC0776a.m1425U(parcel);
                C0215g c0215g = null;
                int[] iArrCreateIntArray = null;
                int[] iArrCreateIntArray2 = null;
                boolean zM1411E3 = false;
                boolean zM1411E4 = false;
                int iM1413G16 = 0;
                while (parcel.dataPosition() < iM1425U9) {
                    int i11 = parcel.readInt();
                    switch ((char) i11) {
                        case 1:
                            c0215g = (C0215g) AbstractC0776a.m1446m(parcel, i11, C0215g.CREATOR);
                            break;
                        case 2:
                            zM1411E3 = AbstractC0776a.m1411E(parcel, i11);
                            break;
                        case 3:
                            zM1411E4 = AbstractC0776a.m1411E(parcel, i11);
                            break;
                        case 4:
                            int iM1414H2 = AbstractC0776a.m1414H(parcel, i11);
                            int iDataPosition2 = parcel.dataPosition();
                            if (iM1414H2 != 0) {
                                iArrCreateIntArray = parcel.createIntArray();
                                parcel.setDataPosition(iDataPosition2 + iM1414H2);
                            } else {
                                iArrCreateIntArray = null;
                            }
                            break;
                        case 5:
                            iM1413G16 = AbstractC0776a.m1413G(parcel, i11);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            int iM1414H3 = AbstractC0776a.m1414H(parcel, i11);
                            int iDataPosition3 = parcel.dataPosition();
                            if (iM1414H3 != 0) {
                                iArrCreateIntArray2 = parcel.createIntArray();
                                parcel.setDataPosition(iDataPosition3 + iM1414H3);
                            } else {
                                iArrCreateIntArray2 = null;
                            }
                            break;
                        default:
                            AbstractC0776a.m1420P(parcel, i11);
                            break;
                    }
                }
                AbstractC0776a.m1451r(parcel, iM1425U9);
                return new C0210b(c0215g, zM1411E3, zM1411E4, iArrCreateIntArray, iM1413G16, iArrCreateIntArray2);
            case 10:
                int iM1425U10 = AbstractC0776a.m1425U(parcel);
                Scope[] scopeArr = C0211c.f380o;
                Bundle bundle = new Bundle();
                C0132c[] c0132cArr2 = C0211c.f381p;
                C0132c[] c0132cArr3 = c0132cArr2;
                String strM1447n7 = null;
                IBinder iBinder = null;
                Account account = null;
                String strM1447n8 = null;
                int iM1413G17 = 0;
                int iM1413G18 = 0;
                int iM1413G19 = 0;
                boolean zM1411E5 = false;
                int iM1413G20 = 0;
                boolean zM1411E6 = false;
                while (parcel.dataPosition() < iM1425U10) {
                    int i12 = parcel.readInt();
                    switch ((char) i12) {
                        case 1:
                            iM1413G17 = AbstractC0776a.m1413G(parcel, i12);
                            break;
                        case 2:
                            iM1413G18 = AbstractC0776a.m1413G(parcel, i12);
                            break;
                        case 3:
                            iM1413G19 = AbstractC0776a.m1413G(parcel, i12);
                            break;
                        case 4:
                            strM1447n7 = AbstractC0776a.m1447n(parcel, i12);
                            break;
                        case 5:
                            int iM1414H4 = AbstractC0776a.m1414H(parcel, i12);
                            int iDataPosition4 = parcel.dataPosition();
                            if (iM1414H4 != 0) {
                                IBinder strongBinder = parcel.readStrongBinder();
                                parcel.setDataPosition(iDataPosition4 + iM1414H4);
                                iBinder = strongBinder;
                            } else {
                                iBinder = null;
                            }
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            scopeArr = (Scope[]) AbstractC0776a.m1448o(parcel, i12, Scope.CREATOR);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            bundle = AbstractC0776a.m1444k(parcel, i12);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            account = (Account) AbstractC0776a.m1446m(parcel, i12, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            AbstractC0776a.m1420P(parcel, i12);
                            break;
                        case '\n':
                            c0132cArr2 = (C0132c[]) AbstractC0776a.m1448o(parcel, i12, C0132c.CREATOR);
                            break;
                        case 11:
                            c0132cArr3 = (C0132c[]) AbstractC0776a.m1448o(parcel, i12, C0132c.CREATOR);
                            break;
                        case '\f':
                            zM1411E5 = AbstractC0776a.m1411E(parcel, i12);
                            break;
                        case '\r':
                            iM1413G20 = AbstractC0776a.m1413G(parcel, i12);
                            break;
                        case 14:
                            zM1411E6 = AbstractC0776a.m1411E(parcel, i12);
                            break;
                        case 15:
                            strM1447n8 = AbstractC0776a.m1447n(parcel, i12);
                            break;
                    }
                }
                AbstractC0776a.m1451r(parcel, iM1425U10);
                return new C0211c(iM1413G17, iM1413G18, iM1413G19, strM1447n7, iBinder, scopeArr, bundle, account, c0132cArr2, c0132cArr3, zM1411E5, iM1413G20, zM1411E6, strM1447n8);
            case 11:
                int iM1425U11 = AbstractC0776a.m1425U(parcel);
                Bundle bundleM1444k2 = null;
                while (parcel.dataPosition() < iM1425U11) {
                    int i13 = parcel.readInt();
                    if (((char) i13) != 2) {
                        AbstractC0776a.m1420P(parcel, i13);
                    } else {
                        bundleM1444k2 = AbstractC0776a.m1444k(parcel, i13);
                    }
                }
                AbstractC0776a.m1451r(parcel, iM1425U11);
                return new C0270B(bundleM1444k2);
            case 12:
                C0747m c0747m = new C0747m();
                c0747m.f1861a = parcel.readInt();
                c0747m.f1862b = parcel.readInt();
                c0747m.f1863c = parcel.readInt() == 1;
                return c0747m;
            case 13:
                C0728I c0728i = new C0728I();
                c0728i.f1775a = parcel.readInt();
                c0728i.f1776b = parcel.readInt();
                c0728i.f1778d = parcel.readInt() == 1;
                int i14 = parcel.readInt();
                if (i14 > 0) {
                    int[] iArr = new int[i14];
                    c0728i.f1777c = iArr;
                    parcel.readIntArray(iArr);
                }
                return c0728i;
            case 14:
                C0730K c0730k = new C0730K();
                c0730k.f1780a = parcel.readInt();
                c0730k.f1781b = parcel.readInt();
                int i15 = parcel.readInt();
                c0730k.f1782c = i15;
                if (i15 > 0) {
                    int[] iArr2 = new int[i15];
                    c0730k.f1783d = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int i16 = parcel.readInt();
                c0730k.f1784e = i16;
                if (i16 > 0) {
                    int[] iArr3 = new int[i16];
                    c0730k.f1785f = iArr3;
                    parcel.readIntArray(iArr3);
                }
                c0730k.f1787h = parcel.readInt() == 1;
                c0730k.f1788i = parcel.readInt() == 1;
                c0730k.f1789j = parcel.readInt() == 1;
                c0730k.f1786g = parcel.readArrayList(C0728I.class.getClassLoader());
                return c0730k;
            case 15:
                return new ParcelImpl(parcel);
            case 16:
                return new C1305a(parcel);
            default:
                AbstractC0011i.m26e(parcel, "inParcel");
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                AbstractC0011i.m23b(parcelable);
                return new C1310f((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        switch (this.f215a) {
            case 0:
                return new C0130a[i3];
            case 1:
                return new C0132c[i3];
            case 2:
                return new Scope[i3];
            case 3:
                return new Status[i3];
            case 4:
                return new C0202j[i3];
            case 5:
                return new C0216h[i3];
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                return new C0213e[i3];
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                return new C0215g[i3];
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                return new C0229u[i3];
            case 9:
                return new C0210b[i3];
            case 10:
                return new C0211c[i3];
            case 11:
                return new C0270B[i3];
            case 12:
                return new C0747m[i3];
            case 13:
                return new C0728I[i3];
            case 14:
                return new C0730K[i3];
            case 15:
                return new ParcelImpl[i3];
            case 16:
                return new C1305a[i3];
            default:
                return new C1310f[i3];
        }
    }
}
