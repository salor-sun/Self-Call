package B0;

import G.c2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public interface H extends c2 {

    public static final class a implements H {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Object f946q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final boolean f947r;

        public a(Object obj, boolean z10) {
            this.f946q = obj;
            this.f947r = z10;
        }

        @Override // B0.H
        public boolean e() {
            return this.f947r;
        }

        @Override // G.c2
        public Object getValue() {
            return this.f946q;
        }

        public /* synthetic */ a(Object obj, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i10 & 2) != 0 ? true : z10);
        }
    }

    boolean e();
}
