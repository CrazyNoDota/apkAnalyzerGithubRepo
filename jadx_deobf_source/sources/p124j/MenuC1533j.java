package p124j;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.os.Build;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p004B.AbstractC0026D;
import p004B.AbstractC0028F;
import p096b0.C1021n;
import p096b0.C1022o;
import p128k.InterfaceC1679l;
import p158s.AbstractC2049a;

/* JADX INFO: renamed from: j.j */
/* JADX INFO: loaded from: classes.dex */
public class MenuC1533j implements Menu {

    /* JADX INFO: renamed from: u */
    public static final int[] f4319u = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a */
    public final Context f4320a;

    /* JADX INFO: renamed from: b */
    public final Resources f4321b;

    /* JADX INFO: renamed from: c */
    public boolean f4322c;

    /* JADX INFO: renamed from: d */
    public final boolean f4323d;

    /* JADX INFO: renamed from: e */
    public C1022o f4324e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f4325f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f4326g;

    /* JADX INFO: renamed from: h */
    public boolean f4327h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f4328i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f4329j;

    /* JADX INFO: renamed from: k */
    public boolean f4330k;

    /* JADX INFO: renamed from: l */
    public CharSequence f4331l;

    /* JADX INFO: renamed from: s */
    public MenuItemC1534k f4338s;

    /* JADX INFO: renamed from: m */
    public boolean f4332m = false;

    /* JADX INFO: renamed from: n */
    public boolean f4333n = false;

    /* JADX INFO: renamed from: o */
    public boolean f4334o = false;

    /* JADX INFO: renamed from: p */
    public boolean f4335p = false;

    /* JADX INFO: renamed from: q */
    public final ArrayList f4336q = new ArrayList();

    /* JADX INFO: renamed from: r */
    public final CopyOnWriteArrayList f4337r = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: t */
    public boolean f4339t = false;

    public MenuC1533j(Context context) {
        boolean zM43b;
        boolean z3 = false;
        this.f4320a = context;
        Resources resources = context.getResources();
        this.f4321b = resources;
        this.f4325f = new ArrayList();
        this.f4326g = new ArrayList();
        this.f4327h = true;
        this.f4328i = new ArrayList();
        this.f4329j = new ArrayList();
        this.f4330k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = AbstractC0028F.f30a;
            if (Build.VERSION.SDK_INT >= 28) {
                zM43b = AbstractC0026D.m43b(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                zM43b = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (zM43b) {
                z3 = true;
            }
        }
        this.f4323d = z3;
    }

    /* JADX INFO: renamed from: a */
    public final MenuItemC1534k m3263a(int i3, int i4, int i5, CharSequence charSequence) {
        int i6;
        int i7 = ((-65536) & i5) >> 16;
        if (i7 < 0 || i7 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i8 = (f4319u[i7] << 16) | (65535 & i5);
        MenuItemC1534k menuItemC1534k = new MenuItemC1534k(this, i3, i4, i5, i8, charSequence);
        ArrayList arrayList = this.f4325f;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i6 = 0;
                break;
            }
            if (((MenuItemC1534k) arrayList.get(size)).f4345d <= i8) {
                i6 = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i6, menuItemC1534k);
        m3277o(true);
        return menuItemC1534k;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return m3263a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i3, int i4, int i5, ComponentName componentName, Intent[] intentArr, Intent intent, int i6, MenuItem[] menuItemArr) {
        int i7;
        PackageManager packageManager = this.f4320a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i6 & 1) == 0) {
            removeGroup(i3);
        }
        for (int i8 = 0; i8 < size; i8++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i8);
            int i9 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i9 < 0 ? intent : intentArr[i9]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItemC1534k menuItemC1534kM3263a = m3263a(i3, i4, i5, resolveInfo.loadLabel(packageManager));
            menuItemC1534kM3263a.setIcon(resolveInfo.loadIcon(packageManager));
            menuItemC1534kM3263a.f4348g = intent2;
            if (menuItemArr != null && (i7 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i7] = menuItemC1534kM3263a;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    /* JADX INFO: renamed from: b */
    public final void m3264b(InterfaceC1539p interfaceC1539p, Context context) {
        this.f4337r.add(new WeakReference(interfaceC1539p));
        interfaceC1539p.mo3291b(context, this);
        this.f4330k = true;
    }

    /* JADX INFO: renamed from: c */
    public final void m3265c(boolean z3) {
        if (this.f4335p) {
            return;
        }
        this.f4335p = true;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f4337r;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC1539p interfaceC1539p = (InterfaceC1539p) weakReference.get();
            if (interfaceC1539p == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC1539p.mo3244a(this, z3);
            }
        }
        this.f4335p = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        MenuItemC1534k menuItemC1534k = this.f4338s;
        if (menuItemC1534k != null) {
            mo3266d(menuItemC1534k);
        }
        this.f4325f.clear();
        m3277o(true);
    }

