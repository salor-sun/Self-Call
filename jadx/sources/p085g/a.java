package p085g;

import android.content.Context;
import android.content.Intent;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: g.a$a, reason: collision with other inner class name */
    public static final class C0468a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f35589a;

        public C0468a(Object obj) {
            this.f35589a = obj;
        }

        public final Object a() {
            return this.f35589a;
        }
    }

    public abstract Intent a(Context context, Object obj);

    public C0468a b(Context context, Object obj) {
        n.g(context, "context");
        return null;
    }

    public abstract Object c(int i10, Intent intent);
}
