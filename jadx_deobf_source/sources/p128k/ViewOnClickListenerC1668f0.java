package p128k;

import android.app.SearchableInfo;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.WeakHashMap;
import kz.oigroup.sapar.R;
import p027H.AbstractC0245c;
import p027H.C0243a;
import p027H.C0244b;

/* JADX INFO: renamed from: k.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC1668f0 extends AbstractC0245c implements View.OnClickListener {

    /* JADX INFO: renamed from: D */
    public static final /* synthetic */ int f4559D = 0;

    /* JADX INFO: renamed from: A */
    public int f4560A;

    /* JADX INFO: renamed from: B */
    public int f4561B;

    /* JADX INFO: renamed from: C */
    public int f4562C;

    /* JADX INFO: renamed from: n */
    public final int f4563n;

    /* JADX INFO: renamed from: o */
    public final int f4564o;

    /* JADX INFO: renamed from: p */
    public final LayoutInflater f4565p;

    /* JADX INFO: renamed from: q */
    public final SearchView f4566q;

    /* JADX INFO: renamed from: r */
    public final SearchableInfo f4567r;

    /* JADX INFO: renamed from: s */
    public final Context f4568s;

    /* JADX INFO: renamed from: t */
    public final WeakHashMap f4569t;

    /* JADX INFO: renamed from: u */
    public final int f4570u;

    /* JADX INFO: renamed from: v */
    public int f4571v;

    /* JADX INFO: renamed from: w */
    public ColorStateList f4572w;

    /* JADX INFO: renamed from: x */
    public int f4573x;

    /* JADX INFO: renamed from: y */
    public int f4574y;

    /* JADX INFO: renamed from: z */
    public int f4575z;

    public ViewOnClickListenerC1668f0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap weakHashMap) {
        int suggestionRowLayout = searchView.getSuggestionRowLayout();
        this.f481g = true;
        this.f482h = null;
        this.f480f = false;
        this.f483i = context;
        this.f484j = -1;
        this.f485k = new C0243a(this);
        this.f486l = new C0244b(0, this);
        this.f4564o = suggestionRowLayout;
        this.f4563n = suggestionRowLayout;
        this.f4565p = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f4571v = 1;
        this.f4573x = -1;
        this.f4574y = -1;
        this.f4575z = -1;
        this.f4560A = -1;
        this.f4561B = -1;
        this.f4562C = -1;
        this.f4566q = searchView;
        this.f4567r = searchableInfo;
        this.f4570u = searchView.getSuggestionCommitIconResId();
        this.f4568s = context;
        this.f4569t = weakHashMap;
    }

    /* JADX INFO: renamed from: h */
    public static String m3560h(Cursor cursor, int i3) {
        if (i3 == -1) {
            return null;
        }
        try {
            return cursor.getString(i3);
        } catch (Exception e) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0144  */
    @Override // p027H.AbstractC0245c
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo659a(android.view.View r22, android.database.Cursor r23) {
        /*
            Method dump skipped, instruction units count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p128k.ViewOnClickListenerC1668f0.mo659a(android.view.View, android.database.Cursor):void");
    }

    @Override // p027H.AbstractC0245c
    /* JADX INFO: renamed from: b */
    public final void mo660b(Cursor cursor) {
        try {
            super.mo660b(cursor);
            if (cursor != null) {
                this.f4573x = cursor.getColumnIndex("suggest_text_1");
                this.f4574y = cursor.getColumnIndex("suggest_text_2");
                this.f4575z = cursor.getColumnIndex("suggest_text_2_url");
                this.f4560A = cursor.getColumnIndex("suggest_icon_1");
                this.f4561B = cursor.getColumnIndex("suggest_icon_2");
                this.f4562C = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e);
        }
    }

    @Override // p027H.AbstractC0245c
    /* JADX INFO: renamed from: c */
    public final String mo661c(Cursor cursor) {
        String strM3560h;
        String strM3560h2;
        if (cursor == null) {
            return null;
        }
        String strM3560h3 = m3560h(cursor, cursor.getColumnIndex("suggest_intent_query"));
        if (strM3560h3 != null) {
            return strM3560h3;
        }
        SearchableInfo searchableInfo = this.f4567r;
        if (searchableInfo.shouldRewriteQueryFromData() && (strM3560h2 = m3560h(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
            return strM3560h2;
        }
        if (!searchableInfo.shouldRewriteQueryFromText() || (strM3560h = m3560h(cursor, cursor.getColumnIndex("suggest_text_1"))) == null) {
            return null;
        }
        return strM3560h;
    }

    @Override // p027H.AbstractC0245c
    /* JADX INFO: renamed from: d */
    public final View mo662d(ViewGroup viewGroup) {
        View viewInflate = this.f4565p.inflate(this.f4563n, viewGroup, false);
        viewInflate.setTag(new C1666e0(viewInflate));
        ((ImageView) viewInflate.findViewById(R.id.edit_query)).setImageResource(this.f4570u);
        return viewInflate;
    }

    /* JADX INFO: renamed from: e */
    public final Drawable m3561e(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f483i.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x010c  */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable m3562f(java.lang.String r11) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p128k.ViewOnClickListenerC1668f0.m3562f(java.lang.String):android.graphics.drawable.Drawable");
    }

    /* JADX INFO: renamed from: g */
    public final Cursor m3563g(SearchableInfo searchableInfo, String str) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        builderFragment.appendQueryParameter("limit", String.valueOf(50));
        return this.f483i.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    @Override // p027H.AbstractC0245c, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i3, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i3, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            View viewInflate = this.f4565p.inflate(this.f4564o, viewGroup, false);
            if (viewInflate != null) {
                ((C1666e0) viewInflate.getTag()).f4552a.setText(e.toString());
            }
            return viewInflate;
        }
    }

    @Override // p027H.AbstractC0245c, android.widget.Adapter
    public final View getView(int i3, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i3, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            View viewMo662d = mo662d(viewGroup);
            ((C1666e0) viewMo662d.getTag()).f4552a.setText(e.toString());
            return viewMo662d;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        Cursor cursor = this.f482h;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        Cursor cursor = this.f482h;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f4566q.m1746n((CharSequence) tag);
        }
    }
}
