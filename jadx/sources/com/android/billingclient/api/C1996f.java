package com.android.billingclient.api;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.android.billingclient.api.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1996f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JSONObject f28150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f28151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f28152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f28153e;

    /* JADX INFO: renamed from: com.android.billingclient.api.f$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f28154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f28155b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f28156c;

        /* synthetic */ a(JSONObject jSONObject, p327x3.O o10) {
            this.f28154a = jSONObject.optString("productId");
            this.f28155b = jSONObject.optString("productType");
            String strOptString = jSONObject.optString("offerToken");
            this.f28156c = true == strOptString.isEmpty() ? null : strOptString;
        }

        public String a() {
            return this.f28154a;
        }

        public String b() {
            return this.f28156c;
        }

        public String c() {
            return this.f28155b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f28154a.equals(aVar.a()) && this.f28155b.equals(aVar.c()) && Objects.equals(this.f28156c, aVar.b());
        }

        public int hashCode() {
            return Objects.hash(this.f28154a, this.f28155b, this.f28156c);
        }

        public String toString() {
            return String.format("{id: %s, type: %s, offer token: %s}", this.f28154a, this.f28155b, this.f28156c);
        }
    }

    C1996f(String str) {
        this.f28149a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f28150b = jSONObject;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("products");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new a(jSONObjectOptJSONObject, null));
                }
            }
        }
        this.f28151c = arrayList;
        this.f28152d = a("originalExternalTransactionId");
        this.f28153e = a("externalTransactionToken");
    }

    private final String a(String str) {
        String strOptString = this.f28150b.optString(str);
        if (strOptString.isEmpty()) {
            return null;
        }
        return strOptString;
    }
}
