package B0;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p336xc.InterfaceC3173w0;
import p336xc.K;
import p336xc.N;
import p336xc.O;
import p336xc.Q0;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f973c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f974d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final o f975e = new o();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final K f976f = new b(K.f45304n);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0686e f977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private N f978b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public n(C0686e c0686e, Qa.i iVar) {
        this.f977a = c0686e;
        this.f978b = O.a(f976f.R0(F0.n.a()).R0(iVar).R0(Q0.a((InterfaceC3173w0) iVar.m(InterfaceC3173w0.f45394o))));
    }

    public H a(E e10, w wVar, Function1 function1, Function1 function2) {
        e10.c();
        return null;
    }

    public /* synthetic */ n(C0686e c0686e, Qa.i iVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new C0686e() : c0686e, (i10 & 2) != 0 ? Qa.j.f13810q : iVar);
    }

    public static final class b extends Qa.a implements K {
        public b(K.b bVar) {
            super(bVar);
        }

        @Override // p336xc.K
        public void a0(Qa.i iVar, Throwable th) {
        }
    }
}
