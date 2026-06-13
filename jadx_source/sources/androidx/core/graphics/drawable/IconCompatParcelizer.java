package androidx.core.graphics.drawable;

import M.k;
import Z.a;
import Z.b;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        int i3 = iconCompat.f2344a;
        if (aVar.e(1)) {
            i3 = ((b) aVar).e.readInt();
        }
        iconCompat.f2344a = i3;
        byte[] bArr = iconCompat.f2346c;
        if (aVar.e(2)) {
            Parcel parcel = ((b) aVar).e;
            int i4 = parcel.readInt();
            if (i4 < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i4];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f2346c = bArr;
        iconCompat.f2347d = aVar.f(iconCompat.f2347d, 3);
        int i5 = iconCompat.e;
        if (aVar.e(4)) {
            i5 = ((b) aVar).e.readInt();
        }
        iconCompat.e = i5;
        int i6 = iconCompat.f2348f;
        if (aVar.e(5)) {
            i6 = ((b) aVar).e.readInt();
        }
        iconCompat.f2348f = i6;
        iconCompat.f2349g = (ColorStateList) aVar.f(iconCompat.f2349g, 6);
        String string = iconCompat.f2351i;
        if (aVar.e(7)) {
            string = ((b) aVar).e.readString();
        }
        iconCompat.f2351i = string;
        String string2 = iconCompat.f2352j;
        if (aVar.e(8)) {
            string2 = ((b) aVar).e.readString();
        }
        iconCompat.f2352j = string2;
        iconCompat.f2350h = PorterDuff.Mode.valueOf(iconCompat.f2351i);
        switch (iconCompat.f2344a) {
            case -1:
                Parcelable parcelable = iconCompat.f2347d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f2345b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f2347d;
                if (parcelable2 != null) {
                    iconCompat.f2345b = parcelable2;
                } else {
                    byte[] bArr3 = iconCompat.f2346c;
                    iconCompat.f2345b = bArr3;
                    iconCompat.f2344a = 3;
                    iconCompat.e = 0;
                    iconCompat.f2348f = bArr3.length;
                }
                return iconCompat;
            case 2:
            case 4:
            case k.STRING_SET_FIELD_NUMBER /* 6 */:
                String str = new String(iconCompat.f2346c, Charset.forName("UTF-16"));
                iconCompat.f2345b = str;
                if (iconCompat.f2344a == 2 && iconCompat.f2352j == null) {
                    iconCompat.f2352j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f2345b = iconCompat.f2346c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.getClass();
        iconCompat.f2351i = iconCompat.f2350h.name();
        switch (iconCompat.f2344a) {
            case -1:
                iconCompat.f2347d = (Parcelable) iconCompat.f2345b;
                break;
            case 1:
            case 5:
                iconCompat.f2347d = (Parcelable) iconCompat.f2345b;
                break;
            case 2:
                iconCompat.f2346c = ((String) iconCompat.f2345b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f2346c = (byte[]) iconCompat.f2345b;
                break;
            case 4:
            case k.STRING_SET_FIELD_NUMBER /* 6 */:
                iconCompat.f2346c = iconCompat.f2345b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i3 = iconCompat.f2344a;
        if (-1 != i3) {
            aVar.h(1);
            ((b) aVar).e.writeInt(i3);
        }
        byte[] bArr = iconCompat.f2346c;
        if (bArr != null) {
            aVar.h(2);
            int length = bArr.length;
            Parcel parcel = ((b) aVar).e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f2347d;
        if (parcelable != null) {
            aVar.h(3);
            ((b) aVar).e.writeParcelable(parcelable, 0);
        }
        int i4 = iconCompat.e;
        if (i4 != 0) {
            aVar.h(4);
            ((b) aVar).e.writeInt(i4);
        }
        int i5 = iconCompat.f2348f;
        if (i5 != 0) {
            aVar.h(5);
            ((b) aVar).e.writeInt(i5);
        }
        ColorStateList colorStateList = iconCompat.f2349g;
        if (colorStateList != null) {
            aVar.h(6);
            ((b) aVar).e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.f2351i;
        if (str != null) {
            aVar.h(7);
            ((b) aVar).e.writeString(str);
        }
        String str2 = iconCompat.f2352j;
        if (str2 != null) {
            aVar.h(8);
            ((b) aVar).e.writeString(str2);
        }
    }
}
