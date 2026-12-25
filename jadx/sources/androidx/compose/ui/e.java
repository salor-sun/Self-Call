package androidx.compose.ui;

import T.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p198o0.AbstractC2691d0;
import p198o0.AbstractC2703k;
import p198o0.InterfaceC2702j;
import p198o0.j0;
import p336xc.AbstractC3179z0;
import p336xc.InterfaceC3173w0;
import p336xc.N;
import p336xc.O;

/* JADX INFO: loaded from: classes.dex */
public interface e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f21722a = a.f21723b;

    public static final class a implements e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ a f21723b = new a();

        private a() {
        }

        @Override // androidx.compose.ui.e
        public Object a(Object obj, Function2 function2) {
            return obj;
        }

        @Override // androidx.compose.ui.e
        public boolean b(Function1 function1) {
            return true;
        }

        @Override // androidx.compose.ui.e
        public e c(e eVar) {
            return eVar;
        }

        public String toString() {
            return "Modifier";
        }
    }

    public interface b extends e {
        @Override // androidx.compose.ui.e
        default Object a(Object obj, Function2 function2) {
            return function2.w(obj, this);
        }

        @Override // androidx.compose.ui.e
        default boolean b(Function1 function1) {
            return ((Boolean) function1.c(this)).booleanValue();
        }
    }

    public static abstract class c implements InterfaceC2702j {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private boolean f21724A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private boolean f21725B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private p012ab.a f21726C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private boolean f21727D;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private N f21729r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f21730s;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private c f21732u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private c f21733v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private j0 f21734w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private AbstractC2691d0 f21735x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private boolean f21736y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private boolean f21737z;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private c f21728q = this;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f21731t = -1;

        public void A1() {
            if (!this.f21727D) {
                p156l0.a.b("Must run markAsAttached() prior to runAttachLifecycle");
            }
            if (!this.f21724A) {
                p156l0.a.b("Must run runAttachLifecycle() only once after markAsAttached()");
            }
            this.f21724A = false;
            w1();
            this.f21725B = true;
        }

        public void B1() {
            if (!this.f21727D) {
                p156l0.a.b("node detached multiple times");
            }
            if (!(this.f21735x != null)) {
                p156l0.a.b("detach invoked on a node without a coordinator");
            }
            if (!this.f21725B) {
                p156l0.a.b("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
            }
            this.f21725B = false;
            p012ab.a aVar = this.f21726C;
            if (aVar != null) {
                aVar.invoke();
            }
            x1();
        }

        public final void C1(int i10) {
            this.f21731t = i10;
        }

        public void D1(c cVar) {
            this.f21728q = cVar;
        }

        public final void E1(c cVar) {
            this.f21733v = cVar;
        }

        public final void F1(p012ab.a aVar) {
            this.f21726C = aVar;
        }

        public final void G1(boolean z10) {
            this.f21736y = z10;
        }

        public final void H1(int i10) {
            this.f21730s = i10;
        }

        public final void I1(j0 j0Var) {
            this.f21734w = j0Var;
        }

        public final void J1(c cVar) {
            this.f21732u = cVar;
        }

        public final void K1(boolean z10) {
            this.f21737z = z10;
        }

        public void L1(AbstractC2691d0 abstractC2691d0) {
            this.f21735x = abstractC2691d0;
        }

        @Override // p198o0.InterfaceC2702j
        public final c e0() {
            return this.f21728q;
        }

        public final int j1() {
            return this.f21731t;
        }

        public final c k1() {
            return this.f21733v;
        }

        public final AbstractC2691d0 l1() {
            return this.f21735x;
        }

        public final N m1() {
            N n10 = this.f21729r;
            if (n10 != null) {
                return n10;
            }
            N nA = O.a(AbstractC2703k.m(this).getCoroutineContext().R0(AbstractC3179z0.a((InterfaceC3173w0) AbstractC2703k.m(this).getCoroutineContext().m(InterfaceC3173w0.f45394o))));
            this.f21729r = nA;
            return nA;
        }

        public final boolean n1() {
            return this.f21736y;
        }

        public final int o1() {
            return this.f21730s;
        }

        public final j0 p1() {
            return this.f21734w;
        }

        public final c q1() {
            return this.f21732u;
        }

        public boolean r1() {
            return true;
        }

        public final boolean s1() {
            return this.f21737z;
        }

        public final boolean t1() {
            return this.f21727D;
        }

        public void u1() {
            if (this.f21727D) {
                p156l0.a.b("node attached multiple times");
            }
            if (!(this.f21735x != null)) {
                p156l0.a.b("attach invoked on a node without a coordinator");
            }
            this.f21727D = true;
            this.f21724A = true;
        }

        public void v1() {
            if (!this.f21727D) {
                p156l0.a.b("Cannot detach a node that is not attached");
            }
            if (this.f21724A) {
                p156l0.a.b("Must run runAttachLifecycle() before markAsDetached()");
            }
            if (this.f21725B) {
                p156l0.a.b("Must run runDetachLifecycle() before markAsDetached()");
            }
            this.f21727D = false;
            N n10 = this.f21729r;
            if (n10 != null) {
                O.c(n10, new h());
                this.f21729r = null;
            }
        }

        public void w1() {
        }

        public void x1() {
        }

        public void y1() {
        }

        public void z1() {
            if (!this.f21727D) {
                p156l0.a.b("reset() called on an unattached node");
            }
            y1();
        }
    }

    Object a(Object obj, Function2 function2);

    boolean b(Function1 function1);

    default e c(e eVar) {
        return eVar == f21722a ? this : new androidx.compose.ui.a(this, eVar);
    }
}
