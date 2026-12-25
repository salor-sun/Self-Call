package S2;

import G1.AbstractC0879a;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
public final class v implements Parcelable {
    public static final Parcelable.Creator<v> CREATOR = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    final Bundle f16095A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private PlaybackState f16096B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f16097q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final long f16098r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final long f16099s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final float f16100t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final long f16101u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final int f16102v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final CharSequence f16103w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final long f16104x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    List f16105y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final long f16106z;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public v createFromParcel(Parcel parcel) {
            return new v(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public v[] newArray(int i10) {
            return new v[i10];
        }
    }

    private static class b {
        static Bundle a(PlaybackState playbackState) {
            return playbackState.getExtras();
        }

        static void b(PlaybackState.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }
    }

    v(int i10, long j10, long j11, float f10, long j12, int i11, CharSequence charSequence, long j13, List list, long j14, Bundle bundle) {
        this.f16097q = i10;
        this.f16098r = j10;
        this.f16099s = j11;
        this.f16100t = f10;
        this.f16101u = j12;
        this.f16102v = i11;
        this.f16103w = charSequence;
        this.f16104x = j13;
        this.f16105y = list == null ? AbstractC1937u.F() : new ArrayList(list);
        this.f16106z = j14;
        this.f16095A = bundle;
    }

    public static v a(PlaybackState playbackState) {
        ArrayList arrayList = null;
        if (playbackState == null) {
            return null;
        }
        List<PlaybackState.CustomAction> customActions = playbackState.getCustomActions();
        if (customActions != null) {
            arrayList = new ArrayList(customActions.size());
            for (PlaybackState.CustomAction customAction : customActions) {
                if (customAction != null) {
                    arrayList.add(d.a(customAction));
                }
            }
        }
        Bundle bundleA = b.a(playbackState);
        n.a(bundleA);
        v vVar = new v(playbackState.getState(), playbackState.getPosition(), playbackState.getBufferedPosition(), playbackState.getPlaybackSpeed(), playbackState.getActions(), 0, playbackState.getErrorMessage(), playbackState.getLastPositionUpdateTime(), arrayList, playbackState.getActiveQueueItemId(), bundleA);
        vVar.f16096B = playbackState;
        return vVar;
    }

    public long b() {
        return this.f16101u;
    }

    public long c() {
        return this.f16106z;
    }

    public long d() {
        return this.f16099s;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long e(Long l10) {
        return Math.max(0L, this.f16098r + ((long) (this.f16100t * (l10 != null ? l10.longValue() : SystemClock.elapsedRealtime() - this.f16104x))));
    }

    public List f() {
        return this.f16105y;
    }

    public int g() {
        return this.f16102v;
    }

    public CharSequence h() {
        return this.f16103w;
    }

    public Bundle i() {
        return this.f16095A;
    }

    public long j() {
        return this.f16104x;
    }

    public float k() {
        return this.f16100t;
    }

    public PlaybackState l() {
        if (this.f16096B == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(this.f16097q, this.f16098r, this.f16100t, this.f16104x);
            builder.setBufferedPosition(this.f16099s);
            builder.setActions(this.f16101u);
            builder.setErrorMessage(this.f16103w);
            Iterator it = this.f16105y.iterator();
            while (it.hasNext()) {
                PlaybackState.CustomAction customAction = (PlaybackState.CustomAction) ((d) it.next()).c();
                if (customAction != null) {
                    builder.addCustomAction(customAction);
                }
            }
            builder.setActiveQueueItemId(this.f16106z);
            b.b(builder, this.f16095A);
            this.f16096B = builder.build();
        }
        return this.f16096B;
    }

    public long m() {
        return this.f16098r;
    }

    public int s() {
        return this.f16097q;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f16097q + ", position=" + this.f16098r + ", buffered position=" + this.f16099s + ", speed=" + this.f16100t + ", updated=" + this.f16104x + ", actions=" + this.f16101u + ", error code=" + this.f16102v + ", error message=" + this.f16103w + ", custom actions=" + this.f16105y + ", active item id=" + this.f16106z + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f16097q);
        parcel.writeLong(this.f16098r);
        parcel.writeFloat(this.f16100t);
        parcel.writeLong(this.f16104x);
        parcel.writeLong(this.f16099s);
        parcel.writeLong(this.f16101u);
        TextUtils.writeToParcel(this.f16103w, parcel, i10);
        parcel.writeTypedList(this.f16105y);
        parcel.writeLong(this.f16106z);
        parcel.writeBundle(this.f16095A);
        parcel.writeInt(this.f16102v);
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f16107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f16108b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f16109c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f16110d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f16111e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f16112f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f16113g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private CharSequence f16114h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f16115i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f16116j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Bundle f16117k;

        public c() {
            this.f16107a = new ArrayList();
            this.f16116j = -1L;
        }

        public c a(d dVar) {
            this.f16107a.add(dVar);
            return this;
        }

        public v b() {
            return new v(this.f16108b, this.f16109c, this.f16110d, this.f16111e, this.f16112f, this.f16113g, this.f16114h, this.f16115i, this.f16107a, this.f16116j, this.f16117k);
        }

        public c c(long j10) {
            this.f16112f = j10;
            return this;
        }

        public c d(long j10) {
            this.f16116j = j10;
            return this;
        }

        public c e(long j10) {
            this.f16110d = j10;
            return this;
        }

        public c f(int i10, CharSequence charSequence) {
            this.f16113g = i10;
            this.f16114h = charSequence;
            return this;
        }

        public c g(Bundle bundle) {
            this.f16117k = bundle;
            return this;
        }

        public c h(int i10, long j10, float f10, long j11) {
            this.f16108b = i10;
            this.f16109c = j10;
            this.f16115i = j11;
            this.f16111e = f10;
            return this;
        }

        public c(v vVar) {
            ArrayList arrayList = new ArrayList();
            this.f16107a = arrayList;
            this.f16116j = -1L;
            this.f16108b = vVar.f16097q;
            this.f16109c = vVar.f16098r;
            this.f16111e = vVar.f16100t;
            this.f16115i = vVar.f16104x;
            this.f16110d = vVar.f16099s;
            this.f16112f = vVar.f16101u;
            this.f16113g = vVar.f16102v;
            this.f16114h = vVar.f16103w;
            List list = vVar.f16105y;
            if (list != null) {
                arrayList.addAll(list);
            }
            this.f16116j = vVar.f16106z;
            this.f16117k = vVar.f16095A;
        }
    }

    public static final class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final String f16118q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final CharSequence f16119r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final int f16120s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final Bundle f16121t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private PlaybackState.CustomAction f16122u;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public d[] newArray(int i10) {
                return new d[i10];
            }
        }

