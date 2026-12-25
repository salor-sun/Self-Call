package com.android.billingclient.api;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.android.billingclient.api.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1999i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JSONObject f28171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f28172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f28173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f28174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f28175f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f28176g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f28177h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f28178i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f28179j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f28180k;

    /* JADX INFO: renamed from: com.android.billingclient.api.i$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f28181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f28182b;

        a(JSONObject jSONObject) {
            this.f28181a = jSONObject.getInt("commitmentPaymentsCount");
            this.f28182b = jSONObject.optInt("subsequentCommitmentPaymentsCount");
        }

        public int a() {
            return this.f28181a;
        }

        public int b() {
            return this.f28182b;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.i$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f28183a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f28184b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f28185c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f28186d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f28187e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f28188f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final List f28189g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Long f28190h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final a f28191i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final e f28192j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final C0383b f28193k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final String f28194l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final c f28195m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final d f28196n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final j0 f28197o;

        /* JADX INFO: renamed from: com.android.billingclient.api.i$b$a */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Integer f28198a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final C0382a f28199b;

            /* JADX INFO: renamed from: com.android.billingclient.api.i$b$a$a, reason: collision with other inner class name */
            public static final class C0382a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final String f28200a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final long f28201b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private final String f28202c;

                C0382a(JSONObject jSONObject) {
                    this.f28200a = jSONObject.optString("formattedDiscountAmount");
                    this.f28201b = jSONObject.optLong("discountAmountMicros");
                    this.f28202c = jSONObject.optString("discountAmountCurrencyCode");
                }

                public long a() {
                    return this.f28201b;
                }

                public String b() {
                    return this.f28200a;
                }
            }

            a(JSONObject jSONObject) {
                this.f28198a = jSONObject.has("percentageDiscount") ? Integer.valueOf(jSONObject.optInt("percentageDiscount")) : null;
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("discountAmount");
                this.f28199b = jSONObjectOptJSONObject != null ? new C0382a(jSONObjectOptJSONObject) : null;
            }

            public C0382a a() {
                return this.f28199b;
            }

            public Integer b() {
                return this.f28198a;
            }
        }

        /* JADX INFO: renamed from: com.android.billingclient.api.i$b$b, reason: collision with other inner class name */
        public static final class C0383b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f28203a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f28204b;

            C0383b(JSONObject jSONObject) {
                this.f28203a = jSONObject.getInt("maximumQuantity");
                this.f28204b = jSONObject.getInt("remainingQuantity");
            }

            public int a() {
                return this.f28203a;
            }

            public int b() {
                return this.f28204b;
            }
        }

        /* JADX INFO: renamed from: com.android.billingclient.api.i$b$c */
        public static final class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final long f28205a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final long f28206b;

            c(JSONObject jSONObject) {
                this.f28205a = jSONObject.getLong("preorderReleaseTimeMillis");
                this.f28206b = jSONObject.getLong("preorderPresaleEndTimeMillis");
            }

            public long a() {
                return this.f28206b;
            }

            public long b() {
                return this.f28205a;
            }
        }

        /* JADX INFO: renamed from: com.android.billingclient.api.i$b$d */
        public static final class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f28207a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f28208b;

            d(JSONObject jSONObject) {
                this.f28207a = jSONObject.getString("rentalPeriod");
                String strOptString = jSONObject.optString("rentalExpirationPeriod");
                this.f28208b = true == strOptString.isEmpty() ? null : strOptString;
            }

            public String a() {
                return this.f28208b;
            }

            public String b() {
                return this.f28207a;
            }
        }

        /* JADX INFO: renamed from: com.android.billingclient.api.i$b$e */
        public static final class e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Long f28209a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Long f28210b;

            e(JSONObject jSONObject) {
                this.f28209a = jSONObject.has("startTimeMillis") ? Long.valueOf(jSONObject.optLong("startTimeMillis")) : null;
                this.f28210b = jSONObject.has("endTimeMillis") ? Long.valueOf(jSONObject.optLong("endTimeMillis")) : null;
            }

            public Long a() {
                return this.f28210b;
            }

            public Long b() {
                return this.f28209a;
            }
        }

        b(JSONObject jSONObject) {
            this.f28183a = jSONObject.optString("formattedPrice");
            this.f28184b = jSONObject.optLong("priceAmountMicros");
            this.f28185c = jSONObject.optString("priceCurrencyCode");
            String strOptString = jSONObject.optString("offerIdToken");
            this.f28186d = true == strOptString.isEmpty() ? null : strOptString;
            String strOptString2 = jSONObject.optString("offerId");
            this.f28187e = true == strOptString2.isEmpty() ? null : strOptString2;
            String strOptString3 = jSONObject.optString("purchaseOptionId");
            this.f28188f = true == strOptString3.isEmpty() ? null : strOptString3;
            jSONObject.optInt("offerType");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("offerTags");
            this.f28189g = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    this.f28189g.add(jSONArrayOptJSONArray.getString(i10));
                }
            }
            this.f28190h = jSONObject.has("fullPriceMicros") ? Long.valueOf(jSONObject.optLong("fullPriceMicros")) : null;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("discountDisplayInfo");
            this.f28191i = jSONObjectOptJSONObject == null ? null : new a(jSONObjectOptJSONObject);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("validTimeWindow");
            this.f28192j = jSONObjectOptJSONObject2 == null ? null : new e(jSONObjectOptJSONObject2);
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("limitedQuantityInfo");
            this.f28193k = jSONObjectOptJSONObject3 == null ? null : new C0383b(jSONObjectOptJSONObject3);
            this.f28194l = jSONObject.optString("serializedDocid");
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("preorderDetails");
            this.f28195m = jSONObjectOptJSONObject4 == null ? null : new c(jSONObjectOptJSONObject4);
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("rentalDetails");
            this.f28196n = jSONObjectOptJSONObject5 == null ? null : new d(jSONObjectOptJSONObject5);
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("autoPayDetails");
            this.f28197o = jSONObjectOptJSONObject6 != null ? new j0(jSONObjectOptJSONObject6) : null;
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("pricingPhases");
            if (jSONArrayOptJSONArray2 == null) {
                return;
            }
            new d(jSONArrayOptJSONArray2);
        }

        public a a() {
            return this.f28191i;
        }

        public String b() {
            return this.f28183a;
        }

        public Long c() {
            return this.f28190h;
        }

        public C0383b d() {
            return this.f28193k;
        }

        public String e() {
            return this.f28187e;
        }

        public List f() {
            return this.f28189g;
        }

        public String g() {
            return this.f28186d;
        }

        public c h() {
            return this.f28195m;
        }

        public long i() {
            return this.f28184b;
        }

        public String j() {
            return this.f28185c;
        }

        public String k() {
            return this.f28188f;
        }

        public d l() {
            return this.f28196n;
        }

        public e m() {
            return this.f28192j;
        }

        public final j0 n() {
            return this.f28197o;
        }

        final String o() {
            return this.f28194l;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.i$c */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f28211a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f28212b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f28213c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f28214d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f28215e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f28216f;

        c(JSONObject jSONObject) {
            this.f28214d = jSONObject.optString("billingPeriod");
            this.f28213c = jSONObject.optString("priceCurrencyCode");
            this.f28211a = jSONObject.optString("formattedPrice");
            this.f28212b = jSONObject.optLong("priceAmountMicros");
            this.f28216f = jSONObject.optInt("recurrenceMode");
            this.f28215e = jSONObject.optInt("billingCycleCount");
        }

        public int a() {
            return this.f28215e;
        }

        public String b() {
            return this.f28214d;
        }

        public String c() {
            return this.f28211a;
        }

        public long d() {
            return this.f28212b;
        }

        public String e() {
            return this.f28213c;
        }

        public int f() {
            return this.f28216f;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.i$d */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f28217a;

        d(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList.add(new c(jSONObjectOptJSONObject));
                    }
                }
            }
            this.f28217a = arrayList;
        }

        public List a() {
            return this.f28217a;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.i$e */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f28218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f28219b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f28220c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final d f28221d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List f28222e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final a f28223f;

        e(JSONObject jSONObject) throws JSONException {
            this.f28218a = jSONObject.optString("basePlanId");
            String strOptString = jSONObject.optString("offerId");
            this.f28219b = true == strOptString.isEmpty() ? null : strOptString;
            this.f28220c = jSONObject.getString("offerIdToken");
            this.f28221d = new d(jSONObject.getJSONArray("pricingPhases"));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("installmentPlanDetails");
            this.f28223f = jSONObjectOptJSONObject != null ? new a(jSONObjectOptJSONObject) : null;
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("transitionPlanDetails");
            if (jSONObjectOptJSONObject2 != null) {
                jSONObjectOptJSONObject2.getString("productId");
                jSONObjectOptJSONObject2.optString("title");
                jSONObjectOptJSONObject2.optString("name");
                jSONObjectOptJSONObject2.optString("description");
                jSONObjectOptJSONObject2.optString("basePlanId");
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("pricingPhase");
                if (jSONObjectOptJSONObject3 != null) {
                    new c(jSONObjectOptJSONObject3);
                }
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("offerTags");
            if (jSONArrayOptJSONArray != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    arrayList.add(jSONArrayOptJSONArray.getString(i10));
                }
            }
            this.f28222e = arrayList;
        }

        public String a() {
            return this.f28218a;
        }

        public a b() {
            return this.f28223f;
        }

        public String c() {
            return this.f28219b;
        }

        public List d() {
            return this.f28222e;
        }

        public String e() {
            return this.f28220c;
        }

        public d f() {
            return this.f28221d;
        }
    }

    C1999i(String str) {
        this.f28170a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f28171b = jSONObject;
        String strOptString = jSONObject.optString("productId");
        this.f28172c = strOptString;
        String strOptString2 = jSONObject.optString("type");
        this.f28173d = strOptString2;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product id cannot be empty.");
        }
        if (TextUtils.isEmpty(strOptString2)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.f28174e = jSONObject.optString("title");
        this.f28175f = jSONObject.optString("name");
        this.f28176g = jSONObject.optString("description");
        jSONObject.optString("packageDisplayName");
        jSONObject.optString("iconUrl");
        this.f28177h = jSONObject.optString("skuDetailsToken");
        this.f28178i = jSONObject.optString("serializedDocid");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("subscriptionOfferDetails");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                arrayList.add(new e(jSONArrayOptJSONArray.getJSONObject(i10)));
            }
            this.f28179j = arrayList;
        } else {
            this.f28179j = (strOptString2.equals("subs") || strOptString2.equals("play_pass_subs")) ? new ArrayList() : null;
        }
        JSONObject jSONObjectOptJSONObject = this.f28171b.optJSONObject("oneTimePurchaseOfferDetails");
        JSONArray jSONArrayOptJSONArray2 = this.f28171b.optJSONArray("oneTimePurchaseOfferDetailsList");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                arrayList2.add(new b(jSONArrayOptJSONArray2.getJSONObject(i11)));
            }
            this.f28180k = arrayList2;
            return;
        }
        if (jSONObjectOptJSONObject == null) {
            this.f28180k = null;
        } else {
            arrayList2.add(new b(jSONObjectOptJSONObject));
            this.f28180k = arrayList2;
        }
    }

    public String a() {
        return this.f28176g;
    }

    public String b() {
        return this.f28175f;
    }

    public b c() {
        List list = this.f28180k;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (b) list.get(0);
    }

    public List d() {
        return this.f28180k;
    }

    public String e() {
        return this.f28172c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1999i) {
            return TextUtils.equals(this.f28170a, ((C1999i) obj).f28170a);
        }
        return false;
    }

    public String f() {
        return this.f28173d;
    }

    public List g() {
        return this.f28179j;
    }

    public String h() {
        return this.f28174e;
    }

    public int hashCode() {
        return this.f28170a.hashCode();
    }

    public final String i() {
        return this.f28171b.optString("packageName");
    }

    final String j() {
        return this.f28177h;
    }

    final String k(String str) {
        List<b> list;
        if (!TextUtils.isEmpty(str) && (list = this.f28180k) != null && !list.isEmpty()) {
            for (b bVar : list) {
                if (!TextUtils.isEmpty(bVar.o()) && Objects.equals(bVar.g(), str)) {
                    return bVar.o();
                }
            }
        }
        return this.f28178i;
    }

    public String toString() {
        List list = this.f28179j;
        return "ProductDetails{jsonString='" + this.f28170a + "', parsedJson=" + this.f28171b.toString() + ", productId='" + this.f28172c + "', productType='" + this.f28173d + "', title='" + this.f28174e + "', productDetailsToken='" + this.f28177h + "', subscriptionOfferDetails=" + String.valueOf(list) + "}";
    }
}
