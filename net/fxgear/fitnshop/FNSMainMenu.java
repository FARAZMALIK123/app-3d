package net.fxgear.fitnshop;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.ArrayList;
import net.fxgear.a.a;
import net.fxgear.fittingmodenative.f;

public class FNSMainMenu extends RelativeLayout implements View.OnClickListener {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public b f771a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public TextView f772b;
    private TextView c;
    /* access modifiers changed from: private */
    public ListView d;
    private a e;
    private TextView f;
    private final int g = -3;
    /* access modifiers changed from: private */
    public final int h;
    /* access modifiers changed from: private */
    public final int i;
    /* access modifiers changed from: private */
    public int j = -3;
    private View k;
    private TextView l;

    public interface b {
        boolean a();

        boolean a(int i);

        boolean b();

        boolean c();

        void d();

        void e();
    }

    public FNSMainMenu(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Log.i("FNSMainMenu", "FNSMainMenu()+");
        this.h = getResources().getColor(2130968692);
        this.i = getResources().getColor(2130968691);
        this.k = inflate(context, 2131296307, this);
        c();
    }

    private void c() {
        Log.d("FNSMainMenu", "initializeView()+");
        this.f772b = (TextView) findViewById(2131165426);
        this.f772b.setOnClickListener(this);
        this.f772b.setTextColor(this.h);
        if (h.f1164b.c()) {
            this.f772b.setVisibility(4);
        }
        TextView textView = (TextView) findViewById(2131165424);
        SpannableString spannableString = new SpannableString(textView.getText());
        spannableString.setSpan(new UnderlineSpan(), 0, textView.getText().length(), 0);
        textView.setText(spannableString);
        if (h.f1164b.j()) {
            textView.setOnClickListener(this);
        }
        this.c = (TextView) findViewById(2131165425);
        this.c.setOnClickListener(this);
        this.e = new a(getContext());
        this.d = (ListView) findViewById(2131165364);
        this.d.setAdapter(this.e);
        this.d.setSelector(17170445);
        this.d.setOnScrollListener(new AbsListView.OnScrollListener() {
            public void onScrollStateChanged(AbsListView absListView, int i) {
            }

            public void onScroll(AbsListView absListView, int i, int i2, int i3) {
                if (FNSMainMenu.this.d != null && FNSMainMenu.this.d.getChildCount() > 0 && i + i2 == i3 && FNSMainMenu.this.d.getChildAt(i2 - 1).getBottom() == FNSMainMenu.this.d.getHeight() && FNSMainMenu.this.f771a != null) {
                    FNSMainMenu.this.f771a.d();
                }
            }
        });
        this.l = (TextView) findViewById(2131165427);
        a(false);
        d();
        ((Button) findViewById(2131165236)).setOnClickListener(this);
    }

    public void a(b bVar) {
        this.f771a = bVar;
    }

    private void d() {
        String str;
        if (this.f772b.getParent() != null) {
            this.f = new TextView(getContext());
            this.f.setTextColor(-1);
            this.f.setAlpha(0.1f);
            this.f.setTextSize(0, (float) getContext().getResources().getDimensionPixelSize(2131034449));
            switch (h.f1164b.m) {
                case 0:
                    str = "";
                    break;
                case 1:
                    str = "_S";
                    break;
                default:
                    str = "_D";
                    break;
            }
            f.f1467a.getClass();
            this.f.setText(String.format(getResources().getString(2131361947), new Object[]{a(getContext()), h.a(str)}));
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(12);
            layoutParams.leftMargin = getContext().getResources().getDimensionPixelSize(2131034462);
            layoutParams.rightMargin = getContext().getResources().getDimensionPixelSize(2131034462);
            layoutParams.bottomMargin = getContext().getResources().getDimensionPixelSize(2131034461);
            ((ViewGroup) this.f772b.getParent()).addView(this.f, layoutParams);
        }
    }

    public void a(ArrayList<String> arrayList) {
        Log.d("FNSMainMenu", "AddMenuResourceList()+");
        if (arrayList != null) {
            a(true);
            this.e.a(arrayList);
            this.e.notifyDataSetChanged();
        }
    }

    private void a(boolean z) {
        if (z) {
            if (this.l.getVisibility() != 8) {
                this.d.setVisibility(0);
                this.l.setVisibility(8);
            }
        } else if (this.l.getVisibility() != 0) {
            this.d.setVisibility(8);
            this.l.setVisibility(0);
        }
    }

    private String a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            if (packageInfo != null) {
                return packageInfo.versionName;
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("FNSMainMenu", "NameNotFoundException");
            return null;
        }
    }

    public void a() {
        this.f772b.setTextColor(this.h);
        int childCount = this.d.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.d.getChildAt(i2);
            if (!(childAt == null || childAt.getTag() == null)) {
                ((a.C0026a) childAt.getTag()).f778a.setTextColor(this.i);
            }
        }
        this.j = -3;
    }

    public void a(String str) {
        a.C0026a aVar;
        if (str != null) {
            this.f772b.setTextColor(this.i);
            int count = this.e.getCount();
            int i2 = 0;
            while (true) {
                if (i2 >= count) {
                    break;
                } else if (str.equals((String) this.e.getItem(i2))) {
                    this.j = i2;
                    break;
                } else {
                    i2++;
                }
            }
            int childCount = this.d.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = this.d.getChildAt(i3);
                int i4 = this.i;
                if (!(childAt == null || (aVar = (a.C0026a) childAt.getTag()) == null)) {
                    if (aVar.f778a.getText().equals(str)) {
                        i4 = this.h;
                    }
                    aVar.f778a.setTextColor(i4);
                }
            }
        }
    }

    public void onClick(View view) {
        int id = view.getId();
        if (id != 2131165236) {
            switch (id) {
                case 2131165424:
                    if (this.f771a != null) {
                        this.f771a.e();
                        return;
                    }
                    return;
                case 2131165425:
                    Log.d("FNSMainMenu", "Click main menu footer.");
                    if (this.f771a != null) {
                        this.f771a.b();
                        return;
                    }
                    return;
                case 2131165426:
                    Log.d("FNSMainMenu", "Click main menu header.");
                    if (this.f771a != null && this.f771a.a()) {
                        a();
                        return;
                    }
                    return;
                default:
                    Log.e("FNSMainMenu", "Click unknown view id.");
                    return;
            }
        } else if (this.f771a != null) {
            this.f771a.c();
        }
    }

    public void b() {
        this.f771a = null;
        if (this.f772b != null) {
            this.f772b.setOnClickListener((View.OnClickListener) null);
            this.f772b = null;
        }
        if (this.c != null) {
            this.c.setOnClickListener((View.OnClickListener) null);
            this.c = null;
        }
        if (this.d != null) {
            this.d.setOnItemClickListener((AdapterView.OnItemClickListener) null);
            this.d.setAdapter((ListAdapter) null);
            this.d.setOnScrollListener((AbsListView.OnScrollListener) null);
            int childCount = this.d.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.d.getChildAt(i2);
                if (!(childAt == null || childAt.getTag() == null)) {
                    ((a.C0026a) childAt.getTag()).f778a = null;
                }
            }
            this.d = null;
        }
        if (this.e != null) {
            this.e.a();
            this.e = null;
        }
        this.l = null;
        this.k = null;
    }

    private class a extends BaseAdapter {

        /* renamed from: b  reason: collision with root package name */
        private final String f775b = "MenuListAdpter";
        private LayoutInflater c;
        private ArrayList<String> d;

        public long getItemId(int i) {
            return (long) i;
        }

        public a(Context context) {
            Log.i("MenuListAdpter", "SetResourceList()+");
            this.d = new ArrayList<>();
            this.c = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        public void a() {
            this.c = null;
            this.d.clear();
        }

        public void a(ArrayList<String> arrayList) {
            this.d.addAll(arrayList);
        }

        public int getCount() {
            return this.d.size();
        }

        public Object getItem(int i) {
            return this.d.get(i);
        }

        public View getView(final int i, View view, ViewGroup viewGroup) {
            C0026a aVar;
            if (view == null) {
                view = this.c.inflate(2131296315, viewGroup, false);
                aVar = new C0026a();
                aVar.f778a = (TextView) view.findViewById(a.e.tv_item_title);
                view.setTag(aVar);
            } else {
                aVar = (C0026a) view.getTag();
            }
            if (FNSMainMenu.this.j == i) {
                aVar.f778a.setTextColor(FNSMainMenu.this.h);
            } else {
                aVar.f778a.setTextColor(FNSMainMenu.this.i);
            }
            aVar.f778a.setText(this.d.get(i));
            view.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    C0026a aVar;
                    if (FNSMainMenu.this.f771a != null && FNSMainMenu.this.f771a.a(i)) {
                        FNSMainMenu.this.f772b.setTextColor(FNSMainMenu.this.i);
                        int childCount = FNSMainMenu.this.d.getChildCount();
                        for (int i = 0; i < childCount; i++) {
                            View childAt = FNSMainMenu.this.d.getChildAt(i);
                            int e = FNSMainMenu.this.i;
                            if (!(childAt == null || view == null)) {
                                if (childAt.equals(view)) {
                                    aVar = (C0026a) view.getTag();
                                    e = FNSMainMenu.this.h;
                                } else {
                                    aVar = (C0026a) childAt.getTag();
                                }
                                if (aVar != null) {
                                    aVar.f778a.setTextColor(e);
                                }
                            }
                        }
                    }
                }
            });
            return view;
        }

        /* renamed from: net.fxgear.fitnshop.FNSMainMenu$a$a  reason: collision with other inner class name */
        public class C0026a {

            /* renamed from: a  reason: collision with root package name */
            public TextView f778a;

            public C0026a() {
            }
        }
    }
}
