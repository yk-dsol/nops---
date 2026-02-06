package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 制御項目存在チェック格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public final class CtrlItemExistConfirmBO
        implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CtrlItemExistConfirmBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 監視装置IDです。
     */
    private String sotiId;

    /**
     * 制御項目CDです。
     */
    private int seigyokomokuCd = NullValueConstants.INT_NULL;

    //--------------------------------------------------------------------------
    /**
     * 制御項目CD（結果）です。
     */
    private int resultSeigyokomokuCd = NullValueConstants.INT_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CtrlItemExistConfirmBO() {
        super();
    }

    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 制御項目CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御項目CD
     */
    public int getSeigyokomokuCd() {
        return seigyokomokuCd;
    }

    /**
     * <p>[概 要] 制御項目CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyokomokuCd 制御項目CD
     */
    public void setSeigyokomokuCd(int newSeigyokomokuCd) {
        seigyokomokuCd = newSeigyokomokuCd;
    }

    /**
     * <p>[概 要]  制御項目CD（結果）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return  制御項目CD（結果）
     */
    public int getResultSeigyokomokuCd() {
        return resultSeigyokomokuCd;
    }

    /**
     * <p>[概 要]  制御項目CD（結果）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResultSeigyokomokuCd  制御項目CD（結果）
     */
    public void setResultSeigyokomokuCd(int newResultSeigyokomokuCd) {
        resultSeigyokomokuCd = newResultSeigyokomokuCd;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", seigyokomokuCd = ");
        sb.append(seigyokomokuCd);
        sb.append(", resultSeigyokomokuCd = ");
        sb.append(resultSeigyokomokuCd);

        return sb.toString();

    }
}
/*
 * $Log: CtrlItemExistConfirmBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
