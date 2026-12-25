package p030c1;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import java.util.Collections;
import java.util.List;
import p073f1.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f27605a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f27606b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f27607c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f27608d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f27609e;

        public b(Uri uri, int i10, int i11, boolean z10, int i12) {
            this.f27605a = (Uri) g.g(uri);
            this.f27606b = i10;
            this.f27607c = i11;
            this.f27608d = z10;
            this.f27609e = i12;
        }

        static b a(Uri uri, int i10, int i11, boolean z10, int i12) {
            return new b(uri, i10, i11, z10, i12);
        }

        public int b() {
            return this.f27609e;
        }

        public int c() {
            return this.f27606b;
        }

        public Uri d() {
            return this.f27605a;
        }

        public int e() {
            return this.f27607c;
        }

        public boolean f() {
            return this.f27608d;
        }
    }

    public static class c {
        public abstract void a(int i10);

        public abstract void b(Typeface typeface);
    }

    public static Typeface a(Context context, CancellationSignal cancellationSignal, b[] bVarArr) {
        return X0.h.b(context, cancellationSignal, bVarArr, 0);
    }

    public static a b(Context context, CancellationSignal cancellationSignal, f fVar) {
        return e.e(context, X0.g.a(new Object[]{fVar}), cancellationSignal);
    }

    public static Typeface c(Context context, List list, int i10, boolean z10, int i11, Handler handler, c cVar) {
        p030c1.a aVar = new p030c1.a(cVar, i.b(handler));
        if (!z10) {
            return g.d(context, list, i10, null, aVar);
        }
        if (list.size() <= 1) {
            return g.e(context, (f) list.get(0), aVar, i10, i11);
        }
        throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f27603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f27604b;

        public a(int i10, b[] bVarArr) {
            this.f27603a = i10;
            this.f27604b = Collections.singletonList(bVarArr);
        }

        static a a(int i10, List list) {
            return new a(i10, list);
        }

        static a b(int i10, b[] bVarArr) {
            return new a(i10, bVarArr);
        }

        public b[] c() {
            return (b[]) this.f27604b.get(0);
        }

        public List d() {
            return this.f27604b;
        }

        public int e() {
            return this.f27603a;
        }

        boolean f() {
            return this.f27604b.size() > 1;
        }

        a(int i10, List list) {
            this.f27603a = i10;
            this.f27604b = list;
        }
    }
}
