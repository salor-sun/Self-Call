package Pb;

import Na.AbstractC1199u;
import Na.X;
import java.util.List;
import java.util.Set;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Ob.a.e f12910h;

    /* JADX WARN: Illegal instructions before constructor call */
    public e(Ob.a.e eVar, String[] strArr) {
        Set setY0;
        n.g(eVar, "types");
        n.g(strArr, "strings");
        List listX = eVar.x();
        if (listX.isEmpty()) {
            setY0 = X.d();
        } else {
            n.d(listX);
            setY0 = AbstractC1199u.Y0(listX);
        }
        List listY = eVar.y();
        n.f(listY, "getRecordList(...)");
        super(strArr, setY0, g.a(listY));
        this.f12910h = eVar;
    }
}
