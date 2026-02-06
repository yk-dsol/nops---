package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrloutsdconnect;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 一般設備遠隔制御要求受付要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public class GeneralEquipRemoteCtrlReqAcceptReqBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipRemoteCtrlReqAcceptReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "GENERALEQUIPREMOTECTRLREQBO_PARAM_KEY";

    /**
     * 強制フラグ（通常実行）です。
     */
    public static final int COMPULACTFLAG_NORMAL = 0;

    /**
     * 強制フラグ（強制実行）です。
     */
    public static final int COMPULACTFLAG_COMPUL = 1;

    /**
     * 要求管理ＩＤです。
     */
    private long youkyukId = NullValueConstants.LONG_NULL;

    /**
     * 画面ＩＤです。
     */
    private String gamenId = null;

    /**
     * セッションＩＤ です。
     */
    private String sessionId = null;

    /**
     * 監視装置ＩＤです。
     */
    private String sotiId = null;

    /**
     * 制御区分です。
     */
    private int contlKbn = NullValueConstants.INT_NULL;

    /**
     * 制御・リレー番号です。
     */
    private int seigyoRelayNo = NullValueConstants.INT_NULL;

    /**
     * 遠隔制御項目です。
     */
    private String seigyoKomoku = null;

    /**
     * 強制フラグです。
     */
    private int compulActFlg = NullValueConstants.INT_NULL;

    /**
     * デバイス識別フラグです。
     */
    private int divSbtFlg = NullValueConstants.INT_NULL;

    /**
     * 保守Web識別フラグです。
     */
    private int hWebFlg = NullValueConstants.INT_NULL;


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GeneralEquipRemoteCtrlReqAcceptReqBO() {

        super();
    }


    /**
     * <p>[概 要] コピーコンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 要求電文
     */
    public GeneralEquipRemoteCtrlReqAcceptReqBO(AbstractCsMessage requestMessage) {

        super(requestMessage);
    }


    /**
     * <p>[概 要] 要求管理ＩＤ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理ＩＤ
     */
    public long getYoukyukId() {

        return youkyukId;
    }


    /**
     * <p>[概 要] 画面ＩＤ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面ＩＤ
     */
    public String getGamenId() {

        return gamenId;
    }


    /**
     * <p>[概 要] セッションＩＤ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return セッションＩＤ
     */
    public String getSessionId() {

        return sessionId;
    }


    /**
     * <p>[概 要] 監視装置ＩＤ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String getSotiId() {

        return sotiId;
    }


    /**
     * <p>[概 要] 制御区分 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御区分
     */
    public int getContlKbn() {

        return contlKbn;
    }


    /**
     * <p>[概 要] 制御・リレー番号 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御・リレー番号
     */
    public int getSeigyoRelayNo() {

        return seigyoRelayNo;
    }


    /**
     * <p>[概 要] 遠隔制御項目 を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御項目
     */
    public String getSeigyoKomoku() {

        return seigyoKomoku;
    }


    /**
     * <p>[概 要] 強制フラグ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 強制フラグ
     */
    public int getCompulActFlg() {

        return compulActFlg;
    }


    /**
     * <p>[概 要] デバイス識別フラグ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return デバイス識別フラグ
     */
    public int getDivSbtFlg() {

        return divSbtFlg;
    }


    /**
     * <p>[概 要] 保守WEB識別フラグ を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保守WEB識別フラグ
     */
    public int getHWebFlg() {

        return hWebFlg;
    }


    /**
     * <p>[概 要] 要求管理ＩＤ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyukId 要求管理ＩＤ
     */
    public void setYoukyukId(long newYoukyukId) {

        this.youkyukId = newYoukyukId;
    }


    /**
     * <p>[概 要] セッションＩＤ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSessionId セッションＩＤ
     */
    public void setSessionId(String newSessionId) {

        this.sessionId = newSessionId;
    }


    /**
     * <p>[概 要] 画面ＩＤ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGamenId 画面ＩＤ
     */
    public void setGamenId(String newGamenId) {

        this.gamenId = newGamenId;
    }


    /**
     * <p>[概 要] 監視装置ＩＤ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(String newSotiId) {

        this.sotiId = newSotiId;
    }


    /**
     * <p>[概 要] 制御区分 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContlKbn 制御区分
     */
    public void setContlKbn(int newContlKbn) {

        this.contlKbn = newContlKbn;
    }


    /**
     * <p>[概 要] 制御・リレー番号 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoRelayNo 制御・リレー番号
     */
    public void setSeigyoRelayNo(int newSeigyoRelayNo) {

        this.seigyoRelayNo = newSeigyoRelayNo;
    }


    /**
     * <p>[概 要] 遠隔制御項目 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoKomoku 遠隔制御項目
     */
    public void setSeigyoKomoku(String newSeigyoKomoku) {

        this.seigyoKomoku = newSeigyoKomoku;
    }


    /**
     * <p>[概 要] 強制フラグ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCompulActFlg 強制フラグ
     */
    public void setCompulActFlg(int newCompulActFlg) {

        this.compulActFlg = newCompulActFlg;
    }


    /**
     * <p>[概 要] デバイス識別フラグ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDivSbtFlg デバイス識別フラグ
     */
    public void setDivSbtFlg(int newDivSbtFlg) {

        this.divSbtFlg = newDivSbtFlg;
    }


    /**
     * <p>[概 要] 保守WEB識別フラグ を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHWebFlg 保守WEB識別フラグ
     */
    public void setHWebFlg(int newHWebFlg) {

        this.hWebFlg = newHWebFlg;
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
        sb.append(", youkyukId = ");
        sb.append(youkyukId);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", contlKbn = ");
        sb.append(contlKbn);
        sb.append(", seigyoRelayNo = ");
        sb.append(seigyoRelayNo);
        sb.append(", seigyoKomoku = ");
        sb.append(seigyoKomoku);
        sb.append(", compulActFlg = ");
        sb.append(compulActFlg);
        sb.append(", hWebFlg = ");
        sb.append(hWebFlg);
        sb.append(", gamenId = ");
        sb.append(gamenId);
        sb.append(", divSbtFlg = ");
        sb.append(divSbtFlg);

        return sb.toString();
    }
}

/*
 * $Log: GeneralEquipRemoteCtrlReqAcceptReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */