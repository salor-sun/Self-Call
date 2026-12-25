package p075f3;

import Wc.InterfaceC1575j;
import p026bb.n;

/* JADX INFO: renamed from: f3.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2411s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f35469a = a.f35473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final InterfaceC2411s f35470b = new InterfaceC2411s() { // from class: f3.p
        @Override // p075f3.InterfaceC2411s
        public final boolean b(String str, InterfaceC1575j interfaceC1575j) {
            return InterfaceC2411s.e(str, interfaceC1575j);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final InterfaceC2411s f35471c = new InterfaceC2411s() { // from class: f3.q
        @Override // p075f3.InterfaceC2411s
        public final boolean b(String str, InterfaceC1575j interfaceC1575j) {
            return InterfaceC2411s.a(str, interfaceC1575j);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final InterfaceC2411s f35472d = new InterfaceC2411s() { // from class: f3.r
        @Override // p075f3.InterfaceC2411s
        public final boolean b(String str, InterfaceC1575j interfaceC1575j) {
            return InterfaceC2411s.f(str, interfaceC1575j);
        }
    };

    /* JADX INFO: renamed from: f3.s$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f35473a = new a();

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static boolean a(String str, InterfaceC1575j interfaceC1575j) {
        if (str != null) {
            return n.c(str, "image/jpeg") || n.c(str, "image/webp") || n.c(str, "image/heic") || n.c(str, "image/heif");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static boolean e(String str, InterfaceC1575j interfaceC1575j) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static boolean f(String str, InterfaceC1575j interfaceC1575j) {
        return true;
    }

    boolean b(String str, InterfaceC1575j interfaceC1575j);
}
