package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.AbstractC1759m0;
import androidx.core.view.C1755k0;
import androidx.core.view.InterfaceC1757l0;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Interpolator f20463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    InterfaceC1757l0 f20464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f20465e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f20462b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AbstractC1759m0 f20466f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ArrayList f20461a = new ArrayList();

    class a extends AbstractC1759m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f20467a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f20468b = 0;

        a() {
        }

        @Override // androidx.core.view.InterfaceC1757l0
        public void b(View view) {
            int i10 = this.f20468b + 1;
            this.f20468b = i10;
            if (i10 == h.this.f20461a.size()) {
                InterfaceC1757l0 interfaceC1757l0 = h.this.f20464d;
                if (interfaceC1757l0 != null) {
                    interfaceC1757l0.b(null);
                }
                d();
            }
        }

        @Override // androidx.core.view.AbstractC1759m0, androidx.core.view.InterfaceC1757l0
        public void c(View view) {
            if (this.f20467a) {
                return;
            }
            this.f20467a = true;
            InterfaceC1757l0 interfaceC1757l0 = h.this.f20464d;
            if (interfaceC1757l0 != null) {
                interfaceC1757l0.c(null);
            }
        }

        void d() {
            this.f20468b = 0;
            this.f20467a = false;
            h.this.b();
        }
    }

    public void a() {
        if (this.f20465e) {
            Iterator it = this.f20461a.iterator();
            while (it.hasNext()) {
                ((C1755k0) it.next()).c();
            }
            this.f20465e = false;
        }
    }

    void b() {
        this.f20465e = false;
    }

    public h c(C1755k0 c1755k0) {
        if (!this.f20465e) {
            this.f20461a.add(c1755k0);
        }
        return this;
    }

    public h d(C1755k0 c1755k0, C1755k0 c1755k1) {
        this.f20461a.add(c1755k0);
        c1755k1.i(c1755k0.d());
        this.f20461a.add(c1755k1);
        return this;
    }

    public h e(long j10) {
        if (!this.f20465e) {
            this.f20462b = j10;
        }
        return this;
    }

    public h f(Interpolator interpolator) {
        if (!this.f20465e) {
            this.f20463c = interpolator;
        }
        return this;
    }

    public h g(InterfaceC1757l0 interfaceC1757l0) {
        if (!this.f20465e) {
            this.f20464d = interfaceC1757l0;
        }
        return this;
    }

    public void h() {
        if (this.f20465e) {
            return;
        }
        for (C1755k0 c1755k0 : this.f20461a) {
            long j10 = this.f20462b;
            if (j10 >= 0) {
                c1755k0.e(j10);
            }
            Interpolator interpolator = this.f20463c;
            if (interpolator != null) {
                c1755k0.f(interpolator);
            }
            if (this.f20464d != null) {
                c1755k0.g(this.f20466f);
            }
            c1755k0.k();
        }
        this.f20465e = true;
    }
}
