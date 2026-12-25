package p224pc;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p251rb.InterfaceC2951z;

/* JADX INFO: loaded from: classes2.dex */
public abstract class k implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f41550a;

    public static final class a extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f41551b = new a();

        private a() {
            super("must be a member function", null);
        }

        @Override // p224pc.f
        public boolean c(InterfaceC2951z interfaceC2951z) {
            n.g(interfaceC2951z, "functionDescriptor");
            return interfaceC2951z.Q() != null;
        }
    }

    public static final class b extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f41552b = new b();

        private b() {
            super("must be a member or an extension function", null);
        }

        @Override // p224pc.f
        public boolean c(InterfaceC2951z interfaceC2951z) {
            n.g(interfaceC2951z, "functionDescriptor");
            return (interfaceC2951z.Q() == null && interfaceC2951z.T() == null) ? false : true;
        }
    }

    public /* synthetic */ k(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Override // p224pc.f
    public String a(InterfaceC2951z interfaceC2951z) {
        return f.a.a(this, interfaceC2951z);
    }

    @Override // p224pc.f
    public String b() {
        return this.f41550a;
    }

    private k(String str) {
        this.f41550a = str;
    }
}
