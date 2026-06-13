package p004B;

import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import kz.oigroup.sapar.R;
import p008C.C0081e;
import p008C.C0086j;

/* JADX INFO: renamed from: B.b */
/* JADX INFO: loaded from: classes.dex */
public class C0049b {

    /* JADX INFO: renamed from: c */
    public static final View.AccessibilityDelegate f64c = new View.AccessibilityDelegate();

    /* JADX INFO: renamed from: a */
    public final View.AccessibilityDelegate f65a = f64c;

    /* JADX INFO: renamed from: b */
    public final C0048a f66b = new C0048a(this);

    /* JADX INFO: renamed from: a */
    public void mo145a(View view, AccessibilityEvent accessibilityEvent) {
        this.f65a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: b */
    public void mo146b(View view, C0086j c0086j) {
        this.f65a.onInitializeAccessibilityNodeInfo(view, c0086j.f105a);
    }

    /* JADX INFO: renamed from: c */
    public boolean mo147c(View view, int i3, Bundle bundle) {
        WeakReference weakReference;
        ClickableSpan clickableSpan;
        List listEmptyList = (List) view.getTag(R.id.tag_accessibility_actions);
        if (listEmptyList == null) {
            listEmptyList = Collections.emptyList();
        }
        boolean z3 = false;
        for (int i4 = 0; i4 < listEmptyList.size() && ((AccessibilityNodeInfo.AccessibilityAction) ((C0081e) listEmptyList.get(i4)).f102a).getId() != i3; i4++) {
        }
        boolean zPerformAccessibilityAction = this.f65a.performAccessibilityAction(view, i3, bundle);
        if (zPerformAccessibilityAction || i3 != R.id.accessibility_action_clickable_span || bundle == null) {
            return zPerformAccessibilityAction;
        }
        int i5 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
        if (sparseArray != null && (weakReference = (WeakReference) sparseArray.get(i5)) != null && (clickableSpan = (ClickableSpan) weakReference.get()) != null) {
            CharSequence text = view.createAccessibilityNodeInfo().getText();
            ClickableSpan[] clickableSpanArr = text instanceof Spanned ? (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class) : null;
            int i6 = 0;
            while (true) {
                if (clickableSpanArr == null || i6 >= clickableSpanArr.length) {
                    break;
                }
                if (clickableSpan.equals(clickableSpanArr[i6])) {
                    clickableSpan.onClick(view);
                    z3 = true;
                    break;
                }
                i6++;
            }
        }
        return z3;
    }
}
