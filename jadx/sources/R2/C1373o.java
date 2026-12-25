package R2;

import G1.AbstractC0879a;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Bundle;

/* JADX INFO: renamed from: R2.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1373o implements W2 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f15189g = L6.f14541a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f15190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f15191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f15192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f15193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final NotificationManager f15194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f15195f;

    /* JADX INFO: renamed from: R2.o$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f15196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c f15197b = new c() { // from class: R2.p
        };

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f15198c = "default_channel_id";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f15199d = C1373o.f15189g;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f15200e;

        public b(Context context) {
            this.f15196a = context;
        }

        public C1373o e() {
            AbstractC0879a.g(!this.f15200e);
            C1373o c1373o = new C1373o(this);
            this.f15200e = true;
            return c1373o;
        }
    }

    /* JADX INFO: renamed from: R2.o$c */
    public interface c {
    }

    @Override // R2.W2
    public final boolean a(C1281c3 c1281c3, String str, Bundle bundle) {
        return false;
    }

    public C1373o(Context context, c cVar, String str, int i10) {
        this.f15190a = context;
        this.f15191b = cVar;
        this.f15192c = str;
        this.f15193d = i10;
        this.f15194e = (NotificationManager) AbstractC0879a.i((NotificationManager) context.getSystemService("notification"));
        this.f15195f = K6.f14530w0;
    }

    private C1373o(b bVar) {
        this(bVar.f15196a, bVar.f15197b, bVar.f15198c, bVar.f15199d);
    }
}