        public static final class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f16123a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final CharSequence f16124b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final int f16125c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private Bundle f16126d;

            public b(String str, CharSequence charSequence, int i10) {
                if (TextUtils.isEmpty(str)) {
                    throw new IllegalArgumentException("You must specify an action to build a CustomAction");
                }
                if (TextUtils.isEmpty(charSequence)) {
                    throw new IllegalArgumentException("You must specify a name to build a CustomAction");
                }
                if (i10 == 0) {
                    throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                }
                this.f16123a = str;
                this.f16124b = charSequence;
                this.f16125c = i10;
            }

            public d a() {
                return new d(this.f16123a, this.f16124b, this.f16125c, this.f16126d);
            }

            public b b(Bundle bundle) {
                this.f16126d = bundle;
                return this;
            }
        }

        d(String str, CharSequence charSequence, int i10, Bundle bundle) {
            this.f16118q = str;
            this.f16119r = charSequence;
            this.f16120s = i10;
            this.f16121t = bundle;
        }

        public static d a(Object obj) {
            PlaybackState.CustomAction customAction = (PlaybackState.CustomAction) obj;
            Bundle extras = customAction.getExtras();
            n.a(extras);
            d dVar = new d(customAction.getAction(), customAction.getName(), customAction.getIcon(), extras);
            dVar.f16122u = customAction;
            return dVar;
        }

        public String b() {
            return this.f16118q;
        }

        public Object c() {
            PlaybackState.CustomAction customAction = this.f16122u;
            if (customAction != null) {
                return customAction;
            }
            PlaybackState.CustomAction.Builder builder = new PlaybackState.CustomAction.Builder(this.f16118q, this.f16119r, this.f16120s);
            builder.setExtras(this.f16121t);
            return builder.build();
        }

        public Bundle d() {
            return this.f16121t;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public int e() {
            return this.f16120s;
        }

        public CharSequence f() {
            return this.f16119r;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f16119r) + ", mIcon=" + this.f16120s + ", mExtras=" + this.f16121t;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f16118q);
            TextUtils.writeToParcel(this.f16119r, parcel, i10);
            parcel.writeInt(this.f16120s);
            parcel.writeBundle(this.f16121t);
        }

        d(Parcel parcel) {
            this.f16118q = (String) AbstractC0879a.e(parcel.readString());
            this.f16119r = (CharSequence) AbstractC0879a.e((CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel));
            this.f16120s = parcel.readInt();
            this.f16121t = parcel.readBundle(n.class.getClassLoader());
        }
    }

    v(Parcel parcel) {
        this.f16097q = parcel.readInt();
        this.f16098r = parcel.readLong();
        this.f16100t = parcel.readFloat();
        this.f16104x = parcel.readLong();
        this.f16099s = parcel.readLong();
        this.f16101u = parcel.readLong();
        this.f16103w = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        List listCreateTypedArrayList = parcel.createTypedArrayList(d.CREATOR);
        this.f16105y = listCreateTypedArrayList == null ? AbstractC1937u.F() : listCreateTypedArrayList;
        this.f16106z = parcel.readLong();
        this.f16095A = parcel.readBundle(n.class.getClassLoader());
        this.f16102v = parcel.readInt();
    }
}
