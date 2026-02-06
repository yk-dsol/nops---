package jp.co.ntt_f.ops.operation.rmi.remotoctrl;

import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;


/**
 * <p>[概 要] 一般設備遠隔制御要求パラメータオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public final class ReqDoGeneralEquipRemoteCtrl extends AbstractRmiRequestMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReqDoGeneralEquipRemoteCtrl.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * ＲＥ／装置識別フラグ（リレー制御）です。
     */
    public static final String RECONCTFLAG_RELAY = "1";

    /**
     * ＲＥ／装置識別フラグ（シリアル制御）です。
     */
    public static final String RECONCTFLAG_SERIAL = "2";

    /**
     * 強制（実行）フラグ（通常実行）です。
     */
    public static final String COMPULACTFLAG_NORMAL = "0";

    /**
     * 強制（実行）フラグ（強制実行）です。
     */
    public static final String COMPULACTFLAG_COMPUL = "1";

    /**
     * デバイスフラグ（ＰＣ）です。
     */
    public static final String DIVSBTFLAG_PC = "1";

    /**
     * デバイスフラグ（ＰＤＡ）です。
     */
    public static final String DIVSBTFLAG_PDA = "2";

    /**
     * デバイスフラグ（携帯）です。
     */
    public static final String DIVSBTFLAG_PORTABLE = "3";

    /**
     * 要求管理ＩＤです。
     */
    private String youkyukId;

    /**
     * 遠隔制御項目番号です。
     */
    private String seigyoKomoku;

    /**
     * ＲＥ／装置識別フラグです。
     */
    private String reConctFlag;

    /**
     * 強制（実行）フラグです。
     */
    private String compulActFlag;

    /**
     * デバイスフラグです。
     */
    private String divSbtFlag;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ReqDoGeneralEquipRemoteCtrl() {

    }


    /**
     * <p>[概 要] 要求管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理ＩＤ
     */
    public String getYoukyukId() {

        return youkyukId;
    }


    /**
     * <p>[概 要] 要求管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyukId 要求管理ＩＤ
     */
    public void setYoukyukId(String newYoukyukId) {

        youkyukId = newYoukyukId;
    }


    /**
     * <p>[概 要] 遠隔制御項目番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御項目番号
     */
    public String getSeigyoKomoku() {

        return seigyoKomoku;
    }


    /**
     * <p>[概 要] 遠隔制御項目番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoKomoku 遠隔制御項目番号
     */
    public void setSeigyoKomoku(String newSeigyoKomoku) {

        seigyoKomoku = newSeigyoKomoku;
    }


    /**
     * <p>[概 要] ＲＥ／装置識別フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＲＥ／装置識別フラグ
     */
    public String getReConctFlag() {

        return reConctFlag;
    }


    /**
     * <p>[概 要] ＲＥ／装置識別フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReConctFlag ＲＥ／装置識別フラグ
     */
    public void setReConctFlag(String newReConctFlag) {

        reConctFlag = newReConctFlag;
    }


    /**
     * <p>[概 要] 強制（実行）フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 強制（実行）フラグ
     */
    public String getCompulActFlag() {

        return compulActFlag;
    }


    /**
     * <p>[概 要] 強制（実行）フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCompulActFlag 強制（実行）フラグ
     */
    public void setCompulActFlag(String newCompulActFlag) {

        compulActFlag = newCompulActFlag;
    }


    /**
     * <p>[概 要] デバイスフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return デバイスフラグ
     */
    public String getDivSbtFlag() {

        return divSbtFlag;
    }


    /**
     * <p>[概 要] デバイスフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDivSbtFlag デバイスフラグ
     */
    public void setDivSbtFlag(String newDivSbtFlag) {

        divSbtFlag = newDivSbtFlag;
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(super.toString());
        sb.append(", youkyukId = ");
        sb.append(youkyukId);
        sb.append(", seigyoKomoku = ");
        sb.append(seigyoKomoku);
        sb.append(", reConctFlag = ");
        sb.append(reConctFlag);
        sb.append(", compulActFlag = ");
        sb.append(compulActFlag);
        sb.append(", divSbtFlag = ");
        sb.append(divSbtFlag);
        return new String(sb);
    }
}

/*
 * $Log: ReqDoGeneralEquipRemoteCtrl.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */