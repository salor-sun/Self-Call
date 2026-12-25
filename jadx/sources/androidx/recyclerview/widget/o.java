package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f25949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f25950b = new a();

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25951a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f25952b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25953c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25954d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f25955e;

        a() {
        }

        void a(int i10) {
            this.f25951a = i10 | this.f25951a;
        }

        boolean b() {
            int i10 = this.f25951a;
            if ((i10 & 7) != 0 && (i10 & c(this.f25954d, this.f25952b)) == 0) {
                return false;
            }
            int i11 = this.f25951a;
            if ((i11 & 112) != 0 && (i11 & (c(this.f25954d, this.f25953c) << 4)) == 0) {
                return false;
            }
            int i12 = this.f25951a;
            if ((i12 & 1792) != 0 && (i12 & (c(this.f25955e, this.f25952b) << 8)) == 0) {
                return false;
            }
            int i13 = this.f25951a;
            return (i13 & 28672) == 0 || (i13 & (c(this.f25955e, this.f25953c) << 12)) != 0;
        }

        int c(int i10, int i11) {
            if (i10 > i11) {
                return 1;
            }
            return i10 == i11 ? 2 : 4;
        }

        void d() {
            this.f25951a = 0;
        }

        void e(int i10, int i11, int i12, int i13) {
            this.f25952b = i10;
            this.f25953c = i11;
            this.f25954d = i12;
            this.f25955e = i13;
        }
    }

    interface b {
        int a(View view);

        View b(int i10);

        int c();

        int d();

        int e(View view);
    }

    o(b bVar) {
        this.f25949a = bVar;
    }

    View a(int i10, int i11, int i12, int i13) {
        int iC = this.f25949a.c();
        int iD = this.f25949a.d();
        int i14 = i11 > i10 ? 1 : -1;
        View view = null;
        while (i10 != i11) {
            View viewB = this.f25949a.b(i10);
            this.f25950b.e(iC, iD, this.f25949a.a(viewB), this.f25949a.e(viewB));
            if (i12 != 0) {
                this.f25950b.d();
                this.f25950b.a(i12);
                if (this.f25950b.b()) {
                    return viewB;
                }
            }
            if (i13 != 0) {
                this.f25950b.d();
                this.f25950b.a(i13);
                if (this.f25950b.b()) {
                    view = viewB;
                }
            }
            i10 += i14;
        }
        return view;
    }

    boolean b(View view, int i10) {
        this.f25950b.e(this.f25949a.c(), this.f25949a.d(), this.f25949a.a(view), this.f25949a.e(view));
        if (i10 == 0) {
            return false;
        }
        this.f25950b.d();
        this.f25950b.a(i10);
        return this.f25950b.b();
    }
}
