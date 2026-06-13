package z;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: renamed from: z.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0741b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f5592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextDirectionHeuristic f5593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5595d;

    public C0741b(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC0740a.d(textPaint).setBreakStrategy(i3).setHyphenationFrequency(i4).setTextDirection(textDirectionHeuristic).build();
        }
        this.f5592a = textPaint;
        this.f5593b = textDirectionHeuristic;
        this.f5594c = i3;
        this.f5595d = i4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0741b)) {
            return false;
        }
        C0741b c0741b = (C0741b) obj;
        if (this.f5594c == c0741b.f5594c && this.f5595d == c0741b.f5595d) {
            TextPaint textPaint = this.f5592a;
            float textSize = textPaint.getTextSize();
            TextPaint textPaint2 = c0741b.f5592a;
            return textSize == textPaint2.getTextSize() && textPaint.getTextScaleX() == textPaint2.getTextScaleX() && textPaint.getTextSkewX() == textPaint2.getTextSkewX() && textPaint.getLetterSpacing() == textPaint2.getLetterSpacing() && TextUtils.equals(textPaint.getFontFeatureSettings(), textPaint2.getFontFeatureSettings()) && textPaint.getFlags() == textPaint2.getFlags() && textPaint.getTextLocales().equals(textPaint2.getTextLocales()) && (textPaint.getTypeface() != null ? textPaint.getTypeface().equals(textPaint2.getTypeface()) : textPaint2.getTypeface() == null) && this.f5593b == c0741b.f5593b;
        }
        return false;
    }

    public final int hashCode() {
        TextPaint textPaint = this.f5592a;
        return Objects.hash(Float.valueOf(textPaint.getTextSize()), Float.valueOf(textPaint.getTextScaleX()), Float.valueOf(textPaint.getTextSkewX()), Float.valueOf(textPaint.getLetterSpacing()), Integer.valueOf(textPaint.getFlags()), textPaint.getTextLocales(), textPaint.getTypeface(), Boolean.valueOf(textPaint.isElegantTextHeight()), this.f5593b, Integer.valueOf(this.f5594c), Integer.valueOf(this.f5595d));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        StringBuilder sb2 = new StringBuilder("textSize=");
        TextPaint textPaint = this.f5592a;
        sb2.append(textPaint.getTextSize());
        sb.append(sb2.toString());
        sb.append(", textScaleX=" + textPaint.getTextScaleX());
        sb.append(", textSkewX=" + textPaint.getTextSkewX());
        int i3 = Build.VERSION.SDK_INT;
        sb.append(", letterSpacing=" + textPaint.getLetterSpacing());
        sb.append(", elegantTextHeight=" + textPaint.isElegantTextHeight());
        sb.append(", textLocale=" + textPaint.getTextLocales());
        sb.append(", typeface=" + textPaint.getTypeface());
        if (i3 >= 26) {
            sb.append(", variationSettings=" + textPaint.getFontVariationSettings());
        }
        sb.append(", textDir=" + this.f5593b);
        sb.append(", breakStrategy=" + this.f5594c);
        sb.append(", hyphenationFrequency=" + this.f5595d);
        sb.append("}");
        return sb.toString();
    }

    public C0741b(PrecomputedText.Params params) {
        this.f5592a = params.getTextPaint();
        this.f5593b = params.getTextDirection();
        this.f5594c = params.getBreakStrategy();
        this.f5595d = params.getHyphenationFrequency();
    }
}
