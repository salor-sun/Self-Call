package com.facebook.react.devsupport;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends t0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p007a6.a f29471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C2065t f29472c;

    public static final class a implements SharedPreferencesOnSharedPreferenceChangeListenerC2064s.b {
        a() {
        }

        @Override // com.facebook.react.devsupport.SharedPreferencesOnSharedPreferenceChangeListenerC2064s.b
        public void a() {
        }
    }

    public k0(Context context) {
        p026bb.n.g(context, "applicationContext");
        this.f29471b = new SharedPreferencesOnSharedPreferenceChangeListenerC2064s(context, new a());
        this.f29472c = new C2065t(z(), context, z().i());
    }

    @Override // com.facebook.react.devsupport.t0, M5.e
    public void m() {
        this.f29472c.i();
    }

    @Override // com.facebook.react.devsupport.t0, M5.e
    public void u() {
        this.f29472c.x();
    }

    @Override // com.facebook.react.devsupport.t0, M5.e
    public p007a6.a z() {
        return this.f29471b;
    }
}
