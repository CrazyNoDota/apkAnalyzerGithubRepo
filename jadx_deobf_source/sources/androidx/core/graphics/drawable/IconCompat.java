package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.lang.reflect.InvocationTargetException;
import p045M.C0510k;
import p169v.AbstractC2105b;
import p169v.AbstractC2107d;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k */
    public static final PorterDuff.Mode f2459k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a */
    public int f2460a;

    /* JADX INFO: renamed from: b */
    public Object f2461b;

    /* JADX INFO: renamed from: c */
    public byte[] f2462c;

    /* JADX INFO: renamed from: d */
    public Parcelable f2463d;

    /* JADX INFO: renamed from: e */
    public int f2464e;

    /* JADX INFO: renamed from: f */
    public int f2465f;

    /* JADX INFO: renamed from: g */
    public ColorStateList f2466g;

    /* JADX INFO: renamed from: h */
    public PorterDuff.Mode f2467h;

    /* JADX INFO: renamed from: i */
    public String f2468i;

    /* JADX INFO: renamed from: j */
    public String f2469j;

    public IconCompat() {
        this.f2460a = -1;
        this.f2462c = null;
        this.f2463d = null;
        this.f2464e = 0;
        this.f2465f = 0;
        this.f2466g = null;
        this.f2467h = f2459k;
        this.f2468i = null;
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m1775a(Bitmap bitmap, boolean z3) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f2 = iMin;
        float f3 = 0.5f * f2;
        float f4 = 0.9166667f * f3;
        if (z3) {
            float f5 = 0.010416667f * f2;
            paint.setColor(0);
            paint.setShadowLayer(f5, 0.0f, f2 * 0.020833334f, 1023410176);
            canvas.drawCircle(f3, f3, f4, paint);
            paint.setShadowLayer(f5, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f3, f3, f4, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f3, f3, f4, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: b */
    public static IconCompat m1776b(int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f2464e = i3;
        iconCompat.f2461b = "";
        iconCompat.f2469j = "";
        return iconCompat;
    }

    /* JADX INFO: renamed from: c */
    public final int m1777c() {
        int i3 = this.f2460a;
        if (i3 != -1) {
            if (i3 == 2) {
                return this.f2464e;
            }
            throw new IllegalStateException("called getResId() on " + this);
        }
        int i4 = Build.VERSION.SDK_INT;
        Object obj = this.f2461b;
        if (i4 >= 28) {
            return AbstractC2107d.m3963a(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
        } catch (IllegalAccessException e) {
            Log.e("IconCompat", "Unable to get icon resource", e);
            return 0;
        } catch (NoSuchMethodException e3) {
            Log.e("IconCompat", "Unable to get icon resource", e3);
            return 0;
        } catch (InvocationTargetException e4) {
            Log.e("IconCompat", "Unable to get icon resource", e4);
            return 0;
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m1778d() {
        int i3 = this.f2460a;
        if (i3 != -1) {
            return i3;
        }
        int i4 = Build.VERSION.SDK_INT;
        Object obj = this.f2461b;
        if (i4 >= 28) {
            return AbstractC2107d.m3965c(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
        } catch (IllegalAccessException e) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e);
            return -1;
        } catch (NoSuchMethodException e3) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e3);
            return -1;
        } catch (InvocationTargetException e4) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e4);
            return -1;
        }
    }

    /* JADX INFO: renamed from: e */
    public final Uri m1779e() {
        int i3 = this.f2460a;
        if (i3 == -1) {
            return AbstractC2105b.m3958a(this.f2461b);
        }
        if (i3 == 4 || i3 == 6) {
            return Uri.parse((String) this.f2461b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    public final String toString() {
        String str;
        if (this.f2460a == -1) {
            return String.valueOf(this.f2461b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f2460a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f2460a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f2461b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f2461b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f2469j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(m1777c())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f2464e);
                if (this.f2465f != 0) {
                    sb.append(" off=");
                    sb.append(this.f2465f);
                }
                break;
            case 4:
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                sb.append(" uri=");
                sb.append(this.f2461b);
                break;
        }
        if (this.f2466g != null) {
            sb.append(" tint=");
            sb.append(this.f2466g);
        }
        if (this.f2467h != f2459k) {
            sb.append(" mode=");
            sb.append(this.f2467h);
        }
        sb.append(")");
        return sb.toString();
    }

    public IconCompat(int i3) {
        this.f2462c = null;
        this.f2463d = null;
        this.f2464e = 0;
        this.f2465f = 0;
        this.f2466g = null;
        this.f2467h = f2459k;
        this.f2468i = null;
        this.f2460a = i3;
    }
}
