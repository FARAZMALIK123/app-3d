package net.fxgear.fitnshop.c;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import net.fxgear.a.a;

/* compiled from: ListDialog */
public class ListDialog extends c {

    /* renamed from: a  reason: collision with root package name */
    private final String f960a = "ListDialog";

    /* renamed from: b  reason: collision with root package name */
    private final float f961b = 0.7f;
    private RelativeLayout c;
    private TextView d;
    private ListView e;
    private b f;
    /* access modifiers changed from: private */
    public ArrayList<String> g;
    /* access modifiers changed from: private */
    public int h;
    /* access modifiers changed from: private */
    public c i;

    /* compiled from: ListDialog */
    public interface c {
        void a(int i, String str);
    }

    public e(Activity activity) {
        super(activity);
        requestWindowFeature(1);
        setContentView(2131296268);
        a();
        Window window = getWindow();
        window.setBackgroundDrawableResource(17170445);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.dimAmount = 0.7f;
        window.setAttributes(attributes);
    }

    private void a() {
        Log.i("ListDialog", "InitializeDialog()+");
        this.f = new b();
        this.g = new ArrayList<>();
        this.c = (RelativeLayout) findViewById(a.e.layout_title_container);
        this.d = (TextView) findViewById(a.e.dialog_title_text);
        this.e = (ListView) findViewById(2131165358);
        this.e.setAdapter(this.f);
        this.e.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                if (e.this.h != i) {
                    int unused = e.this.h = i;
                    int childCount = adapterView.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        a aVar = (a) adapterView.getChildAt(i2);
                        if (i2 == i) {
                            aVar.b(true);
                        } else {
                            aVar.b(false);
                        }
                    }
                    if (e.this.i != null) {
                        e.this.i.a(i, (String) e.this.g.get(i));
                        return;
                    }
                    return;
                }
                ((a) view).b(true);
                e.this.dismiss();
            }
        });
    }

    public void a(c cVar) {
        this.i = cVar;
    }

    public void a(String[] strArr, int i2) {
        this.h = i2;
        this.g.clear();
        this.g.addAll(Arrays.asList(strArr));
        this.f.notifyDataSetChanged();
    }

    public void a(String str) {
        Log.i("ListDialog", "SetTitleText()+, title : " + str);
        if (str != null) {
            if (this.c.getVisibility() != 0) {
                this.c.setVisibility(0);
            }
            this.d.setText(str);
        }
    }

    /* compiled from: ListDialog */
    private class a extends RelativeLayout {

        /* renamed from: b  reason: collision with root package name */
        private final int f964b;
        private final int c;
        private final int d;
        private final int e;
        private TextView f = ((TextView) findViewById(a.e.tv_item_title));
        private boolean g;

        public a(Context context) {
            super(context);
            this.c = context.getResources().getColor(2130968630);
            this.f964b = context.getResources().getColor(2130968629);
            this.d = context.getResources().getColor(2130968645);
            this.e = context.getResources().getColor(2130968646);
            inflate(getContext(), 2131296302, this);
            b(false);
        }

        public void setPressed(boolean z) {
            if (!this.g) {
                a(z);
            }
            if (z) {
                setBackgroundColor(this.e);
            } else {
                setBackgroundColor(this.d);
            }
        }

        public void a(String str) {
            this.f.setText(str);
        }

        /* access modifiers changed from: private */
        public void b(boolean z) {
            this.g = z;
            a(this.g);
        }

        public void a(boolean z) {
            if (z) {
                this.f.setTextColor(this.c);
                this.f.setPaintFlags(this.f.getPaintFlags() | 32);
                setBackgroundColor(this.e);
                return;
            }
            this.f.setTextColor(this.f964b);
            this.f.setPaintFlags(this.f.getPaintFlags() & -33);
            setBackgroundColor(this.d);
        }
    }

    /* compiled from: ListDialog */
    private class b extends BaseAdapter {
        public long getItemId(int i) {
            return (long) i;
        }

        private b() {
        }

        public int getCount() {
            return e.this.g.size();
        }

        public Object getItem(int i) {
            return e.this.g.get(i);
        }

        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = new a(e.this.getContext());
            }
            a aVar = (a) view;
            boolean z = e.this.h == i;
            aVar.a((String) e.this.g.get(i));
            aVar.b(z);
            return view;
        }
    }
}
