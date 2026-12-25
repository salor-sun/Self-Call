package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final InterfaceC0344b f25808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a f25809b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final List f25810c = new ArrayList();

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f25811a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        a f25812b;

        a() {
        }

        private void c() {
            if (this.f25812b == null) {
                this.f25812b = new a();
            }
        }

        void a(int i10) {
            if (i10 < 64) {
                this.f25811a &= ~(1 << i10);
                return;
            }
            a aVar = this.f25812b;
            if (aVar != null) {
                aVar.a(i10 - 64);
            }
        }

        int b(int i10) {
            a aVar = this.f25812b;
            if (aVar == null) {
                return i10 >= 64 ? Long.bitCount(this.f25811a) : Long.bitCount(this.f25811a & ((1 << i10) - 1));
            }
            return i10 < 64 ? Long.bitCount(this.f25811a & ((1 << i10) - 1)) : aVar.b(i10 - 64) + Long.bitCount(this.f25811a);
        }

        boolean d(int i10) {
            if (i10 < 64) {
                return (this.f25811a & (1 << i10)) != 0;
            }
            c();
            return this.f25812b.d(i10 - 64);
        }

        void e(int i10, boolean z10) {
            if (i10 >= 64) {
                c();
                this.f25812b.e(i10 - 64, z10);
                return;
            }
            long j10 = this.f25811a;
            boolean z11 = (Long.MIN_VALUE & j10) != 0;
            long j11 = (1 << i10) - 1;
            this.f25811a = ((j10 & (~j11)) << 1) | (j10 & j11);
            if (z10) {
                h(i10);
            } else {
                a(i10);
            }
            if (z11 || this.f25812b != null) {
                c();
                this.f25812b.e(0, z11);
            }
        }

        boolean f(int i10) {
            if (i10 >= 64) {
                c();
                return this.f25812b.f(i10 - 64);
            }
            long j10 = 1 << i10;
            long j11 = this.f25811a;
            boolean z10 = (j11 & j10) != 0;
            long j12 = j11 & (~j10);
            this.f25811a = j12;
            long j13 = j10 - 1;
            this.f25811a = (j12 & j13) | Long.rotateRight((~j13) & j12, 1);
            a aVar = this.f25812b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f25812b.f(0);
            }
            return z10;
        }

        void g() {
            this.f25811a = 0L;
            a aVar = this.f25812b;
            if (aVar != null) {
                aVar.g();
            }
        }

        void h(int i10) {
            if (i10 < 64) {
                this.f25811a |= 1 << i10;
            } else {
                c();
                this.f25812b.h(i10 - 64);
            }
        }

        public String toString() {
            if (this.f25812b == null) {
                return Long.toBinaryString(this.f25811a);
            }
            return this.f25812b.toString() + "xx" + Long.toBinaryString(this.f25811a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.b$b, reason: collision with other inner class name */
    interface InterfaceC0344b {
        View b(int i10);

        int c();

        void d(View view);

        RecyclerView.E e(View view);

        void f(int i10);

        void g(View view, int i10);

        void h();

        int i(View view);

        void j(View view);

        void k(int i10);

        void l(View view, int i10, ViewGroup.LayoutParams layoutParams);
    }

    b(InterfaceC0344b interfaceC0344b) {
        this.f25808a = interfaceC0344b;
    }

    private int h(int i10) {
        if (i10 < 0) {
            return -1;
        }
        int iC = this.f25808a.c();
        int i11 = i10;
        while (i11 < iC) {
            int iB = i10 - (i11 - this.f25809b.b(i11));
            if (iB == 0) {
                while (this.f25809b.d(i11)) {
                    i11++;
                }
                return i11;
            }
            i11 += iB;
        }
        return -1;
    }

    private void l(View view) {
        this.f25810c.add(view);
        this.f25808a.d(view);
    }

    private boolean t(View view) {
        if (!this.f25810c.remove(view)) {
            return false;
        }
        this.f25808a.j(view);
        return true;
    }

    void a(View view, int i10, boolean z10) {
        int iC = i10 < 0 ? this.f25808a.c() : h(i10);
        this.f25809b.e(iC, z10);
        if (z10) {
            l(view);
        }
        this.f25808a.g(view, iC);
    }

    void b(View view, boolean z10) {
        a(view, -1, z10);
    }

    void c(View view, int i10, ViewGroup.LayoutParams layoutParams, boolean z10) {
        int iC = i10 < 0 ? this.f25808a.c() : h(i10);
        this.f25809b.e(iC, z10);
        if (z10) {
            l(view);
        }
        this.f25808a.l(view, iC, layoutParams);
    }

    void d(int i10) {
        int iH = h(i10);
        this.f25809b.f(iH);
        this.f25808a.f(iH);
    }

    View e(int i10) {
        int size = this.f25810c.size();
        for (int i11 = 0; i11 < size; i11++) {
            View view = (View) this.f25810c.get(i11);
            RecyclerView.E e10 = this.f25808a.e(view);
            if (e10.m() == i10 && !e10.t() && !e10.v()) {
                return view;
            }
        }
        return null;
    }

    View f(int i10) {
        return this.f25808a.b(h(i10));
    }

    int g() {
        return this.f25808a.c() - this.f25810c.size();
    }

    View i(int i10) {
        return this.f25808a.b(i10);
    }

    int j() {
        return this.f25808a.c();
    }

    void k(View view) {
        int i10 = this.f25808a.i(view);
        if (i10 >= 0) {
            this.f25809b.h(i10);
            l(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    int m(View view) {
        int i10 = this.f25808a.i(view);
        if (i10 == -1 || this.f25809b.d(i10)) {
            return -1;
        }
        return i10 - this.f25809b.b(i10);
    }

    boolean n(View view) {
        return this.f25810c.contains(view);
    }

    void o() {
        this.f25809b.g();
        for (int size = this.f25810c.size() - 1; size >= 0; size--) {
            this.f25808a.j((View) this.f25810c.get(size));
            this.f25810c.remove(size);
        }
        this.f25808a.h();
    }

    void p(View view) {
        int i10 = this.f25808a.i(view);
        if (i10 < 0) {
            return;
        }
        if (this.f25809b.f(i10)) {
            t(view);
        }
        this.f25808a.k(i10);
    }

    void q(int i10) {
        int iH = h(i10);
        View viewB = this.f25808a.b(iH);
        if (viewB == null) {
            return;
        }
        if (this.f25809b.f(iH)) {
            t(viewB);
        }
        this.f25808a.k(iH);
    }

    boolean r(View view) {
        int i10 = this.f25808a.i(view);
        if (i10 == -1) {
            t(view);
            return true;
        }
        if (!this.f25809b.d(i10)) {
            return false;
        }
        this.f25809b.f(i10);
        t(view);
        this.f25808a.k(i10);
        return true;
    }

    void s(View view) {
        int i10 = this.f25808a.i(view);
        if (i10 < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f25809b.d(i10)) {
            this.f25809b.a(i10);
            t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f25809b.toString() + ", hidden list:" + this.f25810c.size();
    }
}
