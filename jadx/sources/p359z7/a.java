package p359z7;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import p177m7.C2661a;
import p191n7.f;
import p219p7.AbstractC2796c;
import p219p7.AbstractC2800g;
import p219p7.AbstractC2807n;
import p219p7.C2797d;
import p219p7.F;
import p345y7.e;

/* JADX INFO: loaded from: classes2.dex */
public class a extends AbstractC2800g implements e {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final /* synthetic */ int f46066M = 0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final boolean f46067I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final C2797d f46068J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final Bundle f46069K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final Integer f46070L;

    public a(Context context, Looper looper, boolean z10, C2797d c2797d, Bundle bundle, f.a aVar, f.b bVar) {
        super(context, looper, 44, c2797d, aVar, bVar);
        this.f46067I = true;
        this.f46068J = c2797d;
        this.f46069K = bundle;
        this.f46070L = c2797d.g();
    }

    public static Bundle i0(C2797d c2797d) {
        c2797d.f();
        Integer numG = c2797d.g();
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", c2797d.a());
        if (numG != null) {
            bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", numG.intValue());
        }
        bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
        bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
        bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
        bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
        bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
        bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
        return bundle;
    }

    @Override // p219p7.AbstractC2796c
    protected final String C() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // p219p7.AbstractC2796c
    protected final String D() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // p345y7.e
    public final void b(f fVar) {
        AbstractC2807n.g(fVar, "Expecting a valid ISignInCallbacks");
        try {
            Account accountB = this.f46068J.b();
            ((g) B()).o2(new j(1, new F(accountB, ((Integer) AbstractC2807n.f(this.f46070L)).intValue(), "<<default account>>".equals(accountB.name) ? p149k7.a.a(w()).b() : null)), fVar);
        } catch (RemoteException e10) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                fVar.W1(new l(1, new C2661a(8, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e10);
            }
        }
    }

    @Override // p219p7.AbstractC2796c, n7.a.f
    public final boolean i() {
        return this.f46067I;
    }

    @Override // p345y7.e
    public final void j() {
        g(new AbstractC2796c.d(this));
    }

    @Override // p219p7.AbstractC2796c, n7.a.f
    public final int m() {
        return 12451000;
    }

    @Override // p219p7.AbstractC2796c
    protected final /* synthetic */ IInterface q(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof g ? (g) iInterfaceQueryLocalInterface : new g(iBinder);
    }

    @Override // p219p7.AbstractC2796c
    protected final Bundle y() {
        if (!w().getPackageName().equals(this.f46068J.d())) {
            this.f46069K.putString("com.google.android.gms.signin.internal.realClientPackageName", this.f46068J.d());
        }
        return this.f46069K;
    }
}
