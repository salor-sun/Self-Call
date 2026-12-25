package p106h6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: renamed from: h6.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2482c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f37248c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f37249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f37250b = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: h6.c$a */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C2482c(boolean z10) {
        this.f37249a = z10;
    }

    public final void a(String str) {
        n.g(str, "state");
        p146k4.a.I("BridgelessReact", str);
        if (this.f37249a) {
            this.f37250b.add(str);
        }
    }
}
