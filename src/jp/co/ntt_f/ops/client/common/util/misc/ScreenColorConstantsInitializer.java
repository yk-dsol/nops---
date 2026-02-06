package jp.co.ntt_f.ops.client.common.util.misc;

import java.util.Hashtable;

import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;

import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;

/**
 * <p>[概 要] ScreenColorConstants の初期処理、および終了処理を定義します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/15 v2_2-52 追加</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/15 重井 真 初版
 */
public final class ScreenColorConstantsInitializer implements IRaspberryInitializer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ScreenColorConstantsInitializer.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ScreenColorConstantsInitializer() {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に必要なパラメータを格納した Hashtable
     */
    public void initialize(Hashtable args) {

        // ScreenColorConstants の初期化は static initializer で行うため、
        // 単純にクラスを参照するだけでよい
        Class clazz = ScreenColorConstants.class;

    }

}

/*
 * $Log: ScreenColorConstantsInitializer.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
