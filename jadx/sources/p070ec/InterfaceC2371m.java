package p070ec;

import Lb.j;
import Nb.h;
import kotlin.Pair;
import p026bb.n;
import p251rb.InterfaceC2951z;

/* JADX INFO: renamed from: ec.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC2371m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f34740a = a.f34741a;

    /* JADX INFO: renamed from: ec.m$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f34741a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final InterfaceC2371m f34742b = new C0457a();

        /* JADX INFO: renamed from: ec.m$a$a, reason: collision with other inner class name */
        public static final class C0457a implements InterfaceC2371m {
            C0457a() {
            }

            @Override // p070ec.InterfaceC2371m
            public Pair a(j jVar, InterfaceC2951z interfaceC2951z, h hVar, X x10) {
                n.g(jVar, "proto");
                n.g(interfaceC2951z, "ownerFunction");
                n.g(hVar, "typeTable");
                n.g(x10, "typeDeserializer");
                return null;
            }
        }

        private a() {
        }

        public final InterfaceC2371m a() {
            return f34742b;
        }
    }

    Pair a(j jVar, InterfaceC2951z interfaceC2951z, h hVar, X x10);
}
