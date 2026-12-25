package androidx.compose.foundation;

import Ma.D;
import androidx.compose.ui.platform.I0;
import androidx.compose.ui.platform.J0;
import kotlin.jvm.functions.Function1;
import p001a0.x0;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    public static final class a extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ long f21464r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ x0 f21465s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j10, x0 x0Var) {
            super(1);
            this.f21464r = j10;
            this.f21465s = x0Var;
        }

        public final void a(J0 j10) {
            throw null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            android.support.v4.media.session.b.a(obj);
            a(null);
            return D.f10906a;
        }
    }

    public static final androidx.compose.ui.e a(androidx.compose.ui.e eVar, long j10, x0 x0Var) {
        return eVar.c(new BackgroundElement(j10, null, 1.0f, x0Var, I0.b() ? new a(j10, x0Var) : I0.a(), 2, null));
    }
}
