package D0;

import G0.u;
import I1.B;
import T.C0114m;
import T.I;
import T.K;
import a.AbstractC0119a;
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
import d.C0297a;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f202a;

    public /* synthetic */ j(int i3) {
        this.f202a = i3;
    }

    public static void a(G0.c cVar, Parcel parcel, int i3) {
        int iG0 = AbstractC0119a.G0(parcel, 20293);
        int i4 = cVar.f356a;
        AbstractC0119a.J0(parcel, 1, 4);
        parcel.writeInt(i4);
        AbstractC0119a.J0(parcel, 2, 4);
        parcel.writeInt(cVar.f357b);
        AbstractC0119a.J0(parcel, 3, 4);
        parcel.writeInt(cVar.f358c);
        AbstractC0119a.D0(parcel, 4, cVar.f359d);
        IBinder iBinder = cVar.e;
        if (iBinder != null) {
            int iG02 = AbstractC0119a.G0(parcel, 5);
            parcel.writeStrongBinder(iBinder);
            AbstractC0119a.I0(parcel, iG02);
        }
        AbstractC0119a.E0(parcel, 6, cVar.f360f, i3);
        AbstractC0119a.A0(parcel, 7, cVar.f361g);
        AbstractC0119a.C0(parcel, 8, cVar.f362h, i3);
        AbstractC0119a.E0(parcel, 10, cVar.f363i, i3);
        AbstractC0119a.E0(parcel, 11, cVar.f364j, i3);
        AbstractC0119a.J0(parcel, 12, 4);
        parcel.writeInt(cVar.f365k ? 1 : 0);
        AbstractC0119a.J0(parcel, 13, 4);
        parcel.writeInt(cVar.f366l);
        boolean z3 = cVar.f367m;
        AbstractC0119a.J0(parcel, 14, 4);
        parcel.writeInt(z3 ? 1 : 0);
        AbstractC0119a.D0(parcel, 15, cVar.f368n);
        AbstractC0119a.I0(parcel, iG0);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f202a) {
            case 0:
                int iU = T2.a.U(parcel);
                PendingIntent pendingIntent = null;
                int iG = 0;
                int iG2 = 0;
                String strN = null;
                while (parcel.dataPosition() < iU) {
                    int i3 = parcel.readInt();
                    char c3 = (char) i3;
                    if (c3 == 1) {
                        iG = T2.a.G(parcel, i3);
                    } else if (c3 == 2) {
                        iG2 = T2.a.G(parcel, i3);
                    } else if (c3 == 3) {
                        pendingIntent = (PendingIntent) T2.a.m(parcel, i3, PendingIntent.CREATOR);
                    } else if (c3 != 4) {
                        T2.a.P(parcel, i3);
                    } else {
                        strN = T2.a.n(parcel, i3);
                    }
                }
                T2.a.r(parcel, iU);
                return new a(iG, iG2, pendingIntent, strN);
            case 1:
                int iU2 = T2.a.U(parcel);
                long j3 = -1;
                int iG3 = 0;
                String strN2 = null;
                while (parcel.dataPosition() < iU2) {
                    int i4 = parcel.readInt();
                    char c4 = (char) i4;
                    if (c4 == 1) {
                        strN2 = T2.a.n(parcel, i4);
                    } else if (c4 == 2) {
                        iG3 = T2.a.G(parcel, i4);
                    } else if (c4 != 3) {
                        T2.a.P(parcel, i4);
                    } else {
                        T2.a.c0(parcel, i4, 8);
                        j3 = parcel.readLong();
                    }
                }
                T2.a.r(parcel, iU2);
                return new c(j3, strN2, iG3);
            case 2:
                int iU3 = T2.a.U(parcel);
                String strN3 = null;
                int iG4 = 0;
                while (parcel.dataPosition() < iU3) {
                    int i5 = parcel.readInt();
                    char c5 = (char) i5;
                    if (c5 == 1) {
                        iG4 = T2.a.G(parcel, i5);
                    } else if (c5 != 2) {
                        T2.a.P(parcel, i5);
                    } else {
                        strN3 = T2.a.n(parcel, i5);
                    }
                }
                T2.a.r(parcel, iU3);
                return new Scope(strN3, iG4);
            case 3:
                int iU4 = T2.a.U(parcel);
                String strN4 = null;
                a aVar = null;
                int iG5 = 0;
                PendingIntent pendingIntent2 = null;
                while (parcel.dataPosition() < iU4) {
                    int i6 = parcel.readInt();
                    char c6 = (char) i6;
                    if (c6 == 1) {
                        iG5 = T2.a.G(parcel, i6);
                    } else if (c6 == 2) {
                        strN4 = T2.a.n(parcel, i6);
                    } else if (c6 == 3) {
                        pendingIntent2 = (PendingIntent) T2.a.m(parcel, i6, PendingIntent.CREATOR);
                    } else if (c6 != 4) {
                        T2.a.P(parcel, i6);
                    } else {
                        aVar = (a) T2.a.m(parcel, i6, a.CREATOR);
                    }
                }
                T2.a.r(parcel, iU4);
                return new Status(iG5, strN4, pendingIntent2, aVar);
            case 4:
                G.j jVar = new G.j(parcel);
                jVar.f341a = parcel.readInt();
                return jVar;
            case 5:
                int iU5 = T2.a.U(parcel);
                int iG6 = 0;
                while (true) {
                    ArrayList arrayListCreateTypedArrayList = null;
                    while (parcel.dataPosition() < iU5) {
                        int i7 = parcel.readInt();
                        char c7 = (char) i7;
                        if (c7 == 1) {
                            iG6 = T2.a.G(parcel, i7);
                        } else if (c7 != 2) {
                            T2.a.P(parcel, i7);
                        } else {
                            Parcelable.Creator<G0.e> creator = G0.e.CREATOR;
                            int iH = T2.a.H(parcel, i7);
                            int iDataPosition = parcel.dataPosition();
                            if (iH == 0) {
                            }
                            arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
                            parcel.setDataPosition(iDataPosition + iH);
                        }
                        break;
                    }
                    T2.a.r(parcel, iU5);
                    return new G0.h(iG6, arrayListCreateTypedArrayList);
                }
                break;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                int iU6 = T2.a.U(parcel);
                int iG7 = -1;
                int iG8 = 0;
                int iG9 = 0;
                int iG10 = 0;
                int iG11 = 0;
                String strN5 = null;
                String strN6 = null;
                long j4 = 0;
                long j5 = 0;
                while (parcel.dataPosition() < iU6) {
                    int i8 = parcel.readInt();
                    switch ((char) i8) {
                        case 1:
                            iG8 = T2.a.G(parcel, i8);
                            break;
                        case 2:
                            iG9 = T2.a.G(parcel, i8);
                            break;
                        case 3:
                            iG10 = T2.a.G(parcel, i8);
                            break;
                        case 4:
                            T2.a.c0(parcel, i8, 8);
                            j4 = parcel.readLong();
                            break;
                        case 5:
                            T2.a.c0(parcel, i8, 8);
                            j5 = parcel.readLong();
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            strN5 = T2.a.n(parcel, i8);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            strN6 = T2.a.n(parcel, i8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            iG11 = T2.a.G(parcel, i8);
                            break;
                        case '\t':
                            iG7 = T2.a.G(parcel, i8);
                            break;
                        default:
                            T2.a.P(parcel, i8);
                            break;
                    }
                }
                T2.a.r(parcel, iU6);
                return new G0.e(iG8, iG9, iG10, j4, j5, strN5, strN6, iG11, iG7);
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                int iU7 = T2.a.U(parcel);
                int iG12 = 0;
                boolean zE = false;
                boolean zE2 = false;
                int iG13 = 0;
                int iG14 = 0;
                while (parcel.dataPosition() < iU7) {
                    int i9 = parcel.readInt();
                    char c8 = (char) i9;
                    if (c8 == 1) {
                        iG12 = T2.a.G(parcel, i9);
                    } else if (c8 == 2) {
                        zE = T2.a.E(parcel, i9);
                    } else if (c8 == 3) {
                        zE2 = T2.a.E(parcel, i9);
                    } else if (c8 == 4) {
                        iG13 = T2.a.G(parcel, i9);
                    } else if (c8 != 5) {
                        T2.a.P(parcel, i9);
                    } else {
                        iG14 = T2.a.G(parcel, i9);
                    }
                }
                T2.a.r(parcel, iU7);
                return new G0.g(iG12, zE, zE2, iG13, iG14);
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
                int iU8 = T2.a.U(parcel);
                Bundle bundleK = null;
                G0.b bVar = null;
                int iG15 = 0;
                c[] cVarArr = null;
                while (parcel.dataPosition() < iU8) {
                    int i10 = parcel.readInt();
                    char c9 = (char) i10;
                    if (c9 == 1) {
                        bundleK = T2.a.k(parcel, i10);
                    } else if (c9 == 2) {
                        cVarArr = (c[]) T2.a.o(parcel, i10, c.CREATOR);
                    } else if (c9 == 3) {
                        iG15 = T2.a.G(parcel, i10);
                    } else if (c9 != 4) {
                        T2.a.P(parcel, i10);
                    } else {
                        bVar = (G0.b) T2.a.m(parcel, i10, G0.b.CREATOR);
                    }
                }
                T2.a.r(parcel, iU8);
                u uVar = new u();
                uVar.f410a = bundleK;
                uVar.f411b = cVarArr;
                uVar.f412c = iG15;
                uVar.f413d = bVar;
                return uVar;
            case 9:
                int iU9 = T2.a.U(parcel);
                G0.g gVar = null;
                int[] iArrCreateIntArray = null;
                int[] iArrCreateIntArray2 = null;
                boolean zE3 = false;
                boolean zE4 = false;
                int iG16 = 0;
                while (parcel.dataPosition() < iU9) {
                    int i11 = parcel.readInt();
                    switch ((char) i11) {
                        case 1:
                            gVar = (G0.g) T2.a.m(parcel, i11, G0.g.CREATOR);
                            break;
                        case 2:
                            zE3 = T2.a.E(parcel, i11);
                            break;
                        case 3:
                            zE4 = T2.a.E(parcel, i11);
                            break;
                        case 4:
                            int iH2 = T2.a.H(parcel, i11);
                            int iDataPosition2 = parcel.dataPosition();
                            if (iH2 != 0) {
                                iArrCreateIntArray = parcel.createIntArray();
                                parcel.setDataPosition(iDataPosition2 + iH2);
                            } else {
                                iArrCreateIntArray = null;
                            }
                            break;
                        case 5:
                            iG16 = T2.a.G(parcel, i11);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            int iH3 = T2.a.H(parcel, i11);
                            int iDataPosition3 = parcel.dataPosition();
                            if (iH3 != 0) {
                                iArrCreateIntArray2 = parcel.createIntArray();
                                parcel.setDataPosition(iDataPosition3 + iH3);
                            } else {
                                iArrCreateIntArray2 = null;
                            }
                            break;
                        default:
                            T2.a.P(parcel, i11);
                            break;
                    }
                }
                T2.a.r(parcel, iU9);
                return new G0.b(gVar, zE3, zE4, iArrCreateIntArray, iG16, iArrCreateIntArray2);
            case 10:
                int iU10 = T2.a.U(parcel);
                Scope[] scopeArr = G0.c.f354o;
                Bundle bundle = new Bundle();
                c[] cVarArr2 = G0.c.f355p;
                c[] cVarArr3 = cVarArr2;
                String strN7 = null;
                IBinder iBinder = null;
                Account account = null;
                String strN8 = null;
                int iG17 = 0;
                int iG18 = 0;
                int iG19 = 0;
                boolean zE5 = false;
                int iG20 = 0;
                boolean zE6 = false;
                while (parcel.dataPosition() < iU10) {
                    int i12 = parcel.readInt();
                    switch ((char) i12) {
                        case 1:
                            iG17 = T2.a.G(parcel, i12);
                            break;
                        case 2:
                            iG18 = T2.a.G(parcel, i12);
                            break;
                        case 3:
                            iG19 = T2.a.G(parcel, i12);
                            break;
                        case 4:
                            strN7 = T2.a.n(parcel, i12);
                            break;
                        case 5:
                            int iH4 = T2.a.H(parcel, i12);
                            int iDataPosition4 = parcel.dataPosition();
                            if (iH4 != 0) {
                                IBinder strongBinder = parcel.readStrongBinder();
                                parcel.setDataPosition(iDataPosition4 + iH4);
                                iBinder = strongBinder;
                            } else {
                                iBinder = null;
                            }
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            scopeArr = (Scope[]) T2.a.o(parcel, i12, Scope.CREATOR);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            bundle = T2.a.k(parcel, i12);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            account = (Account) T2.a.m(parcel, i12, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            T2.a.P(parcel, i12);
                            break;
                        case '\n':
                            cVarArr2 = (c[]) T2.a.o(parcel, i12, c.CREATOR);
                            break;
                        case 11:
                            cVarArr3 = (c[]) T2.a.o(parcel, i12, c.CREATOR);
                            break;
                        case '\f':
                            zE5 = T2.a.E(parcel, i12);
                            break;
                        case '\r':
                            iG20 = T2.a.G(parcel, i12);
                            break;
                        case 14:
                            zE6 = T2.a.E(parcel, i12);
                            break;
                        case 15:
                            strN8 = T2.a.n(parcel, i12);
                            break;
                    }
                }
                T2.a.r(parcel, iU10);
                return new G0.c(iG17, iG18, iG19, strN7, iBinder, scopeArr, bundle, account, cVarArr2, cVarArr3, zE5, iG20, zE6, strN8);
            case 11:
                int iU11 = T2.a.U(parcel);
                Bundle bundleK2 = null;
                while (parcel.dataPosition() < iU11) {
                    int i13 = parcel.readInt();
                    if (((char) i13) != 2) {
                        T2.a.P(parcel, i13);
                    } else {
                        bundleK2 = T2.a.k(parcel, i13);
                    }
                }
                T2.a.r(parcel, iU11);
                return new B(bundleK2);
            case 12:
                C0114m c0114m = new C0114m();
                c0114m.f1776a = parcel.readInt();
                c0114m.f1777b = parcel.readInt();
                c0114m.f1778c = parcel.readInt() == 1;
                return c0114m;
            case 13:
                I i14 = new I();
                i14.f1698a = parcel.readInt();
                i14.f1699b = parcel.readInt();
                i14.f1701d = parcel.readInt() == 1;
                int i15 = parcel.readInt();
                if (i15 > 0) {
                    int[] iArr = new int[i15];
                    i14.f1700c = iArr;
                    parcel.readIntArray(iArr);
                }
                return i14;
            case 14:
                K k3 = new K();
                k3.f1703a = parcel.readInt();
                k3.f1704b = parcel.readInt();
                int i16 = parcel.readInt();
                k3.f1705c = i16;
                if (i16 > 0) {
                    int[] iArr2 = new int[i16];
                    k3.f1706d = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int i17 = parcel.readInt();
                k3.e = i17;
                if (i17 > 0) {
                    int[] iArr3 = new int[i17];
                    k3.f1707f = iArr3;
                    parcel.readIntArray(iArr3);
                }
                k3.f1709h = parcel.readInt() == 1;
                k3.f1710i = parcel.readInt() == 1;
                k3.f1711j = parcel.readInt() == 1;
                k3.f1708g = parcel.readArrayList(I.class.getClassLoader());
                return k3;
            case 15:
                return new ParcelImpl(parcel);
            case 16:
                return new C0297a(parcel);
            default:
                A2.i.e(parcel, "inParcel");
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                A2.i.b(parcelable);
                return new d.f((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        switch (this.f202a) {
            case 0:
                return new a[i3];
            case 1:
                return new c[i3];
            case 2:
                return new Scope[i3];
            case 3:
                return new Status[i3];
            case 4:
                return new G.j[i3];
            case 5:
                return new G0.h[i3];
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                return new G0.e[i3];
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                return new G0.g[i3];
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
                return new u[i3];
            case 9:
                return new G0.b[i3];
            case 10:
                return new G0.c[i3];
            case 11:
                return new B[i3];
            case 12:
                return new C0114m[i3];
            case 13:
                return new I[i3];
            case 14:
                return new K[i3];
            case 15:
                return new ParcelImpl[i3];
            case 16:
                return new C0297a[i3];
            default:
                return new d.f[i3];
        }
    }
}
