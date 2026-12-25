package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f22840d = {0, 4, 8};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static SparseIntArray f22841e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap f22842a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f22843b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap f22844c = new HashMap();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f22845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f22846b = new d();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c f22847c = new c();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b f22848d = new b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final C0317e f22849e = new C0317e();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public HashMap f22850f = new HashMap();

        /* JADX INFO: Access modifiers changed from: private */
        public void d(int i10, ConstraintLayout.b bVar) {
            this.f22845a = i10;
            b bVar2 = this.f22848d;
            bVar2.f22892h = bVar.f22754d;
            bVar2.f22894i = bVar.f22756e;
            bVar2.f22896j = bVar.f22758f;
            bVar2.f22898k = bVar.f22760g;
            bVar2.f22899l = bVar.f22762h;
            bVar2.f22900m = bVar.f22764i;
            bVar2.f22901n = bVar.f22766j;
            bVar2.f22902o = bVar.f22768k;
            bVar2.f22903p = bVar.f22770l;
            bVar2.f22904q = bVar.f22778p;
            bVar2.f22905r = bVar.f22779q;
            bVar2.f22906s = bVar.f22780r;
            bVar2.f22907t = bVar.f22781s;
            bVar2.f22908u = bVar.f22788z;
            bVar2.f22909v = bVar.f22722A;
            bVar2.f22910w = bVar.f22723B;
            bVar2.f22911x = bVar.f22772m;
            bVar2.f22912y = bVar.f22774n;
            bVar2.f22913z = bVar.f22776o;
            bVar2.f22852A = bVar.f22738Q;
            bVar2.f22853B = bVar.f22739R;
            bVar2.f22854C = bVar.f22740S;
            bVar2.f22890g = bVar.f22752c;
            bVar2.f22886e = bVar.f22748a;
            bVar2.f22888f = bVar.f22750b;
            bVar2.f22882c = ((ViewGroup.MarginLayoutParams) bVar).width;
            bVar2.f22884d = ((ViewGroup.MarginLayoutParams) bVar).height;
            bVar2.f22855D = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            bVar2.f22856E = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
            bVar2.f22857F = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            bVar2.f22858G = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            bVar2.f22867P = bVar.f22727F;
            bVar2.f22868Q = bVar.f22726E;
            bVar2.f22870S = bVar.f22729H;
            bVar2.f22869R = bVar.f22728G;
            bVar2.f22893h0 = bVar.f22741T;
            bVar2.f22895i0 = bVar.f22742U;
            bVar2.f22871T = bVar.f22730I;
            bVar2.f22872U = bVar.f22731J;
            bVar2.f22873V = bVar.f22734M;
            bVar2.f22874W = bVar.f22735N;
            bVar2.f22875X = bVar.f22732K;
            bVar2.f22876Y = bVar.f22733L;
            bVar2.f22877Z = bVar.f22736O;
            bVar2.f22879a0 = bVar.f22737P;
            bVar2.f22891g0 = bVar.f22743V;
            bVar2.f22862K = bVar.f22783u;
            bVar2.f22864M = bVar.f22785w;
            bVar2.f22861J = bVar.f22782t;
            bVar2.f22863L = bVar.f22784v;
            bVar2.f22866O = bVar.f22786x;
            bVar2.f22865N = bVar.f22787y;
            bVar2.f22859H = bVar.getMarginEnd();
            this.f22848d.f22860I = bVar.getMarginStart();
        }

        public void b(ConstraintLayout.b bVar) {
            b bVar2 = this.f22848d;
            bVar.f22754d = bVar2.f22892h;
            bVar.f22756e = bVar2.f22894i;
            bVar.f22758f = bVar2.f22896j;
            bVar.f22760g = bVar2.f22898k;
            bVar.f22762h = bVar2.f22899l;
            bVar.f22764i = bVar2.f22900m;
            bVar.f22766j = bVar2.f22901n;
            bVar.f22768k = bVar2.f22902o;
            bVar.f22770l = bVar2.f22903p;
            bVar.f22778p = bVar2.f22904q;
            bVar.f22779q = bVar2.f22905r;
            bVar.f22780r = bVar2.f22906s;
            bVar.f22781s = bVar2.f22907t;
            ((ViewGroup.MarginLayoutParams) bVar).leftMargin = bVar2.f22855D;
            ((ViewGroup.MarginLayoutParams) bVar).rightMargin = bVar2.f22856E;
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = bVar2.f22857F;
            ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = bVar2.f22858G;
            bVar.f22786x = bVar2.f22866O;
            bVar.f22787y = bVar2.f22865N;
            bVar.f22783u = bVar2.f22862K;
            bVar.f22785w = bVar2.f22864M;
            bVar.f22788z = bVar2.f22908u;
            bVar.f22722A = bVar2.f22909v;
            bVar.f22772m = bVar2.f22911x;
            bVar.f22774n = bVar2.f22912y;
            bVar.f22776o = bVar2.f22913z;
            bVar.f22723B = bVar2.f22910w;
            bVar.f22738Q = bVar2.f22852A;
            bVar.f22739R = bVar2.f22853B;
            bVar.f22727F = bVar2.f22867P;
            bVar.f22726E = bVar2.f22868Q;
            bVar.f22729H = bVar2.f22870S;
            bVar.f22728G = bVar2.f22869R;
            bVar.f22741T = bVar2.f22893h0;
            bVar.f22742U = bVar2.f22895i0;
            bVar.f22730I = bVar2.f22871T;
            bVar.f22731J = bVar2.f22872U;
            bVar.f22734M = bVar2.f22873V;
            bVar.f22735N = bVar2.f22874W;
            bVar.f22732K = bVar2.f22875X;
            bVar.f22733L = bVar2.f22876Y;
            bVar.f22736O = bVar2.f22877Z;
            bVar.f22737P = bVar2.f22879a0;
            bVar.f22740S = bVar2.f22854C;
            bVar.f22752c = bVar2.f22890g;
            bVar.f22748a = bVar2.f22886e;
            bVar.f22750b = bVar2.f22888f;
            ((ViewGroup.MarginLayoutParams) bVar).width = bVar2.f22882c;
            ((ViewGroup.MarginLayoutParams) bVar).height = bVar2.f22884d;
            String str = bVar2.f22891g0;
            if (str != null) {
                bVar.f22743V = str;
            }
            bVar.setMarginStart(bVar2.f22860I);
            bVar.setMarginEnd(this.f22848d.f22859H);
            bVar.a();
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a();
            aVar.f22848d.a(this.f22848d);
            aVar.f22847c.a(this.f22847c);
            aVar.f22846b.a(this.f22846b);
            aVar.f22849e.a(this.f22849e);
            aVar.f22845a = this.f22845a;
            return aVar;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private static SparseIntArray f22851k0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f22882c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f22884d;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public int[] f22887e0;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public String f22889f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public String f22891g0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f22878a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f22880b = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f22886e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f22888f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f22890g = -1.0f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f22892h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f22894i = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f22896j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f22898k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f22899l = -1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f22900m = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f22901n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f22902o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f22903p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f22904q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f22905r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f22906s = -1;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f22907t = -1;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public float f22908u = 0.5f;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public float f22909v = 0.5f;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public String f22910w = null;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f22911x = -1;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f22912y = 0;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f22913z = 0.0f;

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public int f22852A = -1;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public int f22853B = -1;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public int f22854C = -1;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public int f22855D = -1;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public int f22856E = -1;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public int f22857F = -1;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public int f22858G = -1;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public int f22859H = -1;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public int f22860I = -1;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public int f22861J = -1;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public int f22862K = -1;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public int f22863L = -1;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public int f22864M = -1;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public int f22865N = -1;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public int f22866O = -1;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public float f22867P = -1.0f;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public float f22868Q = -1.0f;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public int f22869R = 0;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        public int f22870S = 0;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public int f22871T = 0;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public int f22872U = 0;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public int f22873V = -1;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public int f22874W = -1;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public int f22875X = -1;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public int f22876Y = -1;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public float f22877Z = 1.0f;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public float f22879a0 = 1.0f;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public int f22881b0 = -1;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public int f22883c0 = 0;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f22885d0 = -1;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public boolean f22893h0 = false;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public boolean f22895i0 = false;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public boolean f22897j0 = true;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f22851k0 = sparseIntArray;
            sparseIntArray.append(i.f23047R3, 24);
            f22851k0.append(i.f23053S3, 25);
            f22851k0.append(i.f23065U3, 28);
            f22851k0.append(i.f23071V3, 29);
            f22851k0.append(i.f23102a4, 35);
            f22851k0.append(i.f23095Z3, 34);
            f22851k0.append(i.f22957C3, 4);
            f22851k0.append(i.f22951B3, 3);
            f22851k0.append(i.f23273z3, 1);
            f22851k0.append(i.f23137f4, 6);
            f22851k0.append(i.f23144g4, 7);
            f22851k0.append(i.f22999J3, 17);
            f22851k0.append(i.f23005K3, 18);
            f22851k0.append(i.f23011L3, 19);
            f22851k0.append(i.f23171k3, 26);
            f22851k0.append(i.f23077W3, 31);
            f22851k0.append(i.f23083X3, 32);
            f22851k0.append(i.f22993I3, 10);
            f22851k0.append(i.f22987H3, 9);
            f22851k0.append(i.f23165j4, 13);
            f22851k0.append(i.f23186m4, 16);
            f22851k0.append(i.f23172k4, 14);
            f22851k0.append(i.f23151h4, 11);
            f22851k0.append(i.f23179l4, 15);
            f22851k0.append(i.f23158i4, 12);
            f22851k0.append(i.f23123d4, 38);
            f22851k0.append(i.f23035P3, 37);
            f22851k0.append(i.f23029O3, 39);
            f22851k0.append(i.f23116c4, 40);
            f22851k0.append(i.f23023N3, 20);
            f22851k0.append(i.f23109b4, 36);
            f22851k0.append(i.f22981G3, 5);
            f22851k0.append(i.f23041Q3, 76);
            f22851k0.append(i.f23089Y3, 76);
            f22851k0.append(i.f23059T3, 76);
            f22851k0.append(i.f22945A3, 76);
            f22851k0.append(i.f23267y3, 76);
            f22851k0.append(i.f23192n3, 23);
            f22851k0.append(i.f23206p3, 27);
            f22851k0.append(i.f23220r3, 30);
            f22851k0.append(i.f23227s3, 8);
            f22851k0.append(i.f23199o3, 33);
            f22851k0.append(i.f23213q3, 2);
            f22851k0.append(i.f23178l3, 22);
            f22851k0.append(i.f23185m3, 21);
            f22851k0.append(i.f22963D3, 61);
            f22851k0.append(i.f22975F3, 62);
            f22851k0.append(i.f22969E3, 63);
            f22851k0.append(i.f23130e4, 69);
            f22851k0.append(i.f23017M3, 70);
            f22851k0.append(i.f23255w3, 71);
            f22851k0.append(i.f23241u3, 72);
            f22851k0.append(i.f23248v3, 73);
            f22851k0.append(i.f23261x3, 74);
            f22851k0.append(i.f23234t3, 75);
        }

        public void a(b bVar) {
            this.f22878a = bVar.f22878a;
            this.f22882c = bVar.f22882c;
            this.f22880b = bVar.f22880b;
            this.f22884d = bVar.f22884d;
            this.f22886e = bVar.f22886e;
            this.f22888f = bVar.f22888f;
            this.f22890g = bVar.f22890g;
            this.f22892h = bVar.f22892h;
            this.f22894i = bVar.f22894i;
            this.f22896j = bVar.f22896j;
            this.f22898k = bVar.f22898k;
            this.f22899l = bVar.f22899l;
            this.f22900m = bVar.f22900m;
            this.f22901n = bVar.f22901n;
            this.f22902o = bVar.f22902o;
            this.f22903p = bVar.f22903p;
            this.f22904q = bVar.f22904q;
            this.f22905r = bVar.f22905r;
            this.f22906s = bVar.f22906s;
            this.f22907t = bVar.f22907t;
            this.f22908u = bVar.f22908u;
            this.f22909v = bVar.f22909v;
            this.f22910w = bVar.f22910w;
            this.f22911x = bVar.f22911x;
            this.f22912y = bVar.f22912y;
            this.f22913z = bVar.f22913z;
            this.f22852A = bVar.f22852A;
            this.f22853B = bVar.f22853B;
            this.f22854C = bVar.f22854C;
            this.f22855D = bVar.f22855D;
            this.f22856E = bVar.f22856E;
            this.f22857F = bVar.f22857F;
            this.f22858G = bVar.f22858G;
            this.f22859H = bVar.f22859H;
            this.f22860I = bVar.f22860I;
            this.f22861J = bVar.f22861J;
            this.f22862K = bVar.f22862K;
            this.f22863L = bVar.f22863L;
            this.f22864M = bVar.f22864M;
            this.f22865N = bVar.f22865N;
            this.f22866O = bVar.f22866O;
            this.f22867P = bVar.f22867P;
            this.f22868Q = bVar.f22868Q;
            this.f22869R = bVar.f22869R;
            this.f22870S = bVar.f22870S;
            this.f22871T = bVar.f22871T;
            this.f22872U = bVar.f22872U;
            this.f22873V = bVar.f22873V;
            this.f22874W = bVar.f22874W;
            this.f22875X = bVar.f22875X;
            this.f22876Y = bVar.f22876Y;
            this.f22877Z = bVar.f22877Z;
            this.f22879a0 = bVar.f22879a0;
            this.f22881b0 = bVar.f22881b0;
            this.f22883c0 = bVar.f22883c0;
            this.f22885d0 = bVar.f22885d0;
            this.f22891g0 = bVar.f22891g0;
            int[] iArr = bVar.f22887e0;
            if (iArr != null) {
                this.f22887e0 = Arrays.copyOf(iArr, iArr.length);
            } else {
                this.f22887e0 = null;
            }
            this.f22889f0 = bVar.f22889f0;
            this.f22893h0 = bVar.f22893h0;
            this.f22895i0 = bVar.f22895i0;
            this.f22897j0 = bVar.f22897j0;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f23164j3);
            this.f22880b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                int i11 = f22851k0.get(index);
                if (i11 == 80) {
                    this.f22893h0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f22893h0);
                } else if (i11 != 81) {
                    switch (i11) {
                        case 1:
                            this.f22903p = e.m(typedArrayObtainStyledAttributes, index, this.f22903p);
                            break;
                        case 2:
                            this.f22858G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22858G);
                            break;
                        case 3:
                            this.f22902o = e.m(typedArrayObtainStyledAttributes, index, this.f22902o);
                            break;
                        case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                            this.f22901n = e.m(typedArrayObtainStyledAttributes, index, this.f22901n);
                            break;
                        case 5:
                            this.f22910w = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            this.f22852A = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f22852A);
                            break;
                        case 7:
                            this.f22853B = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f22853B);
                            break;
                        case 8:
                            this.f22859H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22859H);
                            break;
                        case 9:
                            this.f22907t = e.m(typedArrayObtainStyledAttributes, index, this.f22907t);
                            break;
                        case 10:
                            this.f22906s = e.m(typedArrayObtainStyledAttributes, index, this.f22906s);
                            break;
                        case 11:
                            this.f22864M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22864M);
                            break;
                        case 12:
                            this.f22865N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22865N);
                            break;
                        case 13:
                            this.f22861J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22861J);
                            break;
                        case 14:
                            this.f22863L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22863L);
                            break;
                        case 15:
                            this.f22866O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22866O);
                            break;
                        case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                            this.f22862K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22862K);
                            break;
                        case 17:
                            this.f22886e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f22886e);
                            break;
                        case 18:
                            this.f22888f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f22888f);
                            break;
                        case 19:
                            this.f22890g = typedArrayObtainStyledAttributes.getFloat(index, this.f22890g);
                            break;
                        case 20:
                            this.f22908u = typedArrayObtainStyledAttributes.getFloat(index, this.f22908u);
                            break;
                        case 21:
                            this.f22884d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f22884d);
                            break;
                        case 22:
                            this.f22882c = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f22882c);
                            break;
                        case 23:
                            this.f22855D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22855D);
                            break;
                        case 24:
                            this.f22892h = e.m(typedArrayObtainStyledAttributes, index, this.f22892h);
                            break;
                        case 25:
                            this.f22894i = e.m(typedArrayObtainStyledAttributes, index, this.f22894i);
                            break;
                        case 26:
                            this.f22854C = typedArrayObtainStyledAttributes.getInt(index, this.f22854C);
                            break;
                        case 27:
                            this.f22856E = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22856E);
                            break;
                        case 28:
                            this.f22896j = e.m(typedArrayObtainStyledAttributes, index, this.f22896j);
                            break;
                        case 29:
                            this.f22898k = e.m(typedArrayObtainStyledAttributes, index, this.f22898k);
                            break;
                        case 30:
                            this.f22860I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22860I);
                            break;
                        case 31:
                            this.f22904q = e.m(typedArrayObtainStyledAttributes, index, this.f22904q);
                            break;
                        case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                            this.f22905r = e.m(typedArrayObtainStyledAttributes, index, this.f22905r);
                            break;
                        case 33:
                            this.f22857F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22857F);
                            break;
                        case 34:
                            this.f22900m = e.m(typedArrayObtainStyledAttributes, index, this.f22900m);
                            break;
                        case 35:
                            this.f22899l = e.m(typedArrayObtainStyledAttributes, index, this.f22899l);
                            break;
                        case 36:
                            this.f22909v = typedArrayObtainStyledAttributes.getFloat(index, this.f22909v);
                            break;
                        case 37:
                            this.f22868Q = typedArrayObtainStyledAttributes.getFloat(index, this.f22868Q);
                            break;
                        case 38:
                            this.f22867P = typedArrayObtainStyledAttributes.getFloat(index, this.f22867P);
                            break;
                        case 39:
                            this.f22869R = typedArrayObtainStyledAttributes.getInt(index, this.f22869R);
                            break;
                        case 40:
                            this.f22870S = typedArrayObtainStyledAttributes.getInt(index, this.f22870S);
                            break;
                        default:
                            switch (i11) {
                                case 54:
                                    this.f22871T = typedArrayObtainStyledAttributes.getInt(index, this.f22871T);
                                    break;
                                case 55:
                                    this.f22872U = typedArrayObtainStyledAttributes.getInt(index, this.f22872U);
                                    break;
                                case 56:
                                    this.f22873V = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22873V);
                                    break;
                                case 57:
                                    this.f22874W = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22874W);
                                    break;
                                case 58:
                                    this.f22875X = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22875X);
                                    break;
                                case 59:
                                    this.f22876Y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22876Y);
                                    break;
                                default:
                                    switch (i11) {
                                        case 61:
                                            this.f22911x = e.m(typedArrayObtainStyledAttributes, index, this.f22911x);
                                            break;
                                        case 62:
                                            this.f22912y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22912y);
                                            break;
                                        case 63:
                                            this.f22913z = typedArrayObtainStyledAttributes.getFloat(index, this.f22913z);
                                            break;
                                        default:
                                            switch (i11) {
                                                case 69:
                                                    this.f22877Z = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case 70:
                                                    this.f22879a0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case 71:
                                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                    break;
                                                case 72:
                                                    this.f22881b0 = typedArrayObtainStyledAttributes.getInt(index, this.f22881b0);
                                                    break;
                                                case 73:
                                                    this.f22883c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f22883c0);
                                                    break;
                                                case 74:
                                                    this.f22889f0 = typedArrayObtainStyledAttributes.getString(index);
                                                    break;
                                                case 75:
                                                    this.f22897j0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f22897j0);
                                                    break;
                                                case 76:
                                                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f22851k0.get(index));
                                                    break;
                                                case 77:
                                                    this.f22891g0 = typedArrayObtainStyledAttributes.getString(index);
                                                    break;
                                                default:
                                                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f22851k0.get(index));
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    this.f22895i0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f22895i0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static SparseIntArray f22914h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f22915a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22916b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f22917c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f22918d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f22919e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f22920f = Float.NaN;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f22921g = Float.NaN;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f22914h = sparseIntArray;
            sparseIntArray.append(i.f23262x4, 1);
            f22914h.append(i.f23274z4, 2);
            f22914h.append(i.f22946A4, 3);
            f22914h.append(i.f23256w4, 4);
            f22914h.append(i.f23249v4, 5);
            f22914h.append(i.f23268y4, 6);
        }

        public void a(c cVar) {
            this.f22915a = cVar.f22915a;
            this.f22916b = cVar.f22916b;
            this.f22917c = cVar.f22917c;
            this.f22918d = cVar.f22918d;
            this.f22919e = cVar.f22919e;
            this.f22921g = cVar.f22921g;
            this.f22920f = cVar.f22920f;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f23242u4);
            this.f22915a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f22914h.get(index)) {
                    case 1:
                        this.f22921g = typedArrayObtainStyledAttributes.getFloat(index, this.f22921g);
                        break;
                    case 2:
                        this.f22918d = typedArrayObtainStyledAttributes.getInt(index, this.f22918d);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f22917c = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.f22917c = N0.a.f11068c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                        this.f22919e = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f22916b = e.m(typedArrayObtainStyledAttributes, index, this.f22916b);
                        break;
                    case 6:
                        this.f22920f = typedArrayObtainStyledAttributes.getFloat(index, this.f22920f);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f22922a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22923b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f22924c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f22925d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f22926e = Float.NaN;

        public void a(d dVar) {
            this.f22922a = dVar.f22922a;
            this.f22923b = dVar.f22923b;
            this.f22925d = dVar.f22925d;
            this.f22926e = dVar.f22926e;
            this.f22924c = dVar.f22924c;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f23000J4);
            this.f22922a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == i.f23012L4) {
                    this.f22925d = typedArrayObtainStyledAttributes.getFloat(index, this.f22925d);
                } else if (index == i.f23006K4) {
                    this.f22923b = typedArrayObtainStyledAttributes.getInt(index, this.f22923b);
                    this.f22923b = e.f22840d[this.f22923b];
                } else if (index == i.f23024N4) {
                    this.f22924c = typedArrayObtainStyledAttributes.getInt(index, this.f22924c);
                } else if (index == i.f23018M4) {
                    this.f22926e = typedArrayObtainStyledAttributes.getFloat(index, this.f22926e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.e$e, reason: collision with other inner class name */
    public static class C0317e {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static SparseIntArray f22927n;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f22928a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f22929b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f22930c = 0.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f22931d = 0.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f22932e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f22933f = 1.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f22934g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f22935h = Float.NaN;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f22936i = 0.0f;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f22937j = 0.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f22938k = 0.0f;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f22939l = false;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f22940m = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f22927n = sparseIntArray;
            sparseIntArray.append(i.f23152h5, 1);
            f22927n.append(i.f23159i5, 2);
            f22927n.append(i.f23166j5, 3);
            f22927n.append(i.f23138f5, 4);
            f22927n.append(i.f23145g5, 5);
            f22927n.append(i.f23110b5, 6);
            f22927n.append(i.f23117c5, 7);
            f22927n.append(i.f23124d5, 8);
            f22927n.append(i.f23131e5, 9);
            f22927n.append(i.f23173k5, 10);
            f22927n.append(i.f23180l5, 11);
        }

        public void a(C0317e c0317e) {
            this.f22928a = c0317e.f22928a;
            this.f22929b = c0317e.f22929b;
            this.f22930c = c0317e.f22930c;
            this.f22931d = c0317e.f22931d;
            this.f22932e = c0317e.f22932e;
            this.f22933f = c0317e.f22933f;
            this.f22934g = c0317e.f22934g;
            this.f22935h = c0317e.f22935h;
            this.f22936i = c0317e.f22936i;
            this.f22937j = c0317e.f22937j;
            this.f22938k = c0317e.f22938k;
            this.f22939l = c0317e.f22939l;
            this.f22940m = c0317e.f22940m;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f23103a5);
            this.f22928a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f22927n.get(index)) {
                    case 1:
                        this.f22929b = typedArrayObtainStyledAttributes.getFloat(index, this.f22929b);
                        break;
                    case 2:
                        this.f22930c = typedArrayObtainStyledAttributes.getFloat(index, this.f22930c);
                        break;
                    case 3:
                        this.f22931d = typedArrayObtainStyledAttributes.getFloat(index, this.f22931d);
                        break;
                    case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                        this.f22932e = typedArrayObtainStyledAttributes.getFloat(index, this.f22932e);
                        break;
                    case 5:
                        this.f22933f = typedArrayObtainStyledAttributes.getFloat(index, this.f22933f);
                        break;
                    case 6:
                        this.f22934g = typedArrayObtainStyledAttributes.getDimension(index, this.f22934g);
                        break;
                    case 7:
                        this.f22935h = typedArrayObtainStyledAttributes.getDimension(index, this.f22935h);
                        break;
                    case 8:
                        this.f22936i = typedArrayObtainStyledAttributes.getDimension(index, this.f22936i);
                        break;
                    case 9:
                        this.f22937j = typedArrayObtainStyledAttributes.getDimension(index, this.f22937j);
                        break;
                    case 10:
                        this.f22938k = typedArrayObtainStyledAttributes.getDimension(index, this.f22938k);
                        break;
                    case 11:
                        this.f22939l = true;
                        this.f22940m = typedArrayObtainStyledAttributes.getDimension(index, this.f22940m);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f22841e = sparseIntArray;
        sparseIntArray.append(i.f23238u0, 25);
        f22841e.append(i.f23245v0, 26);
        f22841e.append(i.f23258x0, 29);
        f22841e.append(i.f23264y0, 30);
        f22841e.append(i.f22966E0, 36);
        f22841e.append(i.f22960D0, 35);
        f22841e.append(i.f23112c0, 4);
        f22841e.append(i.f23105b0, 3);
        f22841e.append(i.f23091Z, 1);
        f22841e.append(i.f23014M0, 6);
        f22841e.append(i.f23020N0, 7);
        f22841e.append(i.f23161j0, 17);
        f22841e.append(i.f23168k0, 18);
        f22841e.append(i.f23175l0, 19);
        f22841e.append(i.f23223s, 27);
        f22841e.append(i.f23270z0, 32);
        f22841e.append(i.f22942A0, 33);
        f22841e.append(i.f23154i0, 10);
        f22841e.append(i.f23147h0, 9);
        f22841e.append(i.f23038Q0, 13);
        f22841e.append(i.f23056T0, 16);
        f22841e.append(i.f23044R0, 14);
        f22841e.append(i.f23026O0, 11);
        f22841e.append(i.f23050S0, 15);
        f22841e.append(i.f23032P0, 12);
        f22841e.append(i.f22984H0, 40);
        f22841e.append(i.f23224s0, 39);
        f22841e.append(i.f23217r0, 41);
        f22841e.append(i.f22978G0, 42);
        f22841e.append(i.f23210q0, 20);
        f22841e.append(i.f22972F0, 37);
        f22841e.append(i.f23140g0, 5);
        f22841e.append(i.f23231t0, 82);
        f22841e.append(i.f22954C0, 82);
        f22841e.append(i.f23252w0, 82);
        f22841e.append(i.f23098a0, 82);
        f22841e.append(i.f23085Y, 82);
        f22841e.append(i.f23257x, 24);
        f22841e.append(i.f23269z, 28);
        f22841e.append(i.f23007L, 31);
        f22841e.append(i.f23013M, 8);
        f22841e.append(i.f23263y, 34);
        f22841e.append(i.f22941A, 2);
        f22841e.append(i.f23244v, 23);
        f22841e.append(i.f23251w, 21);
        f22841e.append(i.f23237u, 22);
        f22841e.append(i.f22947B, 43);
        f22841e.append(i.f23025O, 44);
        f22841e.append(i.f22995J, 45);
        f22841e.append(i.f23001K, 46);
        f22841e.append(i.f22989I, 60);
        f22841e.append(i.f22977G, 47);
        f22841e.append(i.f22983H, 48);
        f22841e.append(i.f22953C, 49);
        f22841e.append(i.f22959D, 50);
        f22841e.append(i.f22965E, 51);
        f22841e.append(i.f22971F, 52);
        f22841e.append(i.f23019N, 53);
        f22841e.append(i.f22990I0, 54);
        f22841e.append(i.f23182m0, 55);
        f22841e.append(i.f22996J0, 56);
        f22841e.append(i.f23189n0, 57);
        f22841e.append(i.f23002K0, 58);
        f22841e.append(i.f23196o0, 59);
        f22841e.append(i.f23119d0, 61);
        f22841e.append(i.f23133f0, 62);
        f22841e.append(i.f23126e0, 63);
        f22841e.append(i.f23031P, 64);
        f22841e.append(i.f23080X0, 65);
        f22841e.append(i.f23067V, 66);
        f22841e.append(i.f23086Y0, 67);
        f22841e.append(i.f23068V0, 79);
        f22841e.append(i.f23230t, 38);
        f22841e.append(i.f23062U0, 68);
        f22841e.append(i.f23008L0, 69);
        f22841e.append(i.f23203p0, 70);
        f22841e.append(i.f23055T, 71);
        f22841e.append(i.f23043R, 72);
        f22841e.append(i.f23049S, 73);
        f22841e.append(i.f23061U, 74);
        f22841e.append(i.f23037Q, 75);
        f22841e.append(i.f23074W0, 76);
        f22841e.append(i.f22948B0, 77);
        f22841e.append(i.f23092Z0, 78);
        f22841e.append(i.f23079X, 80);
        f22841e.append(i.f23073W, 81);
    }

    private int[] h(View view, String str) {
        int iIntValue;
        Object objE;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i10 = 0;
        int i11 = 0;
        while (i10 < strArrSplit.length) {
            String strTrim = strArrSplit[i10].trim();
            try {
                iIntValue = h.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (objE = ((ConstraintLayout) view.getParent()).e(0, strTrim)) != null && (objE instanceof Integer)) {
                iIntValue = ((Integer) objE).intValue();
            }
            iArr[i11] = iIntValue;
            i10++;
            i11++;
        }
        return i11 != strArrSplit.length ? Arrays.copyOf(iArr, i11) : iArr;
    }

    private a i(Context context, AttributeSet attributeSet) {
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f23216r);
        n(context, aVar, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    private a j(int i10) {
        if (!this.f22844c.containsKey(Integer.valueOf(i10))) {
            this.f22844c.put(Integer.valueOf(i10), new a());
        }
        return (a) this.f22844c.get(Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int m(TypedArray typedArray, int i10, int i11) {
        int resourceId = typedArray.getResourceId(i10, i11);
        return resourceId == -1 ? typedArray.getInt(i10, -1) : resourceId;
    }

    private void n(Context context, a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            if (index != i.f23230t && i.f23007L != index && i.f23013M != index) {
                aVar.f22847c.f22915a = true;
                aVar.f22848d.f22880b = true;
                aVar.f22846b.f22922a = true;
                aVar.f22849e.f22928a = true;
            }
            switch (f22841e.get(index)) {
                case 1:
                    b bVar = aVar.f22848d;
                    bVar.f22903p = m(typedArray, index, bVar.f22903p);
                    break;
                case 2:
                    b bVar2 = aVar.f22848d;
                    bVar2.f22858G = typedArray.getDimensionPixelSize(index, bVar2.f22858G);
                    break;
                case 3:
                    b bVar3 = aVar.f22848d;
                    bVar3.f22902o = m(typedArray, index, bVar3.f22902o);
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    b bVar4 = aVar.f22848d;
                    bVar4.f22901n = m(typedArray, index, bVar4.f22901n);
                    break;
                case 5:
                    aVar.f22848d.f22910w = typedArray.getString(index);
                    break;
                case 6:
                    b bVar5 = aVar.f22848d;
                    bVar5.f22852A = typedArray.getDimensionPixelOffset(index, bVar5.f22852A);
                    break;
                case 7:
                    b bVar6 = aVar.f22848d;
                    bVar6.f22853B = typedArray.getDimensionPixelOffset(index, bVar6.f22853B);
                    break;
                case 8:
                    b bVar7 = aVar.f22848d;
                    bVar7.f22859H = typedArray.getDimensionPixelSize(index, bVar7.f22859H);
                    break;
                case 9:
                    b bVar8 = aVar.f22848d;
                    bVar8.f22907t = m(typedArray, index, bVar8.f22907t);
                    break;
                case 10:
                    b bVar9 = aVar.f22848d;
                    bVar9.f22906s = m(typedArray, index, bVar9.f22906s);
                    break;
                case 11:
                    b bVar10 = aVar.f22848d;
                    bVar10.f22864M = typedArray.getDimensionPixelSize(index, bVar10.f22864M);
                    break;
                case 12:
                    b bVar11 = aVar.f22848d;
                    bVar11.f22865N = typedArray.getDimensionPixelSize(index, bVar11.f22865N);
                    break;
                case 13:
                    b bVar12 = aVar.f22848d;
                    bVar12.f22861J = typedArray.getDimensionPixelSize(index, bVar12.f22861J);
                    break;
                case 14:
                    b bVar13 = aVar.f22848d;
                    bVar13.f22863L = typedArray.getDimensionPixelSize(index, bVar13.f22863L);
                    break;
                case 15:
                    b bVar14 = aVar.f22848d;
                    bVar14.f22866O = typedArray.getDimensionPixelSize(index, bVar14.f22866O);
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                    b bVar15 = aVar.f22848d;
                    bVar15.f22862K = typedArray.getDimensionPixelSize(index, bVar15.f22862K);
                    break;
                case 17:
                    b bVar16 = aVar.f22848d;
                    bVar16.f22886e = typedArray.getDimensionPixelOffset(index, bVar16.f22886e);
                    break;
                case 18:
                    b bVar17 = aVar.f22848d;
                    bVar17.f22888f = typedArray.getDimensionPixelOffset(index, bVar17.f22888f);
                    break;
                case 19:
                    b bVar18 = aVar.f22848d;
                    bVar18.f22890g = typedArray.getFloat(index, bVar18.f22890g);
                    break;
                case 20:
                    b bVar19 = aVar.f22848d;
                    bVar19.f22908u = typedArray.getFloat(index, bVar19.f22908u);
                    break;
                case 21:
                    b bVar20 = aVar.f22848d;
                    bVar20.f22884d = typedArray.getLayoutDimension(index, bVar20.f22884d);
                    break;
                case 22:
                    d dVar = aVar.f22846b;
                    dVar.f22923b = typedArray.getInt(index, dVar.f22923b);
                    d dVar2 = aVar.f22846b;
                    dVar2.f22923b = f22840d[dVar2.f22923b];
                    break;
                case 23:
                    b bVar21 = aVar.f22848d;
                    bVar21.f22882c = typedArray.getLayoutDimension(index, bVar21.f22882c);
                    break;
                case 24:
                    b bVar22 = aVar.f22848d;
                    bVar22.f22855D = typedArray.getDimensionPixelSize(index, bVar22.f22855D);
                    break;
                case 25:
                    b bVar23 = aVar.f22848d;
                    bVar23.f22892h = m(typedArray, index, bVar23.f22892h);
                    break;
                case 26:
                    b bVar24 = aVar.f22848d;
                    bVar24.f22894i = m(typedArray, index, bVar24.f22894i);
                    break;
                case 27:
                    b bVar25 = aVar.f22848d;
                    bVar25.f22854C = typedArray.getInt(index, bVar25.f22854C);
                    break;
                case 28:
                    b bVar26 = aVar.f22848d;
                    bVar26.f22856E = typedArray.getDimensionPixelSize(index, bVar26.f22856E);
                    break;
                case 29:
                    b bVar27 = aVar.f22848d;
                    bVar27.f22896j = m(typedArray, index, bVar27.f22896j);
                    break;
                case 30:
                    b bVar28 = aVar.f22848d;
                    bVar28.f22898k = m(typedArray, index, bVar28.f22898k);
                    break;
                case 31:
                    b bVar29 = aVar.f22848d;
                    bVar29.f22860I = typedArray.getDimensionPixelSize(index, bVar29.f22860I);
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                    b bVar30 = aVar.f22848d;
                    bVar30.f22904q = m(typedArray, index, bVar30.f22904q);
                    break;
                case 33:
                    b bVar31 = aVar.f22848d;
                    bVar31.f22905r = m(typedArray, index, bVar31.f22905r);
                    break;
                case 34:
                    b bVar32 = aVar.f22848d;
                    bVar32.f22857F = typedArray.getDimensionPixelSize(index, bVar32.f22857F);
                    break;
                case 35:
                    b bVar33 = aVar.f22848d;
                    bVar33.f22900m = m(typedArray, index, bVar33.f22900m);
                    break;
                case 36:
                    b bVar34 = aVar.f22848d;
                    bVar34.f22899l = m(typedArray, index, bVar34.f22899l);
                    break;
                case 37:
                    b bVar35 = aVar.f22848d;
                    bVar35.f22909v = typedArray.getFloat(index, bVar35.f22909v);
                    break;
                case 38:
                    aVar.f22845a = typedArray.getResourceId(index, aVar.f22845a);
                    break;
                case 39:
                    b bVar36 = aVar.f22848d;
                    bVar36.f22868Q = typedArray.getFloat(index, bVar36.f22868Q);
                    break;
                case 40:
                    b bVar37 = aVar.f22848d;
                    bVar37.f22867P = typedArray.getFloat(index, bVar37.f22867P);
                    break;
                case 41:
                    b bVar38 = aVar.f22848d;
                    bVar38.f22869R = typedArray.getInt(index, bVar38.f22869R);
                    break;
                case 42:
                    b bVar39 = aVar.f22848d;
                    bVar39.f22870S = typedArray.getInt(index, bVar39.f22870S);
                    break;
                case 43:
                    d dVar3 = aVar.f22846b;
                    dVar3.f22925d = typedArray.getFloat(index, dVar3.f22925d);
                    break;
                case 44:
                    C0317e c0317e = aVar.f22849e;
                    c0317e.f22939l = true;
                    c0317e.f22940m = typedArray.getDimension(index, c0317e.f22940m);
                    break;
                case 45:
                    C0317e c0317e2 = aVar.f22849e;
                    c0317e2.f22930c = typedArray.getFloat(index, c0317e2.f22930c);
                    break;
                case 46:
                    C0317e c0317e3 = aVar.f22849e;
                    c0317e3.f22931d = typedArray.getFloat(index, c0317e3.f22931d);
                    break;
                case 47:
                    C0317e c0317e4 = aVar.f22849e;
                    c0317e4.f22932e = typedArray.getFloat(index, c0317e4.f22932e);
                    break;
                case 48:
                    C0317e c0317e5 = aVar.f22849e;
                    c0317e5.f22933f = typedArray.getFloat(index, c0317e5.f22933f);
                    break;
                case 49:
                    C0317e c0317e6 = aVar.f22849e;
                    c0317e6.f22934g = typedArray.getDimension(index, c0317e6.f22934g);
                    break;
                case 50:
                    C0317e c0317e7 = aVar.f22849e;
                    c0317e7.f22935h = typedArray.getDimension(index, c0317e7.f22935h);
                    break;
                case 51:
                    C0317e c0317e8 = aVar.f22849e;
                    c0317e8.f22936i = typedArray.getDimension(index, c0317e8.f22936i);
                    break;
                case 52:
                    C0317e c0317e9 = aVar.f22849e;
                    c0317e9.f22937j = typedArray.getDimension(index, c0317e9.f22937j);
                    break;
                case 53:
                    C0317e c0317e10 = aVar.f22849e;
                    c0317e10.f22938k = typedArray.getDimension(index, c0317e10.f22938k);
                    break;
                case 54:
                    b bVar40 = aVar.f22848d;
                    bVar40.f22871T = typedArray.getInt(index, bVar40.f22871T);
                    break;
                case 55:
                    b bVar41 = aVar.f22848d;
                    bVar41.f22872U = typedArray.getInt(index, bVar41.f22872U);
                    break;
                case 56:
                    b bVar42 = aVar.f22848d;
                    bVar42.f22873V = typedArray.getDimensionPixelSize(index, bVar42.f22873V);
                    break;
                case 57:
                    b bVar43 = aVar.f22848d;
                    bVar43.f22874W = typedArray.getDimensionPixelSize(index, bVar43.f22874W);
                    break;
                case 58:
                    b bVar44 = aVar.f22848d;
                    bVar44.f22875X = typedArray.getDimensionPixelSize(index, bVar44.f22875X);
                    break;
                case 59:
                    b bVar45 = aVar.f22848d;
                    bVar45.f22876Y = typedArray.getDimensionPixelSize(index, bVar45.f22876Y);
                    break;
                case 60:
                    C0317e c0317e11 = aVar.f22849e;
                    c0317e11.f22929b = typedArray.getFloat(index, c0317e11.f22929b);
                    break;
                case 61:
                    b bVar46 = aVar.f22848d;
                    bVar46.f22911x = m(typedArray, index, bVar46.f22911x);
                    break;
                case 62:
                    b bVar47 = aVar.f22848d;
                    bVar47.f22912y = typedArray.getDimensionPixelSize(index, bVar47.f22912y);
                    break;
                case 63:
                    b bVar48 = aVar.f22848d;
                    bVar48.f22913z = typedArray.getFloat(index, bVar48.f22913z);
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                    c cVar = aVar.f22847c;
                    cVar.f22916b = m(typedArray, index, cVar.f22916b);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        aVar.f22847c.f22917c = typedArray.getString(index);
                    } else {
                        aVar.f22847c.f22917c = N0.a.f11068c[typedArray.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    aVar.f22847c.f22919e = typedArray.getInt(index, 0);
                    break;
                case 67:
                    c cVar2 = aVar.f22847c;
                    cVar2.f22921g = typedArray.getFloat(index, cVar2.f22921g);
                    break;
                case 68:
                    d dVar4 = aVar.f22846b;
                    dVar4.f22926e = typedArray.getFloat(index, dVar4.f22926e);
                    break;
                case 69:
                    aVar.f22848d.f22877Z = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    aVar.f22848d.f22879a0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    b bVar49 = aVar.f22848d;
                    bVar49.f22881b0 = typedArray.getInt(index, bVar49.f22881b0);
                    break;
                case 73:
                    b bVar50 = aVar.f22848d;
                    bVar50.f22883c0 = typedArray.getDimensionPixelSize(index, bVar50.f22883c0);
                    break;
                case 74:
                    aVar.f22848d.f22889f0 = typedArray.getString(index);
                    break;
                case 75:
                    b bVar51 = aVar.f22848d;
                    bVar51.f22897j0 = typedArray.getBoolean(index, bVar51.f22897j0);
                    break;
                case 76:
                    c cVar3 = aVar.f22847c;
                    cVar3.f22918d = typedArray.getInt(index, cVar3.f22918d);
                    break;
                case 77:
                    aVar.f22848d.f22891g0 = typedArray.getString(index);
                    break;
                case 78:
                    d dVar5 = aVar.f22846b;
                    dVar5.f22924c = typedArray.getInt(index, dVar5.f22924c);
                    break;
                case 79:
                    c cVar4 = aVar.f22847c;
                    cVar4.f22920f = typedArray.getFloat(index, cVar4.f22920f);
                    break;
                case 80:
                    b bVar52 = aVar.f22848d;
                    bVar52.f22893h0 = typedArray.getBoolean(index, bVar52.f22893h0);
                    break;
                case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 81 */:
                    b bVar53 = aVar.f22848d;
                    bVar53.f22895i0 = typedArray.getBoolean(index, bVar53.f22895i0);
                    break;
                case 82:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f22841e.get(index));
                    break;
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f22841e.get(index));
                    break;
            }
        }
    }

    public void c(ConstraintLayout constraintLayout) {
        d(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    void d(ConstraintLayout constraintLayout, boolean z10) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.f22844c.keySet());
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id = childAt.getId();
            if (!this.f22844c.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + O0.a.a(childAt));
            } else {
                if (this.f22843b && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (this.f22844c.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        a aVar = (a) this.f22844c.get(Integer.valueOf(id));
                        if (childAt instanceof androidx.constraintlayout.widget.a) {
                            aVar.f22848d.f22885d0 = 1;
                        }
                        int i11 = aVar.f22848d.f22885d0;
                        if (i11 != -1 && i11 == 1) {
                            androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) childAt;
                            aVar2.setId(id);
                            aVar2.setType(aVar.f22848d.f22881b0);
                            aVar2.setMargin(aVar.f22848d.f22883c0);
                            aVar2.setAllowsGoneWidget(aVar.f22848d.f22897j0);
                            b bVar = aVar.f22848d;
                            int[] iArr = bVar.f22887e0;
                            if (iArr != null) {
                                aVar2.setReferencedIds(iArr);
                            } else {
                                String str = bVar.f22889f0;
                                if (str != null) {
                                    bVar.f22887e0 = h(aVar2, str);
                                    aVar2.setReferencedIds(aVar.f22848d.f22887e0);
                                }
                            }
                        }
                        ConstraintLayout.b bVar2 = (ConstraintLayout.b) childAt.getLayoutParams();
                        bVar2.a();
                        aVar.b(bVar2);
                        if (z10) {
                            androidx.constraintlayout.widget.b.c(childAt, aVar.f22850f);
                        }
                        childAt.setLayoutParams(bVar2);
                        d dVar = aVar.f22846b;
                        if (dVar.f22924c == 0) {
                            childAt.setVisibility(dVar.f22923b);
                        }
                        childAt.setAlpha(aVar.f22846b.f22925d);
                        childAt.setRotation(aVar.f22849e.f22929b);
                        childAt.setRotationX(aVar.f22849e.f22930c);
                        childAt.setRotationY(aVar.f22849e.f22931d);
                        childAt.setScaleX(aVar.f22849e.f22932e);
                        childAt.setScaleY(aVar.f22849e.f22933f);
                        if (!Float.isNaN(aVar.f22849e.f22934g)) {
                            childAt.setPivotX(aVar.f22849e.f22934g);
                        }
                        if (!Float.isNaN(aVar.f22849e.f22935h)) {
                            childAt.setPivotY(aVar.f22849e.f22935h);
                        }
                        childAt.setTranslationX(aVar.f22849e.f22936i);
                        childAt.setTranslationY(aVar.f22849e.f22937j);
                        childAt.setTranslationZ(aVar.f22849e.f22938k);
                        C0317e c0317e = aVar.f22849e;
                        if (c0317e.f22939l) {
                            childAt.setElevation(c0317e.f22940m);
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            a aVar3 = (a) this.f22844c.get(num);
            int i12 = aVar3.f22848d.f22885d0;
            if (i12 != -1 && i12 == 1) {
                androidx.constraintlayout.widget.a aVar4 = new androidx.constraintlayout.widget.a(constraintLayout.getContext());
                aVar4.setId(num.intValue());
                b bVar3 = aVar3.f22848d;
                int[] iArr2 = bVar3.f22887e0;
                if (iArr2 != null) {
                    aVar4.setReferencedIds(iArr2);
                } else {
                    String str2 = bVar3.f22889f0;
                    if (str2 != null) {
                        bVar3.f22887e0 = h(aVar4, str2);
                        aVar4.setReferencedIds(aVar3.f22848d.f22887e0);
                    }
                }
                aVar4.setType(aVar3.f22848d.f22881b0);
                aVar4.setMargin(aVar3.f22848d.f22883c0);
                ConstraintLayout.b bVarC = constraintLayout.generateDefaultLayoutParams();
                aVar4.m();
                aVar3.b(bVarC);
                constraintLayout.addView(aVar4, bVarC);
            }
            if (aVar3.f22848d.f22878a) {
                View gVar = new g(constraintLayout.getContext());
                gVar.setId(num.intValue());
                ConstraintLayout.b bVarC2 = constraintLayout.generateDefaultLayoutParams();
                aVar3.b(bVarC2);
                constraintLayout.addView(gVar, bVarC2);
            }
        }
    }

    public void e(Context context, int i10) {
        f((ConstraintLayout) LayoutInflater.from(context).inflate(i10, (ViewGroup) null));
    }

    public void f(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f22844c.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f22843b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f22844c.containsKey(Integer.valueOf(id))) {
                this.f22844c.put(Integer.valueOf(id), new a());
            }
            a aVar = (a) this.f22844c.get(Integer.valueOf(id));
            aVar.f22850f = androidx.constraintlayout.widget.b.a(this.f22842a, childAt);
            aVar.d(id, bVar);
            aVar.f22846b.f22923b = childAt.getVisibility();
            aVar.f22846b.f22925d = childAt.getAlpha();
            aVar.f22849e.f22929b = childAt.getRotation();
            aVar.f22849e.f22930c = childAt.getRotationX();
            aVar.f22849e.f22931d = childAt.getRotationY();
            aVar.f22849e.f22932e = childAt.getScaleX();
            aVar.f22849e.f22933f = childAt.getScaleY();
            float pivotX = childAt.getPivotX();
            float pivotY = childAt.getPivotY();
            if (pivotX != 0.0d || pivotY != 0.0d) {
                C0317e c0317e = aVar.f22849e;
                c0317e.f22934g = pivotX;
                c0317e.f22935h = pivotY;
            }
            aVar.f22849e.f22936i = childAt.getTranslationX();
            aVar.f22849e.f22937j = childAt.getTranslationY();
            aVar.f22849e.f22938k = childAt.getTranslationZ();
            C0317e c0317e2 = aVar.f22849e;
            if (c0317e2.f22939l) {
                c0317e2.f22940m = childAt.getElevation();
            }
            if (childAt instanceof androidx.constraintlayout.widget.a) {
                androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) childAt;
                aVar.f22848d.f22897j0 = aVar2.n();
                aVar.f22848d.f22887e0 = aVar2.getReferencedIds();
                aVar.f22848d.f22881b0 = aVar2.getType();
                aVar.f22848d.f22883c0 = aVar2.getMargin();
            }
        }
    }

    public void g(int i10, int i11, int i12, float f10) {
        b bVar = j(i10).f22848d;
        bVar.f22911x = i11;
        bVar.f22912y = i12;
        bVar.f22913z = f10;
    }

    public void k(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a aVarI = i(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarI.f22848d.f22878a = true;
                    }
                    this.f22844c.put(Integer.valueOf(aVarI.f22845a), aVarI);
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0096  */
    public void l(Context context, XmlPullParser xmlPullParser) {
        try {
            int eventType = xmlPullParser.getEventType();
            a aVarI = null;
            while (eventType != 1) {
                if (eventType != 0) {
                    if (eventType == 2) {
                        switch (xmlPullParser.getName()) {
                            case "Constraint":
                                aVarI = i(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                            case "Guideline":
                                aVarI = i(context, Xml.asAttributeSet(xmlPullParser));
                                b bVar = aVarI.f22848d;
                                bVar.f22878a = true;
                                bVar.f22880b = true;
                                break;
                            case "Barrier":
                                aVarI = i(context, Xml.asAttributeSet(xmlPullParser));
                                aVarI.f22848d.f22885d0 = 1;
                                break;
                            case "PropertySet":
                                if (aVarI == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarI.f22846b.b(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                                break;
                            case "Transform":
                                if (aVarI == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarI.f22849e.b(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                                break;
                            case "Layout":
                                if (aVarI == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarI.f22848d.b(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                                break;
                            case "Motion":
                                if (aVarI == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarI.f22847c.b(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                                break;
                            case "CustomAttribute":
                                if (aVarI == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                androidx.constraintlayout.widget.b.b(context, xmlPullParser, aVarI.f22850f);
                                break;
                                break;
                        }
                    } else if (eventType != 3) {
                        continue;
                    } else {
                        String name = xmlPullParser.getName();
                        if ("ConstraintSet".equals(name)) {
                            return;
                        }
                        if (name.equalsIgnoreCase("Constraint")) {
                            this.f22844c.put(Integer.valueOf(aVarI.f22845a), aVarI);
                            aVarI = null;
                        }
                    }
                } else {
                    xmlPullParser.getName();
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }
}
