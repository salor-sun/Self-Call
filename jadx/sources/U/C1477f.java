package U;

import android.graphics.Rect;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p198o0.AbstractC2703k;
import p225q.V;
import p296v0.C3034a;
import p338y0.C3206d;

/* JADX INFO: renamed from: U.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1477f extends G implements p296v0.p, Y.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private M f17037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p296v0.v f17038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f17039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p310w0.b f17040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f17041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Rect f17042f = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AutofillId f17043g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private p225q.G f17044h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f17045i;

    /* JADX INFO: renamed from: U.f$a */
    static final class a extends p026bb.p implements p012ab.p {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ int f17047s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i10) {
            super(4);
            this.f17047s = i10;
        }

        public final void a(int i10, int i11, int i12, int i13) {
            C1477f.this.d().d(C1477f.this.f17039c, this.f17047s, new Rect(i10, i11, i12, i13));
        }

        @Override // p012ab.p
        public /* bridge */ /* synthetic */ Object g(Object obj, Object obj2, Object obj3, Object obj4) {
            a(((Number) obj).intValue(), ((Number) obj2).intValue(), ((Number) obj3).intValue(), ((Number) obj4).intValue());
            return Ma.D.f10906a;
        }
    }

    public C1477f(M m10, p296v0.v vVar, View view, p310w0.b bVar, String str) {
        this.f17037a = m10;
        this.f17038b = vVar;
        this.f17039c = view;
        this.f17040d = bVar;
        this.f17041e = str;
        view.setImportantForAutofill(1);
        p240r0.b bVarA = p240r0.e.a(view);
        AutofillId autofillIdA = bVarA != null ? bVarA.a() : null;
        if (autofillIdA == null) {
            p156l0.a.c("Required value was null.");
            throw new Ma.g();
        }
        this.f17043g = autofillIdA;
        this.f17044h = new p225q.G(0, 1, null);
    }

    @Override // p296v0.p
    public void a(p296v0.n nVar, p296v0.l lVar) {
        C3206d c3206d;
        C3206d c3206d2;
        p296v0.l lVarD = nVar.d();
        int iW = nVar.w();
        String strI = null;
        String strI2 = (lVar == null || (c3206d2 = (C3206d) p296v0.m.a(lVar, p296v0.x.f44485a.n())) == null) ? null : c3206d2.i();
        if (lVarD != null && (c3206d = (C3206d) p296v0.m.a(lVarD, p296v0.x.f44485a.n())) != null) {
            strI = c3206d.i();
        }
        boolean z10 = false;
        if (strI2 != strI) {
            if (strI2 == null) {
                this.f17037a.c(this.f17039c, iW, true);
            } else if (strI == null) {
                this.f17037a.c(this.f17039c, iW, false);
            } else if (p026bb.n.c((I) p296v0.m.a(lVarD, p296v0.x.f44485a.c()), I.f16985a.a())) {
                this.f17037a.a(this.f17039c, iW, x.f17050a.b(strI.toString()));
            }
        }
        boolean z11 = lVar != null && AbstractC1478g.e(lVar);
        if (lVarD != null && AbstractC1478g.e(lVarD)) {
            z10 = true;
        }
        if (z11 != z10) {
            if (z10) {
                this.f17044h.g(iW);
            } else {
                this.f17044h.r(iW);
            }
        }
    }

    @Override // Y.g
    public void b(androidx.compose.ui.focus.i iVar, androidx.compose.ui.focus.i iVar2) {
        p296v0.n nVarN;
        p296v0.l lVarD;
        p296v0.n nVarN2;
        p296v0.l lVarD2;
        if (iVar != null && (nVarN2 = AbstractC2703k.n(iVar)) != null && (lVarD2 = nVarN2.d()) != null && AbstractC1478g.d(lVarD2)) {
            this.f17037a.b(this.f17039c, nVarN2.w());
        }
        if (iVar2 == null || (nVarN = AbstractC2703k.n(iVar2)) == null || (lVarD = nVarN.d()) == null || !AbstractC1478g.d(lVarD)) {
            return;
        }
        int iW = nVarN.w();
        this.f17040d.d().l(iW, new a(iW));
    }

    public final M d() {
        return this.f17037a;
    }

    public final void e(p296v0.n nVar) {
        if (this.f17044h.r(nVar.w())) {
            this.f17037a.c(this.f17039c, nVar.w(), false);
        }
    }

    public final void f() {
        if (this.f17044h.c() && this.f17045i) {
            this.f17037a.commit();
            this.f17045i = false;
        }
        if (this.f17044h.d()) {
            this.f17045i = true;
        }
    }

    public final void g(p296v0.n nVar) {
        if (this.f17044h.r(nVar.w())) {
            this.f17037a.c(this.f17039c, nVar.w(), false);
        }
    }

    public final void h(p296v0.n nVar) {
        p296v0.l lVarD = nVar.d();
        if (lVarD == null || !AbstractC1478g.e(lVarD)) {
            return;
        }
        this.f17044h.g(nVar.w());
        this.f17037a.c(this.f17039c, nVar.w(), true);
    }

    public final void i(p296v0.n nVar, int i10) {
        if (this.f17044h.r(i10)) {
            this.f17037a.c(this.f17039c, i10, false);
        }
        p296v0.l lVarD = nVar.d();
        if (lVarD == null || !AbstractC1478g.e(lVarD)) {
            return;
        }
        this.f17044h.g(nVar.w());
        this.f17037a.c(this.f17039c, nVar.w(), true);
    }

    public final void j(SparseArray sparseArray) {
        p296v0.l lVarD;
        C3034a c3034a;
        Function1 function1;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            int iKeyAt = sparseArray.keyAt(i10);
            AutofillValue autofillValueA = AbstractC1476e.a(sparseArray.get(iKeyAt));
            x xVar = x.f17050a;
            if (xVar.e(autofillValueA)) {
                p296v0.n nVarA = this.f17038b.a(iKeyAt);
                if (nVarA != null && (lVarD = nVarA.d()) != null && (c3034a = (C3034a) p296v0.m.a(lVarD, p296v0.k.f44418a.j())) != null && (function1 = (Function1) c3034a.a()) != null) {
                }
            } else if (xVar.c(autofillValueA)) {
                Log.w("ComposeAutofillManager", "Auto filling Date fields is not yet supported.");
            } else if (xVar.d(autofillValueA)) {
                Log.w("ComposeAutofillManager", "Auto filling dropdown lists is not yet supported.");
            } else if (xVar.f(autofillValueA)) {
                Log.w("ComposeAutofillManager", "Auto filling toggle fields are not yet supported.");
            }
        }
    }

    public final void k(ViewStructure viewStructure) {
        x xVar = x.f17050a;
        p296v0.n nVarC = this.f17038b.c();
        T.a(viewStructure, nVarC, this.f17043g, this.f17041e, this.f17040d);
        p225q.L lC = V.c(nVarC, viewStructure);
        while (lC.g()) {
            Object objR = lC.r(lC.f41686b - 1);
            p026bb.n.e(objR, "null cannot be cast to non-null type android.view.ViewStructure");
            ViewStructure viewStructure2 = (ViewStructure) objR;
            Object objR2 = lC.r(lC.f41686b - 1);
            p026bb.n.e(objR2, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsInfo");
            List listM = ((p296v0.n) objR2).m();
            int size = listM.size();
            for (int i10 = 0; i10 < size; i10++) {
                p296v0.n nVar = (p296v0.n) listM.get(i10);
                if (!nVar.x() && nVar.a() && nVar.o()) {
                    p296v0.l lVarD = nVar.d();
                    if (lVarD == null || !AbstractC1478g.f(lVarD)) {
                        lC.k(nVar);
                        lC.k(viewStructure2);
                    } else {
                        ViewStructure viewStructureG = xVar.g(viewStructure2, xVar.a(viewStructure2, 1));
                        T.a(viewStructureG, nVar, this.f17043g, this.f17041e, this.f17040d);
                        lC.k(nVar);
                        lC.k(viewStructureG);
                    }
                }
            }
        }
    }
}