    public final void clearHeader() {
        this.f4331l = null;
        m3277o(false);
    }

    @Override // android.view.Menu
    public final void close() {
        m3265c(true);
    }

    /* JADX INFO: renamed from: d */
    public boolean mo3266d(MenuItemC1534k menuItemC1534k) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f4337r;
        boolean zMo3293i = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f4338s == menuItemC1534k) {
            m3281s();
            for (WeakReference weakReference : copyOnWriteArrayList) {
                InterfaceC1539p interfaceC1539p = (InterfaceC1539p) weakReference.get();
                if (interfaceC1539p != null) {
                    zMo3293i = interfaceC1539p.mo3293i(menuItemC1534k);
                    if (zMo3293i) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            m3280r();
            if (zMo3293i) {
                this.f4338s = null;
            }
        }
        return zMo3293i;
    }

    /* JADX INFO: renamed from: e */
    public boolean mo3267e(MenuC1533j menuC1533j, MenuItem menuItem) {
        InterfaceC1679l interfaceC1679l;
        C1022o c1022o = this.f4324e;
        if (c1022o == null || (interfaceC1679l = ((ActionMenuView) c1022o.f2897g).f2305C) == null) {
            return false;
        }
        ((Toolbar) ((C1021n) interfaceC1679l).f2895f).getClass();
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean mo3268f(MenuItemC1534k menuItemC1534k) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f4337r;
        boolean zMo3292e = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        m3281s();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC1539p interfaceC1539p = (InterfaceC1539p) weakReference.get();
            if (interfaceC1539p != null) {
                zMo3292e = interfaceC1539p.mo3292e(menuItemC1534k);
                if (zMo3292e) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        m3280r();
        if (zMo3292e) {
            this.f4338s = menuItemC1534k;
        }
        return zMo3292e;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i3) {
        MenuItem menuItemFindItem;
        ArrayList arrayList = this.f4325f;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            MenuItemC1534k menuItemC1534k = (MenuItemC1534k) arrayList.get(i4);
            if (menuItemC1534k.f4342a == i3) {
                return menuItemC1534k;
            }
            if (menuItemC1534k.hasSubMenu() && (menuItemFindItem = menuItemC1534k.f4356o.findItem(i3)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final MenuItemC1534k m3269g(int i3, KeyEvent keyEvent) {
        ArrayList arrayList = this.f4336q;
        arrayList.clear();
        m3270h(arrayList, i3, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (MenuItemC1534k) arrayList.get(0);
        }
        boolean zMo3275m = mo3275m();
        for (int i4 = 0; i4 < size; i4++) {
            MenuItemC1534k menuItemC1534k = (MenuItemC1534k) arrayList.get(i4);
            char c3 = zMo3275m ? menuItemC1534k.f4351j : menuItemC1534k.f4349h;
            char[] cArr = keyData.meta;
            if ((c3 == cArr[0] && (metaState & 2) == 0) || ((c3 == cArr[2] && (metaState & 2) != 0) || (zMo3275m && c3 == '\b' && i3 == 67))) {
                return menuItemC1534k;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i3) {
        return (MenuItem) this.f4325f.get(i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0069  */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m3270h(java.util.ArrayList r17, int r18, android.view.KeyEvent r19) {
        /*
            r16 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            boolean r3 = r16.mo3275m()
            int r4 = r19.getModifiers()
            android.view.KeyCharacterMap$KeyData r5 = new android.view.KeyCharacterMap$KeyData
            r5.<init>()
            boolean r6 = r2.getKeyData(r5)
            r7 = 67
            if (r6 != 0) goto L1e
            if (r1 == r7) goto L1e
            return
        L1e:
            r6 = r16
            java.util.ArrayList r8 = r6.f4325f
            int r9 = r8.size()
            r10 = 0
            r11 = r10
        L28:
            if (r11 >= r9) goto L7a
            java.lang.Object r12 = r8.get(r11)
            j.k r12 = (p124j.MenuItemC1534k) r12
            boolean r13 = r12.hasSubMenu()
            if (r13 == 0) goto L3b
            j.t r13 = r12.f4356o
            r13.m3270h(r0, r1, r2)
        L3b:
            if (r3 == 0) goto L40
            char r13 = r12.f4351j
            goto L42
        L40:
            char r13 = r12.f4349h
        L42:
            if (r3 == 0) goto L47
            int r14 = r12.f4352k
            goto L49
        L47:
            int r14 = r12.f4350i
        L49:
            r15 = 69647(0x1100f, float:9.7596E-41)
            r7 = r4 & r15
            r14 = r14 & r15
            if (r7 != r14) goto L69
            if (r13 == 0) goto L69
            char[] r7 = r5.meta
            char r14 = r7[r10]
            if (r13 == r14) goto L6c
            r14 = 2
            char r7 = r7[r14]
            if (r13 == r7) goto L6c
            if (r3 == 0) goto L69
            r7 = 8
            if (r13 != r7) goto L69
            r7 = 67
            if (r1 != r7) goto L77
            goto L6e
        L69:
            r7 = 67
            goto L77
        L6c:
            r7 = 67
        L6e:
            boolean r13 = r12.isEnabled()
            if (r13 == 0) goto L77
            r0.add(r12)
        L77:
            int r11 = r11 + 1
            goto L28
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p124j.MenuC1533j.m3270h(java.util.ArrayList, int, android.view.KeyEvent):void");
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        ArrayList arrayList = this.f4325f;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((MenuItemC1534k) arrayList.get(i3)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final void m3271i() {
        ArrayList arrayListM3273k = m3273k();
        if (this.f4330k) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f4337r;
            boolean zMo3246d = false;
            for (WeakReference weakReference : copyOnWriteArrayList) {
                InterfaceC1539p interfaceC1539p = (InterfaceC1539p) weakReference.get();
                if (interfaceC1539p == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zMo3246d |= interfaceC1539p.mo3246d();
                }
            }
            ArrayList arrayList = this.f4328i;
            ArrayList arrayList2 = this.f4329j;
            if (zMo3246d) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListM3273k.size();
                for (int i3 = 0; i3 < size; i3++) {
                    MenuItemC1534k menuItemC1534k = (MenuItemC1534k) arrayListM3273k.get(i3);
                    if (menuItemC1534k.m3285d()) {
                        arrayList.add(menuItemC1534k);
                    } else {
                        arrayList2.add(menuItemC1534k);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(m3273k());
            }
            this.f4330k = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i3, KeyEvent keyEvent) {
        return m3269g(i3, keyEvent) != null;
    }

    /* JADX INFO: renamed from: k */
    public final ArrayList m3273k() {
        boolean z3 = this.f4327h;
        ArrayList arrayList = this.f4326g;
        if (!z3) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f4325f;
        int size = arrayList2.size();
        for (int i3 = 0; i3 < size; i3++) {
            MenuItemC1534k menuItemC1534k = (MenuItemC1534k) arrayList2.get(i3);
            if (menuItemC1534k.isVisible()) {
                arrayList.add(menuItemC1534k);
            }
        }
        this.f4327h = false;
        this.f4330k = true;
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public boolean mo3274l() {
        return this.f4339t;
    }

    /* JADX INFO: renamed from: m */
    public boolean mo3275m() {
        return this.f4322c;
    }

    /* JADX INFO: renamed from: n */
    public boolean mo3276n() {
        return this.f4323d;
    }

    /* JADX INFO: renamed from: o */
    public final void m3277o(boolean z3) {
        if (this.f4332m) {
            this.f4333n = true;
            if (z3) {
                this.f4334o = true;
                return;
            }
            return;
        }
        if (z3) {
            this.f4327h = true;
            this.f4330k = true;
        }
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f4337r;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        m3281s();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC1539p interfaceC1539p = (InterfaceC1539p) weakReference.get();
            if (interfaceC1539p == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC1539p.mo3247f();
            }
        }
        m3280r();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018  */
    /* JADX INFO: renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m3278p(android.view.MenuItem r6, p124j.AbstractC1535l r7, int r8) {
        /*
            r5 = this;
            j.k r6 = (p124j.MenuItemC1534k) r6
            r0 = 0
            if (r6 == 0) goto Lab
            boolean r1 = r6.isEnabled()
            if (r1 != 0) goto Ld
            goto Lab
        Ld:
            android.view.MenuItem$OnMenuItemClickListener r1 = r6.f4357p
            r2 = 1
            if (r1 == 0) goto L1a
            boolean r1 = r1.onMenuItemClick(r6)
            if (r1 == 0) goto L1a
        L18:
            r1 = r2
            goto L36
        L1a:
            j.j r1 = r6.f4355n
            boolean r3 = r1.mo3267e(r1, r6)
            if (r3 == 0) goto L23
            goto L18
        L23:
            android.content.Intent r3 = r6.f4348g
            if (r3 == 0) goto L35
            android.content.Context r1 = r1.f4320a     // Catch: android.content.ActivityNotFoundException -> L2d
            r1.startActivity(r3)     // Catch: android.content.ActivityNotFoundException -> L2d
            goto L18
        L2d:
            r1 = move-exception
            java.lang.String r3 = "MenuItemImpl"
            java.lang.String r4 = "Can't find activity to handle intent; ignoring"
            android.util.Log.e(r3, r4, r1)
        L35:
            r1 = r0
        L36:
            boolean r3 = r6.m3284c()
            if (r3 == 0) goto L47
            boolean r6 = r6.expandActionView()
            r1 = r1 | r6
            if (r1 == 0) goto Laa
            r5.m3265c(r2)
            goto Laa
        L47:
            boolean r3 = r6.hasSubMenu()
            if (r3 != 0) goto L55
            r6 = r8 & 1
            if (r6 != 0) goto Laa
            r5.m3265c(r2)
            goto Laa
        L55:
            r8 = r8 & 4
            if (r8 != 0) goto L5c
            r5.m3265c(r0)
        L5c:
            boolean r8 = r6.hasSubMenu()
            if (r8 != 0) goto L70
            j.t r8 = new j.t
            android.content.Context r3 = r5.f4320a
            r8.<init>(r3, r5, r6)
            r6.f4356o = r8
            java.lang.CharSequence r3 = r6.f4346e
            r8.setHeaderTitle(r3)
        L70:
            j.t r6 = r6.f4356o
            java.util.concurrent.CopyOnWriteArrayList r8 = r5.f4337r
            boolean r3 = r8.isEmpty()
            if (r3 == 0) goto L7b
            goto La4
        L7b:
            if (r7 == 0) goto L81
            boolean r0 = r7.mo3251k(r6)
        L81:
            java.util.Iterator r7 = r8.iterator()
        L85:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto La4
            java.lang.Object r3 = r7.next()
            java.lang.ref.WeakReference r3 = (java.lang.ref.WeakReference) r3
            java.lang.Object r4 = r3.get()
            j.p r4 = (p124j.InterfaceC1539p) r4
            if (r4 != 0) goto L9d
            r8.remove(r3)
            goto L85
        L9d:
            if (r0 != 0) goto L85
            boolean r0 = r4.mo3251k(r6)
            goto L85
        La4:
            r1 = r1 | r0
            if (r1 != 0) goto Laa
            r5.m3265c(r2)
        Laa:
            return r1
        Lab:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p124j.MenuC1533j.m3278p(android.view.MenuItem, j.l, int):boolean");
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i3, int i4) {
        return m3278p(findItem(i3), null, i4);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i3, KeyEvent keyEvent, int i4) {
        MenuItemC1534k menuItemC1534kM3269g = m3269g(i3, keyEvent);
        boolean zM3278p = menuItemC1534kM3269g != null ? m3278p(menuItemC1534kM3269g, null, i4) : false;
        if ((i4 & 2) != 0) {
            m3265c(true);
        }
        return zM3278p;
    }

    /* JADX INFO: renamed from: q */
    public final void m3279q(int i3, CharSequence charSequence, int i4, View view) {
        if (view != null) {
            this.f4331l = null;
        } else {
            if (i3 > 0) {
                this.f4331l = this.f4321b.getText(i3);
            } else if (charSequence != null) {
                this.f4331l = charSequence;
            }
            if (i4 > 0) {
                AbstractC2049a.m3900b(this.f4320a, i4);
            }
        }
        m3277o(false);
    }

    /* JADX INFO: renamed from: r */
    public final void m3280r() {
        this.f4332m = false;
        if (this.f4333n) {
            this.f4333n = false;
            m3277o(this.f4334o);
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i3) {
        ArrayList arrayList = this.f4325f;
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                i5 = -1;
                break;
            } else if (((MenuItemC1534k) arrayList.get(i5)).f4343b == i3) {
                break;
            } else {
                i5++;
            }
        }
        if (i5 >= 0) {
            int size2 = arrayList.size() - i5;
            while (true) {
                int i6 = i4 + 1;
                if (i4 >= size2 || ((MenuItemC1534k) arrayList.get(i5)).f4343b != i3) {
                    break;
                }
                if (i5 >= 0) {
                    ArrayList arrayList2 = this.f4325f;
                    if (i5 < arrayList2.size()) {
                        arrayList2.remove(i5);
                    }
                }
                i4 = i6;
            }
            m3277o(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i3) {
        ArrayList arrayList = this.f4325f;
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                i4 = -1;
                break;
            } else if (((MenuItemC1534k) arrayList.get(i4)).f4342a == i3) {
                break;
            } else {
                i4++;
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList2 = this.f4325f;
            if (i4 >= arrayList2.size()) {
                return;
            }
            arrayList2.remove(i4);
            m3277o(true);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m3281s() {
        if (this.f4332m) {
            return;
        }
        this.f4332m = true;
        this.f4333n = false;
        this.f4334o = false;
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i3, boolean z3, boolean z4) {
        ArrayList arrayList = this.f4325f;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            MenuItemC1534k menuItemC1534k = (MenuItemC1534k) arrayList.get(i4);
            if (menuItemC1534k.f4343b == i3) {
                menuItemC1534k.f4365x = (menuItemC1534k.f4365x & (-5)) | (z4 ? 4 : 0);
                menuItemC1534k.setCheckable(z3);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z3) {
        this.f4339t = z3;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i3, boolean z3) {
        ArrayList arrayList = this.f4325f;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            MenuItemC1534k menuItemC1534k = (MenuItemC1534k) arrayList.get(i4);
            if (menuItemC1534k.f4343b == i3) {
                menuItemC1534k.setEnabled(z3);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i3, boolean z3) {
        ArrayList arrayList = this.f4325f;
        int size = arrayList.size();
        boolean z4 = false;
        for (int i4 = 0; i4 < size; i4++) {
            MenuItemC1534k menuItemC1534k = (MenuItemC1534k) arrayList.get(i4);
            if (menuItemC1534k.f4343b == i3) {
                int i5 = menuItemC1534k.f4365x;
                int i6 = (i5 & (-9)) | (z3 ? 0 : 8);
                menuItemC1534k.f4365x = i6;
                if (i5 != i6) {
                    z4 = true;
                }
            }
        }
        if (z4) {
            m3277o(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z3) {
        this.f4322c = z3;
        m3277o(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f4325f.size();
    }

    @Override // android.view.Menu
    public final MenuItem add(int i3) {
        return m3263a(0, 0, 0, this.f4321b.getString(i3));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i3) {
        return addSubMenu(0, 0, 0, this.f4321b.getString(i3));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i3, int i4, int i5, CharSequence charSequence) {
        return m3263a(i3, i4, i5, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i3, int i4, int i5, CharSequence charSequence) {
        MenuItemC1534k menuItemC1534kM3263a = m3263a(i3, i4, i5, charSequence);
        SubMenuC1543t subMenuC1543t = new SubMenuC1543t(this.f4320a, this, menuItemC1534kM3263a);
        menuItemC1534kM3263a.f4356o = subMenuC1543t;
        subMenuC1543t.setHeaderTitle(menuItemC1534kM3263a.f4346e);
        return subMenuC1543t;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i3, int i4, int i5, int i6) {
        return m3263a(i3, i4, i5, this.f4321b.getString(i6));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i3, int i4, int i5, int i6) {
        return addSubMenu(i3, i4, i5, this.f4321b.getString(i6));
    }

    /* JADX INFO: renamed from: j */
    public MenuC1533j mo3272j() {
        return this;
    }
}
