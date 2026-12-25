package L1;

import java.util.Objects;
import p023b8.AbstractC1939w;

/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final L f8474i = new b().h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1939w f8475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Double f8476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Double f8477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f8478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f8479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f8480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f8481g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f8482h;

    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Double f8484b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Double f8485c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AbstractC1939w f8483a = AbstractC1939w.G(1, 5);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f8486d = true;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f8487e = true;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f8488f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f8489g = true;

        public L h() {
            return new L(this);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof L)) {
            return false;
        }
        L l10 = (L) obj;
        return this.f8475a.equals(l10.f8475a) && this.f8480f == l10.f8480f && Objects.equals(this.f8476b, l10.f8476b) && Objects.equals(this.f8477c, l10.f8477c) && this.f8478d == l10.f8478d && this.f8481g == l10.f8481g && this.f8482h == l10.f8482h;
    }

    public int hashCode() {
        return Objects.hash(this.f8475a, this.f8476b, this.f8477c, Boolean.valueOf(this.f8478d), Boolean.valueOf(this.f8480f), Boolean.valueOf(this.f8481g), Boolean.valueOf(this.f8482h));
    }

    private L(b bVar) {
        this.f8475a = bVar.f8483a;
        this.f8476b = bVar.f8484b;
        this.f8477c = bVar.f8485c;
        this.f8478d = bVar.f8486d;
        this.f8479e = !bVar.f8487e;
        this.f8480f = bVar.f8487e;
        this.f8481g = bVar.f8488f;
        this.f8482h = bVar.f8489g;
    }
}
