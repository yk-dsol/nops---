package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 定間隔計測開始（保守支援Webシステム）パラメータBOです。</p>
 * <p>[詳 細] 定間隔計測管理ID取得要求処理 から 定間隔計測開始処理 へのパラメータです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
final class RegIntMeasStartMainteSupportBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasStartMainteSupportBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    static final String PARAM_KEY = "REGINTMEASSTARTMAINTESUPPORTBO_PARAM_KEY";

    /**
     * 計測端子有無フラグ（無）です。
     */
    static final int KEISOKUTANSI_FLG_OFF = 0;

    /**
     * 計測端子有無フラグ（有）です。
     */
    static final int KEISOKUTANSI_FLG_ON = 1;

    /**
     * 計測端子有無フラグです。
     */
    private int keisokuTansiFlg = NullValueConstants.INT_NULL;


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    RegIntMeasStartMainteSupportBO() {

    }


    /**
     * <p>[概 要] 計測端子有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuTansiFlg 計測端子有無フラグ
     */
    void setKeisokuTansiFlg(int newKeisokuTansiFlg) {

        this.keisokuTansiFlg = newKeisokuTansiFlg;
    }


    /**
     * <p>[概 要] 計測端子有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測端子有無フラグ
     */
    int getKeisokuTansiFlg() {

        return keisokuTansiFlg;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("keisokuTansiFlg = ");
        sb.append(keisokuTansiFlg);

        return sb.toString();
    }

}

/*
 * $Log: RegIntMeasStartMainteSupportBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

