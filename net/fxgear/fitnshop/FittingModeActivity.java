package net.fxgear.fitnshop;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import net.fxgear.GlobalDefine;
import net.fxgear.a.a;
import net.fxgear.fitnshop.c.a;
import net.fxgear.fitnshop.c.b;
import net.fxgear.fitnshop.e.b;
import net.fxgear.fitnshop.e.d;
import net.fxgear.fittingmodenative.FittingActivity;
import net.fxgear.fittingmodenative.f;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class FittingModeActivity extends FittingActivity {
    public static final boolean NEED_UPDATE_FILE = true;
    private final String FORMAT_PURCHASE_URL = "%s&opt=order&size=%s";
    private final String TAG = FittingModeActivity.class.getSimpleName();
    /* access modifiers changed from: private */
    public a mCircleDialog;
    /* access modifiers changed from: private */
    public d.g mProductItemURLTask;

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        SetStatisticsServerInfo(h.f1164b.o, h.f1164b.v, 1);
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        Log.i(this.TAG, "onResume()+");
        h.b((Activity) this);
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
        Log.i(this.TAG, "onPause()+");
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        if (this.mProductItemURLTask != null) {
            this.mProductItemURLTask.a();
            this.mProductItemURLTask = null;
        }
        if (this.mCircleDialog != null) {
            if (this.mCircleDialog.isShowing()) {
                this.mCircleDialog.dismiss();
            }
            this.mCircleDialog = null;
        }
        super.onDestroy();
    }

    public boolean GetFPSMode() {
        return h.f1164b.g();
    }

    public int GetDefaultMirrorVideoID(int i, int i2) {
        return j.a((Context) this).a(i, i2);
    }

    public int GetDefaultAvatarID(int i, int i2) {
        return net.fxgear.fitnshop.a.a((Context) this).a(i, i2);
    }

    public void OnShowItemList(int i, String str) {
        int i2;
        Log.i(this.TAG, "OnShowAvatarList()+");
        switch (i) {
            case GlobalDefine.RESULT_CODE_ERROR_FAILED_TO_DETECT_ZERO_FACE:
                i2 = 33;
                break;
            case 21:
                i2 = 30;
                break;
            case 22:
                i2 = 31;
                break;
            default:
                String str2 = this.TAG;
                Log.e(str2, "wrong list type: " + i);
                return;
        }
        Intent intent = new Intent(this, FXListActivity.class);
        intent.putExtra("request_code", i2);
        intent.putExtra("json_selected_items_info", str);
        startActivityForResult(intent, i2);
    }

    public void OnBuyClothes(String str) {
        if (str == null || !str.startsWith("order?data=")) {
            Log.e(this.TAG, "ERROR :: invalid parameter!");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str.substring("order?data=".length()));
            ShowBuyWebPage(h.a(jSONObject), h.b(jSONObject));
        } catch (JSONException e) {
            Log.e(this.TAG, "ERROR :: invalid JSON");
            e.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    public void ShowBuyWebPage(final String str, final String str2) {
        if (this.mProductItemURLTask != null) {
            this.mProductItemURLTask.a();
            this.mProductItemURLTask = null;
        }
        if (h.d(getApplicationContext())) {
            this.mProductItemURLTask = d.a(Integer.parseInt(str), (d.f) new d.f() {
                public void a() {
                    if (FittingModeActivity.this.mCircleDialog == null) {
                        a unused = FittingModeActivity.this.mCircleDialog = new a(FittingModeActivity.this, 0);
                    }
                    FittingModeActivity.this.mCircleDialog.show();
                }

                public void a(int i, Object obj) {
                    d.g unused = FittingModeActivity.this.mProductItemURLTask = null;
                    if (FittingModeActivity.this.mCircleDialog != null) {
                        if (FittingModeActivity.this.mCircleDialog.isShowing()) {
                            FittingModeActivity.this.mCircleDialog.dismiss();
                        }
                        a unused2 = FittingModeActivity.this.mCircleDialog = null;
                    }
                    if (obj != null && (obj instanceof String)) {
                        String format = String.format("%s&opt=order&size=%s", new Object[]{(String) obj, str2});
                        if (h.f1164b.k()) {
                            Intent intent = new Intent(FittingModeActivity.this, FitNShopMainActivity.class);
                            intent.setFlags(131072);
                            intent.putExtra("extra_to_app_mode", "buy_item");
                            intent.putExtra("extra_url", format);
                            FittingModeActivity.this.startActivity(intent);
                            FittingModeActivity.this.finish();
                            return;
                        }
                        Intent intent2 = new Intent(FittingModeActivity.this, WebActivity.class);
                        intent2.putExtra("extra_url", format);
                        FittingModeActivity.this.startActivity(intent2);
                    }
                }
            });
        } else {
            ShowNetworkErrorDialog(new b.a() {
                public void a(b bVar) {
                    bVar.dismiss();
                    FittingModeActivity.this.ShowBuyWebPage(str, str2);
                }

                public void b(b bVar) {
                    bVar.dismiss();
                }
            });
        }
    }

    public ArrayList<String> OnRemoveClothes(String str) {
        if (str == null || !str.contains("remove_wishlist?data=")) {
            return null;
        }
        Context applicationContext = getApplicationContext();
        try {
            String a2 = h.a(new JSONObject(str.substring("remove_wishlist?data=".length())));
            if (a2 != null) {
                d.a(applicationContext).a(a2);
                return null;
            }
            Log.d(this.TAG, "Not found productUUID.");
            return null;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0086  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String OnEnterToFitRoom(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = r6.TAG
            java.lang.String r1 = "onEnterToFitRoom()+"
            android.util.Log.i(r0, r1)
            android.content.Intent r0 = r6.getIntent()
            android.content.Context r1 = r6.getApplicationContext()
            r2 = 0
            if (r0 == 0) goto L_0x007c
            java.lang.String r3 = "extra_mode"
            boolean r3 = r0.hasExtra(r3)
            if (r3 == 0) goto L_0x0074
            java.lang.String r3 = "extra_mode"
            java.lang.String r3 = r0.getStringExtra(r3)
            java.lang.String r4 = "extra_product_uuid"
            java.lang.String r4 = r0.getStringExtra(r4)
            java.lang.String r5 = "extra_character"
            java.lang.String r5 = r0.getStringExtra(r5)
            java.lang.String r4 = net.fxgear.fitnshop.h.a(r1, r3, r4, r5)
            if (r3 == 0) goto L_0x0084
            java.lang.String r5 = "fitting"
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L_0x0084
            java.lang.String r3 = "extra_from"
            boolean r3 = r0.hasExtra(r3)
            if (r3 == 0) goto L_0x0084
            java.lang.String r3 = "extra_from"
            java.lang.String r0 = r0.getStringExtra(r3)
            if (r0 == 0) goto L_0x0084
            java.lang.String r3 = "SUC_ON_REAL"
            if (r7 == 0) goto L_0x0058
            java.lang.String r5 = "avatar"
            boolean r7 = r7.equals(r5)
            if (r7 == 0) goto L_0x0058
            java.lang.String r3 = "SUC_ON_AVATAR"
        L_0x0058:
            java.lang.String r7 = net.fxgear.fitnshop.d.c.d
            boolean r7 = r0.equals(r7)
            if (r7 == 0) goto L_0x0066
            java.lang.String r7 = "PRD_THUMBNAIL_CLI_STATUS"
            net.fxgear.fitnshop.e.f.a((java.lang.String) r7, (java.lang.String) r3)
            goto L_0x0084
        L_0x0066:
            java.lang.String r7 = net.fxgear.fitnshop.d.k.d
            boolean r7 = r0.equals(r7)
            if (r7 == 0) goto L_0x0084
            java.lang.String r7 = "SEARCH_PRD_THUMBNAIL_CLI_STATUS"
            net.fxgear.fitnshop.e.f.a((java.lang.String) r7, (java.lang.String) r3)
            goto L_0x0084
        L_0x0074:
            java.lang.String r7 = r6.TAG
            java.lang.String r0 = "ERROR :: mode not exist"
            android.util.Log.e(r7, r0)
            goto L_0x0083
        L_0x007c:
            java.lang.String r7 = r6.TAG
            java.lang.String r0 = "ERROR :: intent null"
            android.util.Log.e(r7, r0)
        L_0x0083:
            r4 = r2
        L_0x0084:
            if (r4 != 0) goto L_0x008c
            java.lang.String r7 = "previous_state"
            java.lang.String r4 = net.fxgear.fitnshop.h.a(r1, r7, r2, r2)
        L_0x008c:
            net.fxgear.fitnshop.h.b((java.lang.String) r4)
            r6.setIntent(r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: net.fxgear.fitnshop.FittingModeActivity.OnEnterToFitRoom(java.lang.String):java.lang.String");
    }

    public void OnShowProductList(String str, String str2) {
        if (str != null && str2 != null) {
            Intent intent = new Intent(this, FitNShopMainActivity.class);
            intent.setFlags(131072);
            intent.putExtra("extra_to_app_mode", "add_item");
            intent.putExtra("extra_sex", str);
            intent.putExtra("extra_age", str2);
            startActivity(intent);
            finish();
        }
    }

    public String GetCategoryList() {
        String str;
        String str2;
        Log.i(this.TAG, "GetCategoryList()+");
        try {
            LinkedHashMap<String, ArrayList<b.a.C0035a>> a2 = ((ApplicationClass) getApplicationContext()).a();
            if (a2 != null) {
                JSONArray jSONArray = new JSONArray();
                for (String next : a2.keySet()) {
                    if (next.equals(GlobalDefine.GENDER_MAN_STRING)) {
                        str2 = GlobalDefine.GENDER_MAN_STRING;
                        str = GlobalDefine.AGE_MIDDLE_STRING;
                    } else if (next.equals("girl")) {
                        str2 = GlobalDefine.GENDER_WOMAN_STRING;
                        str = GlobalDefine.AGE_EARLY_STRING;
                    } else if (next.equals("boy")) {
                        str2 = GlobalDefine.GENDER_MAN_STRING;
                        str = GlobalDefine.AGE_EARLY_STRING;
                    } else {
                        str2 = GlobalDefine.GENDER_WOMAN_STRING;
                        str = GlobalDefine.AGE_MIDDLE_STRING;
                    }
                    Iterator it = a2.get(next).iterator();
                    while (it.hasNext()) {
                        b.a.C0035a aVar = (b.a.C0035a) it.next();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("gender", str2);
                        jSONObject.put("age", str);
                        jSONObject.put("category_id", aVar.a());
                        jSONObject.put("category_name", aVar.b());
                        jSONArray.put(jSONObject);
                    }
                }
                return jSONArray.toString();
            }
            Log.e(this.TAG, "ERROR :: empty categoryMap");
            return "";
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public void OnShowAvatarFaceCameraView(boolean z) {
        String str = this.TAG;
        Log.i(str, "OnShowAvatarFaceCameraView()+, goToGallery: " + z);
        Intent intent = new Intent(this, AvatarFaceCameraActivity.class);
        intent.putExtra("face_picture_from_gallery", z);
        startActivityForResult(intent, 32);
    }

    public void ShowNetworkErrorDialog(b.a aVar) {
        String string = getResources().getString(2131361834);
        String string2 = getResources().getString(2131361830);
        String string3 = getResources().getString(2131361833);
        String string4 = getResources().getString(2131361829);
        net.fxgear.fitnshop.c.b bVar = new net.fxgear.fitnshop.c.b(this, 2);
        bVar.setCanceledOnTouchOutside(false);
        bVar.a(string);
        bVar.b(string2);
        bVar.c(string3);
        bVar.d(string4);
        bVar.a(aVar);
        bVar.show();
    }

    /* access modifiers changed from: protected */
    public void onActivityResult(int i, int i2, Intent intent) {
        String str = this.TAG;
        Log.d(str, "onActivityResult()+, requestCode: " + i + ", resultCode: " + i2);
        boolean z = false;
        switch (i) {
            case 30:
            case 31:
            case 33:
                if (i2 == -1) {
                    UpdateResultOfList(intent.getIntExtra("set_fitting_mode", 0), intent.getStringExtra("json_selected_items_info"));
                    return;
                } else if (intent.getBooleanExtra("from_home", false)) {
                    finish();
                    return;
                } else {
                    return;
                }
            case 32:
                if (i2 == -1) {
                    ProcessToChangeCustomFace(intent.getBooleanExtra("face_picture_from_gallery", false), intent.getStringExtra("face_image_file_path"), intent.getIntExtra("face_image_file_orientation", 0));
                    return;
                }
                boolean booleanExtra = intent != null ? intent.getBooleanExtra("face_picture_from_gallery", false) : false;
                if (i2 == 4) {
                    long j = 0;
                    if (intent != null) {
                        j = intent.getLongExtra("detecting_face_need_space_size", 0);
                    }
                    ShowNoSpaceErrorDialog(j, new b.a() {
                        public void b(net.fxgear.fitnshop.c.b bVar) {
                        }

                        public void a(net.fxgear.fitnshop.c.b bVar) {
                            bVar.dismiss();
                        }
                    });
                } else if (i2 != 0) {
                    z = true;
                }
                CancelToChangeCustomFace(z, booleanExtra);
                return;
            default:
                super.onActivityResult(i, i2, intent);
                return;
        }
    }

    private void ShowNoSpaceErrorDialog(long j, b.a aVar) {
        Resources resources = getResources();
        String string = resources.getString(2131361835);
        String a2 = f.a(j);
        String format = String.format(resources.getString(2131361831), new Object[]{a2});
        net.fxgear.fitnshop.c.b bVar = new net.fxgear.fitnshop.c.b(this, 1);
        bVar.setCanceledOnTouchOutside(false);
        bVar.a(string);
        bVar.b(format);
        bVar.c(resources.getString(2131361832));
        bVar.a(aVar);
        bVar.show();
    }

    private void ShowErrorDialogToTakePicture(boolean z, b.a aVar) {
        String str;
        String str2;
        net.fxgear.fitnshop.c.b bVar = new net.fxgear.fitnshop.c.b(this, 2);
        Resources resources = getResources();
        if (z) {
            str = resources.getString(a.g.face_config_recog_failed_reselect);
            str2 = resources.getString(a.g.face_config_select_again);
        } else {
            str = resources.getString(a.g.face_config_recog_failed_retake_photo);
            str2 = resources.getString(a.g.face_config_take_photo_again);
        }
        String string = resources.getString(2131361829);
        bVar.a(false);
        bVar.b(str);
        bVar.c(str2);
        bVar.d(string);
        bVar.a(aVar);
        bVar.show();
    }
}
