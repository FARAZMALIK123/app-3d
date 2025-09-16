package net.fxgear.fitnshop.d;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.support.v4.view.ViewPager;
import android.support.v4.view.k;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.Button;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.ArrayList;
import net.fxgear.GlobalDefine;
import net.fxgear.a.a;
import net.fxgear.fitnshop.FitNShopMainActivity;
import net.fxgear.fitnshop.c.b;
import net.fxgear.fitnshop.c.e;
import net.fxgear.fitnshop.d;
import net.fxgear.fitnshop.e;
import net.fxgear.fitnshop.e.b;
import net.fxgear.fitnshop.e.c;
import net.fxgear.fitnshop.e.d;
import net.fxgear.fitnshop.e.f;
import net.fxgear.fitnshop.h;
import net.fxgear.fitnshop.i;

/* compiled from: ClothesListFragment */
public class ClothesListFragment extends b implements View.OnClickListener {
    public static final String d = "c";
    /* access modifiers changed from: private */
    public b.a A;
    /* access modifiers changed from: private */
    public b.a.C0035a B;
    /* access modifiers changed from: private */
    public net.fxgear.fitnshop.c.a C;
    private String[] D;
    /* access modifiers changed from: private */
    public int E = 0;
    /* access modifiers changed from: private */
    public int F = 0;
    /* access modifiers changed from: private */
    public Button G;
    private ViewPager.f H = new ViewPager.f() {
        public void a(int i, float f, int i2) {
        }

        public void a(int i) {
            c.this.d(i);
            if (!h.d(c.this.getActivity().getApplicationContext())) {
                c.this.t.setVisibility(0);
                c.this.y.setVisibility(8);
            }
        }

        public void b(int i) {
            if (i == 1 && c.this.E != 0) {
                c.this.h();
            }
        }
    };
    private e.b I = new e.b() {
        public boolean a(c.a aVar, boolean z) {
            boolean z2;
            boolean z3;
            int i;
            String str = c.d;
            i.c(str, "OnClickClothesInWishList() brandID : " + aVar.i() + ", brand : " + aVar.j() + ", wishlist : " + z);
            String str2 = "w";
            if (c.this.getActivity() instanceof FitNShopMainActivity) {
                String e = ((FitNShopMainActivity) c.this.getActivity()).e();
                if (e.equals(GlobalDefine.GENDER_MAN_STRING)) {
                    str2 = m.d;
                } else if (e.equals("girl")) {
                    str2 = "kw";
                } else if (e.equals("boy")) {
                    str2 = "km";
                }
            }
            if (z) {
                f.a("WISH_ADD_CLI", str2 + aVar.a());
                d a2 = d.a(c.this.getActivity().getApplicationContext());
                int f = h.f1164b.f();
                if (f >= 0) {
                    a2.d();
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (f != 0) {
                    boolean z4 = aVar.k() == 1;
                    if (!h.f1164b.h()) {
                        if (aVar.c().equals(GlobalDefine.GENDER_WOMAN_STRING)) {
                            i = 1;
                        } else {
                            i = aVar.c().equals(GlobalDefine.GENDER_MAN_STRING) ? 2 : 3;
                        }
                        z3 = a2.a(String.valueOf(aVar.a()), aVar.l(), aVar.m(), z4, i, aVar.d() ? 1 : 2);
                    } else {
                        z3 = a2.a(String.valueOf(aVar.a()), aVar.l(), aVar.m(), z4);
                    }
                    if (!z3) {
                        Log.e(c.d, "ERROR :: add item fail.");
                        return false;
                    }
                }
            } else {
                f.a("WISH_REM_CLI", str2 + aVar.a());
                if (!d.a(c.this.getActivity().getApplicationContext()).a(String.valueOf(aVar.a()))) {
                    Log.e(c.d, "ERROR :: remove item fail.");
                    return false;
                }
                z2 = false;
            }
            c.this.g();
            if (z2) {
                c.this.e();
            }
            return true;
        }

        public boolean a(c.a aVar) {
            boolean z;
            int i;
            int i2;
            int i3;
            String str = c.d;
            i.c(str, "OnClickClothesImage() product_uuid : " + aVar.a());
            if (!(c.this.getActivity() instanceof FitNShopMainActivity)) {
                return false;
            }
            FitNShopMainActivity fitNShopMainActivity = (FitNShopMainActivity) c.this.getActivity();
            String e = fitNShopMainActivity.e();
            String str2 = "w";
            if (e.equals(GlobalDefine.GENDER_MAN_STRING)) {
                str2 = m.d;
            } else if (e.equals("girl")) {
                str2 = "kw";
            } else if (e.equals("boy")) {
                str2 = "km";
            }
            f.a("PRD_THUMBNAIL_CLI", str2 + aVar.a());
            String valueOf = String.valueOf(aVar.a());
            d a2 = d.a((Context) fitNShopMainActivity);
            if (!a2.b(valueOf)) {
                a2.d();
                boolean z2 = aVar.k() == 1;
                if (!h.f1164b.h()) {
                    if (aVar.c().equals(GlobalDefine.GENDER_WOMAN_STRING)) {
                        if (aVar.d()) {
                            i2 = 1;
                        } else {
                            i3 = 1;
                            i = 2;
                            z = a2.a(valueOf, aVar.l(), aVar.m(), z2, i2, i);
                        }
                    } else if (aVar.c().equals(GlobalDefine.GENDER_MAN_STRING)) {
                        if (aVar.d()) {
                            i2 = 2;
                        } else {
                            i3 = 2;
                            i = 2;
                            z = a2.a(valueOf, aVar.l(), aVar.m(), z2, i2, i);
                        }
                    } else if (aVar.d()) {
                        i2 = 3;
                    } else {
                        i3 = 3;
                        i = 2;
                        z = a2.a(valueOf, aVar.l(), aVar.m(), z2, i2, i);
                    }
                    i = 1;
                    z = a2.a(valueOf, aVar.l(), aVar.m(), z2, i2, i);
                } else {
                    z = a2.a(valueOf, aVar.l(), aVar.m(), z2);
                }
                if (!z) {
                    Log.e(c.d, "ERROR :: add item fail.");
                    return false;
                }
            }
            c.this.g();
            fitNShopMainActivity.a("fitting", valueOf, c.d);
            return true;
        }

        public void b(c.a aVar) {
            String str = c.d;
            i.c(str, "OnClickClothesDescription() item_url : " + aVar.e());
            if (c.this.getActivity() instanceof FitNShopMainActivity) {
                FitNShopMainActivity fitNShopMainActivity = (FitNShopMainActivity) c.this.getActivity();
                String e = fitNShopMainActivity.e();
                String str2 = "w";
                if (e.equals(GlobalDefine.GENDER_MAN_STRING)) {
                    str2 = m.d;
                } else if (e.equals("girl")) {
                    str2 = "kw";
                } else if (e.equals("boy")) {
                    str2 = "km";
                }
                f.a("PRD_DETAIL_CLI", str2 + aVar.a());
                if (fitNShopMainActivity.a(aVar.e(), false)) {
                    f.a("PRD_DETAIL_CLI_STATUS", "SUC");
                } else {
                    f.a("PRD_DETAIL_CLI_STATUS", "NETERR");
                }
            }
        }

        public void a(d.a.b bVar) {
            if (bVar != null && (c.this.getActivity() instanceof FitNShopMainActivity)) {
                ((FitNShopMainActivity) c.this.getActivity()).a(bVar.c, false);
            }
        }

        public void a() {
            if (c.this.C == null) {
                net.fxgear.fitnshop.c.a unused = c.this.C = new net.fxgear.fitnshop.c.a(c.this.getActivity(), 0);
            }
            c.this.C.show();
        }

        public void a(int i) {
            if (c.this.C != null) {
                if (c.this.C.isShowing()) {
                    c.this.C.dismiss();
                }
                net.fxgear.fitnshop.c.a unused = c.this.C = null;
            }
        }

        public void b(int i) {
            if (i != -2 && i != -1) {
                c.this.t.setVisibility(0);
                c.this.y.setVisibility(8);
            }
        }

        public void a(ListView listView, int i, int i2) {
            if (i2 < 0) {
                if (c.this.E > (-c.this.F)) {
                    if (c.this.E + i2 < (-c.this.F)) {
                        int unused = c.this.E = -c.this.F;
                    } else {
                        int unused2 = c.this.E = c.this.E + i2;
                    }
                } else if (c.this.E < (-c.this.F)) {
                    int unused3 = c.this.E = -c.this.F;
                }
            } else if (i2 > 0) {
                if (i <= 0) {
                    if (c.this.E < 0) {
                        if (c.this.E + i2 >= 0) {
                            int unused4 = c.this.E = 0;
                        } else {
                            int unused5 = c.this.E = c.this.E + i2;
                        }
                    } else if (c.this.E >= 0) {
                        int unused6 = c.this.E = 0;
                    }
                } else {
                    return;
                }
            }
            if (i == 0) {
                int top = listView.getChildAt(0).getTop();
                if (!((top != 0 && top != c.this.E) || c.this.G == null || c.this.G.getVisibility() == 8)) {
                    c.this.G.setVisibility(8);
                }
            } else if (!(c.this.G == null || c.this.G.getVisibility() == 0)) {
                c.this.G.setVisibility(0);
            }
            if (c.this.g != null) {
                c.this.g.setTranslationY((float) c.this.E);
            }
        }

        public void a(e eVar, int i) {
            View findViewWithTag = c.this.y.findViewWithTag(c.this.z.b(c.this.y.getCurrentItem()));
            if (findViewWithTag != null && (findViewWithTag instanceof e) && findViewWithTag.equals(eVar) && i == 0) {
                c.this.a(eVar.i());
            }
        }
    };
    private final int e = 0;
    /* access modifiers changed from: private */
    public net.fxgear.fitnshop.a.d f;
    /* access modifiers changed from: private */
    public LinearLayout g;
    private RelativeLayout h;
    private RelativeLayout i;
    private RelativeLayout j;
    private RelativeLayout k;
    private TextView l;
    private TextView m;
    private ImageView n;
    private ImageView o;
    private ImageView p;
    private TextView q;
    private TextView r;
    private ImageView s;
    /* access modifiers changed from: private */
    public LinearLayout t;
    private Button u;
    private HorizontalScrollView v;
    private LinearLayout w;
    private LinearLayout.LayoutParams x;
    /* access modifiers changed from: private */
    public ViewPager y;
    /* access modifiers changed from: private */
    public a z;

    public c() {
    }

    public c(net.fxgear.fitnshop.a.d dVar, b.a aVar) {
        this.f = dVar;
        this.A = aVar;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.i(d, "onCreate()+");
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        Log.i(d, "onCreateView()+");
        if (this.c == null) {
            this.c = layoutInflater.inflate(2131296271, viewGroup, false);
            this.x = new LinearLayout.LayoutParams(-2, -1);
            this.x.gravity = 17;
            this.g = (LinearLayout) this.c.findViewById(2131165282);
            this.h = (RelativeLayout) this.c.findViewById(2131165276);
            this.i = (RelativeLayout) this.c.findViewById(2131165277);
            this.j = (RelativeLayout) this.c.findViewById(2131165278);
            this.k = (RelativeLayout) this.c.findViewById(2131165279);
            this.j.setOnClickListener(this);
            this.k.setOnClickListener(this);
            String str = GlobalDefine.GENDER_WOMAN_STRING;
            if (getActivity() instanceof FitNShopMainActivity) {
                FitNShopMainActivity fitNShopMainActivity = (FitNShopMainActivity) getActivity();
                i2 = fitNShopMainActivity.g();
                str = fitNShopMainActivity.f();
            } else {
                i2 = 0;
            }
            View inflate = layoutInflater.inflate(2131296293, this.j);
            this.l = (TextView) inflate.findViewById(2131165417);
            this.n = (ImageView) inflate.findViewById(2131165318);
            this.l.setText(str);
            this.D = getResources().getStringArray(2130771973);
            this.m = (TextView) layoutInflater.inflate(2131296293, this.k).findViewById(2131165417);
            this.m.setText(this.D[i2]);
            this.o = (ImageView) this.c.findViewById(2131165186);
            this.p = (ImageView) this.c.findViewById(2131165185);
            this.q = (TextView) this.c.findViewById(2131165188);
            this.r = (TextView) this.c.findViewById(a.e.action_title);
            this.s = (ImageView) this.c.findViewById(2131165187);
            this.c.findViewById(2131165193).setVisibility(8);
            this.o.setOnClickListener(this);
            this.p.setOnClickListener(this);
            this.q.setOnClickListener(this);
            this.s.setOnClickListener(this);
            if (h.f1164b.d()) {
                this.o.setVisibility(8);
            } else {
                this.o.setVisibility(0);
            }
            this.t = (LinearLayout) this.c.findViewById(2131165342);
            this.u = (Button) this.c.findViewById(2131165231);
            this.u.setOnClickListener(this);
            this.v = (HorizontalScrollView) this.c.findViewById(2131165405);
            this.w = (LinearLayout) this.c.findViewById(2131165348);
            this.y = (ViewPager) this.c.findViewById(2131165428);
            this.z = new a(getActivity());
            this.y.setAdapter(this.z);
            this.y.a(this.H);
            this.y.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                public void onGlobalLayout() {
                    c.this.y.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    if (c.this.f973a == 0 && c.this.A != null) {
                        c.this.a(c.this.A);
                    }
                }
            });
            Button button = (Button) this.c.findViewById(2131165230);
            if (h.f1164b.c()) {
                button.setVisibility(8);
            } else {
                button.setOnClickListener(this);
            }
            this.G = (Button) this.c.findViewById(2131165235);
            this.G.setOnClickListener(this);
            this.G.setVisibility(8);
            Resources resources = getResources();
            this.F = resources.getDimensionPixelSize(2131034132) + resources.getDimensionPixelSize(2131034192);
            this.E = 0;
            g();
        }
        return this.c;
    }

    public void onHiddenChanged(boolean z2) {
        String str = d;
        Log.i(str, "onHiddenChanged()+ " + z2);
        if (!z2) {
            g();
            e();
            if (getActivity() instanceof FitNShopMainActivity) {
                ((FitNShopMainActivity) getActivity()).a(this.A.c());
            }
        }
        super.onHiddenChanged(z2);
    }

    public Animator onCreateAnimator(int i2, boolean z2, int i3) {
        String str = d;
        Log.e(str, "onCreateAnimator()+ enter : " + z2 + ", state : " + this.f973a);
        if (this.f973a == 0) {
            return super.onCreateAnimator(i2, z2, i3);
        }
        final int i4 = this.f973a;
        Animator b2 = b(i4);
        if (b2 != null) {
            b2.addListener(new Animator.AnimatorListener() {
                public void onAnimationCancel(Animator animator) {
                }

                public void onAnimationRepeat(Animator animator) {
                }

                public void onAnimationStart(Animator animator) {
                }

                public void onAnimationEnd(Animator animator) {
                    animator.removeListener(this);
                    if (i4 == 1) {
                        c.this.a(c.this.A);
                    }
                    c.this.f973a = 0;
                }
            });
        }
        return b2;
    }

    public void onResume() {
        super.onResume();
        Log.i(d, "onResume()+");
    }

    public void onPause() {
        Log.i(d, "onPause()+");
        super.onPause();
        View findViewWithTag = this.y.findViewWithTag(this.z.b(this.y.getCurrentItem()));
        if (findViewWithTag != null && (findViewWithTag instanceof e)) {
            e eVar = (e) findViewWithTag;
            eVar.f();
            eVar.g();
        }
    }

    public void onDestroy() {
        if (this.C != null) {
            if (this.C.isShowing()) {
                this.C.dismiss();
            }
            this.C = null;
        }
        this.g = null;
        this.h = null;
        if (this.j != null) {
            this.j.setOnClickListener((View.OnClickListener) null);
            this.j = null;
        }
        if (this.k != null) {
            this.k.setOnClickListener((View.OnClickListener) null);
            this.k = null;
        }
        this.i = null;
        this.l = null;
        this.m = null;
        if (this.o != null) {
            this.o.setOnClickListener((View.OnClickListener) null);
            this.o = null;
        }
        if (this.p != null) {
            this.p.setOnClickListener((View.OnClickListener) null);
            this.p = null;
        }
        if (this.q != null) {
            this.q.setOnClickListener((View.OnClickListener) null);
            this.q = null;
        }
        if (this.s != null) {
            this.s.setOnClickListener((View.OnClickListener) null);
            this.s = null;
        }
        this.r = null;
        if (this.G != null) {
            this.G.setOnClickListener((View.OnClickListener) null);
            this.G = null;
        }
        if (this.u != null) {
            this.u.setOnClickListener((View.OnClickListener) null);
            this.u = null;
        }
        this.t = null;
        if (this.w != null) {
            int childCount = this.w.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.w.getChildAt(i2);
                if (childAt instanceof TextView) {
                    ((TextView) childAt).setOnClickListener((View.OnClickListener) null);
                }
            }
            this.w.removeAllViews();
            this.w = null;
        }
        this.x = null;
        this.v = null;
        if (this.y != null) {
            int childCount2 = this.y.getChildCount();
            for (int i3 = 0; i3 < childCount2; i3++) {
                ((e) this.y.getChildAt(i3)).j();
            }
            this.y.b(this.H);
            this.y = null;
        }
        this.I = null;
        this.H = null;
        if (this.z != null) {
            this.z.d();
            this.z = null;
        }
        this.A = null;
        this.B = null;
        this.f = null;
        super.onDestroy();
    }

    public String a() {
        return d;
    }

    public boolean b() {
        if (h.f1164b.c()) {
            return false;
        }
        this.f973a = 4;
        if (!(getActivity() instanceof FitNShopMainActivity)) {
            return false;
        }
        if (h.f1164b.b()) {
            ((g) ((FitNShopMainActivity) getActivity()).c(g.d)).a(3);
            return false;
        }
        ((f) ((FitNShopMainActivity) getActivity()).c(f.d)).a(3);
        return false;
    }

    public void c() {
        g();
        e();
    }

    public void d() {
        this.t.setVisibility(0);
        this.i.setVisibility(8);
        this.v.setVisibility(8);
        this.y.setVisibility(8);
    }

    public void onClick(View view) {
        switch (view.getId()) {
            case 2131165185:
            case 2131165188:
                if (getActivity() instanceof FitNShopMainActivity) {
                    ((FitNShopMainActivity) getActivity()).a("wishlist", (String) null, d);
                    f.a("FITBTN_CLI", "");
                    return;
                }
                return;
            case 2131165186:
                if (getActivity() instanceof FitNShopMainActivity) {
                    ((FitNShopMainActivity) getActivity()).b();
                    return;
                }
                return;
            case 2131165187:
                View findViewWithTag = this.y.findViewWithTag(this.z.b(this.y.getCurrentItem()));
                if (findViewWithTag != null && (findViewWithTag instanceof e)) {
                    e eVar = (e) findViewWithTag;
                    eVar.f();
                    if (!eVar.h()) {
                        this.f973a = 0;
                        if (getActivity() instanceof FitNShopMainActivity) {
                            ((FitNShopMainActivity) getActivity()).d();
                            f.a("SEARCH_BTN_CLI", "");
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2131165230:
                this.f973a = 4;
                if (getActivity() instanceof FitNShopMainActivity) {
                    FitNShopMainActivity fitNShopMainActivity = (FitNShopMainActivity) getActivity();
                    if (h.f1164b.b()) {
                        ((g) fitNShopMainActivity.c(g.d)).a(3);
                    } else {
                        ((f) fitNShopMainActivity.c(f.d)).a(3);
                    }
                    fitNShopMainActivity.b(d);
                    return;
                }
                return;
            case 2131165231:
                if (h.d(getActivity())) {
                    this.t.setVisibility(8);
                    if (!h.f1164b.c() || this.A != null) {
                        if (this.A != null && this.A.d().length == h.d.length) {
                            if (this.i.getVisibility() != 0) {
                                this.i.setVisibility(0);
                            }
                            if (this.v.getVisibility() != 0) {
                                this.v.setVisibility(0);
                            }
                            if (this.y.getVisibility() != 0) {
                                this.y.setVisibility(0);
                            }
                            View findViewWithTag2 = this.y.findViewWithTag(this.z.b(this.y.getCurrentItem()));
                            if (findViewWithTag2 != null && (findViewWithTag2 instanceof e)) {
                                ((e) findViewWithTag2).c();
                                return;
                            }
                            return;
                        } else if (getActivity() instanceof FitNShopMainActivity) {
                            ((FitNShopMainActivity) getActivity()).c(this.A.b());
                            return;
                        } else {
                            return;
                        }
                    } else if (getActivity() instanceof FitNShopMainActivity) {
                        ((FitNShopMainActivity) getActivity()).a(true);
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case 2131165235:
                View findViewWithTag3 = this.y.findViewWithTag(this.z.b(this.y.getCurrentItem()));
                if (findViewWithTag3 != null && (findViewWithTag3 instanceof e)) {
                    ((e) findViewWithTag3).e();
                    h();
                    return;
                }
                return;
            case 2131165278:
                c(0);
                return;
            case 2131165279:
                c(1);
                return;
            default:
                return;
        }
    }

    private void c(final int i2) {
        if (getActivity() instanceof FitNShopMainActivity) {
            final net.fxgear.fitnshop.c.e eVar = new net.fxgear.fitnshop.c.e(getActivity());
            FitNShopMainActivity fitNShopMainActivity = (FitNShopMainActivity) getActivity();
            if (i2 == 0) {
                String[] d2 = this.A.d();
                ArrayList arrayList = new ArrayList();
                int i3 = 0;
                for (int i4 = 0; i4 < d2.length; i4++) {
                    String str = d2[i4];
                    if (str.equals(fitNShopMainActivity.e())) {
                        i3 = i4;
                    }
                    arrayList.add(fitNShopMainActivity.e(str));
                }
                eVar.a(getActivity().getResources().getString(2131361893));
                eVar.a((String[]) arrayList.toArray(new String[arrayList.size()]), i3);
            } else {
                eVar.a(getActivity().getResources().getString(2131361836));
                eVar.a(this.D, fitNShopMainActivity.g());
            }
            eVar.a((e.c) new e.c() {
                public void a(int i, String str) {
                    String str2 = "SEX_CLI";
                    if (i2 != 0) {
                        str2 = "SORT_CLI";
                    }
                    f.a(str2, "");
                    eVar.dismiss();
                    c.this.a(i2, i, str);
                }
            });
            eVar.show();
        }
    }

    /* access modifiers changed from: private */
    public void a(final int i2, final int i3, final String str) {
        if (getActivity() instanceof FitNShopMainActivity) {
            FitNShopMainActivity fitNShopMainActivity = (FitNShopMainActivity) getActivity();
            if (h.d(fitNShopMainActivity.getApplicationContext())) {
                if (i2 == 0) {
                    if (this.t.getVisibility() != 8) {
                        this.t.setVisibility(8);
                        if (this.i.getVisibility() != 0) {
                            this.i.setVisibility(0);
                        }
                        if (this.v.getVisibility() != 0) {
                            this.v.setVisibility(0);
                        }
                        this.y.setVisibility(0);
                    }
                    fitNShopMainActivity.g(str);
                    this.l.setText(str);
                    String e2 = fitNShopMainActivity.e();
                    a(this.A.a(e2));
                    this.z.a(this.A.b(), this.A.a(e2));
                    this.z.c();
                    this.y.a(0, false);
                    e(0);
                } else {
                    fitNShopMainActivity.b(i3);
                    this.m.setText(str);
                }
                View findViewWithTag = this.y.findViewWithTag(this.z.b(this.y.getCurrentItem()));
                if (findViewWithTag != null && (findViewWithTag instanceof net.fxgear.fitnshop.e)) {
                    int childCount = this.y.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.y.getChildAt(i4);
                        if (childAt != null && (childAt instanceof net.fxgear.fitnshop.e)) {
                            net.fxgear.fitnshop.e eVar = (net.fxgear.fitnshop.e) childAt;
                            if (childAt.equals(findViewWithTag)) {
                                eVar.a(this.I);
                                eVar.a();
                                eVar.b();
                                ListView i5 = eVar.i();
                                if (i5 != null && i5.getChildCount() > 0) {
                                    if (i5.getFirstVisiblePosition() == 0 && i5.getChildAt(0).getTop() == 0) {
                                        if (!(this.G == null || this.G.getVisibility() == 8)) {
                                            this.G.setVisibility(8);
                                        }
                                    } else if (!(this.G == null || this.G.getVisibility() == 0)) {
                                        this.G.setVisibility(0);
                                    }
                                }
                            } else {
                                eVar.a((e.b) null);
                            }
                        }
                    }
                    return;
                }
                return;
            }
            a((Runnable) new Runnable() {
                public void run() {
                    c.this.a(i2, i3, str);
                }
            });
        }
    }

    private void a(final Runnable runnable) {
        if (getActivity() instanceof FitNShopMainActivity) {
            ((FitNShopMainActivity) getActivity()).a((b.a) new b.a() {
                public void a(net.fxgear.fitnshop.c.b bVar) {
                    bVar.dismiss();
                    if (runnable != null) {
                        runnable.run();
                    }
                }

                public void b(net.fxgear.fitnshop.c.b bVar) {
                    bVar.dismiss();
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public void e() {
        View findViewWithTag = this.y.findViewWithTag(this.z.b(this.y.getCurrentItem()));
        if (findViewWithTag != null && (findViewWithTag instanceof net.fxgear.fitnshop.e)) {
            ((net.fxgear.fitnshop.e) findViewWithTag).d();
        }
    }

    public void a(b.a aVar) {
        Log.i(d, "LoadBrandItem()+ ");
        if (aVar == null) {
            Log.d(d, "brandItem is null, check param");
            return;
        }
        this.A = aVar;
        if (this.r != null) {
            this.r.setText(aVar.c());
        }
        this.E = 0;
        this.g.setTranslationY((float) this.E);
        String str = GlobalDefine.GENDER_WOMAN_STRING;
        if (getActivity() instanceof FitNShopMainActivity) {
            FitNShopMainActivity fitNShopMainActivity = (FitNShopMainActivity) getActivity();
            fitNShopMainActivity.a(aVar.c());
            String[] d2 = aVar.d();
            if (d2.length == 1) {
                this.j.setEnabled(false);
                this.l.setEnabled(false);
                this.n.setVisibility(8);
                str = d2[0];
                fitNShopMainActivity.d(str);
            } else if (d2.length > 1) {
                this.j.setEnabled(true);
                this.l.setEnabled(true);
                this.n.setVisibility(0);
                str = fitNShopMainActivity.e();
                if (!aVar.b(str)) {
                    str = d2[0];
                    fitNShopMainActivity.d(str);
                }
            }
            this.l.setText(fitNShopMainActivity.e(str));
        }
        if (!h.d(getActivity().getApplicationContext())) {
            this.t.setVisibility(0);
            this.i.setVisibility(8);
            this.v.setVisibility(8);
            this.y.setVisibility(8);
        } else {
            if (this.i.getVisibility() != 0) {
                this.i.setVisibility(0);
            }
            if (this.v.getVisibility() != 0) {
                this.v.setVisibility(0);
            }
            if (this.y.getVisibility() != 0) {
                this.y.setVisibility(0);
            }
        }
        a(aVar.a(str));
        this.z.a(aVar.b(), aVar.a(str));
        this.z.c();
        this.y.a(0, false);
        d(0);
    }

    private void a(ArrayList<b.a.C0035a> arrayList) {
        int childCount = this.w.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.w.getChildAt(i2);
            if (childAt instanceof TextView) {
                ((TextView) childAt).setOnClickListener((View.OnClickListener) null);
            }
        }
        this.w.removeAllViews();
        if (this.B == null) {
            this.B = new b.a.C0035a(-1, getResources().getString(a.g.category_name_all));
        }
        TextView f2 = f();
        f2.setTag(0);
        f2.setText(this.B.b().toUpperCase());
        Resources resources = getResources();
        this.x.leftMargin = resources.getDimensionPixelSize(2131034185);
        this.x.rightMargin = resources.getDimensionPixelSize(2131034195);
        this.w.addView(f2, this.x);
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            this.x.leftMargin = resources.getDimensionPixelSize(2131034194);
            this.x.rightMargin = resources.getDimensionPixelSize(2131034195);
            int i3 = 0;
            while (i3 < size) {
                TextView f3 = f();
                int i4 = i3 + 1;
                f3.setTag(Integer.valueOf(i4));
                f3.setText(arrayList.get(i3).b().toUpperCase());
                if (i3 == size - 1) {
                    this.x.leftMargin = resources.getDimensionPixelSize(2131034194);
                    this.x.rightMargin = resources.getDimensionPixelSize(2131034191);
                }
                this.w.addView(f3, this.x);
                i3 = i4;
            }
        }
        this.v.scrollTo(0, 0);
    }

    private TextView f() {
        TextView textView = new TextView(getActivity());
        textView.setTextSize(0, (float) getResources().getDimensionPixelSize(2131034193));
        textView.setTypeface(textView.getTypeface(), 1);
        textView.setGravity(17);
        a(textView, false);
        textView.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                c.this.h();
                c.this.a(view);
            }
        });
        return textView;
    }

    private void a(TextView textView, boolean z2) {
        if (textView == null) {
            return;
        }
        if (z2) {
            textView.setTextColor(getResources().getColor(2130968586));
            textView.setBackgroundResource(2131099772);
            return;
        }
        textView.setTextColor(getResources().getColor(2130968587));
        textView.setBackgroundColor(0);
    }

    /* access modifiers changed from: private */
    public void a(final View view) {
        if (h.d(getActivity().getApplicationContext())) {
            if (this.t.getVisibility() != 8) {
                this.t.setVisibility(8);
                if (this.i.getVisibility() != 0) {
                    this.i.setVisibility(0);
                }
                if (this.v.getVisibility() != 0) {
                    this.v.setVisibility(0);
                }
                this.y.setVisibility(0);
            }
            Object tag = view.getTag();
            if (tag == null || !(tag instanceof Integer)) {
                Log.e(d, "ERROR :: Category click... wrong tag type!!!");
                return;
            }
            int intValue = ((Integer) tag).intValue();
            if (intValue >= 0) {
                this.y.a(intValue, false);
            } else {
                Log.e(d, "ERROR :: Invalid index!!!");
            }
        } else {
            a((Runnable) new Runnable() {
                public void run() {
                    c.this.a(view);
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public void d(int i2) {
        String str = d;
        Log.d(str, "LoadPageLayoutWithFocusCategory()+, pageIndex : " + i2);
        e(i2);
        View findViewWithTag = this.y.findViewWithTag(this.z.b(i2));
        if (findViewWithTag != null && (findViewWithTag instanceof net.fxgear.fitnshop.e)) {
            int childCount = this.y.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = this.y.getChildAt(i3);
                if (childAt != null && (childAt instanceof net.fxgear.fitnshop.e)) {
                    net.fxgear.fitnshop.e eVar = (net.fxgear.fitnshop.e) childAt;
                    if (childAt.equals(findViewWithTag)) {
                        eVar.a(this.I);
                        eVar.b();
                        ListView i4 = eVar.i();
                        if (i4 != null && i4.getChildCount() > 0) {
                            if (i4.getFirstVisiblePosition() == 0 && i4.getChildAt(0).getTop() == 0) {
                                if (!(this.G == null || this.G.getVisibility() == 8)) {
                                    this.G.setVisibility(8);
                                }
                            } else if (!(this.G == null || this.G.getVisibility() == 0)) {
                                this.G.setVisibility(0);
                            }
                        }
                    } else {
                        eVar.a((e.b) null);
                    }
                }
            }
        }
    }

    private void e(int i2) {
        Log.d(d, "FocusCategoryScrollView()+");
        int childCount = this.w.getChildCount();
        if (i2 < 0 || i2 >= childCount) {
            String str = d;
            Log.e(str, "ERROR :: IllegalArgumentException, index : " + i2);
            return;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i3 = displayMetrics.widthPixels / 2;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = this.w.getChildAt(i4);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (i4 == i2) {
                    a(textView, true);
                    int left = (textView.getLeft() + (textView.getWidth() / 2)) - i3;
                    String str2 = d;
                    Log.i(str2, "FocusCategoryScrollView() move scroll to " + left);
                    this.v.smoothScrollTo(left, this.v.getScrollY());
                } else {
                    a(textView, false);
                }
            } else {
                Log.e(d, "ERROR :: not TextView!!!");
            }
        }
    }

    /* access modifiers changed from: private */
    public void g() {
        if (this.q != null) {
            h.a((Context) getActivity(), this.q);
        }
    }

    /* access modifiers changed from: private */
    public void a(final ListView listView) {
        int i2;
        int i3;
        int i4;
        if (this.E != (-this.F) && this.E != 0) {
            int i5 = 0;
            if ((-this.E) < this.F / 2) {
                i4 = listView.getChildAt(0).getTop();
                i3 = this.E;
                i2 = 0;
            } else {
                i4 = listView.getChildAt(0).getTop();
                int i6 = -this.F;
                i3 = this.E;
                i2 = i6;
                i5 = -this.F;
            }
            a(i3, i5, 500, (ValueAnimator.AnimatorUpdateListener) new ValueAnimator.AnimatorUpdateListener() {
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int unused = c.this.E = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    if (c.this.g != null) {
                        c.this.g.setTranslationY((float) c.this.E);
                    }
                }
            }).start();
            final int firstVisiblePosition = listView.getFirstVisiblePosition();
            a(i4, i2, 500, (ValueAnimator.AnimatorUpdateListener) new ValueAnimator.AnimatorUpdateListener() {
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    listView.setSelectionFromTop(firstVisiblePosition, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                }
            }).start();
        }
    }

    private ValueAnimator a(int i2, int i3, int i4, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{i2, i3});
        ofInt.addUpdateListener(animatorUpdateListener);
        ofInt.setInterpolator(new AccelerateDecelerateInterpolator());
        ofInt.setDuration((long) i4);
        return ofInt;
    }

    /* access modifiers changed from: private */
    public void h() {
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{this.E, 0});
        ofInt.setInterpolator(new AccelerateDecelerateInterpolator());
        ofInt.setDuration(250);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int unused = c.this.E = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (c.this.g != null) {
                    c.this.g.setTranslationY((float) c.this.E);
                }
            }
        });
        ofInt.start();
    }

    /* compiled from: ClothesListFragment */
    private class a extends k {

        /* renamed from: b  reason: collision with root package name */
        private final String f994b = a.class.getSimpleName();
        private Context c;
        private int d;
        private ArrayList<b.a.C0035a> e;

        public int a(Object obj) {
            return -2;
        }

        public a(Context context) {
            this.c = context;
            this.e = new ArrayList<>();
        }

        public void a(int i, ArrayList<b.a.C0035a> arrayList) {
            if (!this.e.isEmpty()) {
                this.e.clear();
            }
            this.d = i;
            this.e.add(c.this.B);
            if (arrayList != null && !arrayList.isEmpty()) {
                this.e.addAll(arrayList);
            }
        }

        public void d() {
            this.c = null;
            if (this.e != null) {
                this.e.clear();
                this.e = null;
            }
        }

        public int a() {
            return this.e.size();
        }

        public boolean a(View view, Object obj) {
            return view.equals(obj);
        }

        public Object a(ViewGroup viewGroup, int i) {
            int i2;
            String str;
            String str2 = this.f994b;
            Log.e(str2, "instantiateItem : " + i);
            if (c.this.getActivity() instanceof FitNShopMainActivity) {
                FitNShopMainActivity fitNShopMainActivity = (FitNShopMainActivity) c.this.getActivity();
                String e2 = fitNShopMainActivity.e();
                i2 = fitNShopMainActivity.g();
                str = e2;
            } else {
                str = GlobalDefine.GENDER_WOMAN_STRING;
                i2 = 0;
            }
            net.fxgear.fitnshop.e eVar = new net.fxgear.fitnshop.e(this.c, c.this.F, c.this.f, this.d, this.e.get(i).a(), str, i2);
            ((ViewPager) viewGroup).addView(eVar);
            eVar.setTag(b(i));
            return eVar;
        }

        public void a(ViewGroup viewGroup, int i, Object obj) {
            String str = this.f994b;
            Log.e(str, "destroyItem : " + i);
            net.fxgear.fitnshop.e eVar = (net.fxgear.fitnshop.e) obj;
            eVar.a((e.b) null);
            ((ViewPager) viewGroup).removeView(eVar);
            eVar.j();
        }

        public String b(int i) {
            return this.f994b + i;
        }
    }
}
