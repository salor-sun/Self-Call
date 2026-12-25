package O1;

import I1.n;
import P1.i;
import P1.j;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static n a(j jVar, String str, i iVar, int i10, Map map) {
        return new n.b().i(iVar.b(str)).h(iVar.f12693a).g(iVar.f12694b).f(b(jVar, iVar)).b(i10).e(map).a();
    }

    public static String b(j jVar, i iVar) {
        String strK = jVar.k();
        return strK != null ? strK : iVar.b(((P1.b) jVar.f12699c.get(0)).f12643a).toString();
    }
}
