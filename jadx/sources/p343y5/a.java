package p343y5;

import android.graphics.drawable.Drawable;
import p026bb.n;
import p203o5.e;
import p203o5.g;

/* JADX INFO: loaded from: classes.dex */
public final class a implements p189n5.a {
    @Override // p189n5.a
    public Drawable a(e eVar) {
        n.g(eVar, "image");
        g gVar = eVar instanceof g ? (g) eVar : null;
        if (gVar != null) {
            return gVar.A0();
        }
        return null;
    }

    @Override // p189n5.a
    public boolean b(e eVar) {
        n.g(eVar, "image");
        return eVar instanceof g;
    }
}
