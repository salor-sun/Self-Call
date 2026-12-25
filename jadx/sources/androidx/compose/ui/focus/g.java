package androidx.compose.ui.focus;

import Ma.D;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class g implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f21766a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h f21767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h f21768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private h f21769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h f21770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private h f21771f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private h f21772g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private h f21773h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private h f21774i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Function1 f21775j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Function1 f21776k;

    public g() {
        h.a aVar = h.f21779b;
        this.f21767b = aVar.b();
        this.f21768c = aVar.b();
        this.f21769d = aVar.b();
        this.f21770e = aVar.b();
        this.f21771f = aVar.b();
        this.f21772g = aVar.b();
        this.f21773h = aVar.b();
        this.f21774i = aVar.b();
        this.f21775j = a.f21777r;
        this.f21776k = b.f21778r;
    }

    @Override // androidx.compose.ui.focus.f
    public h a() {
        return this.f21771f;
    }

    @Override // androidx.compose.ui.focus.f
    public h b() {
        return this.f21773h;
    }

    @Override // androidx.compose.ui.focus.f
    public h c() {
        return this.f21772g;
    }

    @Override // androidx.compose.ui.focus.f
    public h d() {
        return this.f21769d;
    }

    @Override // androidx.compose.ui.focus.f
    public h e() {
        return this.f21774i;
    }

    @Override // androidx.compose.ui.focus.f
    public h f() {
        return this.f21770e;
    }

    @Override // androidx.compose.ui.focus.f
    public boolean g() {
        return this.f21766a;
    }

    @Override // androidx.compose.ui.focus.f
    public h h() {
        return this.f21768c;
    }

    @Override // androidx.compose.ui.focus.f
    public Function1 i() {
        return this.f21775j;
    }

    @Override // androidx.compose.ui.focus.f
    public h j() {
        return this.f21767b;
    }

    @Override // androidx.compose.ui.focus.f
    public Function1 k() {
        return this.f21776k;
    }

    public void l(boolean z10) {
        this.f21766a = z10;
    }

    static final class a extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f21777r = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((Y.c) obj);
            return D.f10906a;
        }

        public final void a(Y.c cVar) {
        }
    }

    static final class b extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final b f21778r = new b();

        b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((Y.c) obj);
            return D.f10906a;
        }

        public final void a(Y.c cVar) {
        }
    }
}
