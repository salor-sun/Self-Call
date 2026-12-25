package androidx.compose.ui.platform;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Function1 f22267a = a.f22269r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f22268b;

    static final class a extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f22269r = new a();

        a() {
            super(1);
        }

        public final void a(J0 j10) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            android.support.v4.media.session.b.a(obj);
            a(null);
            return Ma.D.f10906a;
        }
    }

    public static final Function1 a() {
        return f22267a;
    }

    public static final boolean b() {
        return f22268b;
    }
}
