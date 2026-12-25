package p338y0;

import A0.c;
import G0.d;
import I0.e;
import I0.i;
import K0.v;
import K0.w;
import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import p352z0.N;
import p352z0.i0;

/* JADX INFO: renamed from: y0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3202b {
    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence i(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return charSequence;
        }
        Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : null;
        if (spannableString == null) {
            spannableString = new SpannableString(charSequence);
        }
        if (!N.a(spannableString, c.class)) {
            d.x(spannableString, new c(), spannableString.length() - 1, spannableString.length() - 1);
        }
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int j(i0 i0Var, int i10) {
        int iL = i0Var.l();
        for (int i11 = 0; i11 < iL; i11++) {
            if (i0Var.k(i11) > i10) {
                return i11;
            }
        }
        return i0Var.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(R0 r10, boolean z10) {
        if (z10 && !v.e(r10.q(), w.d(0)) && !v.e(r10.q(), v.f8105b.a())) {
            int iZ = r10.z();
            i.a aVar = i.f7309b;
            if (!i.k(iZ, aVar.g()) && !i.k(r10.z(), aVar.f()) && !i.k(r10.z(), aVar.c())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int l(int i10) {
        i.a aVar = i.f7309b;
        if (i.k(i10, aVar.d())) {
            return 3;
        }
        if (i.k(i10, aVar.e())) {
            return 4;
        }
        if (i.k(i10, aVar.a())) {
            return 2;
        }
        return (!i.k(i10, aVar.f()) && i.k(i10, aVar.b())) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int m(int i10) {
        e.b.a aVar = e.b.f7269a;
        if (e.b.e(i10, aVar.c())) {
            return 0;
        }
        if (e.b.e(i10, aVar.b())) {
            return 1;
        }
        return e.b.e(i10, aVar.a()) ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int n(int i10) {
        I0.d.a aVar = I0.d.f7258b;
        if (I0.d.g(i10, aVar.a())) {
            return Build.VERSION.SDK_INT <= 32 ? 2 : 4;
        }
        I0.d.g(i10, aVar.b());
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(int i10) {
        e.c.a aVar = e.c.f7274a;
        if (e.c.f(i10, aVar.a())) {
            return 0;
        }
        if (e.c.f(i10, aVar.b())) {
            return 1;
        }
        if (e.c.f(i10, aVar.c())) {
            return 2;
        }
        return e.c.f(i10, aVar.d()) ? 3 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int p(int i10) {
        e.d.a aVar = e.d.f7280a;
        return (!e.d.d(i10, aVar.a()) && e.d.d(i10, aVar.b())) ? 1 : 0;
    }
}
