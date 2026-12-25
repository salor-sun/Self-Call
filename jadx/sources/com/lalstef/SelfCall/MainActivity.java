package com.lalstef.SelfCall;

import Ga.d;
import R8.m;
import android.os.Build;
import android.os.Bundle;
import com.facebook.react.AbstractActivityC2084q;
import com.facebook.react.C2087u;
import com.facebook.react.defaults.b;
import com.swmansion.reanimated.BuildConfig;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0003¨\u0006\u0010"}, d2 = {"Lcom/lalstef/SelfCall/MainActivity;", "Lcom/facebook/react/q;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "LMa/D;", "onCreate", "(Landroid/os/Bundle;)V", "", "C0", "()Ljava/lang/String;", "Lcom/facebook/react/u;", "A0", "()Lcom/facebook/react/u;", "b", "app_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class MainActivity extends AbstractActivityC2084q {

    public static final class a extends b {
        a(MainActivity mainActivity, String str, boolean z10) {
            super(mainActivity, str, z10);
        }
    }

    @Override // com.facebook.react.AbstractActivityC2084q
    protected C2087u A0() {
        return new m(this, true, new a(this, C0(), com.facebook.react.defaults.a.a()));
    }

    protected String C0() {
        return "main";
    }

    @Override // com.facebook.react.AbstractActivityC2084q, Z5.a
    public void b() {
        if (Build.VERSION.SDK_INT > 30) {
            super.b();
        } else {
            if (moveTaskToBack(false)) {
                return;
            }
            super.b();
        }
    }

    @Override // com.facebook.react.AbstractActivityC2084q, androidx.fragment.app.j, p028c.j, U0.j, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        d.f6408a.k(this);
        super.onCreate(null);
        if (Build.VERSION.SDK_INT >= 31) {
            getSplashScreen().clearOnExitAnimationListener();
        }
    }
}
