package net.fxgear.fitnshop.b;

import a.a.a.a;
import java.util.Collection;
import java.util.EnumSet;

/* compiled from: DecodeFormatManager */
final class DecodeFormatManager {

    /* renamed from: a  reason: collision with root package name */
    static final Collection<a> f928a = EnumSet.of(a.UPC_A, a.UPC_E, a.EAN_13, a.EAN_8, a.RSS_14);

    /* renamed from: b  reason: collision with root package name */
    static final Collection<a> f929b = EnumSet.of(a.CODE_39, a.CODE_93, a.CODE_128, a.ITF);
    static final Collection<a> c = EnumSet.of(a.QR_CODE);
    static final Collection<a> d = EnumSet.of(a.DATA_MATRIX);

    static {
        f929b.addAll(f928a);
    }
}
