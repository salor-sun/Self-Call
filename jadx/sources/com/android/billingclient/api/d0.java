package com.android.billingclient.api;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.gms.internal.play_billing.C2199h1;
import com.google.android.gms.internal.play_billing.C2205i1;
import com.google.android.gms.internal.play_billing.W2;

/* JADX INFO: loaded from: classes.dex */
abstract class d0 {
    static Bundle a(C2205i1 c2205i1, W2 w10) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("REQUEST_METADATA", c2205i1.a());
        bundle.putByteArray("REQUEST_PARAMS", w10.a());
        return bundle;
    }

    static C2205i1 b(String str, int i10, Context context, String str2) {
        String strValueOf;
        C2199h1 c2199h1C = C2205i1.C();
        c2199h1C.q("9.1.0");
        c2199h1C.r(24);
        c2199h1C.o(context.getPackageName());
        c2199h1C.p(str2);
        try {
            strValueOf = String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            com.google.android.gms.internal.play_billing.Q.m("DelegationApiParamsBuilder", "No version code is found!");
            strValueOf = null;
        }
        if (strValueOf != null) {
            c2199h1C.n(strValueOf);
        }
        return (C2205i1) c2199h1C.j();
    }
}
