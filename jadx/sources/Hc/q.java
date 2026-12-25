package Hc;

import Na.AbstractC1193n;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f7100a = a.f7102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q f7101b = new a.C0098a();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f7102a = new a();

        /* JADX INFO: renamed from: Hc.q$a$a, reason: collision with other inner class name */
        private static final class C0098a implements q {
            @Override // Hc.q
            public List a(String str) throws UnknownHostException {
                p026bb.n.g(str, "hostname");
                try {
                    InetAddress[] allByName = InetAddress.getAllByName(str);
                    p026bb.n.f(allByName, "getAllByName(hostname)");
                    return AbstractC1193n.I0(allByName);
                } catch (NullPointerException e10) {
                    UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of " + str);
                    unknownHostException.initCause(e10);
                    throw unknownHostException;
                }
            }
        }

        private a() {
        }
    }

    List a(String str);
}
