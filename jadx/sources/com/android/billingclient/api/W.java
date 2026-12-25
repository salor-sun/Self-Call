package com.android.billingclient.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.internal.play_billing.AbstractBinderC2233o;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class W implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ X f28015a;

    /* synthetic */ W(X x10, p327x3.K k10) {
        Objects.requireNonNull(x10);
        this.f28015a = x10;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.gms.internal.play_billing.Q.l("BillingClientTesting", "Billing Override Service connected.");
        X x10 = this.f28015a;
        x10.f28018Q = AbstractBinderC2233o.o2(iBinder);
        x10.f28017P = 2;
        x10.r1(26);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.google.android.gms.internal.play_billing.Q.m("BillingClientTesting", "Billing Override Service disconnected.");
        X x10 = this.f28015a;
        x10.f28018Q = null;
        x10.f28017P = 0;
    }
}
