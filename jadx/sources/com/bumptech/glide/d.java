package com.bumptech.glide;

import S3.o;
import android.content.Context;
import com.bumptech.glide.module.AppGlideModule;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p225q.C2856a;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private F3.k f28317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private G3.d f28318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private G3.b f28319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private H3.h f28320f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private I3.a f28321g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private I3.a f28322h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private H3.a.InterfaceC0086a f28323i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private H3.i f28324j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private S3.c f28325k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private o.b f28328n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private I3.a f28329o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f28330p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List f28331q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f28315a = new C2856a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f.a f28316b = new f.a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f28326l = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.bumptech.glide.c.a f28327m = new a();

    class a implements com.bumptech.glide.c.a {
        a() {
        }

        @Override // com.bumptech.glide.c.a
        public V3.f build() {
            return new V3.f();
        }
    }

    static final class b {
    }

    public static final class c {
    }

    com.bumptech.glide.c a(Context context, List list, AppGlideModule appGlideModule) {
        if (this.f28321g == null) {
            this.f28321g = I3.a.B();
        }
        if (this.f28322h == null) {
            this.f28322h = I3.a.u();
        }
        if (this.f28329o == null) {
            this.f28329o = I3.a.m();
        }
        if (this.f28324j == null) {
            this.f28324j = new H3.i.a(context).a();
        }
        if (this.f28325k == null) {
            this.f28325k = new S3.e();
        }
        if (this.f28318d == null) {
            int iB = this.f28324j.b();
            if (iB > 0) {
                this.f28318d = new G3.j(iB);
            } else {
                this.f28318d = new G3.e();
            }
        }
        if (this.f28319e == null) {
            this.f28319e = new G3.i(this.f28324j.a());
        }
        if (this.f28320f == null) {
            this.f28320f = new H3.g(this.f28324j.d());
        }
        if (this.f28323i == null) {
            this.f28323i = new H3.f(context);
        }
        if (this.f28317c == null) {
            this.f28317c = new F3.k(this.f28320f, this.f28323i, this.f28322h, this.f28321g, I3.a.E(), this.f28329o, this.f28330p);
        }
        List list2 = this.f28331q;
        if (list2 == null) {
            this.f28331q = Collections.EMPTY_LIST;
        } else {
            this.f28331q = Collections.unmodifiableList(list2);
        }
        return new com.bumptech.glide.c(context, this.f28317c, this.f28320f, this.f28318d, this.f28319e, new o(this.f28328n), this.f28325k, this.f28326l, this.f28327m, this.f28315a, this.f28331q, list, appGlideModule, this.f28316b.b());
    }

    public d b(int i10) {
        if (i10 < 2 || i10 > 6) {
            throw new IllegalArgumentException("Log level must be one of Log.VERBOSE, Log.DEBUG, Log.INFO, Log.WARN, or Log.ERROR");
        }
        this.f28326l = i10;
        return this;
    }

    void c(o.b bVar) {
        this.f28328n = bVar;
    }
}
