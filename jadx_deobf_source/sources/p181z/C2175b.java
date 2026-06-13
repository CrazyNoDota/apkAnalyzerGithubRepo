package p181z;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: renamed from: z.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2175b {

    /* JADX INFO: renamed from: a */
    public final TextPaint f5856a;

    /* JADX INFO: renamed from: b */
    public final TextDirectionHeuristic f5857b;

    /* JADX INFO: renamed from: c */
    public final int f5858c;

    /* JADX INFO: renamed from: d */
    public final int f5859d;

    public C2175b(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC2174a.m4018d(textPaint).setBreakStrategy(i3).setHyphenationFrequency(i4).setTextDirection(textDirectionHeuristic).build();
        }
        this.f5856a = textPaint;
        this.f5857b = textDirectionHeuristic;
        this.f5858c = i3;
        this.f5859d = i4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2175b)) {
            return false;
        }
        C2175b c2175b = (C2175b) obj;
        if (this.f5858c == c2175b.f5858c && this.f5859d == c2175b.f5859d) {
            TextPaint textPaint = this.f5856a;
            float textSize = textPaint.getTextSize();
            TextPaint textPaint2 = c2175b.f5856a;
            return textSize == textPaint2.getTextSize() && textPaint.getTextScaleX() == textPaint2.getTextScaleX() && textPaint.getTextSkewX() == textPaint2.getTextSkewX() && textPaint.getLetterSpacing() == textPaint2.getLetterSpacing() && TextUtils.equals(textPaint.getFontFeatureSettings(), textPaint2.getFontFeatureSettings()) && textPaint.getFlags() == textPaint2.getFlags() && textPaint.getTextLocales().equals(textPaint2.getTextLocales()) && (textPaint.getTypeface() != null ? textPaint.getTypeface().equals(textPaint2.getTypeface()) : textPaint2.getTypeface() == null) && this.f5857b == c2175b.f5857b;
        }
        return false;
    }

    public final int hashCode() {
        TextPaint textPaint = this.f5856a;
        return Objects.hash(Float.valueOf(textPaint.getTextSize()), Float.valueOf(textPaint.getTextScaleX()), Float.valueOf(textPaint.getTextSkewX()), Float.valueOf(textPaint.getLetterSpacing()), Integer.valueOf(textPaint.getFlags()), textPaint.getTextLocales(), textPaint.getTypeface(), Boolean.valueOf(textPaint.isElegantTextHeight()), this.f5857b, Integer.valueOf(this.f5858c), Integer.valueOf(this.f5859d));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        StringBuilder sb2 = new StringBuilder("textSize=");
        TextPaint textPaint = this.f5856a;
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
        sb.append(", textDir=" + this.f5857b);
        sb.append(", breakStrategy=" + this.f5858c);
        sb.append(", hyphenationFrequency=" + this.f5859d);
        sb.append("}");
        return sb.toString();
    }

    public C2175b(PrecomputedText.Params params) {
        this.f5856a = params.getTextPaint();
        this.f5857b = params.getTextDirection();
        this.f5858c = params.getBreakStrategy();
        this.f5859d = params.getHyphenationFrequency();
    }
}
