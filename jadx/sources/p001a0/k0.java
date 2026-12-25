package p001a0;

import Z.g;
import Z.i;
import Z.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class k0 {

    public static final class a extends k0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o0 f19763a;

        public a(o0 o0Var) {
            super(null);
            this.f19763a = o0Var;
        }

        @Override // p001a0.k0
        public g a() {
            return this.f19763a.getBounds();
        }

        public final o0 b() {
            return this.f19763a;
        }
    }

    public static final class b extends k0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f19764a;

        public b(g gVar) {
            super(null);
            this.f19764a = gVar;
        }

        @Override // p001a0.k0
        public g a() {
            return this.f19764a;
        }

        public final g b() {
            return this.f19764a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && n.c(this.f19764a, ((b) obj).f19764a);
        }

        public int hashCode() {
            return this.f19764a.hashCode();
        }
    }

    public static final class c extends k0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i f19765a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final o0 f19766b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(i iVar) {
            super(0 == true ? 1 : 0);
            o0 o0Var = null;
            this.f19765a = iVar;
            if (!j.e(iVar)) {
                o0 o0VarA = M.a();
                o0.c(o0VarA, iVar, null, 2, null);
                o0Var = o0VarA;
            }
            this.f19766b = o0Var;
        }

        @Override // p001a0.k0
        public g a() {
            return j.d(this.f19765a);
        }

        public final i b() {
            return this.f19765a;
        }

        public final o0 c() {
            return this.f19766b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && n.c(this.f19765a, ((c) obj).f19765a);
        }

        public int hashCode() {
            return this.f19765a.hashCode();
        }
    }

    public /* synthetic */ k0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract g a();

    private k0() {
    }
}
