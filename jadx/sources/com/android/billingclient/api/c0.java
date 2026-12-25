package com.android.billingclient.api;

/* JADX INFO: loaded from: classes.dex */
enum c0 {
    GET_BILLING_CONFIG("getBillingConfig", 29),
    IS_BILLING_PROGRAM_AVAILABLE_ASYNC("isIndirectBillingProgramAvailable", 33),
    CREATE_BILLING_PROGRAM_REPORTING_DETAILS_ASYNC("createIndirectBillingReportingDetails", 35),
    GET_BILLING_CHOICE_INFO_ASYNC("getBillingChoiceInfo", 40);


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f28118q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f28119r;

    c0(String str, int i10) {
        this.f28118q = str;
        this.f28119r = i10;
    }

    final String a() {
        return this.f28118q;
    }

    final int f() {
        return this.f28119r;
    }
}
