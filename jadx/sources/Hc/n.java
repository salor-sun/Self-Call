package Hc;

import Na.AbstractC1199u;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f7089a = a.f7091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f7090b = new a.C0097a();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f7091a = new a();

        /* JADX INFO: renamed from: Hc.n$a$a, reason: collision with other inner class name */
        private static final class C0097a implements n {
            @Override // Hc.n
            public List b(u uVar) {
                p026bb.n.g(uVar, "url");
                return AbstractC1199u.l();
            }

            @Override // Hc.n
            public void c(u uVar, List list) {
                p026bb.n.g(uVar, "url");
                p026bb.n.g(list, "cookies");
            }
        }

        private a() {
        }
    }

    List b(u uVar);

    void c(u uVar, List list);
}
