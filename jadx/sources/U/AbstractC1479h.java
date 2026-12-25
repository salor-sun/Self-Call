package U;

import android.util.SparseArray;
import android.view.ViewStructure;
import android.view.autofill.AutofillValue;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: U.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1479h {
    public static final void a(C1475d c1475d, SparseArray sparseArray) {
        if (c1475d.b().a().isEmpty()) {
            return;
        }
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            int iKeyAt = sparseArray.keyAt(i10);
            AutofillValue autofillValueA = AbstractC1476e.a(sparseArray.get(iKeyAt));
            x xVar = x.f17050a;
            if (xVar.e(autofillValueA)) {
                c1475d.b().b(iKeyAt, xVar.B(autofillValueA).toString());
            } else {
                if (xVar.c(autofillValueA)) {
                    throw new Ma.o("An operation is not implemented: b/138604541: Add onFill() callback for date");
                }
                if (xVar.d(autofillValueA)) {
                    throw new Ma.o("An operation is not implemented: b/138604541: Add onFill() callback for list");
                }
                if (xVar.f(autofillValueA)) {
                    throw new Ma.o("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                }
            }
        }
    }

    public static final void b(C1475d c1475d, ViewStructure viewStructure) {
        if (c1475d.b().a().isEmpty()) {
            return;
        }
        x xVar = x.f17050a;
        int iA = xVar.a(viewStructure, c1475d.b().a().size());
        Iterator it = c1475d.b().a().entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            int iIntValue = ((Number) entry.getKey()).intValue();
            android.support.v4.media.session.b.a(entry.getValue());
            ViewStructure viewStructureG = xVar.g(viewStructure, iA);
            xVar.i(viewStructureG, c1475d.c(), iIntValue);
            xVar.v(viewStructureG, iIntValue, c1475d.d().getContext().getPackageName(), null, null);
            xVar.j(viewStructureG, J.b(I.f16985a.a()));
            throw null;
        }
    }
}
