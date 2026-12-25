package p083fb;

import Ua.b;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f35583q = new a(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final c f35584r = b.f17479a.b();

    public static final class a extends c implements Serializable {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p083fb.c
        public int b(int i10) {
            return c.f35584r.b(i10);
        }

        private a() {
        }
    }

    public abstract int b(int i10);
}
