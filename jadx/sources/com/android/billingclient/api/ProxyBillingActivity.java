package com.android.billingclient.api;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.google.android.gms.internal.play_billing.B3;
import com.google.android.gms.internal.play_billing.I3;
import com.google.android.gms.internal.play_billing.N3;
import com.google.android.gms.internal.play_billing.P3;
import com.google.android.gms.internal.play_billing.k4;
import com.google.android.gms.internal.play_billing.n4;

/* JADX INFO: loaded from: classes.dex */
public class ProxyBillingActivity extends Activity {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ResultReceiver f27983q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f27984r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f27985s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f27986t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f27987u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f27988v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    q0 f27989w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    Z f27990x;

    private B3 a(int i10, Intent intent) {
        if (intent != null) {
            if (intent.getExtras() == null) {
                return B3.NULL_BUNDLE_IN_ACTIVITY_RESULT;
            }
            return i10 == 5 ? B3.PLAY_STORE_ON_CREATE_RUNTIME_EXCEPTION : B3.REASON_UNSPECIFIED;
        }
        if (i10 == -1) {
            return B3.NULL_DATA_WITH_OK_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT;
        }
        if (i10 == 0) {
            return B3.NULL_DATA_WITH_CANCELLED_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT;
        }
        if (i10 != 3) {
            return i10 != 4 ? B3.NULL_DATA_WITH_OTHER_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT : B3.NULL_DATA_WITH_PLAY_CANCELED_WITHOUT_COMPLETE_ACTION_RESULT_CODE;
        }
        return B3.NULL_DATA_WITH_PLAY_CANCELED_RESULT_CODE;
    }

    private boolean b(Bundle bundle) {
        if (bundle != null) {
            return bundle.containsKey("in_app_message_result_receiver");
        }
        if (getIntent() == null) {
            return false;
        }
        return getIntent().hasExtra("IN_APP_MESSAGE_INTENT");
    }

    private boolean c(int i10, Intent intent) {
        return !a(i10, intent).equals(B3.REASON_UNSPECIFIED);
    }

    private boolean d() {
        return this.f27989w != null;
    }

