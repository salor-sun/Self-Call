package S2;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Parcelable {
    public static final Parcelable.Creator<l> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f16022q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final CharSequence f16023r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final CharSequence f16024s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final CharSequence f16025t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Bitmap f16026u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Uri f16027v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Bundle f16028w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Uri f16029x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private MediaDescription f16030y;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public l createFromParcel(Parcel parcel) {
            return l.a((MediaDescription) MediaDescription.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public l[] newArray(int i10) {
            return new l[i10];
        }
    }

    private static class b {
        static Uri a(MediaDescription mediaDescription) {
            return mediaDescription.getMediaUri();
        }

        static void b(MediaDescription.Builder builder, Uri uri) {
            builder.setMediaUri(uri);
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f16031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private CharSequence f16032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f16033c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f16034d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Bitmap f16035e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Uri f16036f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bundle f16037g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Uri f16038h;

        public l a() {
            return new l(this.f16031a, this.f16032b, this.f16033c, this.f16034d, this.f16035e, this.f16036f, this.f16037g, this.f16038h);
        }

        public c b(CharSequence charSequence) {
            this.f16034d = charSequence;
            return this;
        }

        public c c(Bundle bundle) {
            this.f16037g = bundle;
            return this;
        }

        public c d(Bitmap bitmap) {
            this.f16035e = bitmap;
            return this;
        }

        public c e(Uri uri) {
            this.f16036f = uri;
            return this;
        }

        public c f(String str) {
            this.f16031a = str;
            return this;
        }

        public c g(Uri uri) {
            this.f16038h = uri;
            return this;
        }

        public c h(CharSequence charSequence) {
            this.f16033c = charSequence;
            return this;
        }

        public c i(CharSequence charSequence) {
            this.f16032b = charSequence;
            return this;
        }
    }

    l(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f16022q = str;
        this.f16023r = charSequence;
        this.f16024s = charSequence2;
        this.f16025t = charSequence3;
        this.f16026u = bitmap;
        this.f16027v = uri;
        this.f16028w = bundle;
        this.f16029x = uri2;
    }

    public static l a(MediaDescription mediaDescription) {
        c cVar = new c();
        cVar.f(mediaDescription.getMediaId());
        cVar.i(mediaDescription.getTitle());
        cVar.h(mediaDescription.getSubtitle());
        cVar.b(mediaDescription.getDescription());
        cVar.d(mediaDescription.getIconBitmap());
        cVar.e(mediaDescription.getIconUri());
        Bundle bundleY = n.y(mediaDescription.getExtras());
        if (bundleY != null) {
            bundleY = new Bundle(bundleY);
        }
        Uri uri = null;
        if (bundleY != null) {
            Uri uri2 = (Uri) bundleY.getParcelable("android.support.v4.media.description.MEDIA_URI");
            if (uri2 != null) {
                if (bundleY.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && bundleY.size() == 2) {
                    bundleY = null;
                } else {
                    bundleY.remove("android.support.v4.media.description.MEDIA_URI");
                    bundleY.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                }
            }
            uri = uri2;
        }
        cVar.c(bundleY);
        if (uri != null) {
            cVar.g(uri);
        } else {
            cVar.g(b.a(mediaDescription));
        }
        l lVarA = cVar.a();
        lVarA.f16030y = mediaDescription;
        return lVarA;
    }

    public CharSequence b() {
        return this.f16025t;
    }

    public Bundle c() {
        return this.f16028w;
    }

    public Bitmap d() {
        return this.f16026u;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Uri e() {
        return this.f16027v;
    }

    public MediaDescription f() {
        MediaDescription mediaDescription = this.f16030y;
        if (mediaDescription != null) {
            return mediaDescription;
        }
        MediaDescription.Builder builder = new MediaDescription.Builder();
        builder.setMediaId(this.f16022q);
        builder.setTitle(this.f16023r);
        builder.setSubtitle(this.f16024s);
        builder.setDescription(this.f16025t);
        builder.setIconBitmap(this.f16026u);
        builder.setIconUri(this.f16027v);
        builder.setExtras(this.f16028w);
        b.b(builder, this.f16029x);
        MediaDescription mediaDescriptionBuild = builder.build();
        this.f16030y = mediaDescriptionBuild;
        return mediaDescriptionBuild;
    }

    public String g() {
        return this.f16022q;
    }

    public Uri h() {
        return this.f16029x;
    }

    public CharSequence i() {
        return this.f16024s;
    }

    public CharSequence j() {
        return this.f16023r;
    }

    public String toString() {
        return ((Object) this.f16023r) + ", " + ((Object) this.f16024s) + ", " + ((Object) this.f16025t);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        f().writeToParcel(parcel, i10);
    }
}
