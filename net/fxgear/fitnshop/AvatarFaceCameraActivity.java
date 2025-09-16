package net.fxgear.fitnshop;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import net.fxgear.GlobalDefine;
import net.fxgear.fitnshop.d.b;
import net.fxgear.fitnshop.d.d;
import net.fxgear.fitnshop.d.e;

public class AvatarFaceCameraActivity extends Activity {

    /* renamed from: a  reason: collision with root package name */
    public static final String f765a = (Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "FITNSHOP");
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final String f766b = AvatarFaceCameraActivity.class.getSimpleName();
    private final int c = 2131165347;
    private final int d = 11;
    private final int e = 12;
    private Uri f;
    private d.a g = new d.a() {
        public void a(String str) {
            String a2 = AvatarFaceCameraActivity.this.f766b;
            Log.d(a2, "OnSavedImageFile()+, filePath: " + str);
            AvatarFaceCameraActivity avatarFaceCameraActivity = AvatarFaceCameraActivity.this;
            avatarFaceCameraActivity.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.parse("file://" + str)));
            a aVar = new a();
            aVar.f769a = str;
            aVar.f770b = 0;
            aVar.c = false;
            AvatarFaceCameraActivity.this.a(-1, (Object) aVar);
        }

        public void a() {
            Log.d(AvatarFaceCameraActivity.this.f766b, "OnGoToGallery");
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            AvatarFaceCameraActivity.this.startActivityForResult(intent, 11);
        }

        public void a(int i, Object obj) {
            Log.d(AvatarFaceCameraActivity.this.f766b, "OnCloseCaptureView");
            AvatarFaceCameraActivity.this.a(i, obj);
        }
    };
    private e.a h = new e.a() {
        public void a(boolean z) {
            String a2 = AvatarFaceCameraActivity.this.f766b;
            Log.d(a2, "OnCloseGuideView()+, neverShowAgain: " + z);
            if (z) {
                SharedPreferences.Editor edit = AvatarFaceCameraActivity.this.getSharedPreferences("Avatar_Face_Preference", 0).edit();
                edit.putBoolean("BOOL_Never_Show_Changing_Face_Guide_Again", true);
                edit.commit();
            }
            AvatarFaceCameraActivity.this.c();
        }
    };

    private class a {

        /* renamed from: a  reason: collision with root package name */
        String f769a;

        /* renamed from: b  reason: collision with root package name */
        int f770b;
        boolean c;

        private a() {
            this.f769a = null;
            this.f770b = 0;
            this.c = false;
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.i(this.f766b, "onCreate()+");
        setContentView(2131296256);
        a();
    }

    private void a() {
        a((b) new d(this.g), 1);
        if (!getSharedPreferences("Avatar_Face_Preference", 0).getBoolean("BOOL_Never_Show_Changing_Face_Guide_Again", false)) {
            a((b) new e(this.h), 0);
        }
        Intent intent = getIntent();
        if (intent != null && intent.getBooleanExtra("face_picture_from_gallery", false)) {
            Intent intent2 = new Intent("android.intent.action.PICK");
            intent2.setType("image/*");
            startActivityForResult(intent2, 11);
        }
    }

    private Fragment b() {
        return getFragmentManager().findFragmentById(2131165347);
    }

    /* access modifiers changed from: private */
    public void c() {
        Log.d(this.f766b, "ClearFragmentStack()");
        FragmentManager fragmentManager = getFragmentManager();
        FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
        int backStackEntryCount = fragmentManager.getBackStackEntryCount();
        if (backStackEntryCount > 0) {
            String str = this.f766b;
            Log.e(str, "Remaing stack size(before) : " + backStackEntryCount);
            for (int i = 0; i < backStackEntryCount; i++) {
                Fragment findFragmentByTag = fragmentManager.findFragmentByTag(fragmentManager.getBackStackEntryAt(0).getName());
                String str2 = this.f766b;
                Log.e(str2, "Remove remaing stackFragment : " + findFragmentByTag.getTag());
                fragmentManager.popBackStackImmediate();
                beginTransaction.remove(findFragmentByTag);
            }
            String str3 = this.f766b;
            Log.e(str3, "Remaing stack size(after) : " + fragmentManager.getBackStackEntryCount());
        }
        beginTransaction.commit();
    }

    private void a(b bVar, int i) {
        String str = this.f766b;
        Log.d(str, "AddFragment()+, fragmentFlag: " + i);
        if (bVar != null) {
            String a2 = bVar.a();
            if (i != 0) {
                c();
                FragmentTransaction beginTransaction = getFragmentManager().beginTransaction();
                beginTransaction.setTransition(0);
                beginTransaction.add(2131165347, bVar, a2);
                beginTransaction.commit();
                return;
            }
            FragmentTransaction beginTransaction2 = getFragmentManager().beginTransaction();
            beginTransaction2.setTransition(0);
            Fragment b2 = b();
            if (b2 != null) {
                beginTransaction2.hide(b2);
            }
            beginTransaction2.add(2131165347, bVar, a2);
            beginTransaction2.addToBackStack(a2);
            beginTransaction2.commit();
        }
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        Log.i(this.f766b, "onResume()+");
        h.b((Activity) this);
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
        Log.i(this.f766b, "onPause()+");
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        Log.i(this.f766b, "onDestroy()+");
        super.onDestroy();
    }

    public void onBackPressed() {
        Log.i(this.f766b, "OnBackPressed()+");
        Fragment b2 = b();
        if (b2 == null || !(b2 instanceof d)) {
            super.onBackPressed();
        } else {
            a(0, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public void a(int i, Object obj) {
        String str = this.f766b;
        Log.i(str, "FinishAvatarFaceCameraActivity(), resultCode: " + i);
        Intent intent = new Intent();
        if (i == -1) {
            if (obj != null && (obj instanceof a)) {
                a aVar = (a) obj;
                intent.putExtra("face_image_file_path", aVar.f769a);
                intent.putExtra("face_image_file_orientation", aVar.f770b);
                intent.putExtra("face_picture_from_gallery", aVar.c);
            }
        } else if (i == 4 && obj != null && (obj instanceof Long)) {
            intent.putExtra("face_image_file_need_space_size", ((Long) obj).longValue());
        }
        setResult(i, intent);
        finish();
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0028, code lost:
        r1 = r1.getPath();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected void onActivityResult(int r5, int r6, android.content.Intent r7) {
        /*
            r4 = this;
            r0 = -1
            if (r6 == r0) goto L_0x000b
            java.lang.String r5 = r4.f766b
            java.lang.String r6 = "resultCode != RESILT_OK"
            android.util.Log.e(r5, r6)
            return
        L_0x000b:
            if (r7 == 0) goto L_0x004b
            r1 = 11
            if (r5 != r1) goto L_0x0019
            android.net.Uri r0 = r7.getData()
            r4.a((android.net.Uri) r0)
            goto L_0x004b
        L_0x0019:
            r1 = 12
            if (r5 != r1) goto L_0x004b
            android.net.Uri r1 = r7.getData()
            if (r1 != 0) goto L_0x0025
            android.net.Uri r1 = r4.f
        L_0x0025:
            r2 = 0
            if (r1 == 0) goto L_0x0034
            java.lang.String r1 = r1.getPath()
            if (r1 == 0) goto L_0x0034
            java.io.File r3 = new java.io.File
            r3.<init>(r1)
            goto L_0x0035
        L_0x0034:
            r3 = r2
        L_0x0035:
            net.fxgear.fitnshop.AvatarFaceCameraActivity$a r1 = new net.fxgear.fitnshop.AvatarFaceCameraActivity$a
            r1.<init>()
            if (r3 == 0) goto L_0x0040
            java.lang.String r2 = r3.getAbsolutePath()
        L_0x0040:
            r1.f769a = r2
            r2 = 0
            r1.f770b = r2
            r2 = 1
            r1.c = r2
            r4.a((int) r0, (java.lang.Object) r1)
        L_0x004b:
            super.onActivityResult(r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: net.fxgear.fitnshop.AvatarFaceCameraActivity.onActivityResult(int, int, android.content.Intent):void");
    }

    private void a(Uri uri) {
        String str = this.f766b;
        Log.i(str, "RequestCropImage()+, uri : " + uri);
        if (uri != null) {
            File file = new File(f765a);
            if (!file.exists()) {
                file.mkdirs();
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss");
            this.f = Uri.fromFile(new File(f765a, simpleDateFormat.format(new Date(System.currentTimeMillis())) + GlobalDefine.EXTENSION_JPG));
            Intent intent = new Intent("com.android.camera.action.CROP");
            intent.setDataAndType(uri, "image/*");
            intent.putExtra("output", this.f);
            intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
            intent.putExtra("aspectX", 1);
            intent.putExtra("aspectY", 1);
            intent.putExtra("scaleUpIfNeeded", true);
            intent.putExtra("scale", true);
            startActivityForResult(intent, 12);
            return;
        }
        Log.e(this.f766b, "RequestCropImage()-, imageUri is null");
        a aVar = new a();
        aVar.f769a = null;
        aVar.f770b = 0;
        aVar.c = true;
        a(-1, (Object) aVar);
    }
}
