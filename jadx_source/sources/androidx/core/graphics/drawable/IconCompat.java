package androidx.core.graphics.drawable;

import M.k;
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
import v.AbstractC0703b;
import v.AbstractC0705d;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f2343k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f2346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f2347d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2348f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f2349g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f2350h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2351i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f2352j;

    public IconCompat() {
        this.f2344a = -1;
        this.f2346c = null;
        this.f2347d = null;
        this.e = 0;
        this.f2348f = 0;
        this.f2349g = null;
        this.f2350h = f2343k;
        this.f2351i = null;
    }

    public static Bitmap a(Bitmap bitmap, boolean z3) {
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

    public static IconCompat b(int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.e = i3;
        iconCompat.f2345b = "";
        iconCompat.f2352j = "";
        return iconCompat;
    }

    public final int c() {
        int i3 = this.f2344a;
        if (i3 != -1) {
            if (i3 == 2) {
                return this.e;
            }
            throw new IllegalStateException("called getResId() on " + this);
        }
        int i4 = Build.VERSION.SDK_INT;
        Object obj = this.f2345b;
        if (i4 >= 28) {
            return AbstractC0705d.a(obj);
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

    public final int d() {
        int i3 = this.f2344a;
        if (i3 != -1) {
            return i3;
        }
        int i4 = Build.VERSION.SDK_INT;
        Object obj = this.f2345b;
        if (i4 >= 28) {
            return AbstractC0705d.c(obj);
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

    public final Uri e() {
        int i3 = this.f2344a;
        if (i3 == -1) {
            return AbstractC0703b.a(this.f2345b);
        }
        if (i3 == 4 || i3 == 6) {
            return Uri.parse((String) this.f2345b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    public final String toString() {
        String str;
        if (this.f2344a == -1) {
            return String.valueOf(this.f2345b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f2344a) {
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
            case k.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f2344a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f2345b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f2345b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f2352j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(c())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.e);
                if (this.f2348f != 0) {
                    sb.append(" off=");
                    sb.append(this.f2348f);
                }
                break;
            case 4:
            case k.STRING_SET_FIELD_NUMBER /* 6 */:
                sb.append(" uri=");
                sb.append(this.f2345b);
                break;
        }
        if (this.f2349g != null) {
            sb.append(" tint=");
            sb.append(this.f2349g);
        }
        if (this.f2350h != f2343k) {
            sb.append(" mode=");
            sb.append(this.f2350h);
        }
        sb.append(")");
        return sb.toString();
    }

    public IconCompat(int i3) {
        this.f2346c = null;
        this.f2347d = null;
        this.e = 0;
        this.f2348f = 0;
        this.f2349g = null;
        this.f2350h = f2343k;
        this.f2351i = null;
        this.f2344a = i3;
    }
}
