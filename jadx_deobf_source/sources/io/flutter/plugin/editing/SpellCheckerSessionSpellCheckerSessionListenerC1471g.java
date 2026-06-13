package io.flutter.plugin.editing;

import android.view.textservice.SentenceSuggestionsInfo;
import android.view.textservice.SpellCheckerSession;
import android.view.textservice.SuggestionsInfo;
import android.view.textservice.TextInfo;
import android.view.textservice.TextServicesManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import p040K1.C0448c;
import p047M1.C0515c;
import p102c2.C1053a;

/* JADX INFO: renamed from: io.flutter.plugin.editing.g */
/* JADX INFO: loaded from: classes.dex */
public final class SpellCheckerSessionSpellCheckerSessionListenerC1471g implements SpellCheckerSession.SpellCheckerSessionListener {

    /* JADX INFO: renamed from: a */
    public final C0448c f3978a;

    /* JADX INFO: renamed from: b */
    public final TextServicesManager f3979b;

    /* JADX INFO: renamed from: c */
    public SpellCheckerSession f3980c;

    /* JADX INFO: renamed from: d */
    public C0515c f3981d;

    public SpellCheckerSessionSpellCheckerSessionListenerC1471g(TextServicesManager textServicesManager, C0448c c0448c) {
        this.f3979b = textServicesManager;
        this.f3978a = c0448c;
        c0448c.f1015g = this;
    }

    /* JADX INFO: renamed from: a */
    public final void m3105a(String str, String str2, C0515c c0515c) {
        if (this.f3981d != null) {
            c0515c.mo1060a("error", "Previous spell check request still pending.", null);
            return;
        }
        this.f3981d = c0515c;
        Locale localeM2262a = C1053a.m2262a(str);
        if (this.f3980c == null) {
            this.f3980c = this.f3979b.newSpellCheckerSession(null, localeM2262a, this, true);
        }
        this.f3980c.getSentenceSuggestions(new TextInfo[]{new TextInfo(str2)}, 5);
    }

    @Override // android.view.textservice.SpellCheckerSession.SpellCheckerSessionListener
    public final void onGetSentenceSuggestions(SentenceSuggestionsInfo[] sentenceSuggestionsInfoArr) {
        if (sentenceSuggestionsInfoArr.length == 0) {
            this.f3981d.mo1061b(new ArrayList());
            this.f3981d = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        SentenceSuggestionsInfo sentenceSuggestionsInfo = sentenceSuggestionsInfoArr[0];
        if (sentenceSuggestionsInfo == null) {
            this.f3981d.mo1061b(new ArrayList());
            this.f3981d = null;
            return;
        }
        for (int i3 = 0; i3 < sentenceSuggestionsInfo.getSuggestionsCount(); i3++) {
            SuggestionsInfo suggestionsInfoAt = sentenceSuggestionsInfo.getSuggestionsInfoAt(i3);
            int suggestionsCount = suggestionsInfoAt.getSuggestionsCount();
            if (suggestionsCount > 0) {
                HashMap map = new HashMap();
                int offsetAt = sentenceSuggestionsInfo.getOffsetAt(i3);
                int lengthAt = sentenceSuggestionsInfo.getLengthAt(i3) + offsetAt;
                map.put("startIndex", Integer.valueOf(offsetAt));
                map.put("endIndex", Integer.valueOf(lengthAt));
                ArrayList arrayList2 = new ArrayList();
                boolean z3 = false;
                for (int i4 = 0; i4 < suggestionsCount; i4++) {
                    String suggestionAt = suggestionsInfoAt.getSuggestionAt(i4);
                    if (!suggestionAt.equals("")) {
                        arrayList2.add(suggestionAt);
                        z3 = true;
                    }
                }
                if (z3) {
                    map.put("suggestions", arrayList2);
                    arrayList.add(map);
                }
            }
        }
        this.f3981d.mo1061b(arrayList);
        this.f3981d = null;
    }

    @Override // android.view.textservice.SpellCheckerSession.SpellCheckerSessionListener
    public final void onGetSuggestions(SuggestionsInfo[] suggestionsInfoArr) {
    }
}
