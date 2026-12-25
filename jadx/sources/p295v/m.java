package p295v;

import K0.y;
import K0.z;
import Ma.D;
import Ma.r;
import Qa.e;
import androidx.compose.foundation.gestures.DraggableElement;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.functions.Function1;
import p012ab.o;
import p309w.k;
import p336xc.N;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final o f44220a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final o f44221b = new b(null);

    static final class a extends Sa.m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f44222u;

        a(e eVar) {
            super(3, eVar);
        }

        @Override // p012ab.o
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) {
            return z((N) obj, ((Z.e) obj2).t(), (e) obj3);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Ra.b.e();
            if (this.f44222u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return D.f10906a;
        }

        public final Object z(N n10, long j10, e eVar) {
            return new a(eVar).t(D.f10906a);
        }
    }

    static final class b extends Sa.m implements o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f44223u;

        b(e eVar) {
            super(3, eVar);
        }

        @Override // p012ab.o
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) {
            return z((N) obj, ((Number) obj2).floatValue(), (e) obj3);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Ra.b.e();
            if (this.f44223u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return D.f10906a;
        }

        public final Object z(N n10, float f10, e eVar) {
            return new b(eVar).t(D.f10906a);
        }
    }

    public static final p a(Function1 function1) {
        return new p295v.a(function1);
    }

    public static final androidx.compose.ui.e g(androidx.compose.ui.e eVar, p pVar, s sVar, boolean z10, k kVar, boolean z11, o oVar, o oVar2, boolean z12) {
        return eVar.c(new DraggableElement(pVar, sVar, z10, kVar, z11, oVar, oVar2, z12));
    }

    public static /* synthetic */ androidx.compose.ui.e h(androidx.compose.ui.e eVar, p pVar, s sVar, boolean z10, k kVar, boolean z11, o oVar, o oVar2, boolean z12, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        boolean z13 = z10;
        if ((i10 & 8) != 0) {
            kVar = null;
        }
        return g(eVar, pVar, sVar, z13, kVar, (i10 & 16) != 0 ? false : z11, (i10 & 32) != 0 ? f44220a : oVar, (i10 & 64) != 0 ? f44221b : oVar2, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? false : z12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float i(long j10, s sVar) {
        return Float.intBitsToFloat((int) (sVar == s.Vertical ? j10 & 4294967295L : j10 >> 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float j(long j10, s sVar) {
        return sVar == s.Vertical ? y.d(j10) : y.c(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long k(long j10) {
        return z.a(Float.isNaN(y.c(j10)) ? 0.0f : y.c(j10), Float.isNaN(y.d(j10)) ? 0.0f : y.d(j10));
    }
}
