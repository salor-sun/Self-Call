package F0;

import K0.v;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import java.util.List;
import p338y0.C3214h;
import p338y0.D;
import p338y0.F;
import p338y0.R0;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f4948a = new a();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [androidx.emoji2.text.f] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    public static final CharSequence a(String str, float f10, R0 r10, List list, List list2, K0.d dVar, p012ab.p pVar, boolean z10) {
        String str2;
        CharSequence charSequenceS;
        float f11;
        K0.d dVar2;
        D dA;
        if (z10 && androidx.emoji2.text.f.i()) {
            F fW = r10.w();
            C3214h c3214hD = (fW == null || (dA = fW.a()) == null) ? null : C3214h.d(dA.a());
            str2 = str;
            charSequenceS = androidx.emoji2.text.f.c().s(str2, 0, str.length(), Integer.MAX_VALUE, c3214hD == null ? 0 : C3214h.g(c3214hD.j(), C3214h.f45614b.a()));
            p026bb.n.d(charSequenceS);
        } else {
            str2 = str;
            charSequenceS = str2;
        }
        if (list.isEmpty() && list2.isEmpty() && p026bb.n.c(r10.D(), I0.q.f7340c.a()) && v.f(r10.s()) == 0) {
            return charSequenceS;
        }
        Spannable spannableString = charSequenceS instanceof Spannable ? (Spannable) charSequenceS : new SpannableString(charSequenceS);
        if (p026bb.n.c(r10.A(), I0.j.f7318b.c())) {
            G0.d.x(spannableString, f4948a, 0, str2.length());
        }
        if (b(r10) && r10.t() == null) {
            G0.d.u(spannableString, r10.s(), f10, dVar);
            f11 = f10;
            dVar2 = dVar;
        } else {
            I0.g gVarT = r10.t();
            if (gVarT == null) {
                gVarT = I0.g.f7284d.a();
            }
            f11 = f10;
            dVar2 = dVar;
            G0.d.t(spannableString, r10.s(), f11, dVar2, gVarT);
        }
        G0.d.B(spannableString, r10.D(), f11, dVar2);
        G0.d.z(spannableString, r10, list, dVar2, pVar);
        G0.d.l(spannableString, list, f11, dVar2, r10.D());
        G0.b.b(spannableString, list2, dVar2);
        return spannableString;
    }

    public static final boolean b(R0 r10) {
        D dA;
        F fW = r10.w();
        if (fW == null || (dA = fW.a()) == null) {
            return false;
        }
        return dA.b();
    }

    public static final class a extends CharacterStyle {
        a() {
        }

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
        }
    }
}
