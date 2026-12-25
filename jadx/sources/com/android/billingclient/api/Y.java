package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.B3;
import com.google.android.gms.internal.play_billing.C2256s3;
import com.google.android.gms.internal.play_billing.C2266u3;
import com.google.android.gms.internal.play_billing.C2276w3;
import com.google.android.gms.internal.play_billing.C2286y3;
import com.google.android.gms.internal.play_billing.C2291z3;
import com.google.android.gms.internal.play_billing.D3;
import com.google.android.gms.internal.play_billing.I3;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f28021a = 0;

    static {
        int i10 = Z.f28022a;
    }

    public static String a(Exception exc) {
        if (exc == null) {
            return null;
        }
        try {
            String str = exc.getClass().getSimpleName() + ":" + com.google.android.gms.internal.play_billing.E.c(exc.getMessage());
            int i10 = com.google.android.gms.internal.play_billing.Q.f31560a;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static C2266u3 b(B3 b10, int i10, C1995e c1995e, String str, I3 i11) {
        try {
            C2291z3 c2291z3D = D3.D();
            c2291z3D.t(c1995e.c());
            c2291z3D.o(c1995e.a());
            if (c1995e.b() != 0) {
                c2291z3D.q(c1995e.b());
            }
            if (b10 != null) {
                c2291z3D.r(b10);
            }
            if (str != null) {
                c2291z3D.n(str);
            }
            C2256s3 c2256s3F = C2266u3.F();
            c2256s3F.o(c2291z3D);
            c2256s3F.r(i10);
            if (!i11.equals(I3.BROADCAST_ACTION_UNSPECIFIED)) {
                c2256s3F.n(i11);
            }
            return (C2266u3) c2256s3F.j();
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static C2286y3 c(int i10, I3 i11) {
        try {
            C2276w3 c2276w3D = C2286y3.D();
            c2276w3D.q(i10);
            if (!i11.equals(I3.BROADCAST_ACTION_UNSPECIFIED)) {
                c2276w3D.n(i11);
            }
            return (C2286y3) c2276w3D.j();
        } catch (Exception e10) {
            com.google.android.gms.internal.play_billing.Q.n("BillingLogger", "Unable to create logging payload", e10);
            return null;
        }
    }
}
