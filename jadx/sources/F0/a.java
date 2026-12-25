package F0;

import B0.AbstractC0685d;
import B0.AbstractC0689h;
import android.graphics.Typeface;
import android.os.Build;
import android.text.SpannableString;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.List;
import p338y0.AbstractC3216i;
import p338y0.C3206d;
import p338y0.H0;
import p338y0.T0;
import p338y0.U0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    private static final void a(SpannableString spannableString, H0 h10, int i10, int i11, K0.d dVar, AbstractC0689h.b bVar) {
        G0.d.m(spannableString, h10.g(), i10, i11);
        G0.d.r(spannableString, h10.k(), dVar, i10, i11);
        if (h10.n() != null || h10.l() != null) {
            B0.r rVarN = h10.n();
            if (rVarN == null) {
                rVarN = B0.r.f1000r.c();
            }
            B0.p pVarL = h10.l();
            spannableString.setSpan(new StyleSpan(AbstractC0685d.c(rVarN, pVarL != null ? pVarL.i() : B0.p.f979b.b())), i10, i11, 33);
        }
        if (h10.i() != null) {
            if (h10.i() instanceof B0.u) {
                spannableString.setSpan(new TypefaceSpan(((B0.u) h10.i()).b()), i10, i11, 33);
            } else if (Build.VERSION.SDK_INT >= 28) {
                AbstractC0689h abstractC0689hI = h10.i();
                B0.q qVarM = h10.m();
                Object value = AbstractC0689h.b.a(bVar, abstractC0689hI, null, 0, qVarM != null ? qVarM.h() : B0.q.f983b.a(), 6, null).getValue();
                p026bb.n.e(value, "null cannot be cast to non-null type android.graphics.Typeface");
                spannableString.setSpan(k.f4973a.a((Typeface) value), i10, i11, 33);
            }
        }
        if (h10.s() != null) {
            I0.j jVarS = h10.s();
            I0.j.a aVar = I0.j.f7318b;
            if (jVarS.d(aVar.c())) {
                spannableString.setSpan(new UnderlineSpan(), i10, i11, 33);
            }
            if (h10.s().d(aVar.a())) {
                spannableString.setSpan(new StrikethroughSpan(), i10, i11, 33);
            }
        }
        if (h10.u() != null) {
            spannableString.setSpan(new ScaleXSpan(h10.u().b()), i10, i11, 33);
        }
        G0.d.v(spannableString, h10.p(), i10, i11);
        G0.d.i(spannableString, h10.d(), i10, i11);
    }

    public static final SpannableString b(C3206d c3206d, K0.d dVar, AbstractC0689h.b bVar, u uVar) {
        SpannableString spannableString = new SpannableString(c3206d.i());
        List listG = c3206d.g();
        if (listG != null) {
            int size = listG.size();
            for (int i10 = 0; i10 < size; i10++) {
                C3206d.C0618d c0618d = (C3206d.C0618d) listG.get(i10);
                a(spannableString, H0.b((H0) c0618d.a(), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65503, null), c0618d.b(), c0618d.c(), dVar, bVar);
            }
        }
        List listJ = c3206d.j(0, c3206d.length());
        int size2 = listJ.size();
        for (int i11 = 0; i11 < size2; i11++) {
            C3206d.C0618d c0618d2 = (C3206d.C0618d) listJ.get(i11);
            spannableString.setSpan(G0.f.a((T0) c0618d2.a()), c0618d2.b(), c0618d2.c(), 33);
        }
        List listK = c3206d.k(0, c3206d.length());
        int size3 = listK.size();
        for (int i12 = 0; i12 < size3; i12++) {
            C3206d.C0618d c0618d3 = (C3206d.C0618d) listK.get(i12);
            spannableString.setSpan(uVar.c((U0) c0618d3.a()), c0618d3.b(), c0618d3.c(), 33);
        }
        List listE = c3206d.e(0, c3206d.length());
        int size4 = listE.size();
        for (int i13 = 0; i13 < size4; i13++) {
            C3206d.C0618d c0618d4 = (C3206d.C0618d) listE.get(i13);
            if (c0618d4.h() != c0618d4.f()) {
                AbstractC3216i abstractC3216i = (AbstractC3216i) c0618d4.g();
                if (abstractC3216i instanceof AbstractC3216i.b) {
                    ((AbstractC3216i.b) abstractC3216i).a();
                    spannableString.setSpan(uVar.b(c(c0618d4)), c0618d4.h(), c0618d4.f(), 33);
                } else {
                    spannableString.setSpan(uVar.a(c0618d4), c0618d4.h(), c0618d4.f(), 33);
                }
            }
        }
        return spannableString;
    }

    private static final C3206d.C0618d c(C3206d.C0618d c0618d) {
        Object objG = c0618d.g();
        p026bb.n.e(objG, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
        return new C3206d.C0618d((AbstractC3216i.b) objG, c0618d.h(), c0618d.f());
    }
}
