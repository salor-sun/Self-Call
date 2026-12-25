package P;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final i f12544a = e(new Function2() { // from class: P.j
        @Override // kotlin.jvm.functions.Function2
        public final Object w(Object obj, Object obj2) {
            return l.c((m) obj, obj2);
        }
    }, new Function1() { // from class: P.k
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return l.d(obj);
        }
    });

    public static final class a implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2 f12545a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1 f12546b;

        a(Function2 function2, Function1 function1) {
            this.f12545a = function2;
            this.f12546b = function1;
        }

        @Override // P.i
        public Object a(Object obj) {
            return this.f12546b.c(obj);
        }

        @Override // P.i
        public Object b(m mVar, Object obj) {
            return this.f12545a.w(mVar, obj);
        }
    }

    public static final i e(Function2 function2, Function1 function1) {
        return new a(function2, function1);
    }

    public static final i f() {
        i iVar = f12544a;
        n.e(iVar, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.SaverKt.autoSaver, kotlin.Any>");
        return iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(Object obj) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object c(m mVar, Object obj) {
        return obj;
    }
}
