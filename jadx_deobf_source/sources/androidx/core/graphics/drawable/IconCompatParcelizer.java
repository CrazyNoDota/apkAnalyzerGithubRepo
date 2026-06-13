package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;
import p045M.C0510k;
import p089Z.AbstractC0864a;
import p089Z.C0865b;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(AbstractC0864a abstractC0864a) {
        IconCompat iconCompat = new IconCompat();
        int i3 = iconCompat.f2460a;
        if (abstractC0864a.mo1562e(1)) {
            i3 = ((C0865b) abstractC0864a).f2130e.readInt();
        }
        iconCompat.f2460a = i3;
        byte[] bArr = iconCompat.f2462c;
        if (abstractC0864a.mo1562e(2)) {
            Parcel parcel = ((C0865b) abstractC0864a).f2130e;
            int i4 = parcel.readInt();
            if (i4 < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i4];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f2462c = bArr;
        iconCompat.f2463d = abstractC0864a.m1563f(iconCompat.f2463d, 3);
        int i5 = iconCompat.f2464e;
        if (abstractC0864a.mo1562e(4)) {
            i5 = ((C0865b) abstractC0864a).f2130e.readInt();
        }
        iconCompat.f2464e = i5;
        int i6 = iconCompat.f2465f;
        if (abstractC0864a.mo1562e(5)) {
            i6 = ((C0865b) abstractC0864a).f2130e.readInt();
        }
        iconCompat.f2465f = i6;
        iconCompat.f2466g = (ColorStateList) abstractC0864a.m1563f(iconCompat.f2466g, 6);
        String string = iconCompat.f2468i;
        if (abstractC0864a.mo1562e(7)) {
            string = ((C0865b) abstractC0864a).f2130e.readString();
        }
        iconCompat.f2468i = string;
        String string2 = iconCompat.f2469j;
        if (abstractC0864a.mo1562e(8)) {
            string2 = ((C0865b) abstractC0864a).f2130e.readString();
        }
        iconCompat.f2469j = string2;
        iconCompat.f2467h = PorterDuff.Mode.valueOf(iconCompat.f2468i);
        switch (iconCompat.f2460a) {
            case -1:
                Parcelable parcelable = iconCompat.f2463d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f2461b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f2463d;
                if (parcelable2 != null) {
                    iconCompat.f2461b = parcelable2;
                } else {
                    byte[] bArr3 = iconCompat.f2462c;
                    iconCompat.f2461b = bArr3;
                    iconCompat.f2460a = 3;
                    iconCompat.f2464e = 0;
                    iconCompat.f2465f = bArr3.length;
                }
                return iconCompat;
            case 2:
            case 4:
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                String str = new String(iconCompat.f2462c, Charset.forName("UTF-16"));
                iconCompat.f2461b = str;
                if (iconCompat.f2460a == 2 && iconCompat.f2469j == null) {
                    iconCompat.f2469j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f2461b = iconCompat.f2462c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, AbstractC0864a abstractC0864a) {
        abstractC0864a.getClass();
        iconCompat.f2468i = iconCompat.f2467h.name();
        switch (iconCompat.f2460a) {
            case -1:
                iconCompat.f2463d = (Parcelable) iconCompat.f2461b;
                break;
            case 1:
            case 5:
                iconCompat.f2463d = (Parcelable) iconCompat.f2461b;
                break;
            case 2:
                iconCompat.f2462c = ((String) iconCompat.f2461b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f2462c = (byte[]) iconCompat.f2461b;
                break;
            case 4:
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                iconCompat.f2462c = iconCompat.f2461b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i3 = iconCompat.f2460a;
        if (-1 != i3) {
            abstractC0864a.mo1565h(1);
            ((C0865b) abstractC0864a).f2130e.writeInt(i3);
        }
        byte[] bArr = iconCompat.f2462c;
        if (bArr != null) {
            abstractC0864a.mo1565h(2);
            int length = bArr.length;
            Parcel parcel = ((C0865b) abstractC0864a).f2130e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f2463d;
        if (parcelable != null) {
            abstractC0864a.mo1565h(3);
            ((C0865b) abstractC0864a).f2130e.writeParcelable(parcelable, 0);
        }
        int i4 = iconCompat.f2464e;
        if (i4 != 0) {
            abstractC0864a.mo1565h(4);
            ((C0865b) abstractC0864a).f2130e.writeInt(i4);
        }
        int i5 = iconCompat.f2465f;
        if (i5 != 0) {
            abstractC0864a.mo1565h(5);
            ((C0865b) abstractC0864a).f2130e.writeInt(i5);
        }
        ColorStateList colorStateList = iconCompat.f2466g;
        if (colorStateList != null) {
            abstractC0864a.mo1565h(6);
            ((C0865b) abstractC0864a).f2130e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.f2468i;
        if (str != null) {
            abstractC0864a.mo1565h(7);
            ((C0865b) abstractC0864a).f2130e.writeString(str);
        }
        String str2 = iconCompat.f2469j;
        if (str2 != null) {
            abstractC0864a.mo1565h(8);
            ((C0865b) abstractC0864a).f2130e.writeString(str2);
        }
    }
}
