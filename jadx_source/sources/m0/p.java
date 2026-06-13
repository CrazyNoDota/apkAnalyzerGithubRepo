package m0;

import I1.C0032g;
import I1.C0042q;
import a.AbstractC0119a;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import android.text.TextUtils;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchaseHistoryRecord;
import com.google.android.gms.internal.play_billing.AbstractC0244q0;
import com.google.android.gms.internal.play_billing.C0198b;
import com.google.android.gms.internal.play_billing.InterfaceC0204d;
import com.google.android.gms.internal.play_billing.T;
import g2.C0340g;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0543d f4822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f4824d;

    public /* synthetic */ p(C0543d c0543d, Object obj, Object obj2, int i3) {
        this.f4821a = i3;
        this.f4822b = c0543d;
        this.f4823c = obj;
        this.f4824d = obj2;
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
    private final Object a() {
        w wVar;
        InterfaceC0204d interfaceC0204d;
        C0543d c0543d = this.f4822b;
        String str = (String) this.f4823c;
        c0543d.getClass();
        AbstractC0244q0.f("BillingClient", "Querying purchase history, item type: ".concat(str));
        ArrayList arrayList = new ArrayList();
        boolean z3 = c0543d.f4770o;
        boolean z4 = c0543d.f4777v;
        c0543d.f4752A.getClass();
        Bundle bundleC = AbstractC0244q0.c(z3, z4, c0543d.f4752A.f4790a, c0543d.f4759c, c0543d.f4756E.longValue());
        ?? r5 = 0;
        String string = null;
        while (true) {
            if (!c0543d.f4768m) {
                AbstractC0244q0.g("BillingClient", "getPurchaseHistory is not supported on current device");
                wVar = new w(H.f4727o, r5);
                break;
            }
            try {
                synchronized (c0543d.f4757a) {
                    interfaceC0204d = c0543d.f4763h;
                }
                if (interfaceC0204d == null) {
                    wVar = c0543d.w(H.f4723k, 119, "Service reset to null", r5);
                    break;
                }
                Bundle bundleI = ((C0198b) interfaceC0204d).i(c0543d.f4761f.getPackageName(), str, string, bundleC);
                y yVarH0 = AbstractC0119a.H0("getPurchaseHistory()", bundleI);
                C0547h c0547h = (C0547h) yVarH0.f4844b;
                if (c0547h != H.f4722j) {
                    c0543d.H(yVarH0.f4843a, 11, c0547h);
                    wVar = new w(c0547h, r5);
                    break;
                }
                ArrayList<String> stringArrayList = bundleI.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                ArrayList<String> stringArrayList2 = bundleI.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                ArrayList<String> stringArrayList3 = bundleI.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                boolean z5 = false;
                for (int i3 = 0; i3 < stringArrayList2.size(); i3++) {
                    String str2 = stringArrayList2.get(i3);
                    String str3 = stringArrayList3.get(i3);
                    AbstractC0244q0.f("BillingClient", "Purchase record found for sku : ".concat(String.valueOf(stringArrayList.get(i3))));
                    try {
                        PurchaseHistoryRecord purchaseHistoryRecord = new PurchaseHistoryRecord(str2, str3);
                        JSONObject jSONObject = purchaseHistoryRecord.f2818c;
                        if (TextUtils.isEmpty(jSONObject.optString("token", jSONObject.optString("purchaseToken")))) {
                            AbstractC0244q0.g("BillingClient", "BUG: empty/null token!");
                            z5 = true;
                        }
                        arrayList.add(purchaseHistoryRecord);
                    } catch (JSONException e) {
                        wVar = c0543d.w(H.f4721i, 51, "Got an exception trying to decode the purchase!", e);
                    }
                }
                if (z5) {
                    c0543d.H(26, 11, H.f4721i);
                }
                string = bundleI.getString("INAPP_CONTINUATION_TOKEN");
                AbstractC0244q0.f("BillingClient", "Continuation token: ".concat(String.valueOf(string)));
                if (TextUtils.isEmpty(string)) {
                    wVar = new w(H.f4722j, arrayList);
                    break;
                }
                r5 = 0;
            } catch (DeadObjectException e3) {
                wVar = c0543d.w(H.f4723k, 59, "Got exception trying to get purchase history", e3);
            } catch (Exception e4) {
                wVar = c0543d.w(H.f4721i, 59, "Got exception trying to get purchase history", e4);
            }
        }
        ((C0042q) this.f4824d).g(wVar.f4840b, wVar.f4839a);
        return null;
    }

    private final Object b() {
        Bundle bundleI;
        InterfaceC0204d interfaceC0204d;
        C0543d c0543d = this.f4822b;
        String str = (String) this.f4823c;
        String str2 = (String) this.f4824d;
        try {
            synchronized (c0543d.f4757a) {
                interfaceC0204d = c0543d.f4763h;
            }
            if (interfaceC0204d == null) {
                return AbstractC0244q0.i(H.f4723k, 119);
            }
            return ((C0198b) interfaceC0204d).g(c0543d.f4761f.getPackageName(), str, str2);
        } catch (DeadObjectException e) {
            C0547h c0547h = H.f4723k;
            String strA = F.a(e);
            bundleI = AbstractC0244q0.i(c0547h, 5);
            if (strA != null) {
                bundleI.putString("ADDITIONAL_LOG_DETAILS", strA);
            }
            return bundleI;
        } catch (Exception e3) {
            C0547h c0547h2 = H.f4721i;
            String strA2 = F.a(e3);
            bundleI = AbstractC0244q0.i(c0547h2, 5);
            if (strA2 != null) {
                bundleI.putString("ADDITIONAL_LOG_DETAILS", strA2);
            }
            return bundleI;
        }
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        InterfaceC0204d interfaceC0204d;
        int i3;
        String strE;
        E1.b bVar;
        InterfaceC0204d interfaceC0204d2;
        w wVarX;
        InterfaceC0204d interfaceC0204d3;
        Bundle bundleJ;
        InterfaceC0204d interfaceC0204d4;
        int i4 = 20;
        int i5 = 119;
        Exception exc = null;
        boolean z3 = true;
        switch (this.f4821a) {
            case 0:
                C0543d c0543d = this.f4822b;
                N2.w wVar = (N2.w) this.f4823c;
                C0042q c0042q = (C0042q) this.f4824d;
                c0543d.getClass();
                String str = wVar.f1276b;
                try {
                    AbstractC0244q0.f("BillingClient", "Consuming purchase with token: " + str);
                    synchronized (c0543d.f4757a) {
                        interfaceC0204d = c0543d.f4763h;
                        break;
                    }
                    if (interfaceC0204d == null) {
                        c0543d.B(c0042q, H.f4723k, 119, "Service has been reset to null.", null);
                    } else {
                        if (c0543d.f4770o) {
                            String packageName = c0543d.f4761f.getPackageName();
                            boolean z4 = c0543d.f4770o;
                            String str2 = c0543d.f4759c;
                            long jLongValue = c0543d.f4756E.longValue();
                            Bundle bundle = new Bundle();
                            if (z4) {
                                AbstractC0244q0.b(bundle, str2, jLongValue);
                            }
                            Bundle bundleF = ((C0198b) interfaceC0204d).f(packageName, str, bundle);
                            i3 = bundleF.getInt("RESPONSE_CODE");
                            strE = AbstractC0244q0.e("BillingClient", bundleF);
                        } else {
                            String packageName2 = c0543d.f4761f.getPackageName();
                            C0198b c0198b = (C0198b) interfaceC0204d;
                            Parcel parcelA = c0198b.a();
                            parcelA.writeInt(3);
                            parcelA.writeString(packageName2);
                            parcelA.writeString(str);
                            Parcel parcelB = c0198b.b(parcelA, 5);
                            i3 = parcelB.readInt();
                            parcelB.recycle();
                            strE = "";
                        }
                        C0547h c0547hA = H.a(strE, i3);
                        if (i3 == 0) {
                            AbstractC0244q0.f("BillingClient", "Successfully consumed purchase.");
                            ((C0340g) c0042q.f627g).a(M0.a.s(c0547hA));
                        } else {
                            c0543d.B(c0042q, c0547hA, 23, "Error consuming purchase with token. Response code: " + i3, null);
                        }
                    }
                } catch (DeadObjectException e) {
                    c0543d.B(c0042q, H.f4723k, 29, "Error consuming purchase!", e);
                } catch (Exception e3) {
                    c0543d.B(c0042q, H.f4721i, 29, "Error consuming purchase!", e3);
                }
                return null;
            case 1:
                C0543d c0543d2 = this.f4822b;
                b0.o oVar = (b0.o) this.f4823c;
                ArrayList arrayList = new ArrayList();
                String str3 = ((n) ((com.google.android.gms.internal.play_billing.D) oVar.f2762g).get(0)).f4817b;
                com.google.android.gms.internal.play_billing.D d3 = (com.google.android.gms.internal.play_billing.D) oVar.f2762g;
                int size = d3.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size) {
                        bVar = new E1.b(0, "", arrayList);
                    } else {
                        int i7 = i6 + 20;
                        ArrayList arrayList2 = new ArrayList(d3.subList(i6, i7 > size ? size : i7));
                        ArrayList<String> arrayList3 = new ArrayList<>();
                        int size2 = arrayList2.size();
                        for (int i8 = 0; i8 < size2; i8++) {
                            arrayList3.add(((n) arrayList2.get(i8)).f4816a);
                        }
                        Bundle bundle2 = new Bundle();
                        bundle2.putStringArrayList("ITEM_ID_LIST", arrayList3);
                        bundle2.putString("playBillingLibraryVersion", c0543d2.f4759c);
                        try {
                            synchronized (c0543d2.f4757a) {
                                interfaceC0204d2 = c0543d2.f4763h;
                                break;
                            }
                            if (interfaceC0204d2 == null) {
                                bVar = c0543d2.v(H.f4723k, 119, "Service has been reset to null.", null);
                            } else {
                                int i9 = true != c0543d2.w ? 17 : i4;
                                String packageName3 = c0543d2.f4761f.getPackageName();
                                boolean z5 = c0543d2.f4777v && c0543d2.f4752A.f4790a;
                                String str4 = c0543d2.f4759c;
                                c0543d2.o();
                                c0543d2.o();
                                c0543d2.o();
                                c0543d2.o();
                                long jLongValue2 = c0543d2.f4756E.longValue();
                                com.google.android.gms.internal.play_billing.D d4 = d3;
                                Bundle bundle3 = new Bundle();
                                AbstractC0244q0.b(bundle3, str4, jLongValue2);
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
                                    n nVar = (n) arrayList2.get(i10);
                                    int i11 = size;
                                    arrayList4.add(null);
                                    z6 |= !TextUtils.isEmpty(null);
                                    if (nVar.f4817b.equals("first_party")) {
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
                                Bundle bundleL = ((C0198b) interfaceC0204d2).l(i9, packageName3, str3, bundle2, bundle3);
                                if (bundleL == null) {
                                    bVar = c0543d2.v(H.f4709A, 44, "queryProductDetailsAsync got empty product details response.", null);
                                } else if (bundleL.containsKey("DETAILS_LIST")) {
                                    ArrayList<String> stringArrayList = bundleL.getStringArrayList("DETAILS_LIST");
                                    if (stringArrayList != null) {
                                        for (int i13 = 0; i13 < stringArrayList.size(); i13++) {
                                            try {
                                                m mVar = new m(stringArrayList.get(i13));
                                                AbstractC0244q0.f("BillingClient", "Got product details: ".concat(mVar.toString()));
                                                arrayList.add(mVar);
                                            } catch (JSONException e4) {
                                                bVar = c0543d2.v(H.a("Error trying to decode SkuDetails.", 6), 47, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e4);
                                            }
                                        }
                                        i6 = i7;
                                        d3 = d4;
                                        size = i12;
                                        i4 = 20;
                                    } else {
                                        bVar = c0543d2.v(H.f4709A, 46, "queryProductDetailsAsync got null response list", null);
                                    }
                                } else {
                                    int iA = AbstractC0244q0.a("BillingClient", bundleL);
                                    String strE2 = AbstractC0244q0.e("BillingClient", bundleL);
                                    bVar = iA != 0 ? c0543d2.v(H.a(strE2, iA), 23, A2.h.j("getSkuDetails() failed for queryProductDetailsAsync. Response code: ", iA), null) : c0543d2.v(H.a(strE2, 6), 45, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                                }
                            }
                        } catch (DeadObjectException e5) {
                            bVar = c0543d2.v(H.f4723k, 43, "queryProductDetailsAsync got a remote exception (try to reconnect).", e5);
                        } catch (Exception e6) {
                            bVar = c0543d2.v(H.f4721i, 43, "queryProductDetailsAsync got a remote exception (try to reconnect).", e6);
                        }
                    }
                }
                ((C0032g) this.f4824d).a(H.a((String) bVar.f234b, bVar.f233a), (ArrayList) bVar.f235c);
                return null;
            case 2:
                C0543d c0543d3 = this.f4822b;
                String str5 = (String) this.f4823c;
                c0543d3.getClass();
                AbstractC0244q0.f("BillingClient", "Querying owned items, item type: ".concat(String.valueOf(str5)));
                ArrayList arrayList7 = new ArrayList();
                boolean z7 = c0543d3.f4770o;
                boolean z8 = c0543d3.f4777v;
                c0543d3.f4752A.getClass();
                Bundle bundleC = AbstractC0244q0.c(z7, z8, c0543d3.f4752A.f4790a, c0543d3.f4759c, c0543d3.f4756E.longValue());
                String string = null;
                while (true) {
                    try {
                        synchronized (c0543d3.f4757a) {
                            interfaceC0204d3 = c0543d3.f4763h;
                            break;
                        }
                        if (interfaceC0204d3 == null) {
                            wVarX = c0543d3.x(H.f4723k, i5, "Service has been reset to null", exc);
                        } else {
                            if (c0543d3.f4770o) {
                                bundleJ = ((C0198b) interfaceC0204d3).k(z3 != c0543d3.f4777v ? 9 : 19, c0543d3.f4761f.getPackageName(), str5, string, bundleC);
                            } else {
                                bundleJ = ((C0198b) interfaceC0204d3).j(c0543d3.f4761f.getPackageName(), str5, string);
                            }
                            y yVarH0 = AbstractC0119a.H0("getPurchase()", bundleJ);
                            C0547h c0547h = (C0547h) yVarH0.f4844b;
                            if (c0547h != H.f4722j) {
                                wVarX = c0543d3.x(c0547h, yVarH0.f4843a, "Purchase bundle invalid", exc);
                            } else {
                                ArrayList<String> stringArrayList2 = bundleJ.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                                ArrayList<String> stringArrayList3 = bundleJ.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                                ArrayList<String> stringArrayList4 = bundleJ.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                                boolean z9 = false;
                                for (int i14 = 0; i14 < stringArrayList3.size(); i14++) {
                                    String str6 = stringArrayList3.get(i14);
                                    String str7 = stringArrayList4.get(i14);
                                    AbstractC0244q0.f("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList2.get(i14))));
                                    try {
                                        Purchase purchase = new Purchase(str6, str7);
                                        JSONObject jSONObject = purchase.f2815c;
                                        if (TextUtils.isEmpty(jSONObject.optString("token", jSONObject.optString("purchaseToken")))) {
                                            AbstractC0244q0.g("BillingClient", "BUG: empty/null token!");
                                            z9 = true;
                                        }
                                        arrayList7.add(purchase);
                                    } catch (JSONException e7) {
                                        wVarX = c0543d3.x(H.f4721i, 51, "Got an exception trying to decode the purchase!", e7);
                                    }
                                }
                                if (z9) {
                                    c0543d3.H(26, 9, H.f4721i);
                                }
                                string = bundleJ.getString("INAPP_CONTINUATION_TOKEN");
                                AbstractC0244q0.f("BillingClient", "Continuation token: ".concat(String.valueOf(string)));
                                if (TextUtils.isEmpty(string)) {
                                    wVarX = new w(H.f4722j, arrayList7);
                                } else {
                                    i5 = 119;
                                    exc = null;
                                    z3 = true;
                                }
                            }
                        }
                    } catch (DeadObjectException e8) {
                        wVarX = c0543d3.x(H.f4723k, 52, "Got exception trying to get purchases try to reconnect", e8);
                    } catch (Exception e9) {
                        wVarX = c0543d3.x(H.f4721i, 52, "Got exception trying to get purchases try to reconnect", e9);
                    }
                }
                ArrayList arrayList8 = wVarX.f4839a;
                if (arrayList8 != null) {
                    ((C0042q) this.f4824d).h(wVarX.f4840b, arrayList8);
                    return null;
                }
                C0042q c0042q2 = (C0042q) this.f4824d;
                C0547h c0547h2 = wVarX.f4840b;
                com.google.android.gms.internal.play_billing.A a3 = com.google.android.gms.internal.play_billing.D.f2862g;
                c0042q2.h(c0547h2, T.f2926j);
                return null;
            case 3:
                return a();
            case 4:
                return b();
            default:
                C0543d c0543d4 = this.f4822b;
                C0042q c0042q3 = (C0042q) this.f4823c;
                C0541b c0541b = (C0541b) this.f4824d;
                c0543d4.getClass();
                try {
                    synchronized (c0543d4.f4757a) {
                        interfaceC0204d4 = c0543d4.f4763h;
                        break;
                    }
                    if (interfaceC0204d4 == null) {
                        c0543d4.z(c0042q3, H.f4723k, 119, null);
                    } else {
                        String packageName4 = c0543d4.f4761f.getPackageName();
                        String str8 = c0541b.f4747a;
                        String str9 = c0543d4.f4759c;
                        long jLongValue3 = c0543d4.f4756E.longValue();
                        Bundle bundle4 = new Bundle();
                        AbstractC0244q0.b(bundle4, str9, jLongValue3);
                        Bundle bundleE = ((C0198b) interfaceC0204d4).e(packageName4, str8, bundle4);
                        ((C0340g) c0042q3.f627g).a(M0.a.s(H.a(AbstractC0244q0.e("BillingClient", bundleE), AbstractC0244q0.a("BillingClient", bundleE))));
                    }
                } catch (DeadObjectException e10) {
                    c0543d4.z(c0042q3, H.f4723k, 28, e10);
                } catch (Exception e11) {
                    c0543d4.z(c0042q3, H.f4721i, 28, e11);
                }
                return null;
        }
    }
}
