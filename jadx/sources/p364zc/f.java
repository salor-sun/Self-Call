package p364zc;

import Cc.D;
import Cc.G;
import kotlin.jvm.functions.Function2;
import p012ab.o;
import p026bb.AbstractC1954l;
import p125ib.g;
import p336xc.InterfaceC3153m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final m f46160a = new m(-1, null, null, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f46161b = G.e("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f46162c = G.e("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final D f46163d = new D("BUFFERED");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final D f46164e = new D("SHOULD_BUFFER");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final D f46165f = new D("S_RESUMING_BY_RCV");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final D f46166g = new D("RESUMING_BY_EB");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final D f46167h = new D("POISONED");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final D f46168i = new D("DONE_RCV");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final D f46169j = new D("INTERRUPTED_SEND");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final D f46170k = new D("INTERRUPTED_RCV");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final D f46171l = new D("CHANNEL_CLOSED");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final D f46172m = new D("SUSPEND");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final D f46173n = new D("SUSPEND_NO_WAITER");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final D f46174o = new D("FAILED");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final D f46175p = new D("NO_RECEIVE_RESULT");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final D f46176q = new D("CLOSE_HANDLER_CLOSED");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final D f46177r = new D("CLOSE_HANDLER_INVOKED");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final D f46178s = new D("NO_CLOSE_CAUSE");

    /* synthetic */ class a extends AbstractC1954l implements Function2 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f46179z = new a();

        a() {
            super(2, f.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
        }

        public final m J(long j10, m mVar) {
            return f.x(j10, mVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            return J(((Number) obj).longValue(), (m) obj2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long A(int i10) {
        if (i10 == 0) {
            return 0L;
        }
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        return Long.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B(InterfaceC3153m interfaceC3153m, Object obj, o oVar) {
        Object objU = interfaceC3153m.U(obj, null, oVar);
        if (objU == null) {
            return false;
        }
        interfaceC3153m.V(objU);
        return true;
    }

    static /* synthetic */ boolean C(InterfaceC3153m interfaceC3153m, Object obj, o oVar, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            oVar = null;
        }
        return B(interfaceC3153m, obj, oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long v(long j10, boolean z10) {
        return (z10 ? 4611686018427387904L : 0L) + j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long w(long j10, int i10) {
        return (((long) i10) << 60) + j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m x(long j10, m mVar) {
        return new m(j10, mVar, mVar.y(), 0);
    }

    public static final g y() {
        return a.f46179z;
    }

    public static final D z() {
        return f46171l;
    }
}
