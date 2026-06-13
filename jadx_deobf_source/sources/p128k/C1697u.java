package p128k;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: k.u */
/* JADX INFO: loaded from: classes.dex */
public final class C1697u {

    /* JADX INFO: renamed from: k */
    public static final RectF f4690k = new RectF();

    /* JADX INFO: renamed from: l */
    public static final ConcurrentHashMap f4691l = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public int f4692a = 0;

    /* JADX INFO: renamed from: b */
    public boolean f4693b = false;

    /* JADX INFO: renamed from: c */
    public float f4694c = -1.0f;

    /* JADX INFO: renamed from: d */
    public float f4695d = -1.0f;

    /* JADX INFO: renamed from: e */
    public float f4696e = -1.0f;

    /* JADX INFO: renamed from: f */
    public int[] f4697f = new int[0];

    /* JADX INFO: renamed from: g */
    public boolean f4698g = false;

    /* JADX INFO: renamed from: h */
    public TextPaint f4699h;

    /* JADX INFO: renamed from: i */
    public final TextView f4700i;

    /* JADX INFO: renamed from: j */
    public final Context f4701j;

    static {
        new ConcurrentHashMap();
    }

    public C1697u(TextView textView) {
        this.f4700i = textView;
        this.f4701j = textView.getContext();
    }

    /* JADX INFO: renamed from: b */
    public static int[] m3599b(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i3 : iArr) {
            if (i3 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i3)) < 0) {
                arrayList.add(Integer.valueOf(i3));
            }
        }
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i4 = 0; i4 < size; i4++) {
            iArr2[i4] = ((Integer) arrayList.get(i4)).intValue();
        }
        return iArr2;
    }

    /* JADX INFO: renamed from: d */
    public static Method m3600d(String str) {
        try {
            ConcurrentHashMap concurrentHashMap = f4691l;
            Method declaredMethod = (Method) concurrentHashMap.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, null)) != null) {
                declaredMethod.setAccessible(true);
                concurrentHashMap.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception e) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static Object m3601e(Object obj, String str, Object obj2) {
        try {
            return m3600d(str).invoke(obj, null);
        } catch (Exception e) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e);
            return obj2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3602a() {
        if (this.f4692a != 0) {
            if (this.f4693b) {
                if (this.f4700i.getMeasuredHeight() <= 0 || this.f4700i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = Build.VERSION.SDK_INT >= 29 ? this.f4700i.isHorizontallyScrollable() : ((Boolean) m3601e(this.f4700i, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue() ? 1048576 : (this.f4700i.getMeasuredWidth() - this.f4700i.getTotalPaddingLeft()) - this.f4700i.getTotalPaddingRight();
                int height = (this.f4700i.getHeight() - this.f4700i.getCompoundPaddingBottom()) - this.f4700i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f4690k;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fM3603c = m3603c(rectF);
                        if (fM3603c != this.f4700i.getTextSize()) {
                            m3604f(0, fM3603c);
                        }
                    } finally {
                    }
                }
            }
            this.f4693b = true;
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m3603c(RectF rectF) {
        TextDirectionHeuristic textDirectionHeuristic;
        CharSequence transformation;
        int length = this.f4697f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i3 = length - 1;
        int i4 = 1;
        int i5 = 0;
        while (i4 <= i3) {
            int i6 = (i4 + i3) / 2;
            int i7 = this.f4697f[i6];
            TextView textView = this.f4700i;
            CharSequence text = textView.getText();
            TransformationMethod transformationMethod = textView.getTransformationMethod();
            if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, textView)) != null) {
                text = transformation;
            }
            int i8 = Build.VERSION.SDK_INT;
            int maxLines = textView.getMaxLines();
            TextPaint textPaint = this.f4699h;
            if (textPaint == null) {
                this.f4699h = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.f4699h.set(textView.getPaint());
            this.f4699h.setTextSize(i7);
            Layout.Alignment alignment = (Layout.Alignment) m3601e(textView, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL);
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(text, 0, text.length(), this.f4699h, Math.round(rectF.right));
            builderObtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency()).setMaxLines(maxLines == -1 ? Integer.MAX_VALUE : maxLines);
            if (i8 >= 29) {
                try {
                    textDirectionHeuristic = textView.getTextDirectionHeuristic();
                } catch (ClassCastException unused) {
                    Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
                }
            } else {
                textDirectionHeuristic = (TextDirectionHeuristic) m3601e(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR);
            }
            builderObtain.setTextDirection(textDirectionHeuristic);
            StaticLayout staticLayoutBuild = builderObtain.build();
            if ((maxLines == -1 || (staticLayoutBuild.getLineCount() <= maxLines && staticLayoutBuild.getLineEnd(staticLayoutBuild.getLineCount() - 1) == text.length())) && staticLayoutBuild.getHeight() <= rectF.bottom) {
                int i9 = i6 + 1;
                i5 = i4;
                i4 = i9;
            } else {
                i5 = i6 - 1;
                i3 = i5;
            }
        }
        return this.f4697f[i5];
    }

    /* JADX INFO: renamed from: f */
    public final void m3604f(int i3, float f2) {
        Context context = this.f4701j;
        float fApplyDimension = TypedValue.applyDimension(i3, f2, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        TextView textView = this.f4700i;
        if (fApplyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(fApplyDimension);
            boolean zIsInLayout = textView.isInLayout();
            if (textView.getLayout() != null) {
                this.f4693b = false;
                try {
                    Method methodM3600d = m3600d("nullLayouts");
                    if (methodM3600d != null) {
                        methodM3600d.invoke(textView, null);
                    }
                } catch (Exception e) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e);
                }
                if (zIsInLayout) {
                    textView.forceLayout();
                } else {
                    textView.requestLayout();
                }
                textView.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m3605g() {
        if (this.f4692a == 1) {
            if (!this.f4698g || this.f4697f.length == 0) {
                int iFloor = ((int) Math.floor((this.f4696e - this.f4695d) / this.f4694c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i3 = 0; i3 < iFloor; i3++) {
                    iArr[i3] = Math.round((i3 * this.f4694c) + this.f4695d);
                }
                this.f4697f = m3599b(iArr);
            }
            this.f4693b = true;
        } else {
            this.f4693b = false;
        }
        return this.f4693b;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m3606h() {
        boolean z3 = this.f4697f.length > 0;
        this.f4698g = z3;
        if (z3) {
            this.f4692a = 1;
            this.f4695d = r0[0];
            this.f4696e = r0[r1 - 1];
            this.f4694c = -1.0f;
        }
        return z3;
    }

    /* JADX INFO: renamed from: i */
    public final void m3607i(float f2, float f3, float f4) {
        if (f2 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f2 + "px) is less or equal to (0px)");
        }
        if (f3 <= f2) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f3 + "px) is less or equal to minimum auto-size text size (" + f2 + "px)");
        }
        if (f4 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f4 + "px) is less or equal to (0px)");
        }
        this.f4692a = 1;
        this.f4695d = f2;
        this.f4696e = f3;
        this.f4694c = f4;
        this.f4698g = false;
    }
}
