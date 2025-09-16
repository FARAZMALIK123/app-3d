package net.fxgear.fitnshop;

import android.content.Context;
import android.graphics.Typeface;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import net.fxgear.GlobalDefine;
import net.fxgear.fitnshop.a.f;
import net.fxgear.fitnshop.e.b;

/* compiled from: CustomResizeViewListAdpter */
public class CustomResizeViewListAdapter extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    private final String f946a = "CustomResizeViewListAdpter";

    /* renamed from: b  reason: collision with root package name */
    private Context f947b;
    private f c;
    private View.OnClickListener d;
    private ArrayList<a> e;
    private View f;
    private View g;
    private int h = 0;
    private int[] i = {2130968621, 2130968622, 2130968623, 2130968624};

    public long getItemId(int i2) {
        return (long) i2;
    }

    public int getViewTypeCount() {
        return 3;
    }

    public c(Context context, f fVar) {
        this.f947b = context;
        this.c = fVar;
        this.e = new ArrayList<>();
    }

    public void a(int i2, String str, String str2, int i3, int i4, String str3, int i5, int i6, int i7, int i8, float f2, boolean z, String str4, String str5, int i9, int i10) {
        Log.i("CustomResizeViewListAdpter", "AddData()");
        ArrayList<a> arrayList = this.e;
        a aVar = r0;
        a aVar2 = new a(i2, str, str2, i3, i4, str3, i5, i6, i7, i8, f2, z, str4, str5, i9, i10);
        arrayList.add(aVar);
    }

    public void a(View view) {
        this.f = view;
    }

    public void b(View view) {
        this.g = view;
    }

    public void a(View.OnClickListener onClickListener) {
        this.d = onClickListener;
    }

    public void a(int i2) {
        this.h = i2;
    }

    public int getCount() {
        if (this.e != null) {
            return this.e.size();
        }
        Log.e("CustomResizeViewListAdpter", "getCount(), DataList is null!");
        return -1;
    }

    public Object getItem(int i2) {
        if (this.e == null) {
            Log.e("CustomResizeViewListAdpter", "getItem(), DataList is null!");
            return null;
        } else if (i2 >= 0 && i2 < this.e.size()) {
            return this.e.get(i2);
        } else {
            Log.e("CustomResizeViewListAdpter", "getItem(), index is wrong, position = " + i2 + ", dataList size = " + this.e.size());
            return null;
        }
    }

    public int getItemViewType(int i2) {
        if (i2 == 0) {
            return 0;
        }
        return i2 == getCount() - 1 ? 1 : 2;
    }

    public float b(int i2) {
        if (this.e == null) {
            Log.e("CustomResizeViewListAdpter", "GetItemMaxHeight(), DataList is null!");
            return GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
        } else if (i2 >= 0 && i2 < this.e.size()) {
            return (float) this.e.get(i2).j();
        } else {
            Log.e("CustomResizeViewListAdpter", "GetItemMaxHeight(), index is wrong, index = " + i2 + ", dataList size = " + this.e.size());
            return GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
        }
    }

    public int c(int i2) {
        if (this.e == null || i2 <= 0 || i2 >= this.e.size()) {
            return -2;
        }
        return this.e.get(i2).b();
    }

    public String d(int i2) {
        if (this.e == null || i2 <= 0 || i2 >= this.e.size()) {
            return null;
        }
        return this.e.get(i2).c();
    }

    public void a(int i2, b.a aVar) {
        if (aVar != null && this.e != null && i2 > 0 && i2 < this.e.size()) {
            this.e.get(i2).a(aVar);
        }
    }

    public b.a e(int i2) {
        if (this.e == null || i2 <= 0 || i2 >= this.e.size()) {
            return null;
        }
        return this.e.get(i2).o();
    }

    public View getView(int i2, View view, ViewGroup viewGroup) {
        CustomResizeView bVar;
        Log.i("CustomResizeViewListAdpter", "getView(), position = " + i2);
        int itemViewType = getItemViewType(i2);
        if (this.f != null && itemViewType == 0) {
            return this.f;
        }
        if (this.g == null || itemViewType != 1) {
            a aVar = this.e.get(i2);
            if (view == null || !(view instanceof CustomResizeView)) {
                Log.i("CustomResizeViewListAdpter", "getView(), make new view");
                bVar = new CustomResizeView(this.f947b, aVar.j(), aVar.k(), aVar.l(), aVar.m());
            } else {
                Log.i("CustomResizeViewListAdpter", "getView(), recycle view");
                bVar = (CustomResizeView) view;
            }
            if (i2 < this.h) {
                bVar.a(1.0f);
            } else if (i2 > this.h) {
                bVar.a((float) GlobalDefine.DEFAULT_AUTO_FILTER_VALUE);
            }
            bVar.a(aVar.n(), (Typeface) null);
            bVar.a(aVar.e(), aVar.f(), aVar.h(), aVar.i());
            bVar.setOnClickListener(this.d);
            bVar.setTag(Integer.valueOf(i2));
            bVar.a(this.f947b.getResources().getColor(this.i[i2 % this.i.length]));
            HashMap hashMap = new HashMap();
            hashMap.put("key_background_url", aVar.d());
            hashMap.put("key_logo_url", aVar.g());
            this.c.a((HashMap<String, Object>) hashMap, bVar);
            return bVar;
        }
        View view2 = this.g;
        a aVar2 = this.e.get(i2);
        if (i2 <= this.h) {
            return view2;
        }
        AbsListView.LayoutParams layoutParams = (AbsListView.LayoutParams) this.g.getLayoutParams();
        layoutParams.height = aVar2.k() * 2;
        this.g.setLayoutParams(layoutParams);
        return view2;
    }

    public void a() {
        if (this.e != null) {
            int size = this.e.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.e.get(i2).a();
            }
            this.e.clear();
            this.e = null;
        }
        if (this.d != null) {
            this.d = null;
        }
        if (this.f947b != null) {
            this.f947b = null;
        }
    }

    /* compiled from: CustomResizeViewListAdpter */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f948a;

        /* renamed from: b  reason: collision with root package name */
        private int f949b;
        private String c;
        private b.a d;
        private String e;
        private int f;
        private int g;
        private String h;
        private int i;
        private int j;
        private int k;
        private int l;
        private float m;
        private boolean n;
        private String o;
        private String p;
        private int q;
        private int r;

        public a(c cVar, int i2, String str, String str2, int i3, int i4, String str3, int i5, int i6, int i7, int i8, float f2, boolean z, String str4, String str5, int i9, int i10) {
            this.f948a = cVar;
            this.f949b = i2;
            this.c = str;
            this.e = str2;
            this.f = i3;
            this.g = i4;
            this.h = str3;
            this.i = i5;
            this.j = i6;
            this.k = i7;
            this.l = i8;
            this.m = f2;
            this.n = z;
            this.o = str4;
            this.p = str5;
            this.q = i9;
            this.r = i10;
        }

        public void a() {
            this.e = null;
            this.f = 0;
            this.g = 0;
            this.h = null;
            this.i = 0;
            this.j = 0;
            this.k = 0;
            this.l = 0;
            this.m = GlobalDefine.DEFAULT_AUTO_FILTER_VALUE;
            this.o = null;
            this.p = null;
            this.q = 0;
            this.r = 0;
            this.f949b = 0;
            this.c = null;
            this.d = null;
        }

        public int b() {
            return this.f949b;
        }

        public String c() {
            return this.c;
        }

        public String d() {
            return this.e;
        }

        public int e() {
            return this.f;
        }

        public int f() {
            return this.g;
        }

        public String g() {
            return this.h;
        }

        public int h() {
            return this.i;
        }

        public int i() {
            return this.j;
        }

        public int j() {
            return this.k;
        }

        public int k() {
            return this.l;
        }

        public float l() {
            return this.m;
        }

        public boolean m() {
            return this.n;
        }

        public String n() {
            return this.o;
        }

        public void a(b.a aVar) {
            this.d = aVar;
        }

        public b.a o() {
            return this.d;
        }
    }
}
