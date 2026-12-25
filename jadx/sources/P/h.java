package P;

import G.H;
import G.W0;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import p225q.O;
import p308vc.AbstractC3083a;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final W0 f12543a = H.j(new p012ab.a() { // from class: P.g
        @Override // p012ab.a
        public final Object invoke() {
            return h.b();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final e b() {
        return null;
    }

    public static final e c(Map map, Function1 function1) {
        return new f(map, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!AbstractC3083a.c(charSequence.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public static final W0 g() {
        return f12543a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final O h(Map map) {
        O o10 = new O(map.size());
        o10.s(map);
        return o10;
    }
}
