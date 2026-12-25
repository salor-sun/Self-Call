package p131j3;

import p026bb.n;
import p061e3.C;
import p229q3.o;
import p313w3.F;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {
    @Override // p131j3.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String a(C c10, o oVar) {
        if (!n.c(c10.c(), "android.resource")) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c10);
        sb2.append(':');
        sb2.append(F.d(oVar.c().getResources().getConfiguration()));
        return sb2.toString();
    }
}
