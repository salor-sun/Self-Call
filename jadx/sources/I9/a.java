package I9;

import L9.s;

/* JADX INFO: loaded from: classes2.dex */
public interface a {

    /* JADX INFO: renamed from: I9.a$a, reason: collision with other inner class name */
    class C0110a implements p024b9.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s f7601a;

        C0110a(s sVar) {
            this.f7601a = sVar;
        }

        @Override // p024b9.d
        public void reject(String str, String str2, Throwable th) {
            this.f7601a.reject(str, str2, th);
        }

        @Override // p024b9.d
        public void resolve(Object obj) {
            this.f7601a.resolve(obj);
        }
    }

    class b implements p024b9.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s f7602a;

        b(s sVar) {
            this.f7602a = sVar;
        }

        @Override // p024b9.d
        public void reject(String str, String str2, Throwable th) {
            this.f7602a.reject(str, str2, th);
        }

        @Override // p024b9.d
        public void resolve(Object obj) {
            this.f7602a.resolve(obj);
        }
    }

    static void g(a aVar, p024b9.d dVar, String... strArr) {
        if (aVar == null) {
            dVar.reject("E_NO_PERMISSIONS", "Permissions module is null. Are you sure all the installed Expo modules are properly linked?");
        } else {
            aVar.h(dVar, strArr);
        }
    }

    static void i(a aVar, s sVar, String... strArr) {
        k(aVar, new b(sVar), strArr);
    }

    static void j(a aVar, s sVar, String... strArr) {
        g(aVar, new C0110a(sVar), strArr);
    }

    static void k(a aVar, p024b9.d dVar, String... strArr) {
        if (aVar == null) {
            dVar.reject("E_NO_PERMISSIONS", "Permissions module is null. Are you sure all the installed Expo modules are properly linked?");
        } else {
            aVar.b(dVar, strArr);
        }
    }

    boolean a(String... strArr);

    void b(p024b9.d dVar, String... strArr);

    boolean f(String str);

    void h(p024b9.d dVar, String... strArr);
}
