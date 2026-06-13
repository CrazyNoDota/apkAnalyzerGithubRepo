package p136m0;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import android.text.TextUtils;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchaseHistoryRecord;
import com.google.android.gms.internal.play_billing.AbstractC1064D;
import com.google.android.gms.internal.play_billing.AbstractC1197q0;
import com.google.android.gms.internal.play_billing.C1055A;
import com.google.android.gms.internal.play_billing.C1111T;
import com.google.android.gms.internal.play_billing.C1136b;
import com.google.android.gms.internal.play_billing.InterfaceC1144d;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;
import p003A2.AbstractC0010h;
import p018E1.C0158b;
import p033I1.C0294g;
import p033I1.C0304q;
import p046M0.AbstractC0511a;
import p052N2.C0575w;
import p091a.AbstractC0872a;
import p096b0.C1022o;
import p115g2.C1383g;

/* JADX INFO: renamed from: m0.p */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CallableC1808p implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5048a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1796d f5049b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f5050c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f5051d;

    public /* synthetic */ CallableC1808p(C1796d c1796d, Object obj, Object obj2, int i3) {
        this.f5048a = i3;
        this.f5049b = c1796d;
        this.f5050c = obj;
        this.f5051d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Exception, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v7 */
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
    /* JADX INFO: renamed from: a */
    private final Object m3733a() {
        C1815w c1815w;
        InterfaceC1144d interfaceC1144d;
        C1796d c1796d = this.f5049b;
        String str = (String) this.f5050c;
        c1796d.getClass();
        AbstractC1197q0.m2554f("BillingClient", "Querying purchase history, item type: ".concat(str));
        ArrayList arrayList = new ArrayList();
        boolean z3 = c1796d.f4992o;
        boolean z4 = c1796d.f4999v;
        c1796d.f4973A.getClass();
        Bundle bundleM2551c = AbstractC1197q0.m2551c(z3, z4, c1796d.f4973A.f5013a, c1796d.f4980c, c1796d.f4977E.longValue());
        ?? r5 = 0;
        String string = null;
        while (true) {
            if (!c1796d.f4990m) {
                AbstractC1197q0.m2555g("BillingClient", "getPurchaseHistory is not supported on current device");
                c1815w = new C1815w(AbstractC1790H.f4946o, r5);
                break;
            }
            try {
                synchronized (c1796d.f4978a) {
                    interfaceC1144d = c1796d.f4985h;
                }
                if (interfaceC1144d == null) {
                    c1815w = c1796d.m3722w(AbstractC1790H.f4942k, 119, "Service reset to null", r5);
                    break;
                }
                Bundle bundleM2423i = ((C1136b) interfaceC1144d).m2423i(c1796d.f4983f.getPackageName(), str, string, bundleM2551c);
                C1817y c1817yM1622H0 = AbstractC0872a.m1622H0("getPurchaseHistory()", bundleM2423i);
                C1800h c1800h = (C1800h) c1817yM1622H0.f5073b;
                if (c1800h != AbstractC1790H.f4941j) {
                    c1796d.m3704H(c1817yM1622H0.f5072a, 11, c1800h);
                    c1815w = new C1815w(c1800h, r5);
                    break;
                }
                ArrayList<String> stringArrayList = bundleM2423i.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                ArrayList<String> stringArrayList2 = bundleM2423i.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                ArrayList<String> stringArrayList3 = bundleM2423i.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                boolean z5 = false;
                for (int i3 = 0; i3 < stringArrayList2.size(); i3++) {
                    String str2 = stringArrayList2.get(i3);
                    String str3 = stringArrayList3.get(i3);
                    AbstractC1197q0.m2554f("BillingClient", "Purchase record found for sku : ".concat(String.valueOf(stringArrayList.get(i3))));
                    try {
                        PurchaseHistoryRecord purchaseHistoryRecord = new PurchaseHistoryRecord(str2, str3);
                        JSONObject jSONObject = purchaseHistoryRecord.f2954c;
                        if (TextUtils.isEmpty(jSONObject.optString("token", jSONObject.optString("purchaseToken")))) {
                            AbstractC1197q0.m2555g("BillingClient", "BUG: empty/null token!");
                            z5 = true;
                        }
                        arrayList.add(purchaseHistoryRecord);
                    } catch (JSONException e) {
                        c1815w = c1796d.m3722w(AbstractC1790H.f4940i, 51, "Got an exception trying to decode the purchase!", e);
                    }
                }
                if (z5) {
                    c1796d.m3704H(26, 11, AbstractC1790H.f4940i);
                }
                string = bundleM2423i.getString("INAPP_CONTINUATION_TOKEN");
                AbstractC1197q0.m2554f("BillingClient", "Continuation token: ".concat(String.valueOf(string)));
                if (TextUtils.isEmpty(string)) {
                    c1815w = new C1815w(AbstractC1790H.f4941j, arrayList);
                    break;
                }
                r5 = 0;
            } catch (DeadObjectException e3) {
                c1815w = c1796d.m3722w(AbstractC1790H.f4942k, 59, "Got exception trying to get purchase history", e3);
            } catch (Exception e4) {
                c1815w = c1796d.m3722w(AbstractC1790H.f4940i, 59, "Got exception trying to get purchase history", e4);
            }
        }
        ((C0304q) this.f5051d).m756g(c1815w.f5069b, c1815w.f5068a);
        return null;
    }

    /* JADX INFO: renamed from: b */
    private final Object m3734b() {
        Bundle bundleM2557i;
        InterfaceC1144d interfaceC1144d;
        C1796d c1796d = this.f5049b;
        String str = (String) this.f5050c;
        String str2 = (String) this.f5051d;
        try {
            synchronized (c1796d.f4978a) {
                interfaceC1144d = c1796d.f4985h;
            }
            if (interfaceC1144d == null) {
                return AbstractC1197q0.m2557i(AbstractC1790H.f4942k, 119);
            }
            return ((C1136b) interfaceC1144d).m2421g(c1796d.f4983f.getPackageName(), str, str2);
        } catch (DeadObjectException e) {
            C1800h c1800h = AbstractC1790H.f4942k;
            String strM3686a = AbstractC1788F.m3686a(e);
            bundleM2557i = AbstractC1197q0.m2557i(c1800h, 5);
            if (strM3686a != null) {
                bundleM2557i.putString("ADDITIONAL_LOG_DETAILS", strM3686a);
            }
            return bundleM2557i;
        } catch (Exception e3) {
            C1800h c1800h2 = AbstractC1790H.f4940i;
            String strM3686a2 = AbstractC1788F.m3686a(e3);
            bundleM2557i = AbstractC1197q0.m2557i(c1800h2, 5);
            if (strM3686a2 != null) {
                bundleM2557i.putString("ADDITIONAL_LOG_DETAILS", strM3686a2);
            }
            return bundleM2557i;
        }
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        InterfaceC1144d interfaceC1144d;
        int i3;
        String strM2553e;
        C0158b c0158b;
        InterfaceC1144d interfaceC1144d2;
        C1815w c1815wM3723x;
        InterfaceC1144d interfaceC1144d3;
        Bundle bundleM2424j;
        InterfaceC1144d interfaceC1144d4;
        int i4 = 20;
        int i5 = 119;
        Exception exc = null;
        boolean z3 = true;
        switch (this.f5048a) {
            case 0:
                C1796d c1796d = this.f5049b;
                C0575w c0575w = (C0575w) this.f5050c;
                C0304q c0304q = (C0304q) this.f5051d;
                c1796d.getClass();
                String str = c0575w.f1328b;
                try {
                    AbstractC1197q0.m2554f("BillingClient", "Consuming purchase with token: " + str);
                    synchronized (c1796d.f4978a) {
                        interfaceC1144d = c1796d.f4985h;
                        break;
                    }
                    if (interfaceC1144d == null) {
                        c1796d.m3698B(c0304q, AbstractC1790H.f4942k, 119, "Service has been reset to null.", null);
                    } else {
                        if (c1796d.f4992o) {
                            String packageName = c1796d.f4983f.getPackageName();
                            boolean z4 = c1796d.f4992o;
                            String str2 = c1796d.f4980c;
                            long jLongValue = c1796d.f4977E.longValue();
                            Bundle bundle = new Bundle();
                            if (z4) {
                                AbstractC1197q0.m2550b(bundle, str2, jLongValue);
                            }
                            Bundle bundleM2420f = ((C1136b) interfaceC1144d).m2420f(packageName, str, bundle);
                            i3 = bundleM2420f.getInt("RESPONSE_CODE");
                            strM2553e = AbstractC1197q0.m2553e("BillingClient", bundleM2420f);
                        } else {
                            String packageName2 = c1796d.f4983f.getPackageName();
                            C1136b c1136b = (C1136b) interfaceC1144d;
                            Parcel parcelM2455a = c1136b.m2455a();
                            parcelM2455a.writeInt(3);
                            parcelM2455a.writeString(packageName2);
                            parcelM2455a.writeString(str);
                            Parcel parcelM2456b = c1136b.m2456b(parcelM2455a, 5);
                            i3 = parcelM2456b.readInt();
                            parcelM2456b.recycle();
                            strM2553e = "";
                        }
                        C1800h c1800hM3690a = AbstractC1790H.m3690a(strM2553e, i3);
                        if (i3 == 0) {
                            AbstractC1197q0.m2554f("BillingClient", "Successfully consumed purchase.");
                            ((C1383g) c0304q.f665g).m3049a(AbstractC0511a.m1034s(c1800hM3690a));
                        } else {
                            c1796d.m3698B(c0304q, c1800hM3690a, 23, "Error consuming purchase with token. Response code: " + i3, null);
                        }
                    }
                } catch (DeadObjectException e) {
                    c1796d.m3698B(c0304q, AbstractC1790H.f4942k, 29, "Error consuming purchase!", e);
                } catch (Exception e3) {
                    c1796d.m3698B(c0304q, AbstractC1790H.f4940i, 29, "Error consuming purchase!", e3);
                }
                return null;
            case 1:
                C1796d c1796d2 = this.f5049b;
                C1022o c1022o = (C1022o) this.f5050c;
                ArrayList arrayList = new ArrayList();
                String str3 = ((C1806n) ((AbstractC1064D) c1022o.f2897g).get(0)).f5044b;
                AbstractC1064D abstractC1064D = (AbstractC1064D) c1022o.f2897g;
                int size = abstractC1064D.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size) {
                        c0158b = new C0158b(0, "", arrayList);
                    } else {
                        int i7 = i6 + 20;
                        ArrayList arrayList2 = new ArrayList(abstractC1064D.subList(i6, i7 > size ? size : i7));
                        ArrayList<String> arrayList3 = new ArrayList<>();
                        int size2 = arrayList2.size();
                        for (int i8 = 0; i8 < size2; i8++) {
                            arrayList3.add(((C1806n) arrayList2.get(i8)).f5043a);
                        }
                        Bundle bundle2 = new Bundle();
                        bundle2.putStringArrayList("ITEM_ID_LIST", arrayList3);
                        bundle2.putString("playBillingLibraryVersion", c1796d2.f4980c);
                        try {
                            synchronized (c1796d2.f4978a) {
                                interfaceC1144d2 = c1796d2.f4985h;
                                break;
                            }
                            if (interfaceC1144d2 == null) {
                                c0158b = c1796d2.m3721v(AbstractC1790H.f4942k, 119, "Service has been reset to null.", null);
                            } else {
                                int i9 = true != c1796d2.f5000w ? 17 : i4;
                                String packageName3 = c1796d2.f4983f.getPackageName();
                                boolean z5 = c1796d2.f4999v && c1796d2.f4973A.f5013a;
                                String str4 = c1796d2.f4980c;
                                c1796d2.m3715o();
                                c1796d2.m3715o();
                                c1796d2.m3715o();
                                c1796d2.m3715o();
                                long jLongValue2 = c1796d2.f4977E.longValue();
                                AbstractC1064D abstractC1064D2 = abstractC1064D;
                                Bundle bundle3 = new Bundle();
                                AbstractC1197q0.m2550b(bundle3, str4, jLongValue2);
                                bundle3.putBoolean("enablePendingPurchases", true);
                                bundle3.putString("SKU_DETAILS_RESPONSE_FORMAT", "PRODUCT_DETAILS");
                                if (z5) {
                                    bundle3.putBoolean("enablePendingPurchaseForSubscriptions", true);
                                }
                                ArrayList<String> arrayList4 = new ArrayList<>();
                                ArrayList<String> arrayList5 = new ArrayList<>();
                                int size3 = arrayList2.size();
                                int i10 = 0;
                                boolean z6 = false;
                                while (i10 < size3) {
                                    ArrayList arrayList6 = arrayList2;
                                    C1806n c1806n = (C1806n) arrayList2.get(i10);
                                    int i11 = size;
                                    arrayList4.add(null);
                                    z6 |= !TextUtils.isEmpty(null);
                                    if (c1806n.f5044b.equals("first_party")) {
                                        throw new NullPointerException("Serialized DocId is required for constructing ExtraParams to query ProductDetails for all first party products.");
                                    }
                                    i10++;
                                    size = i11;
                                    arrayList2 = arrayList6;
                                }
                                int i12 = size;
                                if (z6) {
                                    bundle3.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList4);
                                }
                                if (!arrayList5.isEmpty()) {
                                    bundle3.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList5);
                                }
                                Bundle bundleM2426l = ((C1136b) interfaceC1144d2).m2426l(i9, packageName3, str3, bundle2, bundle3);
                                if (bundleM2426l == null) {
                                    c0158b = c1796d2.m3721v(AbstractC1790H.f4927A, 44, "queryProductDetailsAsync got empty product details response.", null);
                                } else if (bundleM2426l.containsKey("DETAILS_LIST")) {
                                    ArrayList<String> stringArrayList = bundleM2426l.getStringArrayList("DETAILS_LIST");
                                    if (stringArrayList != null) {
                                        for (int i13 = 0; i13 < stringArrayList.size(); i13++) {
                                            try {
                                                C1805m c1805m = new C1805m(stringArrayList.get(i13));
                                                AbstractC1197q0.m2554f("BillingClient", "Got product details: ".concat(c1805m.toString()));
                                                arrayList.add(c1805m);
                                            } catch (JSONException e4) {
                                                c0158b = c1796d2.m3721v(AbstractC1790H.m3690a("Error trying to decode SkuDetails.", 6), 47, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e4);
                                            }
                                        }
                                        i6 = i7;
                                        abstractC1064D = abstractC1064D2;
                                        size = i12;
                                        i4 = 20;
                                    } else {
                                        c0158b = c1796d2.m3721v(AbstractC1790H.f4927A, 46, "queryProductDetailsAsync got null response list", null);
                                    }
                                } else {
                                    int iM2549a = AbstractC1197q0.m2549a("BillingClient", bundleM2426l);
                                    String strM2553e2 = AbstractC1197q0.m2553e("BillingClient", bundleM2426l);
                                    c0158b = iM2549a != 0 ? c1796d2.m3721v(AbstractC1790H.m3690a(strM2553e2, iM2549a), 23, AbstractC0010h.m15j("getSkuDetails() failed for queryProductDetailsAsync. Response code: ", iM2549a), null) : c1796d2.m3721v(AbstractC1790H.m3690a(strM2553e2, 6), 45, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                                }
                            }
                        } catch (DeadObjectException e5) {
                            c0158b = c1796d2.m3721v(AbstractC1790H.f4942k, 43, "queryProductDetailsAsync got a remote exception (try to reconnect).", e5);
                        } catch (Exception e6) {
                            c0158b = c1796d2.m3721v(AbstractC1790H.f4940i, 43, "queryProductDetailsAsync got a remote exception (try to reconnect).", e6);
                        }
                    }
                }
                ((C0294g) this.f5051d).m744a(AbstractC1790H.m3690a((String) c0158b.f251b, c0158b.f250a), (ArrayList) c0158b.f252c);
                return null;
            case 2:
                C1796d c1796d3 = this.f5049b;
                String str5 = (String) this.f5050c;
                c1796d3.getClass();
                AbstractC1197q0.m2554f("BillingClient", "Querying owned items, item type: ".concat(String.valueOf(str5)));
                ArrayList arrayList7 = new ArrayList();
                boolean z7 = c1796d3.f4992o;
                boolean z8 = c1796d3.f4999v;
                c1796d3.f4973A.getClass();
                Bundle bundleM2551c = AbstractC1197q0.m2551c(z7, z8, c1796d3.f4973A.f5013a, c1796d3.f4980c, c1796d3.f4977E.longValue());
                String string = null;
                while (true) {
                    try {
                        synchronized (c1796d3.f4978a) {
                            interfaceC1144d3 = c1796d3.f4985h;
                            break;
                        }
                        if (interfaceC1144d3 == null) {
                            c1815wM3723x = c1796d3.m3723x(AbstractC1790H.f4942k, i5, "Service has been reset to null", exc);
                        } else {
                            if (c1796d3.f4992o) {
                                bundleM2424j = ((C1136b) interfaceC1144d3).m2425k(z3 != c1796d3.f4999v ? 9 : 19, c1796d3.f4983f.getPackageName(), str5, string, bundleM2551c);
                            } else {
                                bundleM2424j = ((C1136b) interfaceC1144d3).m2424j(c1796d3.f4983f.getPackageName(), str5, string);
                            }
                            C1817y c1817yM1622H0 = AbstractC0872a.m1622H0("getPurchase()", bundleM2424j);
                            C1800h c1800h = (C1800h) c1817yM1622H0.f5073b;
                            if (c1800h != AbstractC1790H.f4941j) {
                                c1815wM3723x = c1796d3.m3723x(c1800h, c1817yM1622H0.f5072a, "Purchase bundle invalid", exc);
                            } else {
                                ArrayList<String> stringArrayList2 = bundleM2424j.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                                ArrayList<String> stringArrayList3 = bundleM2424j.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                                ArrayList<String> stringArrayList4 = bundleM2424j.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                                boolean z9 = false;
                                for (int i14 = 0; i14 < stringArrayList3.size(); i14++) {
                                    String str6 = stringArrayList3.get(i14);
                                    String str7 = stringArrayList4.get(i14);
                                    AbstractC1197q0.m2554f("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList2.get(i14))));
                                    try {
                                        Purchase purchase = new Purchase(str6, str7);
                                        JSONObject jSONObject = purchase.f2951c;
                                        if (TextUtils.isEmpty(jSONObject.optString("token", jSONObject.optString("purchaseToken")))) {
                                            AbstractC1197q0.m2555g("BillingClient", "BUG: empty/null token!");
                                            z9 = true;
                                        }
                                        arrayList7.add(purchase);
                                    } catch (JSONException e7) {
                                        c1815wM3723x = c1796d3.m3723x(AbstractC1790H.f4940i, 51, "Got an exception trying to decode the purchase!", e7);
                                    }
                                }
                                if (z9) {
                                    c1796d3.m3704H(26, 9, AbstractC1790H.f4940i);
                                }
                                string = bundleM2424j.getString("INAPP_CONTINUATION_TOKEN");
                                AbstractC1197q0.m2554f("BillingClient", "Continuation token: ".concat(String.valueOf(string)));
                                if (TextUtils.isEmpty(string)) {
                                    c1815wM3723x = new C1815w(AbstractC1790H.f4941j, arrayList7);
                                } else {
                                    i5 = 119;
                                    exc = null;
                                    z3 = true;
                                }
                            }
                        }
                    } catch (DeadObjectException e8) {
                        c1815wM3723x = c1796d3.m3723x(AbstractC1790H.f4942k, 52, "Got exception trying to get purchases try to reconnect", e8);
                    } catch (Exception e9) {
                        c1815wM3723x = c1796d3.m3723x(AbstractC1790H.f4940i, 52, "Got exception trying to get purchases try to reconnect", e9);
                    }
                }
                ArrayList arrayList8 = c1815wM3723x.f5068a;
                if (arrayList8 != null) {
                    ((C0304q) this.f5051d).m757h(c1815wM3723x.f5069b, arrayList8);
                    return null;
                }
                C0304q c0304q2 = (C0304q) this.f5051d;
                C1800h c1800h2 = c1815wM3723x.f5069b;
                C1055A c1055a = AbstractC1064D.f3000g;
                c0304q2.m757h(c1800h2, C1111T.f3066j);
                return null;
            case 3:
                return m3733a();
            case 4:
                return m3734b();
            default:
                C1796d c1796d4 = this.f5049b;
                C0304q c0304q3 = (C0304q) this.f5050c;
                C1794b c1794b = (C1794b) this.f5051d;
                c1796d4.getClass();
                try {
                    synchronized (c1796d4.f4978a) {
                        interfaceC1144d4 = c1796d4.f4985h;
                        break;
                    }
                    if (interfaceC1144d4 == null) {
                        c1796d4.m3725z(c0304q3, AbstractC1790H.f4942k, 119, null);
                    } else {
                        String packageName4 = c1796d4.f4983f.getPackageName();
                        String str8 = c1794b.f4967a;
                        String str9 = c1796d4.f4980c;
                        long jLongValue3 = c1796d4.f4977E.longValue();
                        Bundle bundle4 = new Bundle();
                        AbstractC1197q0.m2550b(bundle4, str9, jLongValue3);
                        Bundle bundleM2419e = ((C1136b) interfaceC1144d4).m2419e(packageName4, str8, bundle4);
                        ((C1383g) c0304q3.f665g).m3049a(AbstractC0511a.m1034s(AbstractC1790H.m3690a(AbstractC1197q0.m2553e("BillingClient", bundleM2419e), AbstractC1197q0.m2549a("BillingClient", bundleM2419e))));
                    }
                } catch (DeadObjectException e10) {
                    c1796d4.m3725z(c0304q3, AbstractC1790H.f4942k, 28, e10);
                } catch (Exception e11) {
                    c1796d4.m3725z(c0304q3, AbstractC1790H.f4940i, 28, e11);
                }
                return null;
        }
    }
}
