/* original: MainActivity */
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

/* JADX INFO: renamed from: com.lalstelf.SelfCall.MainActivity */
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