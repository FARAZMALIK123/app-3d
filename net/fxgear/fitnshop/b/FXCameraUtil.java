package net.fxgear.fitnshop.b;

import android.annotation.TargetApi;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import android.util.Log;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;

/* compiled from: FXCameraUtil */
public class FXCameraUtil {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f930a = true;

    /* renamed from: b  reason: collision with root package name */
    public static boolean f931b = true;
    public static boolean c = true;
    private static final String g = "d";
    Context d;
    e e;
    f f;
    private final int h = -1;

    /* compiled from: FXCameraUtil */
    public interface a {
        void a(int i, String str);

        void a(byte[] bArr, int i);
    }

    public d(Context context, a aVar) {
        Log.i(g, "FXCameraUtil()+");
        this.d = context;
        if (Build.VERSION.SDK_INT >= 21) {
            this.f = new f(this.d, aVar);
        } else {
            this.e = new e(this.d, aVar);
        }
    }

    public void a(int i, int i2, int i3) {
        String str = g;
        Log.i(str, "StartCameraForDecodingQRCode(), directionOfCamera: " + i + ", viewWidth: " + i2 + ", viewHeight: " + i3);
        try {
            if (Build.VERSION.SDK_INT >= 21) {
                if (this.f != null) {
                    this.f.a(i, i2, i3);
                }
            } else if (this.e != null) {
                this.e.a(i);
            }
        } catch (Exception e2) {
            Log.e(g, "[ERROR] :: StartCamera");
            e2.printStackTrace();
        }
    }

    public boolean b(int i, int i2, int i3) {
        String str = g;
        Log.i(str, "SwitchCamera()+, directionOfCamera: " + i);
        try {
            if (Build.VERSION.SDK_INT >= 21) {
                if (this.f != null) {
                    return this.f.c(i, i2, i3);
                }
                return false;
            } else if (this.e == null) {
                return false;
            } else {
                this.e.a();
                this.e.b(i);
                return true;
            }
        } catch (Exception e2) {
            Log.e(g, "[ERROR] :: SwitchCamera");
            e2.printStackTrace();
            return false;
        }
    }

    public void c(int i, int i2, int i3) {
        String str = g;
        Log.i(str, "StartCamera(), directionOfCamera: " + i + ", viewWidth: " + i2 + ", viewHeight: " + i3);
        try {
            if (Build.VERSION.SDK_INT >= 21) {
                if (this.f != null) {
                    this.f.b(i, i2, i3);
                }
            } else if (this.e != null) {
                this.e.b(i);
            }
        } catch (Exception e2) {
            Log.e(g, "[ERROR] :: StartCamera");
            e2.printStackTrace();
        }
    }

    public void a() {
        Log.i(g, "StopCamera()+");
        if (Build.VERSION.SDK_INT >= 21) {
            if (this.f != null) {
                this.f.a();
            }
        } else if (this.e != null) {
            this.e.a();
        }
    }

    public Message a(String str) {
        String str2 = g;
        Log.i(str2, "DecodeQRCodeFromFile()+, filePath : " + str);
        if (Build.VERSION.SDK_INT >= 21) {
            if (this.f != null) {
                return this.f.a(str);
            }
            return null;
        } else if (this.e != null) {
            return this.e.a(str);
        } else {
            return null;
        }
    }

    public void b() {
        if (Build.VERSION.SDK_INT >= 21) {
            if (this.f != null) {
                this.f.c();
            }
        } else if (this.e != null) {
            this.e.b();
        }
    }

    public void a(View view) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            if (this.f == null) {
                return;
            }
            if (view == null || !(view instanceof TextureView)) {
                String str = g;
                Log.e(str, "[ERROR] need to set TextureView, SDK version: " + i);
                return;
            }
            this.f.a((TextureView) view);
        } else if (this.e == null) {
        } else {
            if (view == null || !(view instanceof SurfaceView)) {
                String str2 = g;
                Log.e(str2, "[ERROR] need to set SurfaceView, SDK version: " + i);
                return;
            }
            this.e.a((SurfaceView) view);
        }
    }

    @TargetApi(21)
    public void a(int i, int i2) {
        if (this.f != null) {
            this.f.a(i, i2);
        }
    }

    public void c() {
        Log.i(g, "Finalize()+");
        if (Build.VERSION.SDK_INT >= 21) {
            if (this.f != null) {
                this.f.b();
            }
        } else if (this.e != null) {
            this.e.c();
        }
        this.d = null;
    }

    public String a(Uri uri) {
        String str;
        String str2 = g;
        Log.d(str2, "GetAbsoulteFilePathFromUri()+, uri: " + uri);
        if (this.d != null) {
            Cursor query = this.d.getContentResolver().query(uri, (String[]) null, (String) null, (String[]) null, (String) null);
            query.moveToFirst();
            int columnIndex = query.getColumnIndex("_data");
            if (columnIndex != -1) {
                str = query.getString(columnIndex);
                String str3 = g;
                Log.d(str3, "GetAbsoulteFilePathFromUri()-, absoluteFilePath: " + str);
                return str;
            }
            Log.e(g, "[ERROR] :: DATA column name does not exist.");
        }
        str = null;
        String str32 = g;
        Log.d(str32, "GetAbsoulteFilePathFromUri()-, absoluteFilePath: " + str);
        return str;
    }
}
