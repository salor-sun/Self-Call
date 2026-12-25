package F1;

import G1.AbstractC0879a;
import G1.Y;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f5011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Layout.Alignment f5012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Layout.Alignment f5013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bitmap f5014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f5015e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5016f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5017g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f5018h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f5019i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f5020j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f5021k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f5022l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f5023m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f5024n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f5025o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f5026p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f5027q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f5028r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f5003s = new b().o("").a();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f5004t = Y.G0(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f5005u = Y.G0(17);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f5006v = Y.G0(1);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f5007w = Y.G0(2);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f5008x = Y.G0(3);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f5009y = Y.G0(18);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f5010z = Y.G0(4);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final String f4990A = Y.G0(5);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final String f4991B = Y.G0(6);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final String f4992C = Y.G0(7);

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final String f4993D = Y.G0(8);

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final String f4994E = Y.G0(9);

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final String f4995F = Y.G0(10);

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final String f4996G = Y.G0(11);

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final String f4997H = Y.G0(12);

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final String f4998I = Y.G0(13);

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final String f4999J = Y.G0(14);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final String f5000K = Y.G0(15);

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final String f5001L = Y.G0(16);

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final String f5002M = Y.G0(19);

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private CharSequence f5029a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Bitmap f5030b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Layout.Alignment f5031c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Layout.Alignment f5032d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f5033e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f5034f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f5035g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f5036h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f5037i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f5038j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private float f5039k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private float f5040l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private float f5041m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f5042n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f5043o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f5044p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private float f5045q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f5046r;

        public a a() {
            return new a(this.f5029a, this.f5031c, this.f5032d, this.f5030b, this.f5033e, this.f5034f, this.f5035g, this.f5036h, this.f5037i, this.f5038j, this.f5039k, this.f5040l, this.f5041m, this.f5042n, this.f5043o, this.f5044p, this.f5045q, this.f5046r);
        }

        public b b() {
            this.f5042n = false;
            return this;
        }

        public int c() {
            return this.f5035g;
        }

        public int d() {
            return this.f5037i;
        }

        public CharSequence e() {
            return this.f5029a;
        }

        public b f(Bitmap bitmap) {
            this.f5030b = bitmap;
            this.f5029a = null;
            return this;
        }

        public b g(float f10) {
            this.f5041m = f10;
            return this;
        }

        public b h(float f10, int i10) {
            this.f5033e = f10;
            this.f5034f = i10;
            return this;
        }

        public b i(int i10) {
            this.f5035g = i10;
            return this;
        }

        public b j(Layout.Alignment alignment) {
            this.f5032d = alignment;
            return this;
        }

        public b k(float f10) {
            this.f5036h = f10;
            return this;
        }

        public b l(int i10) {
            this.f5037i = i10;
            return this;
        }

        public b m(float f10) {
            this.f5045q = f10;
            return this;
        }

        public b n(float f10) {
            this.f5040l = f10;
            return this;
        }

        public b o(CharSequence charSequence) {
            this.f5029a = charSequence;
            this.f5030b = null;
            return this;
        }

        public b p(Layout.Alignment alignment) {
            this.f5031c = alignment;
            return this;
        }

        public b q(float f10, int i10) {
            this.f5039k = f10;
            this.f5038j = i10;
            return this;
        }

        public b r(int i10) {
            this.f5044p = i10;
            return this;
        }

        public b s(int i10) {
            this.f5043o = i10;
            this.f5042n = true;
            return this;
        }

        public b t(int i10) {
            this.f5046r = i10;
            return this;
        }

        public b() {
            this.f5029a = null;
            this.f5030b = null;
            this.f5031c = null;
            this.f5032d = null;
            this.f5033e = -3.4028235E38f;
            this.f5034f = Integer.MIN_VALUE;
            this.f5035g = Integer.MIN_VALUE;
            this.f5036h = -3.4028235E38f;
            this.f5037i = Integer.MIN_VALUE;
            this.f5038j = Integer.MIN_VALUE;
            this.f5039k = -3.4028235E38f;
            this.f5040l = -3.4028235E38f;
            this.f5041m = -3.4028235E38f;
            this.f5042n = false;
            this.f5043o = -16777216;
            this.f5044p = Integer.MIN_VALUE;
        }

        private b(a aVar) {
            this.f5029a = aVar.f5011a;
            this.f5030b = aVar.f5014d;
            this.f5031c = aVar.f5012b;
            this.f5032d = aVar.f5013c;
            this.f5033e = aVar.f5015e;
            this.f5034f = aVar.f5016f;
            this.f5035g = aVar.f5017g;
            this.f5036h = aVar.f5018h;
            this.f5037i = aVar.f5019i;
            this.f5038j = aVar.f5024n;
            this.f5039k = aVar.f5025o;
            this.f5040l = aVar.f5020j;
            this.f5041m = aVar.f5021k;
            this.f5042n = aVar.f5022l;
            this.f5043o = aVar.f5023m;
            this.f5044p = aVar.f5026p;
            this.f5045q = aVar.f5027q;
            this.f5046r = aVar.f5028r;
        }
    }

    public static a b(Bundle bundle) {
        b bVar = new b();
        CharSequence charSequence = bundle.getCharSequence(f5004t);
        if (charSequence != null) {
            bVar.o(charSequence);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f5005u);
            if (parcelableArrayList != null) {
                SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    f.c((Bundle) it.next(), spannableStringValueOf);
                }
                bVar.o(spannableStringValueOf);
            }
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(f5006v);
        if (alignment != null) {
            bVar.p(alignment);
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(f5007w);
        if (alignment2 != null) {
            bVar.j(alignment2);
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(f5008x);
        if (bitmap != null) {
            bVar.f(bitmap);
        } else {
            byte[] byteArray = bundle.getByteArray(f5009y);
            if (byteArray != null) {
                bVar.f(BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length));
            }
        }
        String str = f5010z;
        if (bundle.containsKey(str)) {
            String str2 = f4990A;
            if (bundle.containsKey(str2)) {
                bVar.h(bundle.getFloat(str), bundle.getInt(str2));
            }
        }
        String str3 = f4991B;
        if (bundle.containsKey(str3)) {
            bVar.i(bundle.getInt(str3));
        }
        String str4 = f4992C;
        if (bundle.containsKey(str4)) {
            bVar.k(bundle.getFloat(str4));
        }
        String str5 = f4993D;
        if (bundle.containsKey(str5)) {
            bVar.l(bundle.getInt(str5));
        }
        String str6 = f4995F;
        if (bundle.containsKey(str6)) {
            String str7 = f4994E;
            if (bundle.containsKey(str7)) {
                bVar.q(bundle.getFloat(str6), bundle.getInt(str7));
            }
        }
        String str8 = f4996G;
        if (bundle.containsKey(str8)) {
            bVar.n(bundle.getFloat(str8));
        }
        String str9 = f4997H;
        if (bundle.containsKey(str9)) {
            bVar.g(bundle.getFloat(str9));
        }
        String str10 = f4998I;
        if (bundle.containsKey(str10)) {
            bVar.s(bundle.getInt(str10));
        }
        if (!bundle.getBoolean(f4999J, false)) {
            bVar.b();
        }
        String str11 = f5000K;
        if (bundle.containsKey(str11)) {
            bVar.r(bundle.getInt(str11));
        }
        String str12 = f5001L;
        if (bundle.containsKey(str12)) {
            bVar.m(bundle.getFloat(str12));
        }
        String str13 = f5002M;
        if (bundle.containsKey(str13)) {
            bVar.t(bundle.getInt(str13));
        }
        return bVar.a();
    }

    private Bundle d() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.f5011a;
        if (charSequence != null) {
            bundle.putCharSequence(f5004t, charSequence);
            CharSequence charSequence2 = this.f5011a;
            if (charSequence2 instanceof Spanned) {
                ArrayList<? extends Parcelable> arrayListA = f.a((Spanned) charSequence2);
                if (!arrayListA.isEmpty()) {
                    bundle.putParcelableArrayList(f5005u, arrayListA);
                }
            }
        }
        bundle.putSerializable(f5006v, this.f5012b);
        bundle.putSerializable(f5007w, this.f5013c);
        bundle.putFloat(f5010z, this.f5015e);
        bundle.putInt(f4990A, this.f5016f);
        bundle.putInt(f4991B, this.f5017g);
        bundle.putFloat(f4992C, this.f5018h);
        bundle.putInt(f4993D, this.f5019i);
        bundle.putInt(f4994E, this.f5024n);
        bundle.putFloat(f4995F, this.f5025o);
        bundle.putFloat(f4996G, this.f5020j);
        bundle.putFloat(f4997H, this.f5021k);
        bundle.putBoolean(f4999J, this.f5022l);
        bundle.putInt(f4998I, this.f5023m);
        bundle.putInt(f5000K, this.f5026p);
        bundle.putFloat(f5001L, this.f5027q);
        bundle.putInt(f5002M, this.f5028r);
        return bundle;
    }

    public b a() {
        return new b();
    }

    public Bundle c() {
        Bundle bundleD = d();
        Bitmap bitmap = this.f5014d;
        if (bitmap != null) {
            bundleD.putParcelable(f5008x, bitmap);
        }
        return bundleD;
    }

    public Bundle e() {
        Bundle bundleD = d();
        if (this.f5014d != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            AbstractC0879a.g(this.f5014d.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
            bundleD.putByteArray(f5009y, byteArrayOutputStream.toByteArray());
        }
        return bundleD;
    }

    public boolean equals(Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (TextUtils.equals(this.f5011a, aVar.f5011a) && this.f5012b == aVar.f5012b && this.f5013c == aVar.f5013c && ((bitmap = this.f5014d) != null ? !((bitmap2 = aVar.f5014d) == null || !bitmap.sameAs(bitmap2)) : aVar.f5014d == null) && this.f5015e == aVar.f5015e && this.f5016f == aVar.f5016f && this.f5017g == aVar.f5017g && this.f5018h == aVar.f5018h && this.f5019i == aVar.f5019i && this.f5020j == aVar.f5020j && this.f5021k == aVar.f5021k && this.f5022l == aVar.f5022l && this.f5023m == aVar.f5023m && this.f5024n == aVar.f5024n && this.f5025o == aVar.f5025o && this.f5026p == aVar.f5026p && this.f5027q == aVar.f5027q && this.f5028r == aVar.f5028r) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.f5011a, this.f5012b, this.f5013c, this.f5014d, Float.valueOf(this.f5015e), Integer.valueOf(this.f5016f), Integer.valueOf(this.f5017g), Float.valueOf(this.f5018h), Integer.valueOf(this.f5019i), Float.valueOf(this.f5020j), Float.valueOf(this.f5021k), Boolean.valueOf(this.f5022l), Integer.valueOf(this.f5023m), Integer.valueOf(this.f5024n), Float.valueOf(this.f5025o), Integer.valueOf(this.f5026p), Float.valueOf(this.f5027q), Integer.valueOf(this.f5028r));
    }

    private a(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f10, int i10, int i11, float f11, int i12, int i13, float f12, float f13, float f14, boolean z10, int i14, int i15, float f15, int i16) {
        if (charSequence == null) {
            AbstractC0879a.e(bitmap);
        } else {
            AbstractC0879a.a(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f5011a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f5011a = charSequence.toString();
        } else {
            this.f5011a = null;
        }
        this.f5012b = alignment;
        this.f5013c = alignment2;
        this.f5014d = bitmap;
        this.f5015e = f10;
        this.f5016f = i10;
        this.f5017g = i11;
        this.f5018h = f11;
        this.f5019i = i12;
        this.f5020j = f13;
        this.f5021k = f14;
        this.f5022l = z10;
        this.f5023m = i14;
        this.f5024n = i13;
        this.f5025o = f12;
        this.f5026p = i15;
        this.f5027q = f15;
        this.f5028r = i16;
    }
}
