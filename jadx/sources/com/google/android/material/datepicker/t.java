package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class t<S> extends y {

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private int f32434u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private j f32435v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private C2292a f32436w0;

    class a extends x {
        a() {
        }

        @Override // com.google.android.material.datepicker.x
        public void a() {
            Iterator it = t.this.f32460t0.iterator();
            while (it.hasNext()) {
                ((x) it.next()).a();
            }
        }

        @Override // com.google.android.material.datepicker.x
        public void b(Object obj) {
            Iterator it = t.this.f32460t0.iterator();
            while (it.hasNext()) {
                ((x) it.next()).b(obj);
            }
        }
    }

    static t Y1(j jVar, int i10, C2292a c2292a) {
        t tVar = new t();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("DATE_SELECTOR_KEY", jVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c2292a);
        tVar.N1(bundle);
        return tVar;
    }

    @Override // androidx.fragment.app.i
    public void E0(Bundle bundle) {
        super.E0(bundle);
        if (bundle == null) {
            bundle = F();
        }
        this.f32434u0 = bundle.getInt("THEME_RES_ID_KEY");
        this.f32435v0 = (j) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f32436w0 = (C2292a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.i
    public View I0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f32435v0.F(layoutInflater.cloneInContext(new ContextThemeWrapper(H(), this.f32434u0)), viewGroup, bundle, this.f32436w0, new a());
    }

    @Override // androidx.fragment.app.i
    public void a1(Bundle bundle) {
        super.a1(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f32434u0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f32435v0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f32436w0);
    }
}
