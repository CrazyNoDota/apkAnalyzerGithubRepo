package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import kz.oigroup.sapar.R;
import p004B.AbstractC0024B;
import p009C0.C0098d;
import p027H.AbstractC0245c;
import p091a.AbstractC0872a;
import p110f.AbstractC1345a;
import p120i.InterfaceC1408a;
import p128k.AbstractC1635D;
import p128k.AbstractC1681m;
import p128k.C1636E;
import p128k.C1648Q;
import p128k.C1652V;
import p128k.C1653W;
import p128k.C1654X;
import p128k.C1660b0;
import p128k.C1662c0;
import p128k.InterfaceC1655Y;
import p128k.InterfaceC1656Z;
import p128k.InterfaceC1658a0;
import p128k.RunnableC1649S;
import p128k.ViewOnClickListenerC1668f0;
import p128k.ViewOnFocusChangeListenerC1650T;
import p128k.ViewOnLayoutChangeListenerC1651U;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends AbstractC1635D implements InterfaceC1408a {

    /* JADX INFO: renamed from: l0 */
    public static final C1654X f2322l0;

    /* JADX INFO: renamed from: A */
    public final ImageView f2323A;

    /* JADX INFO: renamed from: B */
    public final ImageView f2324B;

    /* JADX INFO: renamed from: C */
    public final View f2325C;

    /* JADX INFO: renamed from: D */
    public C1662c0 f2326D;

    /* JADX INFO: renamed from: E */
    public final Rect f2327E;

    /* JADX INFO: renamed from: F */
    public final Rect f2328F;

    /* JADX INFO: renamed from: G */
    public final int[] f2329G;

    /* JADX INFO: renamed from: H */
    public final int[] f2330H;

    /* JADX INFO: renamed from: I */
    public final ImageView f2331I;

    /* JADX INFO: renamed from: J */
    public final Drawable f2332J;

    /* JADX INFO: renamed from: K */
    public final int f2333K;

    /* JADX INFO: renamed from: L */
    public final int f2334L;

    /* JADX INFO: renamed from: M */
    public final Intent f2335M;

    /* JADX INFO: renamed from: N */
    public final Intent f2336N;

    /* JADX INFO: renamed from: O */
    public final CharSequence f2337O;

    /* JADX INFO: renamed from: P */
    public View.OnFocusChangeListener f2338P;

    /* JADX INFO: renamed from: Q */
    public View.OnClickListener f2339Q;

    /* JADX INFO: renamed from: R */
    public boolean f2340R;

    /* JADX INFO: renamed from: S */
    public boolean f2341S;

    /* JADX INFO: renamed from: T */
    public AbstractC0245c f2342T;

    /* JADX INFO: renamed from: U */
    public boolean f2343U;

    /* JADX INFO: renamed from: V */
    public CharSequence f2344V;

    /* JADX INFO: renamed from: W */
    public boolean f2345W;

    /* JADX INFO: renamed from: a0 */
    public boolean f2346a0;

    /* JADX INFO: renamed from: b0 */
    public int f2347b0;

    /* JADX INFO: renamed from: c0 */
    public boolean f2348c0;

    /* JADX INFO: renamed from: d0 */
    public CharSequence f2349d0;

    /* JADX INFO: renamed from: e0 */
    public boolean f2350e0;

    /* JADX INFO: renamed from: f0 */
    public int f2351f0;

    /* JADX INFO: renamed from: g0 */
    public SearchableInfo f2352g0;

    /* JADX INFO: renamed from: h0 */
    public Bundle f2353h0;

    /* JADX INFO: renamed from: i0 */
    public final RunnableC1649S f2354i0;

    /* JADX INFO: renamed from: j0 */
    public final RunnableC1649S f2355j0;

    /* JADX INFO: renamed from: k0 */
    public final WeakHashMap f2356k0;

    /* JADX INFO: renamed from: u */
    public final SearchAutoComplete f2357u;

    /* JADX INFO: renamed from: v */
    public final View f2358v;

    /* JADX INFO: renamed from: w */
    public final View f2359w;

    /* JADX INFO: renamed from: x */
    public final View f2360x;

    /* JADX INFO: renamed from: y */
    public final ImageView f2361y;

    /* JADX INFO: renamed from: z */
    public final ImageView f2362z;

    public static class SearchAutoComplete extends AbstractC1681m {

        /* JADX INFO: renamed from: i */
        public int f2363i;

        /* JADX INFO: renamed from: j */
        public SearchView f2364j;

        /* JADX INFO: renamed from: k */
        public boolean f2365k;

        /* JADX INFO: renamed from: l */
        public final RunnableC0892c f2366l;

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2366l = new RunnableC0892c(this);
            this.f2363i = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i3 = configuration.screenWidthDp;
            int i4 = configuration.screenHeightDp;
            if (i3 >= 960 && i4 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i3 < 600) {
                return (i3 < 640 || i4 < 480) ? 160 : 192;
            }
            return 192;
        }

        @Override // android.widget.AutoCompleteTextView
        public final boolean enoughToFilter() {
            return this.f2363i <= 0 || super.enoughToFilter();
        }

        @Override // p128k.AbstractC1681m, android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f2365k) {
                RunnableC0892c runnableC0892c = this.f2366l;
                removeCallbacks(runnableC0892c);
                post(runnableC0892c);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onFocusChanged(boolean z3, int i3, Rect rect) {
            super.onFocusChanged(z3, i3, rect);
            SearchView searchView = this.f2364j;
            searchView.m1753u(searchView.f2341S);
            searchView.post(searchView.f2354i0);
            if (searchView.f2357u.hasFocus()) {
                searchView.m1742j();
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final boolean onKeyPreIme(int i3, KeyEvent keyEvent) {
            if (i3 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f2364j.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i3, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onWindowFocusChanged(boolean z3) {
            Method method;
            super.onWindowFocusChanged(z3);
            if (z3 && this.f2364j.hasFocus() && getVisibility() == 0) {
                this.f2365k = true;
                Context context = getContext();
                C1654X c1654x = SearchView.f2322l0;
                if (context.getResources().getConfiguration().orientation != 2 || (method = SearchView.f2322l0.f4540c) == null) {
                    return;
                }
                try {
                    method.invoke(this, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public final void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z3) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            RunnableC0892c runnableC0892c = this.f2366l;
            if (!z3) {
                this.f2365k = false;
                removeCallbacks(runnableC0892c);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f2365k = true;
                    return;
                }
                this.f2365k = false;
                removeCallbacks(runnableC0892c);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f2364j = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i3) {
            super.setThreshold(i3);
            this.f2363i = i3;
        }
    }

    static {
        C1654X c1654x = new C1654X();
        try {
            Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
            c1654x.f4538a = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException unused) {
        }
        try {
            Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
            c1654x.f4539b = declaredMethod2;
            declaredMethod2.setAccessible(true);
        } catch (NoSuchMethodException unused2) {
        }
        try {
            Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
            c1654x.f4540c = method;
            method.setAccessible(true);
        } catch (NoSuchMethodException unused3) {
        }
        f2322l0 = c1654x;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        SearchAutoComplete searchAutoComplete = this.f2357u;
        searchAutoComplete.setText(charSequence);
        searchAutoComplete.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.f2346a0 = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.f2357u;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.f2346a0 = false;
    }

    public int getImeOptions() {
        return this.f2357u.getImeOptions();
    }

    public int getInputType() {
        return this.f2357u.getInputType();
    }

    public int getMaxWidth() {
        return this.f2347b0;
    }

    public CharSequence getQuery() {
        return this.f2357u.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f2344V;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f2352g0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f2337O : getContext().getText(this.f2352g0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.f2334L;
    }

    public int getSuggestionRowLayout() {
        return this.f2333K;
    }

    public AbstractC0245c getSuggestionsAdapter() {
        return this.f2342T;
    }

    /* JADX INFO: renamed from: h */
    public final Intent m1740h(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f2349d0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f2353h0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.f2352g0.getSearchActivity());
        return intent;
    }

    /* JADX INFO: renamed from: i */
    public final Intent m1741i(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1073741824);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f2353h0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    /* JADX INFO: renamed from: j */
    public final void m1742j() {
        int i3 = Build.VERSION.SDK_INT;
        SearchAutoComplete searchAutoComplete = this.f2357u;
        if (i3 >= 29) {
            searchAutoComplete.refreshAutoCompleteResults();
            return;
        }
        C1654X c1654x = f2322l0;
        Method method = c1654x.f4538a;
        if (method != null) {
            try {
                method.invoke(searchAutoComplete, null);
            } catch (Exception unused) {
            }
        }
        Method method2 = c1654x.f4539b;
        if (method2 != null) {
            try {
                method2.invoke(searchAutoComplete, null);
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m1743k() {
        SearchAutoComplete searchAutoComplete = this.f2357u;
        if (!TextUtils.isEmpty(searchAutoComplete.getText())) {
            searchAutoComplete.setText("");
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
        } else if (this.f2340R) {
            clearFocus();
            m1753u(true);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m1744l(int i3) {
        int position;
        String strM3560h;
        Cursor cursor = this.f2342T.f482h;
        if (cursor != null && cursor.moveToPosition(i3)) {
            Intent intentM1740h = null;
            try {
                int i4 = ViewOnClickListenerC1668f0.f4559D;
                String strM3560h2 = ViewOnClickListenerC1668f0.m3560h(cursor, cursor.getColumnIndex("suggest_intent_action"));
                if (strM3560h2 == null) {
                    strM3560h2 = this.f2352g0.getSuggestIntentAction();
                }
                if (strM3560h2 == null) {
                    strM3560h2 = "android.intent.action.SEARCH";
                }
                String strM3560h3 = ViewOnClickListenerC1668f0.m3560h(cursor, cursor.getColumnIndex("suggest_intent_data"));
                if (strM3560h3 == null) {
                    strM3560h3 = this.f2352g0.getSuggestIntentData();
                }
                if (strM3560h3 != null && (strM3560h = ViewOnClickListenerC1668f0.m3560h(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                    strM3560h3 = strM3560h3 + "/" + Uri.encode(strM3560h);
                }
                intentM1740h = m1740h(strM3560h2, strM3560h3 == null ? null : Uri.parse(strM3560h3), ViewOnClickListenerC1668f0.m3560h(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), ViewOnClickListenerC1668f0.m3560h(cursor, cursor.getColumnIndex("suggest_intent_query")));
            } catch (RuntimeException e) {
                try {
                    position = cursor.getPosition();
                } catch (RuntimeException unused) {
                    position = -1;
                }
                Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e);
            }
            if (intentM1740h != null) {
                try {
                    getContext().startActivity(intentM1740h);
                } catch (RuntimeException e3) {
                    Log.e("SearchView", "Failed launch activity: " + intentM1740h, e3);
                }
            }
        }
        SearchAutoComplete searchAutoComplete = this.f2357u;
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    /* JADX INFO: renamed from: m */
    public final void m1745m(int i3) {
        Editable text = this.f2357u.getText();
        Cursor cursor = this.f2342T.f482h;
        if (cursor == null) {
            return;
        }
        if (!cursor.moveToPosition(i3)) {
            setQuery(text);
            return;
        }
        String strMo661c = this.f2342T.mo661c(cursor);
        if (strMo661c != null) {
            setQuery(strMo661c);
        } else {
            setQuery(text);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m1746n(CharSequence charSequence) {
        setQuery(charSequence);
    }

    /* JADX INFO: renamed from: o */
    public final void m1747o() {
        SearchAutoComplete searchAutoComplete = this.f2357u;
        Editable text = searchAutoComplete.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.f2352g0 != null) {
            getContext().startActivity(m1740h("android.intent.action.SEARCH", null, null, text.toString()));
        }
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f2354i0);
        post(this.f2355j0);
        super.onDetachedFromWindow();
    }

    @Override // p128k.AbstractC1635D, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        super.onLayout(z3, i3, i4, i5, i6);
        if (z3) {
            int[] iArr = this.f2329G;
            SearchAutoComplete searchAutoComplete = this.f2357u;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.f2330H;
            getLocationInWindow(iArr2);
            int i7 = iArr[1] - iArr2[1];
            int i8 = iArr[0] - iArr2[0];
            int width = searchAutoComplete.getWidth() + i8;
            int height = searchAutoComplete.getHeight() + i7;
            Rect rect = this.f2327E;
            rect.set(i8, i7, width, height);
            int i9 = rect.left;
            int i10 = rect.right;
            int i11 = i6 - i4;
            Rect rect2 = this.f2328F;
            rect2.set(i9, 0, i10, i11);
            C1662c0 c1662c0 = this.f2326D;
            if (c1662c0 == null) {
                C1662c0 c1662c02 = new C1662c0(rect2, rect, searchAutoComplete);
                this.f2326D = c1662c02;
                setTouchDelegate(c1662c02);
            } else {
                c1662c0.f4547b.set(rect2);
                Rect rect3 = c1662c0.f4549d;
                rect3.set(rect2);
                int i12 = -c1662c0.f4550e;
                rect3.inset(i12, i12);
                c1662c0.f4548c.set(rect);
            }
        }
    }

    @Override // p128k.AbstractC1635D, android.view.View
    public final void onMeasure(int i3, int i4) {
        int i5;
        if (this.f2341S) {
            super.onMeasure(i3, i4);
            return;
        }
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (mode == Integer.MIN_VALUE) {
            int i6 = this.f2347b0;
            size = i6 > 0 ? Math.min(i6, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f2347b0;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i5 = this.f2347b0) > 0) {
            size = Math.min(i5, size);
        }
        int mode2 = View.MeasureSpec.getMode(i4);
        int size2 = View.MeasureSpec.getSize(i4);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C1660b0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C1660b0 c1660b0 = (C1660b0) parcelable;
        super.onRestoreInstanceState(c1660b0.f511a);
        m1753u(c1660b0.f4543c);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C1660b0 c1660b0 = new C1660b0(super.onSaveInstanceState());
        c1660b0.f4543c = this.f2341S;
        return c1660b0;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
        post(this.f2354i0);
    }

    /* JADX INFO: renamed from: p */
    public final void m1748p() {
        boolean zIsEmpty = TextUtils.isEmpty(this.f2357u.getText());
        int i3 = (!zIsEmpty || (this.f2340R && !this.f2350e0)) ? 0 : 8;
        ImageView imageView = this.f2323A;
        imageView.setVisibility(i3);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m1749q() {
        int[] iArr = this.f2357u.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f2359w.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f2360x.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: r */
    public final void m1750r() {
        CharSequence queryHint = getQueryHint();
        CharSequence charSequence = queryHint;
        if (queryHint == null) {
            charSequence = "";
        }
        boolean z3 = this.f2340R;
        SearchAutoComplete searchAutoComplete = this.f2357u;
        CharSequence charSequence2 = charSequence;
        if (z3) {
            Drawable drawable = this.f2332J;
            charSequence2 = charSequence;
            if (drawable != null) {
                int textSize = (int) (((double) searchAutoComplete.getTextSize()) * 1.25d);
                drawable.setBounds(0, 0, textSize, textSize);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
                spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
                spannableStringBuilder.append(charSequence);
                charSequence2 = spannableStringBuilder;
            }
        }
        searchAutoComplete.setHint(charSequence2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i3, Rect rect) {
        if (this.f2346a0 || !isFocusable()) {
            return false;
        }
        if (this.f2341S) {
            return super.requestFocus(i3, rect);
        }
        boolean zRequestFocus = this.f2357u.requestFocus(i3, rect);
        if (zRequestFocus) {
            m1753u(false);
        }
        return zRequestFocus;
    }

    /* JADX INFO: renamed from: s */
    public final void m1751s() {
        this.f2360x.setVisibility(((this.f2343U || this.f2348c0) && !this.f2341S && (this.f2362z.getVisibility() == 0 || this.f2324B.getVisibility() == 0)) ? 0 : 8);
    }

    public void setAppSearchData(Bundle bundle) {
        this.f2353h0 = bundle;
    }

    public void setIconified(boolean z3) {
        if (z3) {
            m1743k();
            return;
        }
        m1753u(false);
        SearchAutoComplete searchAutoComplete = this.f2357u;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f2339Q;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z3) {
        if (this.f2340R == z3) {
            return;
        }
        this.f2340R = z3;
        m1753u(z3);
        m1750r();
    }

    public void setImeOptions(int i3) {
        this.f2357u.setImeOptions(i3);
    }

    public void setInputType(int i3) {
        this.f2357u.setInputType(i3);
    }

    public void setMaxWidth(int i3) {
        this.f2347b0 = i3;
        requestLayout();
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f2338P = onFocusChangeListener;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f2339Q = onClickListener;
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f2344V = charSequence;
        m1750r();
    }

    public void setQueryRefinementEnabled(boolean z3) {
        this.f2345W = z3;
        AbstractC0245c abstractC0245c = this.f2342T;
        if (abstractC0245c instanceof ViewOnClickListenerC1668f0) {
            ((ViewOnClickListenerC1668f0) abstractC0245c).f4571v = z3 ? 2 : 1;
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f2352g0 = searchableInfo;
        Intent intent = null;
        SearchAutoComplete searchAutoComplete = this.f2357u;
        if (searchableInfo != null) {
            searchAutoComplete.setThreshold(searchableInfo.getSuggestThreshold());
            searchAutoComplete.setImeOptions(this.f2352g0.getImeOptions());
            int inputType = this.f2352g0.getInputType();
            if ((inputType & 15) == 1) {
                inputType &= -65537;
                if (this.f2352g0.getSuggestAuthority() != null) {
                    inputType |= 589824;
                }
            }
            searchAutoComplete.setInputType(inputType);
            AbstractC0245c abstractC0245c = this.f2342T;
            if (abstractC0245c != null) {
                abstractC0245c.mo660b(null);
            }
            if (this.f2352g0.getSuggestAuthority() != null) {
                ViewOnClickListenerC1668f0 viewOnClickListenerC1668f0 = new ViewOnClickListenerC1668f0(getContext(), this, this.f2352g0, this.f2356k0);
                this.f2342T = viewOnClickListenerC1668f0;
                searchAutoComplete.setAdapter(viewOnClickListenerC1668f0);
                ((ViewOnClickListenerC1668f0) this.f2342T).f4571v = this.f2345W ? 2 : 1;
            }
            m1750r();
        }
        SearchableInfo searchableInfo2 = this.f2352g0;
        boolean z3 = false;
        if (searchableInfo2 != null && searchableInfo2.getVoiceSearchEnabled()) {
            if (this.f2352g0.getVoiceSearchLaunchWebSearch()) {
                intent = this.f2335M;
            } else if (this.f2352g0.getVoiceSearchLaunchRecognizer()) {
                intent = this.f2336N;
            }
            if (intent != null) {
                z3 = getContext().getPackageManager().resolveActivity(intent, 65536) != null;
            }
        }
        this.f2348c0 = z3;
        if (z3) {
            searchAutoComplete.setPrivateImeOptions("nm");
        }
        m1753u(this.f2341S);
    }

    public void setSubmitButtonEnabled(boolean z3) {
        this.f2343U = z3;
        m1753u(this.f2341S);
    }

    public void setSuggestionsAdapter(AbstractC0245c abstractC0245c) {
        this.f2342T = abstractC0245c;
        this.f2357u.setAdapter(abstractC0245c);
    }

    /* JADX INFO: renamed from: t */
    public final void m1752t(boolean z3) {
        boolean z4 = this.f2343U;
        this.f2362z.setVisibility((!z4 || !(z4 || this.f2348c0) || this.f2341S || !hasFocus() || (!z3 && this.f2348c0)) ? 8 : 0);
    }

    /* JADX INFO: renamed from: u */
    public final void m1753u(boolean z3) {
        this.f2341S = z3;
        int i3 = 8;
        int i4 = z3 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f2357u.getText());
        this.f2361y.setVisibility(i4);
        m1752t(!zIsEmpty);
        this.f2358v.setVisibility(z3 ? 8 : 0);
        ImageView imageView = this.f2331I;
        imageView.setVisibility((imageView.getDrawable() == null || this.f2340R) ? 8 : 0);
        m1748p();
        if (this.f2348c0 && !this.f2341S && zIsEmpty) {
            this.f2362z.setVisibility(8);
            i3 = 0;
        }
        this.f2324B.setVisibility(i3);
        m1751s();
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f2327E = new Rect();
        this.f2328F = new Rect();
        this.f2329G = new int[2];
        this.f2330H = new int[2];
        this.f2354i0 = new RunnableC1649S(this, 0);
        this.f2355j0 = new RunnableC1649S(this, 1);
        this.f2356k0 = new WeakHashMap();
        ViewOnClickListenerC0890a viewOnClickListenerC0890a = new ViewOnClickListenerC0890a(this);
        ViewOnKeyListenerC0891b viewOnKeyListenerC0891b = new ViewOnKeyListenerC0891b(this);
        C1652V c1652v = new C1652V(this);
        C1653W c1653w = new C1653W(this);
        C1636E c1636e = new C1636E(1, this);
        C1648Q c1648q = new C1648Q(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1345a.f3538q, i3, 0);
        C0098d c0098d = new C0098d(context, typedArrayObtainStyledAttributes);
        LayoutInflater.from(context).inflate(typedArrayObtainStyledAttributes.getResourceId(9, R.layout.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.f2357u = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f2358v = findViewById(R.id.search_edit_frame);
        View viewFindViewById = findViewById(R.id.search_plate);
        this.f2359w = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.submit_area);
        this.f2360x = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.f2361y = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.f2362z = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.f2323A = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.f2324B = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.f2331I = imageView5;
        Drawable drawableM444v = c0098d.m444v(10);
        Field field = AbstractC0024B.f28a;
        viewFindViewById.setBackground(drawableM444v);
        viewFindViewById2.setBackground(c0098d.m444v(14));
        imageView.setImageDrawable(c0098d.m444v(13));
        imageView2.setImageDrawable(c0098d.m444v(7));
        imageView3.setImageDrawable(c0098d.m444v(4));
        imageView4.setImageDrawable(c0098d.m444v(16));
        imageView5.setImageDrawable(c0098d.m444v(13));
        this.f2332J = c0098d.m444v(12);
        AbstractC0872a.m1671r0(imageView, getResources().getString(R.string.abc_searchview_description_search));
        this.f2333K = typedArrayObtainStyledAttributes.getResourceId(15, R.layout.abc_search_dropdown_item_icons_2line);
        this.f2334L = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        imageView.setOnClickListener(viewOnClickListenerC0890a);
        imageView3.setOnClickListener(viewOnClickListenerC0890a);
        imageView2.setOnClickListener(viewOnClickListenerC0890a);
        imageView4.setOnClickListener(viewOnClickListenerC0890a);
        searchAutoComplete.setOnClickListener(viewOnClickListenerC0890a);
        searchAutoComplete.addTextChangedListener(c1648q);
        searchAutoComplete.setOnEditorActionListener(c1652v);
        searchAutoComplete.setOnItemClickListener(c1653w);
        searchAutoComplete.setOnItemSelectedListener(c1636e);
        searchAutoComplete.setOnKeyListener(viewOnKeyListenerC0891b);
        searchAutoComplete.setOnFocusChangeListener(new ViewOnFocusChangeListenerC1650T(this));
        setIconifiedByDefault(typedArrayObtainStyledAttributes.getBoolean(8, true));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.f2337O = typedArrayObtainStyledAttributes.getText(6);
        this.f2344V = typedArrayObtainStyledAttributes.getText(11);
        int i4 = typedArrayObtainStyledAttributes.getInt(3, -1);
        if (i4 != -1) {
            setImeOptions(i4);
        }
        int i5 = typedArrayObtainStyledAttributes.getInt(2, -1);
        if (i5 != -1) {
            setInputType(i5);
        }
        setFocusable(typedArrayObtainStyledAttributes.getBoolean(0, true));
        c0098d.m420M();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f2335M = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f2336N = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f2325C = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC1651U(this));
        }
        m1753u(this.f2340R);
        m1750r();
    }

    public void setOnCloseListener(InterfaceC1655Y interfaceC1655Y) {
    }

    public void setOnQueryTextListener(InterfaceC1656Z interfaceC1656Z) {
    }

    public void setOnSuggestionListener(InterfaceC1658a0 interfaceC1658a0) {
    }
}
