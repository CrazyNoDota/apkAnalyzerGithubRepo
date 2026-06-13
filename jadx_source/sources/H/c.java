package H;

import A2.h;
import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import k.f0;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends BaseAdapter implements Filterable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f448f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f449g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Cursor f450h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Context f451i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f452j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f453k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f454l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d f455m;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.f450h;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                a aVar = this.f453k;
                if (aVar != null) {
                    cursor2.unregisterContentObserver(aVar);
                }
                b bVar = this.f454l;
                if (bVar != null) {
                    cursor2.unregisterDataSetObserver(bVar);
                }
            }
            this.f450h = cursor;
            if (cursor != null) {
                a aVar2 = this.f453k;
                if (aVar2 != null) {
                    cursor.registerContentObserver(aVar2);
                }
                b bVar2 = this.f454l;
                if (bVar2 != null) {
                    cursor.registerDataSetObserver(bVar2);
                }
                this.f452j = cursor.getColumnIndexOrThrow("_id");
                this.f448f = true;
                notifyDataSetChanged();
            } else {
                this.f452j = -1;
                this.f448f = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String c(Cursor cursor);

    public abstract View d(ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.f448f || (cursor = this.f450h) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i3, View view, ViewGroup viewGroup) {
        if (!this.f448f) {
            return null;
        }
        this.f450h.moveToPosition(i3);
        if (view == null) {
            f0 f0Var = (f0) this;
            view = f0Var.f4362p.inflate(f0Var.f4361o, viewGroup, false);
        }
        a(view, this.f450h);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.f455m == null) {
            d dVar = new d();
            dVar.f456a = this;
            this.f455m = dVar;
        }
        return this.f455m;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i3) {
        Cursor cursor;
        if (!this.f448f || (cursor = this.f450h) == null) {
            return null;
        }
        cursor.moveToPosition(i3);
        return this.f450h;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i3) {
        Cursor cursor;
        if (this.f448f && (cursor = this.f450h) != null && cursor.moveToPosition(i3)) {
            return this.f450h.getLong(this.f452j);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i3, View view, ViewGroup viewGroup) {
        if (!this.f448f) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.f450h.moveToPosition(i3)) {
            throw new IllegalStateException(h.j("couldn't move cursor to position ", i3));
        }
        if (view == null) {
            view = d(viewGroup);
        }
        a(view, this.f450h);
        return view;
    }
}
