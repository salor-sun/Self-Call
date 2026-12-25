package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.T;
import androidx.core.view.AbstractC1735a0;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
class AlertController {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    NestedScrollView f20123A;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Drawable f20125C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private ImageView f20126D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private TextView f20127E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private TextView f20128F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private View f20129G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    ListAdapter f20130H;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f20132J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f20133K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    int f20134L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    int f20135M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    int f20136N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    int f20137O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f20138P;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    Handler f20140R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f20142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final r f20143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Window f20144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f20145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f20146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f20147f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ListView f20148g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View f20149h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f20150i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f20151j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f20152k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f20153l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f20154m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Button f20156o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f20157p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    Message f20158q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Drawable f20159r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    Button f20160s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private CharSequence f20161t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Message f20162u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Drawable f20163v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    Button f20164w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CharSequence f20165x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    Message f20166y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Drawable f20167z;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f20155n = false;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f20124B = 0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    int f20131I = -1;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f20139Q = 0;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final View.OnClickListener f20141S = new a();

    public static class RecycleListView extends ListView {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f20168q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final int f20169r;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p099h.j.f36415c2);
            this.f20169r = typedArrayObtainStyledAttributes.getDimensionPixelOffset(p099h.j.f36420d2, -1);
            this.f20168q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(p099h.j.f36425e2, -1);
        }

        public void a(boolean z10, boolean z11) {
            if (z11 && z10) {
                return;
            }
            setPadding(getPaddingLeft(), z10 ? getPaddingTop() : this.f20168q, getPaddingRight(), z11 ? getPaddingBottom() : this.f20169r);
        }
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message messageObtain;
            Message message;
            Message message2;
            Message message3;
            AlertController alertController = AlertController.this;
            if (view == alertController.f20156o && (message3 = alertController.f20158q) != null) {
                messageObtain = Message.obtain(message3);
            } else if (view != alertController.f20160s || (message2 = alertController.f20162u) == null) {
                messageObtain = (view != alertController.f20164w || (message = alertController.f20166y) == null) ? null : Message.obtain(message);
            } else {
                messageObtain = Message.obtain(message2);
            }
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.f20140R.obtainMessage(1, alertController2.f20143b).sendToTarget();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public int f20171A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public int f20172B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public int f20173C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public int f20174D;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public boolean[] f20176F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public boolean f20177G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public boolean f20178H;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public DialogInterface.OnMultiChoiceClickListener f20180J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public Cursor f20181K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public String f20182L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public String f20183M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public AdapterView.OnItemSelectedListener f20184N;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f20186a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LayoutInflater f20187b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Drawable f20189d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public CharSequence f20191f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public View f20192g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public CharSequence f20193h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public CharSequence f20194i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Drawable f20195j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public DialogInterface.OnClickListener f20196k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public CharSequence f20197l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Drawable f20198m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public DialogInterface.OnClickListener f20199n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public CharSequence f20200o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Drawable f20201p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public DialogInterface.OnClickListener f20202q;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public DialogInterface.OnCancelListener f20204s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public DialogInterface.OnDismissListener f20205t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public DialogInterface.OnKeyListener f20206u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public CharSequence[] f20207v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public ListAdapter f20208w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public DialogInterface.OnClickListener f20209x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f20210y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public View f20211z;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f20188c = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f20190e = 0;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public boolean f20175E = false;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public int f20179I = -1;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public boolean f20185O = true;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f20203r = true;

        class a extends ArrayAdapter {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ RecycleListView f20212q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context, int i10, int i11, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i10, i11, charSequenceArr);
                this.f20212q = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i10, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i10, view, viewGroup);
                boolean[] zArr = b.this.f20176F;
                if (zArr != null && zArr[i10]) {
                    this.f20212q.setItemChecked(i10, true);
                }
                return view2;
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$b$b, reason: collision with other inner class name */
        class C0291b extends CursorAdapter {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private final int f20214q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private final int f20215r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ RecycleListView f20216s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ AlertController f20217t;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0291b(Context context, Cursor cursor, boolean z10, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z10);
                this.f20216s = recycleListView;
                this.f20217t = alertController;
                Cursor cursor2 = getCursor();
                this.f20214q = cursor2.getColumnIndexOrThrow(b.this.f20182L);
                this.f20215r = cursor2.getColumnIndexOrThrow(b.this.f20183M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.f20214q));
                this.f20216s.setItemChecked(cursor.getPosition(), cursor.getInt(this.f20215r) == 1);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return b.this.f20187b.inflate(this.f20217t.f20135M, viewGroup, false);
            }
        }

        class c implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ AlertController f20219q;

            c(AlertController alertController) {
                this.f20219q = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
                b.this.f20209x.onClick(this.f20219q.f20143b, i10);
                if (b.this.f20178H) {
                    return;
                }
                this.f20219q.f20143b.dismiss();
            }
        }

        class d implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ RecycleListView f20221q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ AlertController f20222r;

            d(RecycleListView recycleListView, AlertController alertController) {
                this.f20221q = recycleListView;
                this.f20222r = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
                boolean[] zArr = b.this.f20176F;
                if (zArr != null) {
                    zArr[i10] = this.f20221q.isItemChecked(i10);
                }
                b.this.f20180J.onClick(this.f20222r.f20143b, i10, this.f20221q.isItemChecked(i10));
            }
        }

        public b(Context context) {
            this.f20186a = context;
            this.f20187b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        private void b(AlertController alertController) {
            b bVar;
            AlertController alertController2;
            ListAdapter dVar;
            RecycleListView recycleListView = (RecycleListView) this.f20187b.inflate(alertController.f20134L, (ViewGroup) null);
            if (!this.f20177G) {
                bVar = this;
                alertController2 = alertController;
                int i10 = bVar.f20178H ? alertController2.f20136N : alertController2.f20137O;
                if (bVar.f20181K != null) {
                    dVar = new SimpleCursorAdapter(bVar.f20186a, i10, bVar.f20181K, new String[]{bVar.f20182L}, new int[]{R.id.text1});
                } else {
                    dVar = bVar.f20208w;
                    if (dVar == null) {
                        dVar = new d(bVar.f20186a, i10, R.id.text1, bVar.f20207v);
                    }
                }
            } else if (this.f20181K == null) {
                bVar = this;
                dVar = bVar.new a(this.f20186a, alertController.f20135M, R.id.text1, this.f20207v, recycleListView);
                recycleListView = recycleListView;
                alertController2 = alertController;
            } else {
                bVar = this;
                alertController2 = alertController;
                dVar = bVar.new C0291b(bVar.f20186a, bVar.f20181K, false, recycleListView, alertController2);
            }
            alertController2.f20130H = dVar;
            alertController2.f20131I = bVar.f20179I;
            if (bVar.f20209x != null) {
                recycleListView.setOnItemClickListener(new c(alertController2));
            } else if (bVar.f20180J != null) {
                recycleListView.setOnItemClickListener(new d(recycleListView, alertController2));
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = bVar.f20184N;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (bVar.f20178H) {
                recycleListView.setChoiceMode(1);
            } else if (bVar.f20177G) {
                recycleListView.setChoiceMode(2);
            }
            alertController2.f20148g = recycleListView;
        }

        public void a(AlertController alertController) {
            AlertController alertController2;
            View view = this.f20192g;
            if (view != null) {
                alertController.k(view);
            } else {
                CharSequence charSequence = this.f20191f;
                if (charSequence != null) {
                    alertController.p(charSequence);
                }
                Drawable drawable = this.f20189d;
                if (drawable != null) {
                    alertController.m(drawable);
                }
                int i10 = this.f20188c;
                if (i10 != 0) {
                    alertController.l(i10);
                }
                int i11 = this.f20190e;
                if (i11 != 0) {
                    alertController.l(alertController.c(i11));
                }
            }
            CharSequence charSequence2 = this.f20193h;
            if (charSequence2 != null) {
                alertController.n(charSequence2);
            }
            CharSequence charSequence3 = this.f20194i;
            if (charSequence3 == null && this.f20195j == null) {
                alertController2 = alertController;
            } else {
                alertController.j(-1, charSequence3, this.f20196k, null, this.f20195j);
                alertController2 = alertController;
            }
            CharSequence charSequence4 = this.f20197l;
            if (charSequence4 != null || this.f20198m != null) {
                alertController2.j(-2, charSequence4, this.f20199n, null, this.f20198m);
            }
            CharSequence charSequence5 = this.f20200o;
            if (charSequence5 != null || this.f20201p != null) {
                alertController2.j(-3, charSequence5, this.f20202q, null, this.f20201p);
            }
            if (this.f20207v != null || this.f20181K != null || this.f20208w != null) {
                b(alertController2);
            }
            View view2 = this.f20211z;
            if (view2 != null) {
                if (this.f20175E) {
                    alertController2.s(view2, this.f20171A, this.f20172B, this.f20173C, this.f20174D);
                    return;
                } else {
                    alertController2.r(view2);
                    return;
                }
            }
            int i12 = this.f20210y;
            if (i12 != 0) {
                alertController2.q(i12);
            }
        }
    }

    private static final class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference f20224a;

        public c(DialogInterface dialogInterface) {
            this.f20224a = new WeakReference(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == -3 || i10 == -2 || i10 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.f20224a.get(), message.what);
            } else {
                if (i10 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    private static class d extends ArrayAdapter {
        public d(Context context, int i10, int i11, CharSequence[] charSequenceArr) {
            super(context, i10, i11, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, r rVar, Window window) {
        this.f20142a = context;
        this.f20143b = rVar;
        this.f20144c = window;
        this.f20140R = new c(rVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, p099h.j.f36305F, p099h.a.f36116k, 0);
        this.f20132J = typedArrayObtainStyledAttributes.getResourceId(p099h.j.f36310G, 0);
        this.f20133K = typedArrayObtainStyledAttributes.getResourceId(p099h.j.f36320I, 0);
        this.f20134L = typedArrayObtainStyledAttributes.getResourceId(p099h.j.f36330K, 0);
        this.f20135M = typedArrayObtainStyledAttributes.getResourceId(p099h.j.f36335L, 0);
        this.f20136N = typedArrayObtainStyledAttributes.getResourceId(p099h.j.f36345N, 0);
        this.f20137O = typedArrayObtainStyledAttributes.getResourceId(p099h.j.f36325J, 0);
        this.f20138P = typedArrayObtainStyledAttributes.getBoolean(p099h.j.f36340M, true);
        this.f20145d = typedArrayObtainStyledAttributes.getDimensionPixelSize(p099h.j.f36315H, 0);
        typedArrayObtainStyledAttributes.recycle();
        rVar.h(1);
    }

    static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    private void b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    private ViewGroup h(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    private int i() {
        int i10 = this.f20133K;
        if (i10 == 0) {
            return this.f20132J;
        }
        return this.f20139Q == 1 ? i10 : this.f20132J;
    }

    private void o(ViewGroup viewGroup, View view, int i10, int i11) {
        View viewFindViewById = this.f20144c.findViewById(p099h.f.f36238w);
        View viewFindViewById2 = this.f20144c.findViewById(p099h.f.f36237v);
        AbstractC1735a0.E0(view, i10, i11);
        if (viewFindViewById != null) {
            viewGroup.removeView(viewFindViewById);
        }
        if (viewFindViewById2 != null) {
            viewGroup.removeView(viewFindViewById2);
        }
    }

    private void t(ViewGroup viewGroup) {
        int i10;
        Button button = (Button) viewGroup.findViewById(R.id.button1);
        this.f20156o = button;
        button.setOnClickListener(this.f20141S);
        if (TextUtils.isEmpty(this.f20157p) && this.f20159r == null) {
            this.f20156o.setVisibility(8);
            i10 = 0;
        } else {
            this.f20156o.setText(this.f20157p);
            Drawable drawable = this.f20159r;
            if (drawable != null) {
                int i11 = this.f20145d;
                drawable.setBounds(0, 0, i11, i11);
                this.f20156o.setCompoundDrawables(this.f20159r, null, null, null);
            }
            this.f20156o.setVisibility(0);
            i10 = 1;
        }
        Button button2 = (Button) viewGroup.findViewById(R.id.button2);
        this.f20160s = button2;
        button2.setOnClickListener(this.f20141S);
        if (TextUtils.isEmpty(this.f20161t) && this.f20163v == null) {
            this.f20160s.setVisibility(8);
        } else {
            this.f20160s.setText(this.f20161t);
            Drawable drawable2 = this.f20163v;
            if (drawable2 != null) {
                int i12 = this.f20145d;
                drawable2.setBounds(0, 0, i12, i12);
                this.f20160s.setCompoundDrawables(this.f20163v, null, null, null);
            }
            this.f20160s.setVisibility(0);
            i10 |= 2;
        }
        Button button3 = (Button) viewGroup.findViewById(R.id.button3);
        this.f20164w = button3;
        button3.setOnClickListener(this.f20141S);
        if (TextUtils.isEmpty(this.f20165x) && this.f20167z == null) {
            this.f20164w.setVisibility(8);
        } else {
            this.f20164w.setText(this.f20165x);
            Drawable drawable3 = this.f20167z;
            if (drawable3 != null) {
                int i13 = this.f20145d;
                drawable3.setBounds(0, 0, i13, i13);
                this.f20164w.setCompoundDrawables(this.f20167z, null, null, null);
            }
            this.f20164w.setVisibility(0);
            i10 |= 4;
        }
        if (y(this.f20142a)) {
            if (i10 == 1) {
                b(this.f20156o);
            } else if (i10 == 2) {
                b(this.f20160s);
            } else if (i10 == 4) {
                b(this.f20164w);
            }
        }
        if (i10 != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    private void u(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f20144c.findViewById(p099h.f.f36239x);
        this.f20123A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.f20123A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(R.id.message);
        this.f20128F = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f20147f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.f20123A.removeView(this.f20128F);
        if (this.f20148g == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f20123A.getParent();
        int iIndexOfChild = viewGroup2.indexOfChild(this.f20123A);
        viewGroup2.removeViewAt(iIndexOfChild);
        viewGroup2.addView(this.f20148g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    private void v(ViewGroup viewGroup) {
        View viewInflate = this.f20149h;
        if (viewInflate == null) {
            viewInflate = this.f20150i != 0 ? LayoutInflater.from(this.f20142a).inflate(this.f20150i, viewGroup, false) : null;
        }
        boolean z10 = viewInflate != null;
        if (!z10 || !a(viewInflate)) {
            this.f20144c.setFlags(131072, 131072);
        }
        if (!z10) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f20144c.findViewById(p099h.f.f36230o);
        frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        if (this.f20155n) {
            frameLayout.setPadding(this.f20151j, this.f20152k, this.f20153l, this.f20154m);
        }
        if (this.f20148g != null) {
            ((LinearLayout.LayoutParams) ((T.a) viewGroup.getLayoutParams())).weight = 0.0f;
        }
    }

    private void w(ViewGroup viewGroup) {
        if (this.f20129G != null) {
            viewGroup.addView(this.f20129G, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f20144c.findViewById(p099h.f.f36214P).setVisibility(8);
            return;
        }
        this.f20126D = (ImageView) this.f20144c.findViewById(R.id.icon);
        if (TextUtils.isEmpty(this.f20146e) || !this.f20138P) {
            this.f20144c.findViewById(p099h.f.f36214P).setVisibility(8);
            this.f20126D.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        TextView textView = (TextView) this.f20144c.findViewById(p099h.f.f36226k);
        this.f20127E = textView;
        textView.setText(this.f20146e);
        int i10 = this.f20124B;
        if (i10 != 0) {
            this.f20126D.setImageResource(i10);
            return;
        }
        Drawable drawable = this.f20125C;
        if (drawable != null) {
            this.f20126D.setImageDrawable(drawable);
        } else {
            this.f20127E.setPadding(this.f20126D.getPaddingLeft(), this.f20126D.getPaddingTop(), this.f20126D.getPaddingRight(), this.f20126D.getPaddingBottom());
            this.f20126D.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void x() {
        View viewFindViewById;
        ListAdapter listAdapter;
        View viewFindViewById2;
        View viewFindViewById3 = this.f20144c.findViewById(p099h.f.f36236u);
        View viewFindViewById4 = viewFindViewById3.findViewById(p099h.f.f36215Q);
        View viewFindViewById5 = viewFindViewById3.findViewById(p099h.f.f36229n);
        View viewFindViewById6 = viewFindViewById3.findViewById(p099h.f.f36227l);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(p099h.f.f36231p);
        v(viewGroup);
        View viewFindViewById7 = viewGroup.findViewById(p099h.f.f36215Q);
        View viewFindViewById8 = viewGroup.findViewById(p099h.f.f36229n);
        View viewFindViewById9 = viewGroup.findViewById(p099h.f.f36227l);
        ViewGroup viewGroupH = h(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupH2 = h(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupH3 = h(viewFindViewById9, viewFindViewById6);
        u(viewGroupH2);
        t(viewGroupH3);
        w(viewGroupH);
        boolean z10 = viewGroup.getVisibility() != 8;
        boolean z11 = (viewGroupH == null || viewGroupH.getVisibility() == 8) ? 0 : 1;
        boolean z12 = (viewGroupH3 == null || viewGroupH3.getVisibility() == 8) ? false : true;
        if (!z12 && viewGroupH2 != null && (viewFindViewById2 = viewGroupH2.findViewById(p099h.f.f36210L)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (z11 != 0) {
            NestedScrollView nestedScrollView = this.f20123A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View viewFindViewById10 = (this.f20147f == null && this.f20148g == null) ? null : viewGroupH.findViewById(p099h.f.f36213O);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        } else if (viewGroupH2 != null && (viewFindViewById = viewGroupH2.findViewById(p099h.f.f36211M)) != null) {
            viewFindViewById.setVisibility(0);
        }
        ListView listView = this.f20148g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).a(z11, z12);
        }
        if (!z10) {
            View view = this.f20148g;
            if (view == null) {
                view = this.f20123A;
            }
            if (view != null) {
                o(viewGroupH2, view, z11 | (z12 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.f20148g;
        if (listView2 == null || (listAdapter = this.f20130H) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i10 = this.f20131I;
        if (i10 > -1) {
            listView2.setItemChecked(i10, true);
            listView2.setSelection(i10);
        }
    }

    private static boolean y(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(p099h.a.f36115j, typedValue, true);
        return typedValue.data != 0;
    }

    public int c(int i10) {
        TypedValue typedValue = new TypedValue();
        this.f20142a.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView d() {
        return this.f20148g;
    }

    public void e() {
        this.f20143b.setContentView(i());
        x();
    }

    public boolean f(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f20123A;
        return nestedScrollView != null && nestedScrollView.t(keyEvent);
    }

    public boolean g(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f20123A;
        return nestedScrollView != null && nestedScrollView.t(keyEvent);
    }

    public void j(int i10, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.f20140R.obtainMessage(i10, onClickListener);
        }
        if (i10 == -3) {
            this.f20165x = charSequence;
            this.f20166y = message;
            this.f20167z = drawable;
        } else if (i10 == -2) {
            this.f20161t = charSequence;
            this.f20162u = message;
            this.f20163v = drawable;
        } else {
            if (i10 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f20157p = charSequence;
            this.f20158q = message;
            this.f20159r = drawable;
        }
    }

    public void k(View view) {
        this.f20129G = view;
    }

    public void l(int i10) {
        this.f20125C = null;
        this.f20124B = i10;
        ImageView imageView = this.f20126D;
        if (imageView != null) {
            if (i10 == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f20126D.setImageResource(this.f20124B);
            }
        }
    }

    public void m(Drawable drawable) {
        this.f20125C = drawable;
        this.f20124B = 0;
        ImageView imageView = this.f20126D;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f20126D.setImageDrawable(drawable);
            }
        }
    }

    public void n(CharSequence charSequence) {
        this.f20147f = charSequence;
        TextView textView = this.f20128F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void p(CharSequence charSequence) {
        this.f20146e = charSequence;
        TextView textView = this.f20127E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void q(int i10) {
        this.f20149h = null;
        this.f20150i = i10;
        this.f20155n = false;
    }

    public void r(View view) {
        this.f20149h = view;
        this.f20150i = 0;
        this.f20155n = false;
    }

    public void s(View view, int i10, int i11, int i12, int i13) {
        this.f20149h = view;
        this.f20150i = 0;
        this.f20155n = true;
        this.f20151j = i10;
        this.f20152k = i11;
        this.f20153l = i12;
        this.f20154m = i13;
    }
}
