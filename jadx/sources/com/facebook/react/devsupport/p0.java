package com.facebook.react.devsupport;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.facebook.react.AbstractC2079l;
import com.facebook.react.AbstractC2081n;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class p0 extends LinearLayout implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final M5.e f29489q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ListView f29490r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final M5.i.a f29491s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final View.OnClickListener f29492t;

    private static final class a extends AsyncTask {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0401a f29493b = new C0401a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Hc.x f29494c = Hc.x.f7138e.a("application/json; charset=utf-8");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final M5.e f29495a;

        /* JADX INFO: renamed from: com.facebook.react.devsupport.p0$a$a, reason: collision with other inner class name */
        public static final class C0401a {
            public /* synthetic */ C0401a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final JSONObject b(M5.j jVar) {
                return new JSONObject(Na.O.l(Ma.v.a("file", jVar.getFile()), Ma.v.a("methodName", jVar.b()), Ma.v.a("lineNumber", Integer.valueOf(jVar.a())), Ma.v.a("column", Integer.valueOf(jVar.getColumn()))));
            }

            private C0401a() {
            }
        }

        public a(M5.e eVar) {
            p026bb.n.g(eVar, "devSupportManager");
            this.f29495a = eVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(M5.j... jVarArr) {
            p026bb.n.g(jVarArr, "stackFrames");
            try {
                String string = Uri.parse(this.f29495a.s()).buildUpon().path("/open-stack-frame").query(null).build().toString();
                p026bb.n.f(string, "toString(...)");
                Hc.z zVar = new Hc.z();
                for (M5.j jVar : jVarArr) {
                    C0401a c0401a = f29493b;
                    if (jVar == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    String string2 = c0401a.b(jVar).toString();
                    p026bb.n.f(string2, "toString(...)");
                    zVar.c(new Hc.B.a().m(string).h(Hc.C.f6795a.b(f29494c, string2)).b()).a();
                }
            } catch (Exception e10) {
                p146k4.a.n("ReactNative", "Could not open stack frame", e10);
            }
            return null;
        }
    }

    private static final class b extends BaseAdapter {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final a f29496s = new a(null);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final String f29497q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final M5.j[] f29498r;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        /* JADX INFO: renamed from: com.facebook.react.devsupport.p0$b$b, reason: collision with other inner class name */
        private static final class C0402b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final TextView f29499a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final TextView f29500b;

            public C0402b(View view) {
                p026bb.n.g(view, "v");
                View viewFindViewById = view.findViewById(AbstractC2079l.f29614x);
                p026bb.n.f(viewFindViewById, "findViewById(...)");
                this.f29499a = (TextView) viewFindViewById;
                View viewFindViewById2 = view.findViewById(AbstractC2079l.f29613w);
                p026bb.n.f(viewFindViewById2, "findViewById(...)");
                this.f29500b = (TextView) viewFindViewById2;
            }

            public final TextView a() {
                return this.f29500b;
            }

            public final TextView b() {
                return this.f29499a;
            }
        }

        public b(String str, M5.j[] jVarArr) {
            p026bb.n.g(str, "title");
            p026bb.n.g(jVarArr, "stack");
            this.f29497q = str;
            this.f29498r = jVarArr;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            return false;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.f29498r.length + 1;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            return i10 == 0 ? this.f29497q : this.f29498r[i10 - 1];
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i10) {
            return i10 == 0 ? 0 : 1;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            TextView textView;
            p026bb.n.g(viewGroup, "parent");
            if (i10 == 0) {
                if (view != null) {
                    textView = (TextView) view;
                } else {
                    View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC2081n.f29783f, viewGroup, false);
                    p026bb.n.e(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
                    textView = (TextView) viewInflate;
                }
                textView.setText(new p308vc.o("\\x1b\\[[0-9;]*m").e(this.f29497q, ""));
                return textView;
            }
            if (view == null) {
                view = LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC2081n.f29782e, viewGroup, false);
                p026bb.n.d(view);
                view.setTag(new C0402b(view));
            }
            M5.j jVar = this.f29498r[i10 - 1];
            Object tag = view.getTag();
            p026bb.n.e(tag, "null cannot be cast to non-null type com.facebook.react.devsupport.RedBoxContentView.StackAdapter.FrameViewHolder");
            C0402b c0402b = (C0402b) tag;
            c0402b.b().setText(jVar.b());
            c0402b.a().setText(u0.f29550a.c(jVar));
            c0402b.b().setTextColor(jVar.c() ? -5592406 : -1);
            c0402b.a().setTextColor(jVar.c() ? -8355712 : -5000269);
            return view;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 2;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int i10) {
            return i10 > 0;
        }
    }

    public static final class c implements M5.i.a {
        c() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(Context context, M5.e eVar, M5.i iVar) {
        super(context);
        p026bb.n.g(eVar, "devSupportManager");
        this.f29489q = eVar;
        this.f29491s = new c();
        this.f29492t = new View.OnClickListener() { // from class: com.facebook.react.devsupport.m0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p0.h(this.f29479q, view);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(p0 p0Var, View view) {
        p0Var.f29489q.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(p0 p0Var, View view) {
        p0Var.f29489q.o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(p0 p0Var, View view) {
        p0Var.getClass();
    }

    public final void d() {
        LayoutInflater.from(getContext()).inflate(AbstractC2081n.f29784g, this);
        ListView listView = (ListView) findViewById(AbstractC2079l.f29583A);
        listView.setOnItemClickListener(this);
        this.f29490r = listView;
        ((Button) findViewById(AbstractC2079l.f29616z)).setOnClickListener(new View.OnClickListener() { // from class: com.facebook.react.devsupport.n0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p0.e(this.f29484q, view);
            }
        });
        ((Button) findViewById(AbstractC2079l.f29615y)).setOnClickListener(new View.OnClickListener() { // from class: com.facebook.react.devsupport.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p0.f(this.f29486q, view);
            }
        });
    }

    public final void g() {
        String strL = this.f29489q.l();
        M5.j[] jVarArrV = this.f29489q.v();
        if (jVarArrV == null) {
            jVarArrV = new M5.j[0];
        }
        if (this.f29489q.r() == null) {
            throw new IllegalStateException("Required value was null.");
        }
        M5.e eVar = this.f29489q;
        Pair pairCreate = Pair.create(strL, jVarArrV);
        p026bb.n.f(pairCreate, "create(...)");
        Pair pairP = eVar.p(pairCreate);
        if (pairP == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Object obj = pairP.first;
        p026bb.n.f(obj, "first");
        Object obj2 = pairP.second;
        p026bb.n.f(obj2, "second");
        i((String) obj, (M5.j[]) obj2);
        this.f29489q.t();
    }

    public final void i(String str, M5.j[] jVarArr) {
        p026bb.n.g(str, "title");
        p026bb.n.g(jVarArr, "stack");
        ListView listView = this.f29490r;
        if (listView == null) {
            p026bb.n.t("stackView");
            listView = null;
        }
        listView.setAdapter((ListAdapter) new b(str, jVarArr));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        p026bb.n.g(view, "view");
        a aVar = new a(this.f29489q);
        Executor executor = AsyncTask.THREAD_POOL_EXECUTOR;
        M5.j[] jVarArr = new M5.j[1];
        ListView listView = this.f29490r;
        if (listView == null) {
            p026bb.n.t("stackView");
            listView = null;
        }
        Object item = listView.getAdapter().getItem(i10);
        p026bb.n.e(item, "null cannot be cast to non-null type com.facebook.react.devsupport.interfaces.StackFrame");
        jVarArr[0] = item;
        aVar.executeOnExecutor(executor, jVarArr);
    }
}
