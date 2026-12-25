package com.android.billingclient.api;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.android.billingclient.api.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2002l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f28240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f28241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f28242e;

    C2002l(String str) {
        this.f28238a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f28239b = jSONObject.optString("productId");
        String strOptString = jSONObject.optString("type");
        this.f28240c = strOptString;
        this.f28241d = jSONObject.has("statusCode") ? jSONObject.optInt("statusCode") : 0;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.f28242e = jSONObject.optString("serializedDocid");
    }

    public String a() {
        return this.f28239b;
    }

    public String b() {
        return this.f28240c;
    }

    public int c() {
        return this.f28241d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2002l) {
            return TextUtils.equals(this.f28238a, ((C2002l) obj).f28238a);
        }
        return false;
    }

    public int hashCode() {
        return this.f28238a.hashCode();
    }

    public String toString() {
        return "UnfetchedProduct{productId='" + this.f28239b + "', productType='" + this.f28240c + "', statusCode=" + this.f28241d + "}";
    }
}
