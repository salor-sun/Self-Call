package p224pc;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p251rb.InterfaceC2951z;

/* JADX INFO: loaded from: classes2.dex */
public abstract class A implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f41523a;

    public static final class a extends A {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f41524b;

        public a(int i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("must have at least ");
            sb2.append(i10);
            sb2.append(" value parameter");
            sb2.append(i10 > 1 ? "s" : "");
            super(sb2.toString(), null);
            this.f41524b = i10;
        }

        @Override // p224pc.f
        public boolean c(InterfaceC2951z interfaceC2951z) {
            n.g(interfaceC2951z, "functionDescriptor");
            return interfaceC2951z.k().size() >= this.f41524b;
        }
    }

    public static final class b extends A {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f41525b;

        public b(int i10) {
            super("must have exactly " + i10 + " value parameters", null);
            this.f41525b = i10;
        }

        @Override // p224pc.f
        public boolean c(InterfaceC2951z interfaceC2951z) {
            n.g(interfaceC2951z, "functionDescriptor");
            return interfaceC2951z.k().size() == this.f41525b;
        }
    }

    public static final class c extends A {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f41526b = new c();

        private c() {
            super("must have no value parameters", null);
        }

        @Override // p224pc.f
        public boolean c(InterfaceC2951z interfaceC2951z) {
            n.g(interfaceC2951z, "functionDescriptor");
            return interfaceC2951z.k().isEmpty();
        }
    }

    public static final class d extends A {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f41527b = new d();

        private d() {
            super("must have a single value parameter", null);
        }

        @Override // p224pc.f
        public boolean c(InterfaceC2951z interfaceC2951z) {
            n.g(interfaceC2951z, "functionDescriptor");
            return interfaceC2951z.k().size() == 1;
        }
    }

    public /* synthetic */ A(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Override // p224pc.f
    public String a(InterfaceC2951z interfaceC2951z) {
        return f.a.a(this, interfaceC2951z);
    }

    @Override // p224pc.f
    public String b() {
        return this.f41523a;
    }

    private A(String str) {
        this.f41523a = str;
    }
}
