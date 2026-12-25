package C0;

import android.graphics.Matrix;
import android.os.Build;
import android.view.inputmethod.CursorAnchorInfo;
import p338y0.N0;
import p338y0.P0;
import p338y0.Q0;

/* JADX INFO: renamed from: C0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0699j {
    /* JADX WARN: Code duplicated, block: B:10:0x0064  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    private static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, int i10, int i11, x xVar, N0 n10, Z.g gVar) {
        ?? r10;
        int iA = xVar.a(i10);
        int iA2 = xVar.a(i11);
        float[] fArr = new float[(iA2 - iA) * 4];
        n10.v().c(Q0.b(iA, iA2), fArr, 0);
        for (int i12 = i10; i12 < i11; i12++) {
            int iA3 = xVar.a(i12);
            int i13 = (iA3 - iA) * 4;
            Z.g gVar2 = new Z.g(fArr[i13], fArr[i13 + 1], fArr[i13 + 2], fArr[i13 + 3]);
            boolean zL = gVar.l(gVar2);
            if (c(gVar, gVar2.e(), gVar2.h())) {
                r10 = zL;
                if (!c(gVar, gVar2.f(), gVar2.c())) {
                    r10 = (zL ? 1 : 0) | 2;
                }
            } else {
                r10 = (zL ? 1 : 0) | 2;
            }
            if (n10.c(iA3) == I0.h.Rtl) {
                r10 = (r10 == true ? 1 : 0) | 4;
            }
            builder.addCharacterBounds(i12, gVar2.e(), gVar2.h(), gVar2.f(), gVar2.c(), r10 == true ? 1 : 0);
        }
        return builder;
    }

    public static final CursorAnchorInfo b(CursorAnchorInfo.Builder builder, G g10, x xVar, N0 n10, Matrix matrix, Z.g gVar, Z.g gVar2, boolean z10, boolean z11, boolean z12, boolean z13) {
        builder.reset();
        builder.setMatrix(matrix);
        int iJ = P0.j(g10.g());
        builder.setSelectionRange(iJ, P0.i(g10.g()));
        if (z10) {
            d(builder, iJ, xVar, n10, gVar);
        }
        if (z11) {
            P0 p0F = g10.f();
            int iJ2 = p0F != null ? P0.j(p0F.n()) : -1;
            P0 p0F2 = g10.f();
            int i10 = p0F2 != null ? P0.i(p0F2.n()) : -1;
            if (iJ2 >= 0 && iJ2 < i10) {
                builder.setComposingText(iJ2, g10.h().subSequence(iJ2, i10));
                a(builder, iJ2, i10, xVar, n10, gVar);
            }
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33 && z12) {
            C0696g.a(builder, gVar2);
        }
        if (i11 >= 34 && z13) {
            C0698i.a(builder, n10, gVar);
        }
        return builder.build();
    }

    private static final boolean c(Z.g gVar, float f10, float f11) {
        float fE = gVar.e();
        if (f10 > gVar.f() || fE > f10) {
            return false;
        }
        return f11 <= gVar.c() && gVar.h() <= f11;
    }

    private static final CursorAnchorInfo.Builder d(CursorAnchorInfo.Builder builder, int i10, x xVar, N0 n10, Z.g gVar) {
        if (i10 < 0) {
            return builder;
        }
        int iA = xVar.a(i10);
        Z.g gVarE = n10.e(iA);
        float fL = p111hb.g.l(gVarE.e(), 0.0f, (int) (n10.z() >> 32));
        boolean zC = c(gVar, fL, gVarE.h());
        boolean zC2 = c(gVar, fL, gVarE.c());
        boolean z10 = n10.c(iA) == I0.h.Rtl;
        int i11 = (zC || zC2) ? 1 : 0;
        if (!zC || !zC2) {
            i11 |= 2;
        }
        if (z10) {
            i11 |= 4;
        }
        builder.setInsertionMarkerLocation(fL, gVarE.h(), gVarE.c(), gVarE.c(), i11);
        return builder;
    }
}
