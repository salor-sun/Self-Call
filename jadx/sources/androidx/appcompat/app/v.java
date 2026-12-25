package androidx.appcompat.app;

import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
abstract class v {
    private static p016b1.g a(p016b1.g gVar, p016b1.g gVar2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i10 = 0;
        while (i10 < gVar.g() + gVar2.g()) {
            Locale localeC = i10 < gVar.g() ? gVar.c(i10) : gVar2.c(i10 - gVar.g());
            if (localeC != null) {
                linkedHashSet.add(localeC);
            }
            i10++;
        }
        return p016b1.g.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    static p016b1.g b(p016b1.g gVar, p016b1.g gVar2) {
        return (gVar == null || gVar.f()) ? p016b1.g.e() : a(gVar, gVar2);
    }
}
