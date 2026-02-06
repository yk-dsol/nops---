package jp.co.ntt_f.ops.common.bizcomponent.data;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 重複監視依頼要求チェック用ビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/07/13 広瀬 直之 初版
 */
public class MonitorDataDoubleReqCheckBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataDoubleReqCheckBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * データ作成識別CDです。
     */
    private int dataSasbtCd = NullValueConstants.INT_NULL;

    /**
     * データ作成対象IDです。
     */
    private String dataSatblId = null;

    /**
     * データ作成フラグです。
     */
    private int dataSaFlg = NullValueConstants.INT_NULL;

    /**
     * 二重フラグです。
     */
    private boolean doubleFlg = false;

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "MONITORDATADOUBLEREQCHECKBO_PARAM_KEY";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MonitorDataDoubleReqCheckBO() {
        super();
    }

    /**
     * <p>[概 要] データ作成識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成識別CD
     */
    public int getDataSasbtCd() {
        return dataSasbtCd;
    }

    /**
     * <p>[概 要] データ作成識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSasbtCd データ作成識別CD
     */
    public void setDataSasbtCd(int newDataSasbtCd) {
        dataSasbtCd = newDataSasbtCd;
    }

    /**
     * <p>[概 要] データ作成対象IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成対象ID
     */
    public String getDataSatblId() {
        return dataSatblId;
    }

    /**
     * <p>[概 要] データ作成対象IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSatblId データ作成対象ID
     */
    public void setDataSatblId(String newDataSatblId) {
        dataSatblId = newDataSatblId;
    }

    /**
     * <p>[概 要] データ作成フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成フラグ
     */
    public int getDataSaFlg() {
        return dataSaFlg;
    }

    /**
     * <p>[概 要] データ作成フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSaFlg データ作成フラグ
     */
    public void setDataSaFlg(int newDataSaFlg) {
        dataSaFlg = newDataSaFlg;
    }

    /**
     * <p>[概 要] 二重要求か否かを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 二重要求なら true、そうでなければ false
     */
    public boolean isDouble() {
        return doubleFlg;
    }

    /**
     * <p>[概 要] 二重フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDoubleFlg 二重フラグ
     */
    public void setDoubleFlg(boolean newDoubleFlg) {
        doubleFlg = newDoubleFlg;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("dataSasbtCd = ");
        sb.append(dataSasbtCd);
        sb.append(", dataSatblId = ");
        sb.append(dataSatblId);
        sb.append(", dataSaFlg = ");
        sb.append(dataSaFlg);
        sb.append(", doubleFlg = ");
        sb.append(doubleFlg);

        return sb.toString();
    }
}

/*
 * $Log: MonitorDataDoubleReqCheckBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */