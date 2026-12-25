package p294uc;

import Ra.b;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import p026bb.n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m {

    public static final class a implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2 f44116a;

        public a(Function2 function2) {
            this.f44116a = function2;
        }

        @Override // p294uc.i
        public Iterator iterator() {
            return m.a(this.f44116a);
        }
    }

    public static Iterator a(Function2 function2) {
        n.g(function2, "block");
        j jVar = new j();
        jVar.q(b.a(function2, jVar, jVar));
        return jVar;
    }

    public static i b(Function2 function2) {
        n.g(function2, "block");
        return new a(function2);
    }
}
