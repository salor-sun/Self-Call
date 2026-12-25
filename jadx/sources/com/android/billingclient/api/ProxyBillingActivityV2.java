package com.android.billingclient.api;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.google.android.gms.internal.play_billing.B3;

/* JADX INFO: loaded from: classes.dex */
public class ProxyBillingActivityV2 extends p028c.j {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private p071f.c f27991M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private p071f.c f27992N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private p071f.c f27993O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private p071f.c f27994P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private p071f.c f27995Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private p071f.c f27996R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private ResultReceiver f27997S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private ResultReceiver f27998T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private ResultReceiver f27999U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private ResultReceiver f28000V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private ResultReceiver f28001W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private ResultReceiver f28002X;

    private static final U0.e i0() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 36) {
            return U0.e.a().b(3);
        }
        if (i10 >= 34) {
            return U0.e.a().b(1);
        }
        return null;
    }

    final void c0(p071f.a aVar) {
        Intent intentA = aVar.a();
        int iC = com.google.android.gms.internal.play_billing.Q.h(intentA, "ProxyBillingActivityV2").c();
        ResultReceiver resultReceiver = this.f27997S;
        if (resultReceiver != null) {
            resultReceiver.send(iC, intentA == null ? null : intentA.getExtras());
        }
        if (aVar.b() != -1 || iC != 0) {
            com.google.android.gms.internal.play_billing.Q.m("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + aVar.b() + " and billing's responseCode: " + iC);
        }
        finish();
    }

    final void d0(p071f.a aVar) {
        Intent intentA = aVar.a();
        int iC = com.google.android.gms.internal.play_billing.Q.h(intentA, "ProxyBillingActivityV2").c();
        ResultReceiver resultReceiver = this.f28001W;
        if (resultReceiver != null) {
            resultReceiver.send(iC, intentA == null ? null : intentA.getExtras());
        }
        if (aVar.b() != -1 || iC != 0) {
            com.google.android.gms.internal.play_billing.Q.m("ProxyBillingActivityV2", "Billing program info dialog finished with resultCode " + aVar.b() + " and billing's responseCode: " + iC);
        }
        finish();
    }

    final void e0(p071f.a aVar) {
        Intent intentA = aVar.a();
        int iC = com.google.android.gms.internal.play_billing.Q.h(intentA, "ProxyBillingActivityV2").c();
        ResultReceiver resultReceiver = this.f27998T;
        if (resultReceiver != null) {
            resultReceiver.send(iC, intentA == null ? null : intentA.getExtras());
        }
        if (aVar.b() != -1 || iC != 0) {
            com.google.android.gms.internal.play_billing.Q.m("ProxyBillingActivityV2", String.format("External offer dialog finished with resultCode: %s and billing's responseCode: %s", Integer.valueOf(aVar.b()), Integer.valueOf(iC)));
        }
        finish();
    }

    final void f0(p071f.a aVar) {
        Intent intentA = aVar.a();
        Bundle extras = intentA == null ? null : intentA.getExtras();
        if (aVar.b() != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            com.google.android.gms.internal.play_billing.Q.m("ProxyBillingActivityV2", String.format("External offer flow finished with resultCode: %s", Integer.valueOf(aVar.b())));
            extras.putInt("INTERNAL_LOG_ERROR_REASON", B3.ERROR_IN_ACTIVITY_RESULT.c());
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", String.format("External offer flow finished with error resultCode: %s", Integer.valueOf(aVar.b())));
        }
        int iC = com.google.android.gms.internal.play_billing.Q.h(intentA, "ProxyBillingActivityV2").c();
        ResultReceiver resultReceiver = this.f27999U;
        if (resultReceiver != null) {
            resultReceiver.send(iC, extras);
        } else {
            com.google.android.gms.internal.play_billing.Q.m("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (iC != 0) {
            com.google.android.gms.internal.play_billing.Q.m("ProxyBillingActivityV2", String.format("External offer flow finished with billing responseCode: %s", Integer.valueOf(iC)));
        }
        finish();
    }

    final void g0(p071f.a aVar) {
        Intent intentA = aVar.a();
        Bundle extras = intentA == null ? null : intentA.getExtras();
        if (aVar.b() != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            com.google.android.gms.internal.play_billing.Q.m("ProxyBillingActivityV2", String.format("Launch external link flow finished with resultCode: %s", Integer.valueOf(aVar.b())));
            extras.putInt("INTERNAL_LOG_ERROR_REASON", B3.ERROR_IN_ACTIVITY_RESULT.c());
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", String.format("Launch external link flow finished with error resultCode: %s", Integer.valueOf(aVar.b())));
        }
        int iC = com.google.android.gms.internal.play_billing.Q.h(intentA, "ProxyBillingActivityV2").c();
        ResultReceiver resultReceiver = this.f28000V;
        if (resultReceiver != null) {
            resultReceiver.send(iC, extras);
        } else {
            com.google.android.gms.internal.play_billing.Q.m("ProxyBillingActivityV2", "Launch external link flow result receiver is null");
        }
        if (iC != 0) {
            com.google.android.gms.internal.play_billing.Q.m("ProxyBillingActivityV2", String.format("Launch external link flow finished with billing responseCode: %s", Integer.valueOf(iC)));
        }
        finish();
    }

    final void h0(p071f.a aVar) {
        Intent intentA = aVar.a();
        int iC = com.google.android.gms.internal.play_billing.Q.h(intentA, "ProxyBillingActivityV2").c();
        ResultReceiver resultReceiver = this.f28002X;
        if (resultReceiver != null) {
            resultReceiver.send(iC, intentA == null ? null : intentA.getExtras());
        }
        if (aVar.b() != -1 || iC != 0) {
            com.google.android.gms.internal.play_billing.Q.m("ProxyBillingActivityV2", String.format("Subscription management action finished with resultCode: %s and billing's responseCode: %s", Integer.valueOf(aVar.b()), Integer.valueOf(iC)));
        }
        finish();
    }

    @Override // p028c.j, U0.j, android.app.Activity
    protected final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f27991M = a0(new p085g.d(), new p071f.b() { // from class: com.android.billingclient.api.k0
            @Override // p071f.b
            public final void a(Object obj) {
                this.f28237a.c0((p071f.a) obj);
            }
        });
        this.f27992N = a0(new p085g.d(), new p071f.b() { // from class: com.android.billingclient.api.l0
            @Override // p071f.b
            public final void a(Object obj) {
                this.f28243a.e0((p071f.a) obj);
            }
        });
        this.f27993O = a0(new p085g.d(), new p071f.b() { // from class: com.android.billingclient.api.m0
            @Override // p071f.b
            public final void a(Object obj) {
                this.f28250a.f0((p071f.a) obj);
            }
        });
        this.f27994P = a0(new p085g.d(), new p071f.b() { // from class: com.android.billingclient.api.n0
            @Override // p071f.b
            public final void a(Object obj) {
                this.f28251a.g0((p071f.a) obj);
            }
        });
        this.f27995Q = a0(new p085g.d(), new p071f.b() { // from class: com.android.billingclient.api.o0
            @Override // p071f.b
            public final void a(Object obj) {
                this.f28254a.d0((p071f.a) obj);
            }
        });
        this.f27996R = a0(new p085g.d(), new p071f.b() { // from class: com.android.billingclient.api.p0
            @Override // p071f.b
            public final void a(Object obj) {
                this.f28257a.h0((p071f.a) obj);
            }
        });
        if (bundle != null) {
            if (bundle.containsKey("alternative_billing_only_dialog_result_receiver")) {
                this.f27997S = (ResultReceiver) bundle.getParcelable("alternative_billing_only_dialog_result_receiver");
            }
            if (bundle.containsKey("external_payment_dialog_result_receiver")) {
                this.f27998T = (ResultReceiver) bundle.getParcelable("external_payment_dialog_result_receiver");
            }
            if (bundle.containsKey("external_offer_flow_result_receiver")) {
                this.f27999U = (ResultReceiver) bundle.getParcelable("external_offer_flow_result_receiver");
            }
            if (bundle.containsKey("launch_external_link_result_receiver")) {
                this.f28000V = (ResultReceiver) bundle.getParcelable("launch_external_link_result_receiver");
            }
            if (bundle.containsKey("billing_program_information_dialog_result_receiver")) {
                this.f28001W = (ResultReceiver) bundle.getParcelable("billing_program_information_dialog_result_receiver");
            }
            if (bundle.containsKey("subscription_management_action_result_receiver")) {
                this.f28002X = (ResultReceiver) bundle.getParcelable("subscription_management_action_result_receiver");
                return;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.Q.l("ProxyBillingActivityV2", "Launching Play Store billing dialog");
        if (getIntent().hasExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT")) {
            PendingIntent pendingIntent = (PendingIntent) getIntent().getParcelableExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
            this.f27997S = (ResultReceiver) getIntent().getParcelableExtra("alternative_billing_only_dialog_result_receiver");
            this.f27991M.b(new f.g.a(pendingIntent).a(), i0());
            return;
        }
        if (getIntent().hasExtra("external_payment_dialog_pending_intent")) {
            PendingIntent pendingIntent2 = (PendingIntent) getIntent().getParcelableExtra("external_payment_dialog_pending_intent");
            this.f27998T = (ResultReceiver) getIntent().getParcelableExtra("external_payment_dialog_result_receiver");
            this.f27992N.b(new f.g.a(pendingIntent2).a(), i0());
            return;
        }
        if (getIntent().hasExtra("external_offer_flow_pending_intent")) {
            PendingIntent pendingIntent3 = (PendingIntent) getIntent().getParcelableExtra("external_offer_flow_pending_intent");
            this.f27999U = (ResultReceiver) getIntent().getParcelableExtra("external_offer_flow_result_receiver");
            this.f27993O.b(new f.g.a(pendingIntent3).a(), i0());
            return;
        }
        if (getIntent().hasExtra("launch_external_link_flow_pending_intent")) {
            PendingIntent pendingIntent4 = (PendingIntent) getIntent().getParcelableExtra("launch_external_link_flow_pending_intent");
            this.f28000V = (ResultReceiver) getIntent().getParcelableExtra("launch_external_link_result_receiver");
            this.f27994P.b(new f.g.a(pendingIntent4).a(), i0());
        } else if (getIntent().hasExtra("billing_program_information_dialog_pending_intent")) {
            PendingIntent pendingIntent5 = (PendingIntent) getIntent().getParcelableExtra("billing_program_information_dialog_pending_intent");
            this.f28001W = (ResultReceiver) getIntent().getParcelableExtra("billing_program_information_dialog_result_receiver");
            this.f27995Q.b(new f.g.a(pendingIntent5).a(), i0());
        } else if (getIntent().hasExtra("SUBSCRIPTION_MANAGEMENT_INTENT")) {
            PendingIntent pendingIntent6 = (PendingIntent) getIntent().getParcelableExtra("SUBSCRIPTION_MANAGEMENT_INTENT");
            this.f28002X = (ResultReceiver) getIntent().getParcelableExtra("subscription_management_action_result_receiver");
            this.f27996R.b(new f.g.a(pendingIntent6).a(), i0());
        }
    }

    @Override // p028c.j, U0.j, android.app.Activity
    protected final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.f27997S;
        if (resultReceiver != null) {
            bundle.putParcelable("alternative_billing_only_dialog_result_receiver", resultReceiver);
        }
        ResultReceiver resultReceiver2 = this.f27998T;
        if (resultReceiver2 != null) {
            bundle.putParcelable("external_payment_dialog_result_receiver", resultReceiver2);
        }
        ResultReceiver resultReceiver3 = this.f27999U;
        if (resultReceiver3 != null) {
            bundle.putParcelable("external_offer_flow_result_receiver", resultReceiver3);
        }
        ResultReceiver resultReceiver4 = this.f28000V;
        if (resultReceiver4 != null) {
            bundle.putParcelable("launch_external_link_result_receiver", resultReceiver4);
        }
        ResultReceiver resultReceiver5 = this.f28001W;
        if (resultReceiver5 != null) {
            bundle.putParcelable("billing_program_information_dialog_result_receiver", resultReceiver5);
        }
        ResultReceiver resultReceiver6 = this.f28002X;
        if (resultReceiver6 != null) {
            bundle.putParcelable("subscription_management_action_result_receiver", resultReceiver6);
        }
    }
}
