package com.lalstef.SelfCall;

import E5.e;
import R8.o;
import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import com.facebook.react.C2077j;
import com.facebook.react.InterfaceC2144w;
import com.facebook.react.InterfaceC2147z;
import com.facebook.react.M;
import com.facebook.react.O;
import com.facebook.react.defaults.d;
import com.swmansion.reanimated.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0010\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/lalstef/SelfCall/MainApplication;", "Landroid/app/Application;", "Lcom/facebook/react/w;", "<init>", "()V", "LMa/D;", "onCreate", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Lcom/facebook/react/O;", "q", "Lcom/facebook/react/O;", "a", "()Lcom/facebook/react/O;", "reactNativeHost", "Lcom/facebook/react/z;", "b", "()Lcom/facebook/react/z;", "reactHost", "app_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class MainApplication extends Application implements InterfaceC2144w {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final O reactNativeHost = new o(this, new a(this));

    public static final class a extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f33198c;

        a(MainApplication mainApplication) {
            super(mainApplication);
            this.f33198c = true;
        }

        @Override // com.facebook.react.O
        public boolean f() {
            return false;
        }

        @Override // com.facebook.react.O
        protected String getJSMainModuleName() {
            return ".expo/.virtual-metro-entry";
        }

        @Override // com.facebook.react.O
        protected List getPackages() {
            ArrayList arrayListA = new C2077j(this).a();
            n.f(arrayListA, "apply(...)");
            return arrayListA;
        }

        @Override // com.facebook.react.defaults.d
        protected boolean j() {
            return this.f33198c;
        }
    }

    @Override // com.facebook.react.InterfaceC2144w
    /* JADX INFO: renamed from: a, reason: from getter */
    public O getReactNativeHost() {
        return this.reactNativeHost;
    }

    @Override // com.facebook.react.InterfaceC2144w
    public InterfaceC2147z b() {
        o.a aVar = o.f15564f;
        Context applicationContext = getApplicationContext();
        n.f(applicationContext, "getApplicationContext(...)");
        return aVar.a(applicationContext, getReactNativeHost());
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        n.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        R8.a.c(this, newConfig);
    }

    @Override // android.app.Application
    public void onCreate() {
        e eVarValueOf;
        super.onCreate();
        com.facebook.react.defaults.a aVar = com.facebook.react.defaults.a.f29330a;
        try {
            String upperCase = "stable".toUpperCase(Locale.ROOT);
            n.f(upperCase, "toUpperCase(...)");
            eVarValueOf = e.valueOf(upperCase);
        } catch (IllegalArgumentException unused) {
            eVarValueOf = e.STABLE;
        }
        aVar.e(eVarValueOf);
        M.a(this);
        R8.a.b(this);
    }
}
