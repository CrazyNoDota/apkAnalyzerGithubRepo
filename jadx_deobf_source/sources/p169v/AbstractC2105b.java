package p169v;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import p045M.C0510k;

/* JADX INFO: renamed from: v.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2105b {
    /* JADX INFO: renamed from: a */
    public static Uri m3958a(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return AbstractC2107d.m3966d(obj);
        }
        try {
            return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
        } catch (IllegalAccessException e) {
            Log.e("IconCompat", "Unable to get icon uri", e);
            return null;
        } catch (NoSuchMethodException e3) {
            Log.e("IconCompat", "Unable to get icon uri", e3);
            return null;
        } catch (InvocationTargetException e4) {
            Log.e("IconCompat", "Unable to get icon uri", e4);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Drawable m3959b(Icon icon, Context context) {
        return icon.loadDrawable(context);
    }

    /* JADX INFO: renamed from: c */
    public static Icon m3960c(IconCompat iconCompat, Context context) {
        Icon iconCreateWithBitmap;
        int i3 = iconCompat.f2460a;
        String strM3964b = null;
        inputStreamOpenInputStream = null;
        InputStream inputStreamOpenInputStream = null;
        strM3964b = null;
        strM3964b = null;
        switch (i3) {
            case -1:
                return (Icon) iconCompat.f2461b;
            case 0:
            default:
                throw new IllegalArgumentException("Unknown type");
            case 1:
                iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f2461b);
                break;
            case 2:
                if (i3 == -1) {
                    int i4 = Build.VERSION.SDK_INT;
                    Object obj = iconCompat.f2461b;
                    if (i4 >= 28) {
                        strM3964b = AbstractC2107d.m3964b(obj);
                    } else {
                        try {
                            strM3964b = (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
                        } catch (IllegalAccessException e) {
                            Log.e("IconCompat", "Unable to get icon package", e);
                        } catch (NoSuchMethodException e3) {
                            Log.e("IconCompat", "Unable to get icon package", e3);
                        } catch (InvocationTargetException e4) {
                            Log.e("IconCompat", "Unable to get icon package", e4);
                        }
                    }
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("called getResPackage() on " + iconCompat);
                    }
                    String str = iconCompat.f2469j;
                    strM3964b = (str == null || TextUtils.isEmpty(str)) ? ((String) iconCompat.f2461b).split(":", -1)[0] : iconCompat.f2469j;
                }
                iconCreateWithBitmap = Icon.createWithResource(strM3964b, iconCompat.f2464e);
                break;
            case 3:
                iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.f2461b, iconCompat.f2464e, iconCompat.f2465f);
                break;
            case 4:
                iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.f2461b);
                break;
            case 5:
                iconCreateWithBitmap = Build.VERSION.SDK_INT < 26 ? Icon.createWithBitmap(IconCompat.m1775a((Bitmap) iconCompat.f2461b, false)) : AbstractC2106c.m3962b((Bitmap) iconCompat.f2461b);
                break;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                if (Build.VERSION.SDK_INT >= 30) {
                    iconCreateWithBitmap = AbstractC2108e.m3967a(iconCompat.m1779e());
                } else {
                    if (context == null) {
                        throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.m1779e());
                    }
                    Uri uriM1779e = iconCompat.m1779e();
                    String scheme = uriM1779e.getScheme();
                    if ("content".equals(scheme) || "file".equals(scheme)) {
                        try {
                            inputStreamOpenInputStream = context.getContentResolver().openInputStream(uriM1779e);
                        } catch (Exception e5) {
                            Log.w("IconCompat", "Unable to load image from URI: " + uriM1779e, e5);
                        }
                        break;
                    } else {
                        try {
                            inputStreamOpenInputStream = new FileInputStream(new File((String) iconCompat.f2461b));
                        } catch (FileNotFoundException e6) {
                            Log.w("IconCompat", "Unable to load image from path: " + uriM1779e, e6);
                        }
                    }
                    if (inputStreamOpenInputStream == null) {
                        throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.m1779e());
                    }
                    if (Build.VERSION.SDK_INT < 26) {
                        iconCreateWithBitmap = Icon.createWithBitmap(IconCompat.m1775a(BitmapFactory.decodeStream(inputStreamOpenInputStream), false));
                    } else {
                        iconCreateWithBitmap = AbstractC2106c.m3962b(BitmapFactory.decodeStream(inputStreamOpenInputStream));
                    }
                }
                break;
        }
        ColorStateList colorStateList = iconCompat.f2466g;
        if (colorStateList != null) {
            iconCreateWithBitmap.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = iconCompat.f2467h;
        if (mode != IconCompat.f2459k) {
            iconCreateWithBitmap.setTintMode(mode);
        }
        return iconCreateWithBitmap;
    }
}
