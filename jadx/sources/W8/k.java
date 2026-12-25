package W8;

import R2.C1281c3;
import R2.O6;
import R2.P6;
import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements C1281c3.d {
    @Override // R2.C1281c3.d
    public C1281c3.e a(C1281c3 c1281c3, C1281c3.g gVar) {
        p026bb.n.g(c1281c3, "session");
        p026bb.n.g(gVar, "controller");
        try {
            C1281c3.e.a aVarB = new C1281c3.e.a(c1281c3).b(C1281c3.e.f14955j.b().a(5).a(12).a(11).g(6).g(8).g(7).g(9).f());
            P6.b bVarA = C1281c3.e.f14953h.a();
            Bundle bundle = Bundle.EMPTY;
            C1281c3.e eVarA = aVarB.c(bVarA.a(new O6("expo.modules.audio.action.SEEK_REWIND", bundle)).a(new O6("expo.modules.audio.action.SEEK_FORWARD", bundle)).e()).a();
            p026bb.n.f(eVarA, "build(...)");
            return eVarA;
        } catch (Exception unused) {
            C1281c3.e eVarB = C1281c3.e.b();
            p026bb.n.f(eVarB, "reject(...)");
            return eVarB;
        }
    }

    @Override // R2.C1281c3.d
    public com.google.common.util.concurrent.o f(C1281c3 c1281c3, C1281c3.g gVar, O6 o10, Bundle bundle) {
        p026bb.n.g(c1281c3, "session");
        p026bb.n.g(gVar, "controller");
        p026bb.n.g(o10, "command");
        p026bb.n.g(bundle, "args");
        String str = o10.f14647b;
        int iHashCode = str.hashCode();
        if (iHashCode != -2041083429) {
            if (iHashCode == 407156421 && str.equals("expo.modules.audio.action.SEEK_REWIND")) {
                c1281c3.j().l(c1281c3.j().H0() - 10000);
            }
        } else if (str.equals("expo.modules.audio.action.SEEK_FORWARD")) {
            c1281c3.j().l(c1281c3.j().H0() + 10000);
        }
        com.google.common.util.concurrent.o oVarF = super.f(c1281c3, gVar, o10, bundle);
        p026bb.n.f(oVarF, "onCustomCommand(...)");
        return oVarF;
    }
}
