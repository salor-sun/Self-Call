package p095g9;

import Ma.AbstractC1151c;
import android.util.Log;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f35953a;

    public f(String str) {
        n.g(str, "category");
        this.f35953a = str;
    }

    @Override // p095g9.a
    public void a(c cVar, String str, Throwable th) {
        n.g(cVar, "type");
        n.g(str, "message");
        if (g.f35954a) {
            int iA = c.f35940r.a(cVar);
            if (iA == 3) {
                Log.d(this.f35953a, str, th);
                return;
            }
            if (iA == 4) {
                Log.i(this.f35953a, str, th);
                return;
            }
            if (iA == 5) {
                Log.w(this.f35953a, str, th);
                return;
            } else if (iA == 6) {
                Log.e(this.f35953a, str, th);
                return;
            } else {
                if (iA != 7) {
                    return;
                }
                Log.e(this.f35953a, str, th);
                return;
            }
        }
        System.out.println((Object) ("[" + cVar.f() + "] " + this.f35953a + "\t" + str));
        if (th != null) {
            System.out.println((Object) (e.a(th) + "\n" + AbstractC1151c.c(th)));
        }
    }
}
