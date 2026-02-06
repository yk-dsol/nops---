package jp.co.ntt_f.ops.client.common.transitioncontrol;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/**
 * <p>[概 要] リフレクションを使用してインスタンスを生成します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/16 CWK2-0048 PT2対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/16 和泉 龍 初版
 */
final class InstanceCreator {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InstanceCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private InstanceCreator() {
    }

    /**
     * <p>[概 要] デフォルトコンストラクタを使用して、インスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param type 型
     * @param name クラス名
     * @return 生成したインスタンス
     * @throws TransitionException インスタンスの生成に失敗した場合
     */
    static Object newInstance(Class type, String name) throws TransitionException {
        Object object = null;
        Exception e = null;

        try {
            Class targetClass = Class.forName(name);
            Constructor ctor = targetClass.getConstructor(new Class[0]);

            object = ctor.newInstance(null);

            if (!type.isInstance(object)) {
                e = new ClassCastException(
                        "object (" + targetClass.getName() + ' ' + object
                        + ") must be an instance of " + type.getName());
            }
        } catch (ClassNotFoundException x) {
            e = x;
        } catch (NoSuchMethodException x) {
            e = x;
        } catch (SecurityException x) {
            e = x;
        } catch (InstantiationException x) {
            e = x;
        } catch (IllegalAccessException x) {
            e = x;
        } catch (InvocationTargetException x) {
            e = x;
        }

        // 例外が発生している場合
        if (e != null) {
            throw new TransitionException(e);
        }
        return object;
    }
}

/*
 * $Log: InstanceCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */