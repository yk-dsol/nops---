package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ＭＡＣＳ空調設備状態チェック処理（要求）パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public final class ReqMACSAirconEquipStatConfirmParamBO
        extends AbstractMACSAirconRemoteCtrlComponentReqParamBO
        implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReqMACSAirconEquipStatConfirmParamBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * コンテキストから応答パラメータを取得するためのキーです。
     */
    public static final String PARAM_KEY = "REQ_MACS_AIRCON_EQUIP_STAT_CONFIRM_BO";

    /**
     * 監視装置IDです。
     */
    private String sotiId = null;

    /**
     * 遠隔制御設定IDです。
     */
    private long enkseId = NullValueConstants.LONG_NULL;

    /**
     * 保守Web識別フラグです。
     */
    private int hwebFlg = NullValueConstants.INT_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 対象のＣＳ電文からノード間通信に必要な項目をコピーします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象のＣＳ電文
     */
    public ReqMACSAirconEquipStatConfirmParamBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 対象のＲＭＩ電文からノード間通信に必要な項目をコピーします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象のＲＭＩ電文
     */
    public ReqMACSAirconEquipStatConfirmParamBO(AbstractRmiRequestMessage requestMessage) {
        super(requestMessage);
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
     * <p>[概 要] 遠隔制御設定IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御設定ID
     */
    public long getEnkseId() {
        return enkseId;
    }

    /**
     * <p>[概 要] 遠隔制御設定IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnkseId 遠隔制御設定ID
     */
    public void setEnkseId(long newEnkseId) {
        enkseId = newEnkseId;
    }

    /**
     * <p>[概 要] 保守Web識別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保守Web識別フラグ
     */
    public int getHwebFlg() {
        return hwebFlg;
    }

    /**
     * <p>[概 要] 保守Web識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHwebFlg 保守Web識別フラグ
     */
    public void setHwebFlg(int newHwebFlg) {
        hwebFlg = newHwebFlg;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", enkseId = ");
        sb.append(enkseId);
        sb.append(", hwebFlg = ");
        sb.append(hwebFlg);

        return sb.toString();

    }
}
/*
 * $Log: ReqMACSAirconEquipStatConfirmParamBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
