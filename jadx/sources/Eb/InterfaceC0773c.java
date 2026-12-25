package Eb;

import Na.AbstractC1199u;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: Eb.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0773c {

    /* JADX INFO: renamed from: Eb.c$a */
    public static final class a implements InterfaceC0773c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f4720a = new a();

        private a() {
        }

        @Override // Eb.InterfaceC0773c
        public Set a() {
            return Na.X.d();
        }

        @Override // Eb.InterfaceC0773c
        public Hb.n b(Qb.f fVar) {
            p026bb.n.g(fVar, "name");
            return null;
        }

        @Override // Eb.InterfaceC0773c
        public Set d() {
            return Na.X.d();
        }

        @Override // Eb.InterfaceC0773c
        public Set e() {
            return Na.X.d();
        }

        @Override // Eb.InterfaceC0773c
        public Hb.w f(Qb.f fVar) {
            p026bb.n.g(fVar, "name");
            return null;
        }

        @Override // Eb.InterfaceC0773c
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public List c(Qb.f fVar) {
            p026bb.n.g(fVar, "name");
            return AbstractC1199u.l();
        }
    }

    Set a();

    Hb.n b(Qb.f fVar);

    Collection c(Qb.f fVar);

    Set d();

    Set e();

    Hb.w f(Qb.f fVar);
}
