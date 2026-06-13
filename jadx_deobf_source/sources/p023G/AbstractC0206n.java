package p023G;

import android.icu.text.DecimalFormatSymbols;
import android.text.PrecomputedText;
import android.widget.TextView;

/* JADX INFO: renamed from: G.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0206n {
    /* JADX INFO: renamed from: b */
    public static String[] m607b(DecimalFormatSymbols decimalFormatSymbols) {
        return decimalFormatSymbols.getDigitStrings();
    }

    /* JADX INFO: renamed from: c */
    public static PrecomputedText.Params m608c(TextView textView) {
        return textView.getTextMetricsParams();
    }

    /* JADX INFO: renamed from: d */
    public static void m609d(TextView textView, int i3) {
        textView.setFirstBaselineToTopHeight(i3);
    }

    /* JADX INFO: renamed from: a */
    public static CharSequence m606a(PrecomputedText precomputedText) {
        return precomputedText;
    }
}