    private Intent e(String str) {
        Intent intent = new Intent("com.android.vending.billing.ALTERNATIVE_BILLING");
        intent.setPackage(getApplicationContext().getPackageName());
        intent.putExtra("ALTERNATIVE_BILLING_USER_CHOICE_DATA", str);
        return intent;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0068  */
    private Intent f(B3 b10, long j10, boolean z10) {
        Intent intentG = g();
        if (!z10) {
            intentG.putExtra("RESPONSE_CODE", 6);
            intentG.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
            C1995e.a aVarD = C1995e.d();
            aVarD.d(6);
            aVarD.b("An internal error occurred.");
            C1995e c1995eA = aVarD.a();
            int i10 = Y.f28021a;
            intentG.putExtra("FAILURE_LOGGING_PAYLOAD", Y.b(b10, 2, c1995eA, null, I3.BROADCAST_ACTION_UNSPECIFIED).a());
        } else if (d() && this.f27989w.a() != null) {
            C1995e c1995eA2 = this.f27989w.a();
            intentG.putExtra("RESPONSE_CODE", c1995eA2.c());
            intentG.putExtra("DEBUG_MESSAGE", c1995eA2.a());
        } else if (!d() || this.f27989w.c()) {
            intentG.putExtra("RESPONSE_CODE", 6);
            intentG.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
            C1995e.a aVarD2 = C1995e.d();
            aVarD2.d(6);
            aVarD2.b("An internal error occurred.");
            C1995e c1995eA3 = aVarD2.a();
            int i11 = Y.f28021a;
            intentG.putExtra("FAILURE_LOGGING_PAYLOAD", Y.b(b10, 2, c1995eA3, null, I3.BROADCAST_ACTION_UNSPECIFIED).a());
        } else {
            intentG.putExtra("RESPONSE_CODE", 3);
            intentG.putExtra("DEBUG_MESSAGE", "Play Store is blocked.");
            C1995e.a aVarD3 = C1995e.d();
            aVarD3.d(3);
            aVarD3.b("Play Store is blocked.");
            C1995e c1995eA4 = aVarD3.a();
            B3 b11 = B3.PLAY_STORE_APP_BLOCKED;
            int i12 = Y.f28021a;
            intentG.putExtra("FAILURE_LOGGING_PAYLOAD", Y.b(b11, 2, c1995eA4, null, I3.BROADCAST_ACTION_UNSPECIFIED).a());
        }
        intentG.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
        intentG.putExtra("billingClientTransactionId", j10);
        intentG.putExtra("wasServiceAutoReconnected", this.f27988v);
        return intentG;
    }

    private Intent g() {
        Intent intent = new Intent("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intent.setPackage(getApplicationContext().getPackageName());
        return intent;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0037 A[Catch: all -> 0x0022, TryCatch #1 {all -> 0x0022, blocks: (B:5:0x001d, B:28:0x0067, B:21:0x0031, B:23:0x0037, B:25:0x005e, B:24:0x004b), top: B:30:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x004b A[Catch: all -> 0x0022, TryCatch #1 {all -> 0x0022, blocks: (B:5:0x001d, B:28:0x0067, B:21:0x0031, B:23:0x0037, B:25:0x005e, B:24:0x004b), top: B:30:0x0001 }] */
    private synchronized void h() throws Throwable {
        ProxyBillingActivity proxyBillingActivity;
        try {
            try {
                this.f27989w = new q0(this.f27990x);
                IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.IN_APP_BILLING_RESULT_UPDATE_ACTION");
                intentFilter.addAction("com.android.vending.billing.PLAY_BILLING_ACTIVITY_CREATED_ACTION");
                proxyBillingActivity = this;
                try {
                    V0.b.j(proxyBillingActivity, this.f27989w, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, 2);
                } catch (NoSuchMethodError e10) {
                    e = e10;
                    proxyBillingActivity.f27989w = null;
                    if (e instanceof NoSuchMethodError) {
                        Z z10 = proxyBillingActivity.f27990x;
                        k4 k4VarC = n4.C();
                        k4VarC.n(2);
                        z10.k((n4) k4VarC.j());
                    } else {
                        Z z11 = proxyBillingActivity.f27990x;
                        k4 k4VarC2 = n4.C();
                        k4VarC2.n(1);
                        z11.k((n4) k4VarC2.j());
                    }
                    com.google.android.gms.internal.play_billing.Q.n("ProxyBillingActivity", "Failed to register receiver.", e);
                } catch (RuntimeException e11) {
                    e = e11;
                    proxyBillingActivity.f27989w = null;
                    if (e instanceof NoSuchMethodError) {
                        Z z12 = proxyBillingActivity.f27990x;
                        k4 k4VarC3 = n4.C();
                        k4VarC3.n(2);
                        z12.k((n4) k4VarC3.j());
                    } else {
                        Z z13 = proxyBillingActivity.f27990x;
                        k4 k4VarC4 = n4.C();
                        k4VarC4.n(1);
                        z13.k((n4) k4VarC4.j());
                    }
                    com.google.android.gms.internal.play_billing.Q.n("ProxyBillingActivity", "Failed to register receiver.", e);
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (NoSuchMethodError e12) {
            e = e12;
            proxyBillingActivity = this;
            proxyBillingActivity.f27989w = null;
            if (e instanceof NoSuchMethodError) {
                Z z14 = proxyBillingActivity.f27990x;
                k4 k4VarC5 = n4.C();
                k4VarC5.n(2);
                z14.k((n4) k4VarC5.j());
            } else {
                Z z15 = proxyBillingActivity.f27990x;
                k4 k4VarC6 = n4.C();
                k4VarC6.n(1);
                z15.k((n4) k4VarC6.j());
            }
            com.google.android.gms.internal.play_billing.Q.n("ProxyBillingActivity", "Failed to register receiver.", e);
        } catch (RuntimeException e13) {
            e = e13;
            proxyBillingActivity = this;
            proxyBillingActivity.f27989w = null;
            if (e instanceof NoSuchMethodError) {
                Z z16 = proxyBillingActivity.f27990x;
                k4 k4VarC7 = n4.C();
                k4VarC7.n(2);
                z16.k((n4) k4VarC7.j());
            } else {
                Z z17 = proxyBillingActivity.f27990x;
                k4 k4VarC8 = n4.C();
                k4VarC8.n(1);
                z17.k((n4) k4VarC8.j());
            }
            com.google.android.gms.internal.play_billing.Q.n("ProxyBillingActivity", "Failed to register receiver.", e);
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:27:0x006a A[PHI: r10
      0x006a: PHI (r10v1 int) = (r10v0 int), (r10v15 int) binds: [B:24:0x0065, B:26:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x0089  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:38:0x00be  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:6:0x0011  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x006a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:29:0x0089, please report this as an issue */
    @Override // android.app.Activity
    protected void onActivityResult(int i10, int i11, Intent intent) {
        boolean z10;
        int iC;
        int i12;
        String string;
        Intent intentG;
        boolean z11;
        int iA;
        super.onActivityResult(i10, i11, intent);
        if (i10 == 100) {
            if (intent == null) {
                z10 = false;
            } else {
                z10 = true;
            }
            iC = com.google.android.gms.internal.play_billing.Q.h(intent, "ProxyBillingActivity").c();
            i12 = -1;
            if (i11 != -1) {
                com.google.android.gms.internal.play_billing.Q.m("ProxyBillingActivity", "Activity finished with resultCode " + i11 + " and billing's responseCode: " + iC);
                i12 = i11;
            } else if (iC != 0) {
                i11 = -1;
                com.google.android.gms.internal.play_billing.Q.m("ProxyBillingActivity", "Activity finished with resultCode " + i11 + " and billing's responseCode: " + iC);
                i12 = i11;
            }
            if (true != z10) {
                com.google.android.gms.internal.play_billing.Q.m("ProxyBillingActivity", "Got null data with resultCode " + i12 + "!");
            } else if (intent.getExtras() == null) {
                com.google.android.gms.internal.play_billing.Q.m("ProxyBillingActivity", "Got null bundle!");
            }
            if (c(i12, intent)) {
                B3 b3A = a(i12, intent);
                long j10 = this.f27987u;
                if (intent == null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                intentG = f(b3A, j10, z11);
            } else {
                string = intent.getExtras().getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                if (string != null) {
                    intentG = e(string);
                    intentG.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                } else {
                    intentG = g();
                    intentG.putExtras(intent.getExtras());
                    intentG.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                }
                intentG.putExtra("billingClientTransactionId", this.f27987u);
                intentG.putExtra("wasServiceAutoReconnected", this.f27988v);
            }
            if (i10 == 110) {
                intentG.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            sendBroadcast(intentG);
        } else if (i10 == 110) {
            if (intent == null) {
                z10 = false;
            } else {
                z10 = true;
            }
            iC = com.google.android.gms.internal.play_billing.Q.h(intent, "ProxyBillingActivity").c();
            i12 = -1;
            if (i11 != -1) {
                com.google.android.gms.internal.play_billing.Q.m("ProxyBillingActivity", "Activity finished with resultCode " + i11 + " and billing's responseCode: " + iC);
                i12 = i11;
            } else if (iC != 0) {
                i11 = -1;
                com.google.android.gms.internal.play_billing.Q.m("ProxyBillingActivity", "Activity finished with resultCode " + i11 + " and billing's responseCode: " + iC);
                i12 = i11;
            }
            if (true != z10) {
                com.google.android.gms.internal.play_billing.Q.m("ProxyBillingActivity", "Got null data with resultCode " + i12 + "!");
            } else if (intent.getExtras() == null) {
                com.google.android.gms.internal.play_billing.Q.m("ProxyBillingActivity", "Got null bundle!");
            }
            if (c(i12, intent)) {
                B3 b3A2 = a(i12, intent);
                long j11 = this.f27987u;
                if (intent == null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                intentG = f(b3A2, j11, z11);
            } else {
                string = intent.getExtras().getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                if (string != null) {
                    intentG = e(string);
                    intentG.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                } else {
                    intentG = g();
                    intentG.putExtras(intent.getExtras());
                    intentG.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                }
                intentG.putExtra("billingClientTransactionId", this.f27987u);
                intentG.putExtra("wasServiceAutoReconnected", this.f27988v);
            }
            if (i10 == 110) {
                intentG.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            sendBroadcast(intentG);
        } else if (i10 == 101) {
            int i13 = com.google.android.gms.internal.play_billing.Q.f31560a;
            if (intent == null) {
                com.google.android.gms.internal.play_billing.Q.m("ProxyBillingActivity", "Got null intent!");
                intent = null;
                iA = 0;
            } else {
                iA = com.google.android.gms.internal.play_billing.Q.a(intent.getExtras(), "ProxyBillingActivity");
            }
            ResultReceiver resultReceiver = this.f27983q;
            if (resultReceiver != null) {
                resultReceiver.send(iA, intent != null ? intent.getExtras() : null);
            }
        } else {
            com.google.android.gms.internal.play_billing.Q.m("ProxyBillingActivity", "Got onActivityResult with wrong requestCode: " + i10 + "; skipping...");
        }
        this.f27984r = false;
        if (d()) {
            this.f27989w.b();
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) throws Throwable {
        int i10;
        PendingIntent pendingIntent;
        Bundle bundle2;
        Bundle bundle3;
        super.onCreate(bundle);
        if (!b(bundle)) {
            try {
                i10 = getPackageManager().getPackageInfo(getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException e10) {
                com.google.android.gms.internal.play_billing.Q.n("ProxyBillingActivity", "Failed to get package info for current package.", e10);
                i10 = -1;
            }
            if (this.f27990x == null) {
                Context applicationContext = getApplicationContext();
                N3 n3M = P3.M();
                n3M.u(getPackageName());
                n3M.C("9.1.0");
                n3M.o(i10);
                n3M.n(Build.VERSION.SDK_INT);
                n3M.t(926300087L);
                this.f27990x = new g0(applicationContext, (P3) n3M.j());
            }
            h();
        }
        if (bundle != null) {
            com.google.android.gms.internal.play_billing.Q.l("ProxyBillingActivity", "Launching Play Store billing flow from savedInstanceState");
            this.f27984r = bundle.getBoolean("send_cancelled_broadcast_if_finished", false);
            if (bundle.containsKey("in_app_message_result_receiver")) {
                this.f27983q = (ResultReceiver) bundle.getParcelable("in_app_message_result_receiver");
            }
            this.f27985s = bundle.getBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false);
            this.f27986t = bundle.getInt("activity_code", 100);
            if (bundle.containsKey("billingClientTransactionId")) {
                this.f27987u = bundle.getLong("billingClientTransactionId");
            }
            if (bundle.containsKey("wasServiceAutoReconnected")) {
                this.f27988v = bundle.getBoolean("wasServiceAutoReconnected");
                return;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.Q.l("ProxyBillingActivity", "Launching Play Store billing flow");
        this.f27986t = 100;
        if (getIntent().hasExtra("BUY_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("BUY_INTENT");
            if (getIntent().hasExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT") && getIntent().getBooleanExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false)) {
                this.f27985s = true;
                this.f27986t = 110;
            }
        } else if (getIntent().hasExtra("IN_APP_MESSAGE_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("IN_APP_MESSAGE_INTENT");
            this.f27983q = (ResultReceiver) getIntent().getParcelableExtra("in_app_message_result_receiver");
            this.f27986t = 101;
        } else {
            pendingIntent = null;
        }
        if (getIntent().hasExtra("billingClientTransactionId")) {
            this.f27987u = getIntent().getLongExtra("billingClientTransactionId", 0L);
        }
        if (getIntent().hasExtra("wasServiceAutoReconnected")) {
            this.f27988v = getIntent().getBooleanExtra("wasServiceAutoReconnected", false);
        }
        try {
            this.f27984r = true;
            int i11 = Build.VERSION.SDK_INT;
            if (i11 < 36) {
                if (i11 >= 34) {
                    bundle3 = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle();
                } else {
                    bundle2 = null;
                }
                startIntentSenderForResult(pendingIntent.getIntentSender(), this.f27986t, new Intent(), 0, 0, 0, bundle2);
            }
            bundle3 = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(3).toBundle();
            bundle2 = bundle3;
            startIntentSenderForResult(pendingIntent.getIntentSender(), this.f27986t, new Intent(), 0, 0, 0, bundle2);
        } catch (IntentSender.SendIntentException e11) {
            com.google.android.gms.internal.play_billing.Q.n("ProxyBillingActivity", "Got exception while trying to start a purchase flow.", e11);
            ResultReceiver resultReceiver = this.f27983q;
            if (resultReceiver != null) {
                resultReceiver.send(0, null);
            } else {
                Intent intentF = f(B3.INTENT_SENDER_EXCEPTION, this.f27987u, false);
                if (this.f27985s) {
                    intentF.putExtra("IS_FIRST_PARTY_PURCHASE", true);
                }
                sendBroadcast(intentF);
            }
            this.f27984r = false;
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        C1995e c1995eA;
        super.onDestroy();
        if (d()) {
            c1995eA = this.f27989w.a();
            try {
                unregisterReceiver(this.f27989w);
            } catch (RuntimeException e10) {
                com.google.android.gms.internal.play_billing.Q.n("ProxyBillingActivity", "Failed to unregister receiver.", e10);
            }
        } else {
            c1995eA = null;
        }
        if (isFinishing() && this.f27984r) {
            Intent intentG = g();
            if (c1995eA != null) {
                intentG.putExtra("RESPONSE_CODE", c1995eA.c());
                intentG.putExtra("DEBUG_MESSAGE", c1995eA.a());
            } else {
                intentG.putExtra("RESPONSE_CODE", 1);
                intentG.putExtra("DEBUG_MESSAGE", "Billing dialog closed.");
            }
            if (this.f27985s) {
                intentG.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            int i10 = this.f27986t;
            if (i10 == 110 || i10 == 100) {
                intentG.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                intentG.putExtra("billingClientTransactionId", this.f27987u);
            }
            sendBroadcast(intentG);
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.f27983q;
        if (resultReceiver != null) {
            bundle.putParcelable("in_app_message_result_receiver", resultReceiver);
        }
        bundle.putBoolean("send_cancelled_broadcast_if_finished", this.f27984r);
        bundle.putBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", this.f27985s);
        bundle.putInt("activity_code", this.f27986t);
        bundle.putLong("billingClientTransactionId", this.f27987u);
        bundle.putBoolean("wasServiceAutoReconnected", this.f27988v);
    }
}
