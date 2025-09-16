package net.fxgear.fitnshop.c;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import java.util.ArrayList;
import net.fxgear.AvatarData;
import net.fxgear.GlobalDefine;
import net.fxgear.a.a;
import net.fxgear.fitnshop.j;
import net.fxgear.fittingmodenative.c;
import net.fxgear.fittingmodenative.e;
import net.fxgear.fittingmodenative.f;
import net.fxgear.util.FXDataManager;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: FittingInitializerDialog */
public class FittingInitializerDialog extends c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    private final String f957a = d.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private final String f958b = "%";
    private TextView c;
    private TextView d;
    private ProgressBar e;
    private Button f;
    /* access modifiers changed from: private */
    public c.e g;
    /* access modifiers changed from: private */
    public a h;

    /* compiled from: FittingInitializerDialog */
    public interface a {
        void a();

        void a(GlobalDefine.Result result);
    }

    public d(Activity activity) {
        super(activity);
        Log.i(this.f957a, "FittingInitializeDialog()");
        requestWindowFeature(1);
        setContentView(2131296267);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        this.c = (TextView) findViewById(a.e.dialog_title_text);
        this.d = (TextView) findViewById(a.e.dialog_progressvalue_text);
        this.e = (ProgressBar) findViewById(a.e.dialog_progressbar);
        this.f = (Button) findViewById(a.e.cancel_button);
        this.f.setOnClickListener(this);
        this.c.setText(getContext().getResources().getString(2131361960));
        this.f.setVisibility(0);
        a(0);
    }

    public void a(String str) {
        this.c.setText(str);
    }

    public void a(a aVar) {
        this.h = aVar;
    }

    /* access modifiers changed from: private */
    public void a(int i) {
        TextView textView = this.d;
        textView.setText(i + "%");
        this.e.setProgress(i);
    }

    public void a() {
        this.g = c.a(getContext(), (c.C0044c) new c.C0044c() {
            public void a() {
                if (d.this.h != null) {
                    d.this.h.a();
                }
            }

            public void a(int i, int i2, int i3) {
                Resources resources = d.this.getContext().getResources();
                String string = resources.getString(2131361960);
                switch (i) {
                    case 0:
                        string = resources.getString(2131361960);
                        break;
                    case 1:
                        string = resources.getString(2131361965);
                        break;
                    case 2:
                    case 3:
                        string = resources.getString(2131361967);
                        break;
                }
                d.this.a(string);
                d.this.a(i3);
            }

            public void a(GlobalDefine.Result result) {
                if (result.resultCode == -1) {
                    Context context = d.this.getContext();
                    d.this.d();
                    d.this.e();
                    d.this.a(context);
                    f.d(context);
                    d.this.c();
                }
                if (d.this.h != null) {
                    d.this.h.a(result);
                }
                c.e unused = d.this.g = null;
                d.this.dismiss();
            }
        });
        show();
    }

    public void b() {
        if (this.g != null) {
            this.g.a();
        }
    }

    /* access modifiers changed from: private */
    public void c() {
        Context context = getContext();
        if (GlobalDefine.GetChangeDefaultRealVideoState(context) == 1) {
            j.a(getContext()).b();
            d();
            GlobalDefine.SetChangeDefaultRealVideoState(context, 2);
        }
    }

    /* access modifiers changed from: private */
    public void d() {
        int i;
        int i2;
        int i3;
        int i4;
        j a2 = j.a(getContext());
        e a3 = e.a(getContext());
        if (!a2.a()) {
            ArrayList<e.c> c2 = a3.c();
            int size = c2.size();
            for (int i5 = 0; i5 < size; i5++) {
                e.c cVar = c2.get(i5);
                if (cVar.d == 1) {
                    if (cVar.f.equals(GlobalDefine.REAL_VIDEO_BODY_SIZE_CUSTOM)) {
                        i4 = 0;
                        i3 = 1;
                        a2.a(cVar.f1465a, cVar.f1466b, cVar.c, i4, i3);
                    } else if (cVar.f1466b != 1 ? !(cVar.f1466b != 2 || (cVar.c != 1 ? cVar.c != 2 || !cVar.f.equals(GlobalDefine.REAL_VIDEO_DEFAULT_SIZE_MAN) : !cVar.f.equals(GlobalDefine.REAL_VIDEO_DEFAULT_SIZE_BOY))) : !(cVar.c != 1 ? cVar.c != 2 || !cVar.f.equals(GlobalDefine.REAL_VIDEO_DEFAULT_SIZE_WOMAN) : !cVar.f.equals(GlobalDefine.REAL_VIDEO_DEFAULT_SIZE_GIRL))) {
                        i4 = 1;
                        i3 = 0;
                        a2.a(cVar.f1465a, cVar.f1466b, cVar.c, i4, i3);
                    }
                }
                i4 = 1;
                i3 = 1;
                a2.a(cVar.f1465a, cVar.f1466b, cVar.c, i4, i3);
            }
            return;
        }
        if (!(a2.a(1, 1) > 0 && a2.a(2, 1) > 0)) {
            ArrayList<e.c> c3 = a3.c();
            int size2 = c3.size();
            for (int i6 = 0; i6 < size2; i6++) {
                e.c cVar2 = c3.get(i6);
                if (cVar2.c == 1) {
                    if (cVar2.d == 1) {
                        if (cVar2.f.equals(GlobalDefine.REAL_VIDEO_BODY_SIZE_CUSTOM)) {
                            i2 = 0;
                            i = 1;
                            a2.a(cVar2.f1465a, cVar2.f1466b, cVar2.c, i2, i);
                        } else if (cVar2.f1466b != 1 ? !(cVar2.f1466b != 2 || !cVar2.f.equals(GlobalDefine.REAL_VIDEO_DEFAULT_SIZE_BOY)) : cVar2.f.equals(GlobalDefine.REAL_VIDEO_DEFAULT_SIZE_GIRL)) {
                            i2 = 1;
                            i = 0;
                            a2.a(cVar2.f1465a, cVar2.f1466b, cVar2.c, i2, i);
                        }
                    }
                    i2 = 1;
                    i = 1;
                    a2.a(cVar2.f1465a, cVar2.f1466b, cVar2.c, i2, i);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void a(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            j a2 = j.a(context);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("gender", 1);
            jSONObject2.put("age", 2);
            jSONObject2.put("real_id", a2.a(1, 2));
            jSONArray.put(jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("gender", 2);
            jSONObject3.put("age", 2);
            jSONObject3.put("real_id", a2.a(2, 2));
            jSONArray.put(jSONObject3);
            jSONObject.put("character_info", jSONArray);
            f.a(context, jSONObject);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    public void e() {
        FXDataManager GetInstance = FXDataManager.GetInstance(getContext());
        net.fxgear.fitnshop.a a2 = net.fxgear.fitnshop.a.a(getContext());
        if (!a2.a()) {
            ArrayList<AvatarData> GetAllAvatarDataList = GetInstance.GetAllAvatarDataList();
            if (GetAllAvatarDataList == null || GetAllAvatarDataList.isEmpty()) {
                f();
            }
            ArrayList<AvatarData> GetAllAvatarDataList2 = GetInstance.GetAllAvatarDataList();
            int size = GetAllAvatarDataList2.size();
            for (int i = 0; i < size; i++) {
                AvatarData avatarData = GetAllAvatarDataList2.get(i);
                a2.a(avatarData.mAvatarID, avatarData.mGender, avatarData.mAge, 1, 0);
            }
            return;
        }
        if (!(a2.a(1, 1) > 0 && a2.a(2, 1) > 0)) {
            ArrayList<AvatarData> GetAvatarDataList = GetInstance.GetAvatarDataList(1, 1);
            ArrayList<AvatarData> GetAvatarDataList2 = GetInstance.GetAvatarDataList(2, 1);
            if ((GetAvatarDataList == null || GetAvatarDataList.isEmpty()) && (GetAvatarDataList2 == null || GetAvatarDataList2.isEmpty())) {
                g();
            }
            ArrayList<AvatarData> GetAllAvatarDataList3 = GetInstance.GetAllAvatarDataList();
            int size2 = GetAllAvatarDataList3.size();
            for (int i2 = 0; i2 < size2; i2++) {
                AvatarData avatarData2 = GetAllAvatarDataList3.get(i2);
                if (avatarData2.mAge == 1) {
                    a2.a(avatarData2.mAvatarID, avatarData2.mGender, avatarData2.mAge, 1, 0);
                }
            }
        }
    }

    private void f() {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("gender", 1);
            jSONObject2.put("age", 2);
            jSONArray.put(jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("gender", 2);
            jSONObject3.put("age", 2);
            jSONArray.put(jSONObject3);
            jSONObject.put("character_info", jSONArray);
            f.b(getContext(), jSONObject);
            g();
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    private void g() {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("gender", 1);
            jSONObject2.put("age", 1);
            jSONArray.put(jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("gender", 2);
            jSONObject3.put("age", 1);
            jSONArray.put(jSONObject3);
            jSONObject.put("character_info", jSONArray);
            f.b(getContext(), jSONObject);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void onClick(View view) {
        if (view.getId() == 2131165240 && this.g != null) {
            this.g.a();
            this.g = null;
        }
    }
}
