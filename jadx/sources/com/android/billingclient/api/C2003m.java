package com.android.billingclient.api;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.android.billingclient.api.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2003m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JSONObject f28245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f28246c;

    /* JADX INFO: renamed from: com.android.billingclient.api.m$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f28247a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f28248b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f28249c;

        public String a() {
            return this.f28247a;
        }

        public String b() {
            return this.f28249c;
        }

        public String c() {
            return this.f28248b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f28247a.equals(aVar.a()) && this.f28248b.equals(aVar.c()) && Objects.equals(this.f28249c, aVar.b());
        }

        public int hashCode() {
            return Objects.hash(this.f28247a, this.f28248b, this.f28249c);
        }

        public String toString() {
            return String.format("{id: %s, type: %s, offer token: %s}", this.f28247a, this.f28248b, this.f28249c);
        }

        private a(JSONObject jSONObject) {
            this.f28247a = jSONObject.optString("productId");
            this.f28248b = jSONObject.optString("productType");
            String strOptString = jSONObject.optString("offerToken");
            this.f28249c = true == strOptString.isEmpty() ? null : strOptString;
        }
    }

    C2003m(String str) {
        this.f28244a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f28245b = jSONObject;
        this.f28246c = a(jSONObject.optJSONArray("products"));
    }

    private static List a(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new a(jSONObjectOptJSONObject));
                }
            }
        }
        return arrayList;
    }
}
