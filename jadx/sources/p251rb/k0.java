package p251rb;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p126ic.v0;

/* JADX INFO: loaded from: classes2.dex */
public interface k0 {

    public static final class a implements k0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f42543a = new a();

        private a() {
        }

        @Override // p251rb.k0
        public Collection a(v0 v0Var, Collection collection, Function1 function1, Function1 function2) {
            n.g(v0Var, "currentTypeConstructor");
            n.g(collection, "superTypes");
            n.g(function1, "neighbors");
            n.g(function2, "reportLoop");
            return collection;
        }
    }

    Collection a(v0 v0Var, Collection collection, Function1 function1, Function1 function2);
}
