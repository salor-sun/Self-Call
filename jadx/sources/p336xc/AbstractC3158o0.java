package p336xc;

import Qa.b;
import Qa.i;
import java.io.Closeable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: xc.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3158o0 extends J implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f45380s = new a(null);

    /* JADX INFO: renamed from: xc.o0$a */
    public static final class a extends b {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final AbstractC3158o0 d(i.b bVar) {
            if (bVar instanceof AbstractC3158o0) {
                return (AbstractC3158o0) bVar;
            }
            return null;
        }

        private a() {
            super(J.f45302r, new Function1() { // from class: xc.n0
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj) {
                    return AbstractC3158o0.a.d((i.b) obj);
                }
            });
        }
    }
}
