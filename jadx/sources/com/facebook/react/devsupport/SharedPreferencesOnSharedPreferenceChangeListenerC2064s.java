package com.facebook.react.devsupport;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.facebook.react.devsupport.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class SharedPreferencesOnSharedPreferenceChangeListenerC2064s implements p007a6.a, SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f29517e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f29518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f29519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p092g6.e f29520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f29521d;

    /* JADX INFO: renamed from: com.facebook.react.devsupport.s$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.s$b */
    public interface b {
        void a();
    }

    public SharedPreferencesOnSharedPreferenceChangeListenerC2064s(Context context, b bVar) {
        p026bb.n.g(context, "applicationContext");
        this.f29518a = bVar;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        p026bb.n.f(defaultSharedPreferences, "getDefaultSharedPreferences(...)");
        this.f29519b = defaultSharedPreferences;
        this.f29520c = new p092g6.e(context);
        defaultSharedPreferences.registerOnSharedPreferenceChangeListener(this);
        this.f29521d = I5.a.f7553b;
    }

    @Override // p007a6.a
    public boolean a() {
        return this.f29519b.getBoolean("inspector_debug", false);
    }

    @Override // p007a6.a
    public void b(boolean z10) {
        this.f29519b.edit().putBoolean("inspector_debug", z10).apply();
    }

    @Override // p007a6.a
    public void c(boolean z10) {
        this.f29519b.edit().putBoolean("hot_module_replacement", z10).apply();
    }

    @Override // p007a6.a
    public boolean d() {
        return this.f29519b.getBoolean("fps_debug", false);
    }

    @Override // p007a6.a
    public boolean e() {
        return this.f29519b.getBoolean("hot_module_replacement", true);
    }

    @Override // p007a6.a
    public boolean f() {
        return this.f29521d;
    }

    @Override // p007a6.a
    public boolean g() {
        return this.f29519b.getBoolean("js_minify_debug", false);
    }

    @Override // p007a6.a
    public boolean h() {
        return this.f29519b.getBoolean("js_dev_mode_debug", true);
    }

    @Override // p007a6.a
    public p092g6.e i() {
        return this.f29520c;
    }

    @Override // p007a6.a
    public void j(boolean z10) {
        this.f29519b.edit().putBoolean("fps_debug", z10).apply();
    }

    @Override // p007a6.a
    public void k(boolean z10) {
        this.f29519b.edit().putBoolean("js_dev_mode_debug", z10).apply();
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        p026bb.n.g(sharedPreferences, "sharedPreferences");
        if (this.f29518a != null) {
            if (p026bb.n.c("fps_debug", str) || p026bb.n.c("js_dev_mode_debug", str) || p026bb.n.c("js_minify_debug", str)) {
                this.f29518a.a();
            }
        }
    }
}
