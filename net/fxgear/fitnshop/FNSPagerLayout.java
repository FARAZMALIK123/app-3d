package net.fxgear.fitnshop;

import android.annotation.SuppressLint;
import android.content.Context;
import android.support.v4.view.ViewPager;
import android.support.v4.view.k;
import android.support.v4.widget.SwipeRefreshLayout;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.text.DecimalFormat;
import java.util.ArrayList;
import net.fxgear.fitnshop.c.b;
import net.fxgear.fitnshop.e.c;
import net.fxgear.fitnshop.e.d;

/* compiled from: FNSPagerLayout */
public class FNSPagerLayout extends LinearLayout {
    /* access modifiers changed from: private */
    public TextView A;
    /* access modifiers changed from: private */
    public LayoutInflater B;
    /* access modifiers changed from: private */
    public b C;
    /* access modifiers changed from: private */
    public d.C0037d D;
    /* access modifiers changed from: private */
    public SwipeRefreshLayout E;
    /* access modifiers changed from: private */
    public ArrayList<c.a> F;
    /* access modifiers changed from: private */
    public int G;
    /* access modifiers changed from: private */
    public int H;
    /* access modifiers changed from: private */
    public View I;
    private final int J;
    private final int K;
    private View L;
    /* access modifiers changed from: private */
    public ViewPager M;
    /* access modifiers changed from: private */
    public f N;
    /* access modifiers changed from: private */
    public RadioGroup O;
    /* access modifiers changed from: private */
    public int P;
    /* access modifiers changed from: private */
    public int Q;
    private ViewPager.f R;
    /* access modifiers changed from: private */
    public View.OnClickListener S;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f1063a;

    /* renamed from: b  reason: collision with root package name */
    private final int f1064b;
    private final int c;
    private final int d;
    private final int e;
    private final String f;
    private final String g;
    private final String h;
    private final String i;
    private final String j;
    private final String k;
    private final String l;
    private final String m;
    private final float n;
    private final float o;
    /* access modifiers changed from: private */
    public Context p;
    /* access modifiers changed from: private */
    public net.fxgear.fitnshop.a.d q;
    private int r;
    private int s;
    /* access modifiers changed from: private */
    public String t;
    /* access modifiers changed from: private */
    public String u;
    /* access modifiers changed from: private */
    public int v;
    /* access modifiers changed from: private */
    public ListView w;
    /* access modifiers changed from: private */
    public a x;
    /* access modifiers changed from: private */
    public C0038e y;
    private LinearLayout z;

    /* compiled from: FNSPagerLayout */
    public interface b {
        void a();

        void a(int i);

        void a(ListView listView, int i, int i2);

        void a(d.a.b bVar);

        void a(e eVar, int i);

        boolean a(c.a aVar);

        boolean a(c.a aVar, boolean z);

        void b(int i);

        void b(c.a aVar);
    }

    public e(Context context, int i2, net.fxgear.fitnshop.a.d dVar, String str, int i3) {
        this(context, i2, dVar, -2, -2, str, i3);
    }

