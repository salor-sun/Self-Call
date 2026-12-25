package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;

/* JADX INFO: loaded from: classes.dex */
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f23449a;

    private static class a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Window f23450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final O f23451b;

        a(Window window, O o10) {
            this.f23450a = window;
            this.f23451b = o10;
        }

        private void g(int i10) {
            if (i10 == 1) {
                h(4);
            } else if (i10 == 2) {
                h(2);
            } else {
                if (i10 != 8) {
                    return;
                }
                this.f23451b.a();
            }
        }

        private void j(int i10) {
            if (i10 == 1) {
                k(4);
                l(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
            } else if (i10 == 2) {
                k(2);
            } else {
                if (i10 != 8) {
                    return;
                }
                this.f23451b.b();
            }
        }

        @Override // androidx.core.view.d1.g
        void a(int i10) {
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    g(i11);
                }
            }
        }

        @Override // androidx.core.view.d1.g
        void e(int i10) {
            this.f23450a.getDecorView().setTag(356039078, Integer.valueOf(i10));
            if (i10 == 0) {
                k(6144);
                return;
            }
            if (i10 == 1) {
                k(4096);
                h(2048);
            } else {
                if (i10 != 2) {
                    return;
                }
                k(2048);
                h(4096);
            }
        }

        @Override // androidx.core.view.d1.g
        void f(int i10) {
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    j(i11);
                }
            }
        }

        protected void h(int i10) {
            View decorView = this.f23450a.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        protected void i(int i10) {
            this.f23450a.addFlags(i10);
        }

        protected void k(int i10) {
            View decorView = this.f23450a.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        protected void l(int i10) {
            this.f23450a.clearFlags(i10);
        }
    }

    private static class b extends a {
        b(Window window, O o10) {
            super(window, o10);
        }

        @Override // androidx.core.view.d1.g
        public boolean b() {
            return (this.f23450a.getDecorView().getSystemUiVisibility() & 8192) != 0;
        }

        @Override // androidx.core.view.d1.g
        public void d(boolean z10) {
            if (!z10) {
                k(8192);
                return;
            }
            l(67108864);
            i(Integer.MIN_VALUE);
            h(8192);
        }
    }

    private static class c extends b {
        c(Window window, O o10) {
            super(window, o10);
        }

        @Override // androidx.core.view.d1.g
        public void c(boolean z10) {
            if (!z10) {
                k(16);
                return;
            }
            l(134217728);
            i(Integer.MIN_VALUE);
            h(16);
        }
    }

    private static class e extends d {
        e(Window window, d1 d1Var, O o10) {
            super(window, d1Var, o10);
        }

        @Override // androidx.core.view.d1.d, androidx.core.view.d1.g
        void e(int i10) {
            this.f23453b.setSystemBarsBehavior(i10);
        }

        e(WindowInsetsController windowInsetsController, d1 d1Var, O o10) {
            super(windowInsetsController, d1Var, o10);
        }
    }

    private static class f extends e {
        f(Window window, d1 d1Var, O o10) {
            super(window, d1Var, o10);
        }

        @Override // androidx.core.view.d1.d, androidx.core.view.d1.g
        public boolean b() {
            return (this.f23453b.getSystemBarsAppearance() & 8) != 0;
        }

        f(WindowInsetsController windowInsetsController, d1 d1Var, O o10) {
            super(windowInsetsController, d1Var, o10);
        }
    }

    private static class g {
        g() {
        }

        abstract void a(int i10);

        public abstract boolean b();

        public void c(boolean z10) {
        }

        public abstract void d(boolean z10);

        abstract void e(int i10);

        abstract void f(int i10);
    }

    private d1(WindowInsetsController windowInsetsController) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f23449a = new f(windowInsetsController, this, new O(windowInsetsController));
        } else {
            this.f23449a = new d(windowInsetsController, this, new O(windowInsetsController));
        }
    }

    public static d1 g(WindowInsetsController windowInsetsController) {
        return new d1(windowInsetsController);
    }

    public void a(int i10) {
        this.f23449a.a(i10);
    }

    public boolean b() {
        return this.f23449a.b();
    }

    public void c(boolean z10) {
        this.f23449a.c(z10);
    }

    public void d(boolean z10) {
        this.f23449a.d(z10);
    }

    public void e(int i10) {
        this.f23449a.e(i10);
    }

    public void f(int i10) {
        this.f23449a.f(i10);
    }

    private static class d extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final d1 f23452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final WindowInsetsController f23453b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final O f23454c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p225q.f0 f23455d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected Window f23456e;

        d(Window window, d1 d1Var, O o10) {
            this(window.getInsetsController(), d1Var, o10);
            this.f23456e = window;
        }

        @Override // androidx.core.view.d1.g
        void a(int i10) {
            if ((i10 & 8) != 0) {
                this.f23454c.a();
            }
            this.f23453b.hide(i10 & (-9));
        }

        @Override // androidx.core.view.d1.g
        public boolean b() {
            this.f23453b.setSystemBarsAppearance(0, 0);
            return (this.f23453b.getSystemBarsAppearance() & 8) != 0;
        }

        @Override // androidx.core.view.d1.g
        public void c(boolean z10) {
            if (z10) {
                if (this.f23456e != null) {
                    g(16);
                }
                this.f23453b.setSystemBarsAppearance(16, 16);
            } else {
                if (this.f23456e != null) {
                    h(16);
                }
                this.f23453b.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // androidx.core.view.d1.g
        public void d(boolean z10) {
            if (z10) {
                if (this.f23456e != null) {
                    g(8192);
                }
                this.f23453b.setSystemBarsAppearance(8, 8);
            } else {
                if (this.f23456e != null) {
                    h(8192);
                }
                this.f23453b.setSystemBarsAppearance(0, 8);
            }
        }

        @Override // androidx.core.view.d1.g
        void e(int i10) {
            Window window = this.f23456e;
            if (window == null) {
                this.f23453b.setSystemBarsBehavior(i10);
                return;
            }
            window.getDecorView().setTag(356039078, Integer.valueOf(i10));
            if (i10 == 0) {
                h(6144);
                return;
            }
            if (i10 == 1) {
                h(4096);
                g(2048);
            } else {
                if (i10 != 2) {
                    return;
                }
                h(2048);
                g(4096);
            }
        }

        @Override // androidx.core.view.d1.g
        void f(int i10) {
            if ((i10 & 8) != 0) {
                this.f23454c.b();
            }
            this.f23453b.show(i10 & (-9));
        }

        protected void g(int i10) {
            View decorView = this.f23456e.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        protected void h(int i10) {
            View decorView = this.f23456e.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        d(WindowInsetsController windowInsetsController, d1 d1Var, O o10) {
            this.f23455d = new p225q.f0();
            this.f23453b = windowInsetsController;
            this.f23452a = d1Var;
            this.f23454c = o10;
        }
    }

    public d1(Window window, View view) {
        O o10 = new O(view);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 35) {
            this.f23449a = new f(window, this, o10);
            return;
        }
        if (i10 >= 30) {
            this.f23449a = new d(window, this, o10);
        } else if (i10 >= 26) {
            this.f23449a = new c(window, o10);
        } else {
            this.f23449a = new b(window, o10);
        }
    }
}
