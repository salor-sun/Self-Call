package C0;

import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p114i0.InterfaceC2512h;
import p338y0.P0;

/* JADX INFO: loaded from: classes.dex */
public final class J implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f2303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s f2304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f2305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Function1 f2307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Function1 f2308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private G f2309g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private q f2310h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List f2311i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Lazy f2312j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C0700k f2313k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final I.c f2314l;

    private enum a {
        StartInput,
        StopInput,
        ShowKeyboard,
        HideKeyboard;


        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f2320v = Ta.a.a(a());
    }

    static final class b extends p026bb.p implements p012ab.a {
        b() {
            super(0);
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final BaseInputConnection invoke() {
            return new BaseInputConnection(J.this.h(), false);
        }
    }

    public static final class c implements r {
        c() {
        }

        @Override // C0.r
        public void a(KeyEvent keyEvent) {
            J.this.g().sendKeyEvent(keyEvent);
        }

        @Override // C0.r
        public void b(A a10) {
            int size = J.this.f2311i.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (p026bb.n.c(((WeakReference) J.this.f2311i.get(i10)).get(), a10)) {
                    J.this.f2311i.remove(i10);
                    return;
                }
            }
        }

        @Override // C0.r
        public void c(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
            J.this.f2313k.a(z10, z11, z12, z13, z14, z15);
        }

        @Override // C0.r
        public void d(int i10) {
            J.this.f2308f.c(p.i(i10));
        }

        @Override // C0.r
        public void e(List list) {
            J.this.f2307e.c(list);
        }
    }

    public J(View view, InterfaceC2512h interfaceC2512h, s sVar, Executor executor) {
        this.f2303a = view;
        this.f2304b = sVar;
        this.f2305c = executor;
        this.f2307e = d.f2323r;
        this.f2308f = e.f2324r;
        this.f2309g = new G("", P0.f45564b.a(), (P0) null, 4, (DefaultConstructorMarker) null);
        this.f2310h = q.f2364g.a();
        this.f2311i = new ArrayList();
        this.f2312j = Ma.j.a(Ma.m.NONE, new b());
        this.f2313k = new C0700k(interfaceC2512h, sVar);
        this.f2314l = new I.c(new a[16], 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BaseInputConnection g() {
        return (BaseInputConnection) this.f2312j.getValue();
    }

    public final InputConnection f(EditorInfo editorInfo) {
        if (!this.f2306d) {
            return null;
        }
        M.h(editorInfo, this.f2310h, this.f2309g);
        M.i(editorInfo);
        A a10 = new A(this.f2309g, new c(), this.f2310h.b());
        this.f2311i.add(new WeakReference(a10));
        return a10;
    }

    public final View h() {
        return this.f2303a;
    }

    public final boolean i() {
        return this.f2306d;
    }

    public /* synthetic */ J(View view, InterfaceC2512h interfaceC2512h, s sVar, Executor executor, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, interfaceC2512h, sVar, (i10 & 8) != 0 ? M.d(Choreographer.getInstance()) : executor);
    }

    public J(View view, InterfaceC2512h interfaceC2512h) {
        this(view, interfaceC2512h, new t(view), null, 8, null);
    }

    static final class d extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final d f2323r = new d();

        d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((List) obj);
            return Ma.D.f10906a;
        }

        public final void a(List list) {
        }
    }

    static final class e extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final e f2324r = new e();

        e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a(((p) obj).o());
            return Ma.D.f10906a;
        }

        public final void a(int i10) {
        }
    }
}
