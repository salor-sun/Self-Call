package com.android.billingclient.api;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.android.billingclient.api.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1993c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28112a;

    private C1993c(String str, String str2) {
        this.f28112a = str2;
    }

    static C1993c a(String str) {
        return new C1993c(null, str);
    }

    public String b() {
        return this.f28112a;
    }

    C1993c(String str) {
        this.f28112a = new JSONObject(str).optString("countryCode");
    }
}