    public e(Context context, int i2, net.fxgear.fitnshop.a.d dVar, int i3, int i4, String str, int i5) {
        super(context);
        this.f1063a = e.class.getSimpleName();
        this.f1064b = 2;
        this.c = 0;
        this.d = 1;
        this.e = -1;
        this.f = "KRW";
        this.g = "CNY";
        this.h = "UDS";
        this.i = "원";
        this.j = "元";
        this.k = "US $";
        this.l = "%s%s";
        this.m = "sample";
        this.n = 1.0f;
        this.o = 0.5f;
        this.p = null;
        this.q = null;
        this.r = -2;
        this.s = -2;
        this.t = null;
        this.u = null;
        this.v = 0;
        this.w = null;
        this.x = null;
        this.y = null;
        this.z = null;
        this.A = null;
        this.B = null;
        this.C = null;
        this.D = null;
        this.E = null;
        this.F = null;
        this.G = 0;
        this.K = 200;
        this.R = new ViewPager.f() {
            public void a(int i, float f, int i2) {
            }

            public void b(int i) {
            }

            public void a(int i) {
                e.this.a(i);
            }
        };
        this.S = new View.OnClickListener() {
            public void onClick(View view) {
                int intValue;
                int intValue2;
                int intValue3;
                int id = view.getId();
                if (id != 2131165201) {
                    if (id != 2131165341) {
                        if (id == 2131165419 && e.this.C != null && (intValue3 = ((Integer) view.getTag()).intValue()) >= 0 && intValue3 < e.this.F.size()) {
                            if (e.this.C.a((c.a) e.this.F.get(intValue3))) {
                                ViewGroup viewGroup = (ViewGroup) view.getParent();
                                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                                    View childAt = viewGroup.getChildAt(i);
                                    if (childAt.getId() == 2131165201) {
                                        ((CheckBox) childAt).setChecked(true);
                                        return;
                                    }
                                }
                            }
                        }
                    } else if (e.this.C != null && (intValue2 = ((Integer) view.getTag()).intValue()) >= 0 && intValue2 < e.this.F.size()) {
                        e.this.C.b((c.a) e.this.F.get(intValue2));
                    }
                } else if (e.this.C != null && (intValue = ((Integer) view.getTag()).intValue()) >= 0 && intValue < e.this.F.size()) {
                    CheckBox checkBox = (CheckBox) view;
                    if (!e.this.C.a((c.a) e.this.F.get(intValue), checkBox.isChecked())) {
                        checkBox.setChecked(!checkBox.isChecked());
                    }
                }
            }
        };
        this.p = context;
        this.q = dVar;
        this.r = i3;
        this.s = i4;
        this.u = str;
        this.v = i5;
        this.H = i2;
        this.J = i2;
        inflate(context, 2131296263, this);
        k();
    }

    public void a(b bVar) {
        this.C = bVar;
    }

    @SuppressLint({"ResourceAsColor"})
    private void k() {
        this.B = (LayoutInflater) this.p.getSystemService("layout_inflater");
        this.P = getResources().getDimensionPixelSize(2131034367);
        this.Q = getResources().getDimensionPixelSize(2131034355);
        this.F = new ArrayList<>();
        this.E = (SwipeRefreshLayout) findViewById(2131165411);
        this.E.setColorSchemeResources(2130968672);
        this.E.setProgressBackgroundColor(2130968673);
        this.E.a(true, this.J, this.J + 200);
        this.E.setOnRefreshListener(new SwipeRefreshLayout.b() {
            public void a() {
                e.this.E.setRefreshing(true);
                e.this.c();
            }
        });
        this.w = (ListView) findViewById(2131165391);
        this.y = new C0038e(this.w);
        this.w.setOnScrollListener(new AbsListView.OnScrollListener() {
            public void onScrollStateChanged(AbsListView absListView, int i) {
                if (e.this.C != null) {
                    e.this.C.a(e.this, i);
                }
                if (e.this.E != null && e.this.I != null) {
                    if (i == 0 && e.this.I.getTop() == 0 && e.this.I.getLayoutParams().height == e.this.H) {
                        e.this.E.setEnabled(true);
                    } else {
                        e.this.E.setEnabled(false);
                    }
                }
            }

            public void onScroll(AbsListView absListView, int i, int i2, int i3) {
                if (!(e.this.y == null || e.this.C == null)) {
                    e.this.C.a(e.this.w, i, e.this.y.a(i, i2));
                }
                if (i3 <= 0 || e.this.G <= e.this.F.size() || i + i2 != i3 || e.this.w.getChildAt(i2 - 1).getBottom() != e.this.w.getHeight() || e.this.D != null) {
                    return;
                }
                if (h.d(e.this.p)) {
                    e.this.a(e.this.F.size(), 20, e.this.u, e.this.v);
                } else {
                    e.this.l();
                }
            }
        });
        this.I = new View(this.p);
        this.I.setLayoutParams(new AbsListView.LayoutParams(-1, this.H));
        this.w.addHeaderView(this.I);
        if (h.f1164b.e() && this.r == -1 && this.s == -1) {
            this.L = LayoutInflater.from(getContext()).inflate(2131296313, (ViewGroup) null);
            this.O = (RadioGroup) this.L.findViewById(2131165399);
            this.M = (ViewPager) this.L.findViewById(2131165428);
            this.M.a(this.R);
            this.M.setOnTouchListener(new View.OnTouchListener() {
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    switch (motionEvent.getAction()) {
                        case 0:
                        case 2:
                            e.this.w.requestDisallowInterceptTouchEvent(true);
                            e.this.E.setEnabled(false);
                            break;
                        case 1:
                        case 3:
                            e.this.w.requestDisallowInterceptTouchEvent(false);
                            e.this.E.setEnabled(true);
                            break;
                    }
                    return false;
                }
            });
            this.N = new f();
            this.M.setAdapter(this.N);
            this.L.setLayoutParams(new AbsListView.LayoutParams(-1, this.M.getLayoutParams().height));
            this.w.addHeaderView(this.L);
        }
        this.x = new a();
        this.w.setAdapter(this.x);
        this.A = (TextView) findViewById(2131165390);
        this.A.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public void a(int i2) {
        int id;
        String str = this.f1063a;
        Log.d(str, "SetViewPageRadioIndex()+, index : " + i2);
        if (this.O != null && i2 < this.O.getChildCount() && i2 >= 0 && (id = this.O.getChildAt(i2).getId()) != -1) {
            this.O.check(id);
        }
    }

    /* access modifiers changed from: private */
    public void l() {
        if (this.p instanceof FitNShopMainActivity) {
            ((FitNShopMainActivity) this.p).a((b.a) new b.a() {
                public void a(net.fxgear.fitnshop.c.b bVar) {
                    bVar.dismiss();
                    if (h.d(e.this.p)) {
                        e.this.a(e.this.F.size(), 20, e.this.u, e.this.v);
                    } else {
                        e.this.l();
                    }
                }

                public void b(net.fxgear.fitnshop.c.b bVar) {
                    bVar.dismiss();
                }
            });
        }
    }

    public void a() {
        Log.d(this.f1063a, "ClearClothesItem()+");
        if (this.F != null) {
            this.F.clear();
        }
        this.x.notifyDataSetChanged();
    }

    public void b() {
        Log.d(this.f1063a, "RequestClothesItem()+");
        FitNShopMainActivity fitNShopMainActivity = (FitNShopMainActivity) this.p;
        a((String) null, fitNShopMainActivity.e(), fitNShopMainActivity.g());
    }

    public void a(String str, String str2, int i2) {
        Log.d(this.f1063a, "RequestClothesItem()+");
        this.t = str;
        this.u = str2;
        this.v = i2;
        a(0, 20, this.u, this.v);
    }

    public void c() {
        if (this.N != null) {
            this.N.d();
        }
        if (this.O != null) {
            this.O.removeAllViews();
        }
        if (this.F != null) {
            int i2 = 20;
            if (!this.F.isEmpty()) {
                i2 = this.F.size();
                this.F.clear();
                this.x.notifyDataSetChanged();
            }
            a(0, i2, this.u, this.v);
        }
    }

    public void d() {
        Log.d(this.f1063a, "RefreshCurrentItems()+");
        if (this.w != null) {
            int childCount = this.w.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                d dVar = (d) this.w.getChildAt(i2).getTag();
                if (dVar != null) {
                    for (int i3 = 0; i3 < 2; i3++) {
                        c cVar = dVar.f1115b[i3];
                        if (cVar != null && cVar.f1109b.getVisibility() == 0) {
                            int i4 = cVar.f1108a;
                            if (i4 < 0 || i4 >= this.F.size()) {
                                Log.e(this.f1063a, "ERROR :: index out.");
                            } else {
                                c.a aVar = this.F.get(i4);
                                final RelativeLayout b2 = cVar.e.b();
                                b2.setVisibility(0);
                                String h2 = aVar.h();
                                ImageView a2 = cVar.e.a();
                                if (h2 == null || this.q == null) {
                                    a2.setVisibility(4);
                                } else {
                                    a2.setVisibility(0);
                                    this.q.a(a2, h2, this.P, this.Q, new Runnable() {
                                        public void run() {
                                            b2.setVisibility(4);
                                        }
                                    });
                                }
                                boolean b3 = net.fxgear.fitnshop.d.a(this.p).b(String.valueOf(aVar.a()));
                                cVar.f.setChecked(b3);
                                if (b3) {
                                    String str = this.f1063a;
                                    i.c(str, "[L] RefreshCurrentItemWishlist : current item product id : " + aVar.a());
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* compiled from: FNSPagerLayout */
    private class d {

        /* renamed from: a  reason: collision with root package name */
        LinearLayout f1114a;

        /* renamed from: b  reason: collision with root package name */
        c[] f1115b;

        private d() {
        }
    }

    /* compiled from: FNSPagerLayout */
    private class c {

        /* renamed from: a  reason: collision with root package name */
        int f1108a;

        /* renamed from: b  reason: collision with root package name */
        LinearLayout f1109b;
        RelativeLayout c;
        ImageView d;
        ThumbnailLayout e;
        CheckBox f;
        TextView g;
        TextView h;
        TextView i;

        private c() {
        }
    }

    /* compiled from: FNSPagerLayout */
    private class a extends BaseAdapter {
        public long getItemId(int i) {
            return (long) i;
        }

        public a() {
        }

        public int getCount() {
            if (e.this.F == null) {
                return 0;
            }
            int size = e.this.F.size();
            if (size % 2 == 0) {
                return size / 2;
            }
            return (size / 2) + 1;
        }

        public Object getItem(int i) {
            if (e.this.F == null) {
                return null;
            }
            c.a[] aVarArr = new c.a[2];
            if (e.this.F.size() % 2 == 0) {
                int i2 = i * 2;
                aVarArr[0] = (c.a) e.this.F.get(i2 + 0);
                aVarArr[1] = (c.a) e.this.F.get(i2 + 1);
            } else {
                aVarArr[0] = (c.a) e.this.F.get((i * 2) + 0);
                aVarArr[1] = null;
            }
            return aVarArr;
        }

        public View getView(int i, View view, ViewGroup viewGroup) {
            d dVar;
            int i2 = i * 2;
            int i3 = i2 + 1;
            if (view == null) {
                view = e.this.B.inflate(2131296298, viewGroup, false);
                dVar = new d();
                dVar.f1115b = new c[2];
                dVar.f1115b[0] = new c();
                dVar.f1115b[1] = new c();
                dVar.f1114a = (LinearLayout) view.findViewById(2131165328);
                LinearLayout linearLayout = (LinearLayout) view.findViewById(2131165350);
                LinearLayout linearLayout2 = (LinearLayout) view.findViewById(2131165351);
                e.this.B.inflate(2131296295, linearLayout, true);
                e.this.B.inflate(2131296295, linearLayout2, true);
                a(dVar.f1115b[0], (View) linearLayout);
                a(dVar.f1115b[1], (View) linearLayout2);
                view.setTag(dVar);
            } else {
                dVar = (d) view.getTag();
            }
            if (dVar != null) {
                a((View) dVar.f1114a, i);
                a(dVar.f1115b[0], i2);
                a(dVar.f1115b[1], i3);
            }
            return view;
        }

        private void a(final c cVar, View view) {
            cVar.f1109b = (LinearLayout) view;
            cVar.e = (ThumbnailLayout) view.findViewById(2131165419);
            cVar.f = (CheckBox) view.findViewById(2131165201);
            cVar.c = (RelativeLayout) view.findViewById(2131165341);
            cVar.d = (ImageView) view.findViewById(2131165283);
            cVar.e.setOnClickListener(e.this.S);
            cVar.f.setOnClickListener(e.this.S);
            cVar.c.setOnClickListener(e.this.S);
            cVar.c.setOnTouchListener(new View.OnTouchListener() {
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    switch (motionEvent.getAction()) {
                        case 0:
                            cVar.d.setPressed(true);
                            break;
                        case 1:
                        case 3:
                        case 4:
                            cVar.d.setPressed(false);
                            break;
                    }
                    return false;
                }
            });
            cVar.g = (TextView) view.findViewById(2131165327);
            cVar.h = (TextView) view.findViewById(2131165330);
            cVar.i = (TextView) view.findViewById(2131165332);
        }

        private void a(c cVar, int i) {
            if (i < e.this.F.size()) {
                cVar.f1109b.setVisibility(0);
                c.a aVar = (c.a) e.this.F.get(i);
                cVar.f1108a = i;
                String h = aVar.h();
                final RelativeLayout b2 = cVar.e.b();
                b2.setVisibility(0);
                ImageView a2 = cVar.e.a();
                if (h == null || e.this.q == null) {
                    a2.setVisibility(4);
                } else {
                    a2.setVisibility(0);
                    e.this.q.a(a2, h, e.this.P, e.this.Q, new Runnable() {
                        public void run() {
                            b2.setVisibility(4);
                        }
                    });
                }
                boolean b3 = net.fxgear.fitnshop.d.a(e.this.p).b(String.valueOf(aVar.a()));
                cVar.f.setChecked(b3);
                if (b3) {
                    String s = e.this.f1063a;
                    i.c(s, "[L] SetDataInView(), product id : " + aVar.a());
                }
                cVar.e.setTag(Integer.valueOf(i));
                cVar.f.setTag(Integer.valueOf(i));
                cVar.c.setTag(Integer.valueOf(i));
                if (aVar.k() == 1) {
                    cVar.c.setEnabled(false);
                    cVar.d.setVisibility(4);
                    cVar.i.setText("sample");
                    cVar.i.setAlpha(0.5f);
                } else {
                    cVar.c.setEnabled(true);
                    cVar.d.setVisibility(0);
                    cVar.i.setText(a(aVar.g(), aVar.f()));
                    cVar.i.setAlpha(1.0f);
                }
                cVar.g.setText(aVar.j().toUpperCase());
                cVar.h.setText(aVar.b());
                return;
            }
            cVar.f1109b.setVisibility(4);
            cVar.f1108a = -1;
            ImageView a3 = cVar.e.a();
            a3.setVisibility(4);
            if (e.this.q != null) {
                e.this.q.a(a3, (String) null, (Runnable) null);
            }
            cVar.e.setTag(-1);
            cVar.f.setTag(-1);
            cVar.c.setTag(-1);
            cVar.c.setEnabled(false);
            cVar.d.setVisibility(4);
            cVar.g.setText("");
            cVar.h.setText("");
            cVar.i.setText("");
        }

        private String a(String str, double d) {
            if (str == null) {
                str = "UDS";
            }
            if (str.equals("KRW")) {
                return String.format("%s%s", new Object[]{new DecimalFormat("#,##0").format(d), "원"});
            } else if (str.equals("CNY")) {
                return String.format("%s%s", new Object[]{new DecimalFormat("#,##0.00").format(d), "元"});
            } else {
                return String.format("%s%s", new Object[]{"US $", new DecimalFormat("#,##0.00").format(d)});
            }
        }

        private void a(View view, int i) {
            int i2;
            int i3 = 0;
            if (i == 0) {
                i3 = e.this.getResources().getDimensionPixelSize(2131034369);
            } else if (e.this.G == e.this.F.size() && i == getCount() - 1) {
                i2 = e.this.getResources().getDimensionPixelSize(2131034368);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
                layoutParams.topMargin = i3;
                layoutParams.bottomMargin = i2;
                view.setLayoutParams(layoutParams);
            }
            i2 = 0;
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) view.getLayoutParams();
            layoutParams2.topMargin = i3;
            layoutParams2.bottomMargin = i2;
            view.setLayoutParams(layoutParams2);
        }
    }

    public void e() {
        Log.d(this.f1063a, "GoToTheTopOfList()");
        if (this.w != null) {
            f();
            this.w.setSelection(0);
        }
        if (this.E != null) {
            this.E.setEnabled(true);
        }
    }

    public void f() {
        Log.d(this.f1063a, "StopScroll()");
        if (this.w != null) {
            this.w.smoothScrollBy(0, 0);
        }
    }

    public void g() {
        Log.d(this.f1063a, "StopTask()");
        if (this.D != null) {
            this.D.a();
            this.D = null;
        }
    }

    public boolean h() {
        return this.D != null;
    }

    /* access modifiers changed from: private */
    public void a(int i2, int i3, String str, int i4) {
        String str2 = this.f1063a;
        Log.d(str2, "RequestClothesItem()+, start : " + i2 + ", count : " + i3);
        if (this.D != null) {
            this.D.a();
            this.D = null;
        }
        d.C0037d.a aVar = new d.C0037d.a();
        aVar.d = i2;
        aVar.e = i3;
        aVar.f = str;
        aVar.h = i4;
        if (this.t != null) {
            aVar.f1133a = this.t;
            if (h.f1164b.d()) {
                aVar.f1134b = this.r;
            }
        } else {
            aVar.f1134b = this.r;
            aVar.c = this.s;
        }
        if (h.f1164b.e() && this.r == -1 && this.s == -1 && i2 == 0) {
            aVar.i = true;
        }
        this.D = net.fxgear.fitnshop.e.d.a(aVar, (d.f) new d.f() {
            public void a() {
                if (e.this.C != null) {
                    e.this.C.a();
                }
            }

            /* JADX WARNING: Removed duplicated region for block: B:59:0x01ca  */
            /* JADX WARNING: Removed duplicated region for block: B:69:0x01fe  */
            /* JADX WARNING: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public void a(int r10, java.lang.Object r11) {
                /*
                    r9 = this;
                    net.fxgear.fitnshop.e r0 = net.fxgear.fitnshop.e.this
                    java.lang.String r0 = r0.f1063a
                    java.lang.String r1 = "onFinishNetworkWorking()+"
                    android.util.Log.d(r0, r1)
                    net.fxgear.fitnshop.e r0 = net.fxgear.fitnshop.e.this
                    java.util.ArrayList r0 = r0.F
                    if (r0 != 0) goto L_0x001f
                    net.fxgear.fitnshop.e r10 = net.fxgear.fitnshop.e.this
                    java.lang.String r10 = r10.f1063a
                    java.lang.String r11 = "ERROR :: Layout destroy."
                    android.util.Log.e(r10, r11)
                    return
                L_0x001f:
                    net.fxgear.fitnshop.e r0 = net.fxgear.fitnshop.e.this
                    r1 = 0
                    net.fxgear.fitnshop.e.d.C0037d unused = r0.D = r1
                    net.fxgear.fitnshop.e r0 = net.fxgear.fitnshop.e.this
                    android.support.v4.widget.SwipeRefreshLayout r0 = r0.E
                    r2 = 0
                    if (r0 == 0) goto L_0x0037
                    net.fxgear.fitnshop.e r0 = net.fxgear.fitnshop.e.this
                    android.support.v4.widget.SwipeRefreshLayout r0 = r0.E
                    r0.setRefreshing(r2)
                L_0x0037:
                    r0 = -2
                    r3 = 1
                    if (r10 != r0) goto L_0x01a9
                    if (r11 == 0) goto L_0x019c
                    boolean r0 = r11 instanceof net.fxgear.fitnshop.e.d.C0037d.b
                    if (r0 == 0) goto L_0x019c
                    net.fxgear.fitnshop.e.d$d$b r11 = (net.fxgear.fitnshop.e.d.C0037d.b) r11
                    net.fxgear.fitnshop.e.c r0 = r11.f1136b
                    net.fxgear.fitnshop.e.d$d$a r4 = r11.f1135a
                    int r4 = r4.d
                    if (r4 != 0) goto L_0x00ff
                    net.fxgear.fitnshop.e r4 = net.fxgear.fitnshop.e.this
                    java.util.ArrayList r4 = r4.F
                    boolean r4 = r4.isEmpty()
                    if (r4 != 0) goto L_0x0060
                    net.fxgear.fitnshop.e r4 = net.fxgear.fitnshop.e.this
                    java.util.ArrayList r4 = r4.F
                    r4.clear()
                L_0x0060:
                    net.fxgear.fitnshop.g r4 = net.fxgear.fitnshop.h.f1164b
                    boolean r4 = r4.e()
                    if (r4 == 0) goto L_0x00ff
                    net.fxgear.fitnshop.e.d$a$a r4 = r11.c
                    if (r4 == 0) goto L_0x00ff
                    net.fxgear.fitnshop.e.d$a$a r11 = r11.c
                    net.fxgear.fitnshop.e.d$a$b[] r11 = r11.f1119a
                    if (r11 == 0) goto L_0x00ff
                    int r4 = r11.length
                    if (r4 <= 0) goto L_0x00ff
                    net.fxgear.fitnshop.e r4 = net.fxgear.fitnshop.e.this
                    net.fxgear.fitnshop.e$f r4 = r4.N
                    r4.a((net.fxgear.fitnshop.e.d.a.b[]) r11)
                    net.fxgear.fitnshop.e r4 = net.fxgear.fitnshop.e.this
                    android.widget.RadioGroup r4 = r4.O
                    if (r4 == 0) goto L_0x00ff
                    net.fxgear.fitnshop.e r4 = net.fxgear.fitnshop.e.this
                    android.widget.RadioGroup r4 = r4.O
                    int r4 = r4.getChildCount()
                    int r5 = r11.length
                    if (r5 == r4) goto L_0x00f0
                    if (r4 <= 0) goto L_0x009e
                    net.fxgear.fitnshop.e r4 = net.fxgear.fitnshop.e.this
                    android.widget.RadioGroup r4 = r4.O
                    r4.removeAllViews()
                L_0x009e:
                    net.fxgear.fitnshop.e r4 = net.fxgear.fitnshop.e.this
                    android.content.res.Resources r4 = r4.getResources()
                    r5 = 2131034163(0x7f050033, float:1.7678836E38)
                    int r6 = r4.getDimensionPixelSize(r5)
                    int r5 = r4.getDimensionPixelSize(r5)
                    r7 = 2131034162(0x7f050032, float:1.7678834E38)
                    int r8 = r4.getDimensionPixelSize(r7)
                    int r4 = r4.getDimensionPixelSize(r7)
                    android.widget.RadioGroup$LayoutParams r7 = new android.widget.RadioGroup$LayoutParams
                    r7.<init>(r6, r5)
                    r7.leftMargin = r8
                    r7.rightMargin = r4
                    r4 = 0
                L_0x00c4:
                    int r5 = r11.length
                    if (r4 >= r5) goto L_0x00f0
                    android.widget.RadioButton r5 = new android.widget.RadioButton
                    net.fxgear.fitnshop.e r6 = net.fxgear.fitnshop.e.this
                    android.content.Context r6 = r6.p
                    r5.<init>(r6)
                    r6 = 2131099847(0x7f0600c7, float:1.7812059E38)
                    r5.setBackgroundResource(r6)
                    r5.setButtonDrawable(r1)
                    r5.setClickable(r2)
                    r5.setFocusable(r2)
                    r5.setId(r4)
                    net.fxgear.fitnshop.e r6 = net.fxgear.fitnshop.e.this
                    android.widget.RadioGroup r6 = r6.O
                    r6.addView(r5, r7)
                    int r4 = r4 + 1
                    goto L_0x00c4
                L_0x00f0:
                    net.fxgear.fitnshop.e r11 = net.fxgear.fitnshop.e.this
                    net.fxgear.fitnshop.e r1 = net.fxgear.fitnshop.e.this
                    android.support.v4.view.ViewPager r1 = r1.M
                    int r1 = r1.getCurrentItem()
                    r11.a((int) r1)
                L_0x00ff:
                    if (r0 == 0) goto L_0x0190
                    net.fxgear.fitnshop.e.c$a[] r11 = r0.d
                    net.fxgear.fitnshop.e r1 = net.fxgear.fitnshop.e.this
                    int r0 = r0.c
                    int unused = r1.G = r0
                    if (r11 == 0) goto L_0x011e
                    r0 = 0
                L_0x010d:
                    int r1 = r11.length
                    if (r0 >= r1) goto L_0x011e
                    net.fxgear.fitnshop.e r1 = net.fxgear.fitnshop.e.this
                    java.util.ArrayList r1 = r1.F
                    r3 = r11[r0]
                    r1.add(r3)
                    int r0 = r0 + 1
                    goto L_0x010d
                L_0x011e:
                    net.fxgear.fitnshop.e r11 = net.fxgear.fitnshop.e.this
                    java.util.ArrayList r11 = r11.F
                    boolean r11 = r11.isEmpty()
                    r0 = 8
                    if (r11 == 0) goto L_0x0174
                    net.fxgear.fitnshop.e r11 = net.fxgear.fitnshop.e.this
                    java.lang.String r11 = r11.t
                    if (r11 != 0) goto L_0x014b
                    net.fxgear.fitnshop.e r11 = net.fxgear.fitnshop.e.this
                    android.widget.TextView r11 = r11.A
                    net.fxgear.fitnshop.e r1 = net.fxgear.fitnshop.e.this
                    android.content.res.Resources r1 = r1.getResources()
                    r3 = 2131361917(0x7f0a007d, float:1.83436E38)
                    java.lang.String r1 = r1.getString(r3)
                    r11.setText(r1)
                    goto L_0x0161
                L_0x014b:
                    net.fxgear.fitnshop.e r11 = net.fxgear.fitnshop.e.this
                    android.widget.TextView r11 = r11.A
                    net.fxgear.fitnshop.e r1 = net.fxgear.fitnshop.e.this
                    android.content.res.Resources r1 = r1.getResources()
                    r3 = 2131361936(0x7f0a0090, float:1.8343638E38)
                    java.lang.String r1 = r1.getString(r3)
                    r11.setText(r1)
                L_0x0161:
                    net.fxgear.fitnshop.e r11 = net.fxgear.fitnshop.e.this
                    android.support.v4.widget.SwipeRefreshLayout r11 = r11.E
                    r11.setVisibility(r0)
                    net.fxgear.fitnshop.e r11 = net.fxgear.fitnshop.e.this
                    android.widget.TextView r11 = r11.A
                    r11.setVisibility(r2)
                    goto L_0x0186
                L_0x0174:
                    net.fxgear.fitnshop.e r11 = net.fxgear.fitnshop.e.this
                    android.support.v4.widget.SwipeRefreshLayout r11 = r11.E
                    r11.setVisibility(r2)
                    net.fxgear.fitnshop.e r11 = net.fxgear.fitnshop.e.this
                    android.widget.TextView r11 = r11.A
                    r11.setVisibility(r0)
                L_0x0186:
                    net.fxgear.fitnshop.e r11 = net.fxgear.fitnshop.e.this
                    net.fxgear.fitnshop.e$a r11 = r11.x
                    r11.notifyDataSetChanged()
                    goto L_0x01c8
                L_0x0190:
                    net.fxgear.fitnshop.e r11 = net.fxgear.fitnshop.e.this
                    java.lang.String r11 = r11.f1063a
                    java.lang.String r0 = "ERROR :: clothesInfo data null."
                    android.util.Log.e(r11, r0)
                    goto L_0x01a7
                L_0x019c:
                    net.fxgear.fitnshop.e r11 = net.fxgear.fitnshop.e.this
                    java.lang.String r11 = r11.f1063a
                    java.lang.String r0 = "ERROR :: invalid data"
                    android.util.Log.e(r11, r0)
                L_0x01a7:
                    r2 = 1
                    goto L_0x01c8
                L_0x01a9:
                    r11 = -1
                    if (r10 != r11) goto L_0x01ad
                    goto L_0x01c8
                L_0x01ad:
                    net.fxgear.fitnshop.e r11 = net.fxgear.fitnshop.e.this
                    java.lang.String r11 = r11.f1063a
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    r0.<init>()
                    java.lang.String r1 = "ERROR :: network error, code : "
                    r0.append(r1)
                    r0.append(r10)
                    java.lang.String r0 = r0.toString()
                    android.util.Log.e(r11, r0)
                    goto L_0x01a7
                L_0x01c8:
                    if (r2 == 0) goto L_0x01f6
                    net.fxgear.fitnshop.e r11 = net.fxgear.fitnshop.e.this
                    java.util.ArrayList r11 = r11.F
                    if (r11 == 0) goto L_0x01e5
                    net.fxgear.fitnshop.e r11 = net.fxgear.fitnshop.e.this
                    java.util.ArrayList r11 = r11.F
                    boolean r11 = r11.isEmpty()
                    if (r11 == 0) goto L_0x01df
                    goto L_0x01e5
                L_0x01df:
                    net.fxgear.fitnshop.e r10 = net.fxgear.fitnshop.e.this
                    r10.l()
                    goto L_0x01f6
                L_0x01e5:
                    net.fxgear.fitnshop.e r11 = net.fxgear.fitnshop.e.this
                    net.fxgear.fitnshop.e$b r11 = r11.C
                    if (r11 == 0) goto L_0x01f6
                    net.fxgear.fitnshop.e r11 = net.fxgear.fitnshop.e.this
                    net.fxgear.fitnshop.e$b r11 = r11.C
                    r11.b((int) r10)
                L_0x01f6:
                    net.fxgear.fitnshop.e r10 = net.fxgear.fitnshop.e.this
                    net.fxgear.fitnshop.e$b r10 = r10.C
                    if (r10 == 0) goto L_0x020d
                    net.fxgear.fitnshop.e r10 = net.fxgear.fitnshop.e.this
                    net.fxgear.fitnshop.e$b r10 = r10.C
                    net.fxgear.fitnshop.e r11 = net.fxgear.fitnshop.e.this
                    int r11 = r11.G
                    r10.a((int) r11)
                L_0x020d:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: net.fxgear.fitnshop.e.AnonymousClass8.a(int, java.lang.Object):void");
            }
        });
    }

    public ListView i() {
        return this.w;
    }

    public void j() {
        Log.d(this.f1063a, "FNSPagerLayout DestroyLayout() +");
        if (this.D != null) {
            this.D.a();
            this.D = null;
        }
        if (this.y != null) {
            this.y.a();
            this.y = null;
        }
        if (this.O != null) {
            this.O.removeAllViews();
            this.O = null;
        }
        if (this.N != null) {
            this.N.e();
            this.N = null;
        }
        if (this.M != null) {
            this.M.b(this.R);
            this.M = null;
        }
        if (this.w != null) {
            if (this.L != null) {
                this.w.removeHeaderView(this.L);
                this.L = null;
            }
            if (this.I != null) {
                this.w.removeHeaderView(this.I);
                this.I = null;
            }
            if (this.z != null) {
                this.w.removeFooterView(this.z);
                this.z = null;
            }
            int childCount = this.w.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.w.getChildAt(i2);
                d dVar = (d) childAt.getTag();
                if (!(dVar == null || dVar.f1115b == null)) {
                    for (int i3 = 0; i3 < 2; i3++) {
                        c cVar = dVar.f1115b[i3];
                        cVar.f1109b = null;
                        cVar.e.setOnClickListener((View.OnClickListener) null);
                        cVar.f.setOnClickListener((View.OnClickListener) null);
                        cVar.c.setOnClickListener((View.OnClickListener) null);
                    }
                }
                childAt.setTag((Object) null);
            }
            this.w.setAdapter((ListAdapter) null);
            this.w.setOnTouchListener((View.OnTouchListener) null);
            this.w = null;
        }
        removeAllViews();
        if (this.F != null) {
            this.F.clear();
            this.F = null;
        }
        this.p = null;
        this.q = null;
        this.B = null;
        this.C = null;
        this.E = null;
        this.x = null;
        this.A = null;
        this.S = null;
    }

    @SuppressLint({"UseSparseArrays"})
    /* renamed from: net.fxgear.fitnshop.e$e  reason: collision with other inner class name */
    /* compiled from: FNSPagerLayout */
    private class C0038e {

        /* renamed from: b  reason: collision with root package name */
        private AbsListView f1146b;
        private SparseArray<Integer> c;

        public C0038e(AbsListView absListView) {
            this.f1146b = absListView;
        }

        public int a(int i, int i2) {
            SparseArray<Integer> sparseArray = this.c;
            this.c = new SparseArray<>();
            for (int i3 = 0; i3 < i2; i3++) {
                this.c.put(i + i3, Integer.valueOf(this.f1146b.getChildAt(i3).getTop()));
            }
            if (sparseArray != null) {
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    int keyAt = sparseArray.keyAt(i4);
                    int intValue = sparseArray.get(keyAt).intValue();
                    Integer num = this.c.get(keyAt);
                    if (num != null) {
                        return num.intValue() - intValue;
                    }
                }
            }
            return 0;
        }

        public void a() {
            if (this.c != null) {
                this.c.clear();
                this.c = null;
            }
            this.f1146b = null;
        }
    }

    /* compiled from: FNSPagerLayout */
    private class f extends k {

        /* renamed from: b  reason: collision with root package name */
        private final String f1154b;
        /* access modifiers changed from: private */
        public ArrayList<d.a.b> c;

        public int a(Object obj) {
            return -2;
        }

        private f() {
            this.f1154b = "ViewPagerAdapter";
        }

        /* access modifiers changed from: private */
        public void a(d.a.b[] bVarArr) {
            if (bVarArr != null && bVarArr.length > 0) {
                if (this.c == null) {
                    this.c = new ArrayList<>();
                } else {
                    this.c.clear();
                }
                for (d.a.b add : bVarArr) {
                    this.c.add(add);
                }
                c();
            }
        }

        public void d() {
            if (this.c != null) {
                this.c.clear();
            }
            c();
        }

        public int a() {
            if (this.c != null) {
                return this.c.size();
            }
            return 0;
        }

        public boolean a(View view, Object obj) {
            return view.equals(obj);
        }

        public Object a(View view, final int i) {
            View inflate = ((LayoutInflater) view.getContext().getSystemService("layout_inflater")).inflate(2131296282, (ViewGroup) null);
            inflate.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    if (e.this.C != null && f.this.c != null && i < f.this.c.size()) {
                        e.this.C.a((d.a.b) f.this.c.get(i));
                    }
                }
            });
            if (this.c != null && i < this.c.size()) {
                ImageView imageView = (ImageView) inflate.findViewById(2131165317);
                imageView.setBackgroundColor(-1);
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                e.this.q.a(imageView, this.c.get(i).f1121a, (Runnable) null);
            }
            ((ViewPager) view).addView(inflate);
            return inflate;
        }

        public void a(ViewGroup viewGroup, int i, Object obj) {
            ((ViewPager) viewGroup).removeView((View) obj);
        }

        public void e() {
            if (this.c != null) {
                this.c.clear();
                this.c = null;
            }
        }
    }
}
