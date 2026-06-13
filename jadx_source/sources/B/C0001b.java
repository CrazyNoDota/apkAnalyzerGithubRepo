package B;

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

/* JADX INFO: renamed from: B.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0001b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final View.AccessibilityDelegate f60c = new View.AccessibilityDelegate();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View.AccessibilityDelegate f61a = f60c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0000a f62b = new C0000a(this);

    public void a(View view, AccessibilityEvent accessibilityEvent) {
        this.f61a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void b(View view, C.j jVar) {
        this.f61a.onInitializeAccessibilityNodeInfo(view, jVar.f97a);
    }

    public boolean c(View view, int i3, Bundle bundle) {
        WeakReference weakReference;
        ClickableSpan clickableSpan;
        List listEmptyList = (List) view.getTag(R.id.tag_accessibility_actions);
        if (listEmptyList == null) {
            listEmptyList = Collections.emptyList();
        }
        boolean z3 = false;
        for (int i4 = 0; i4 < listEmptyList.size() && ((AccessibilityNodeInfo.AccessibilityAction) ((C.e) listEmptyList.get(i4)).f94a).getId() != i3; i4++) {
        }
        boolean zPerformAccessibilityAction = this.f61a.performAccessibilityAction(view, i3, bundle);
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
