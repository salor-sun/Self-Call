package p071f;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Parcelable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final IntentSender f35148q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Intent f35149r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f35150s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f35151t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final c f35147u = new c(null);
    public static final Parcelable.Creator<g> CREATOR = new b();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final IntentSender f35152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Intent f35153b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f35154c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f35155d;

        public a(IntentSender intentSender) {
            n.g(intentSender, "intentSender");
            this.f35152a = intentSender;
        }

        public final g a() {
            return new g(this.f35152a, this.f35153b, this.f35154c, this.f35155d);
        }

        public final a b(Intent intent) {
            this.f35153b = intent;
            return this;
        }

        public final a c(int i10, int i11) {
            this.f35155d = i10;
            this.f35154c = i11;
            return this;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public a(PendingIntent pendingIntent) {
            n.g(pendingIntent, "pendingIntent");
            IntentSender intentSender = pendingIntent.getIntentSender();
            n.f(intentSender, "pendingIntent.intentSender");
            this(intentSender);
        }
    }

    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public g createFromParcel(Parcel parcel) {
            n.g(parcel, "inParcel");
            return new g(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g[] newArray(int i10) {
            return new g[i10];
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public g(IntentSender intentSender, Intent intent, int i10, int i11) {
        n.g(intentSender, "intentSender");
        this.f35148q = intentSender;
        this.f35149r = intent;
        this.f35150s = i10;
        this.f35151t = i11;
    }

    public final Intent a() {
        return this.f35149r;
    }

    public final int b() {
        return this.f35150s;
    }

    public final int c() {
        return this.f35151t;
    }

    public final IntentSender d() {
        return this.f35148q;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        n.g(parcel, "dest");
        parcel.writeParcelable(this.f35148q, i10);
        parcel.writeParcelable(this.f35149r, i10);
        parcel.writeInt(this.f35150s);
        parcel.writeInt(this.f35151t);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public g(Parcel parcel) {
        n.g(parcel, "parcel");
        Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
        n.d(parcelable);
        this((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
    }
}
