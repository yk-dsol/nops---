package jp.co.ntt_f.ops.client.common.gui.menu;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 作業警報判別機能受取パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8</p>
 * <p>[履 歴] 2020/02/04 III-V2-1 新規</p>
 * <p>Copyright(c) 2020 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 2020/02/04 鈴木 蒼也 III-V2-1 新規
 */
public class WorkAlarmJudgeCP implements IWorkAlarmJudgeCP {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 東西OPC識別CDです。
     */
    private String opcsbtCd;

    /**
     * 警報IDです。
     */
    private long keihoId = NullValueConstants.LONG_NULL;

    /**
     * 外部システムを URL 起動処理の例外及びエラーを通知する対象です。
     */
    private IExternalSystemUrlCallBack externalSystemUrlCallBack;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public WorkAlarmJudgeCP() {

    }


    /**
     * <p>[概 要] 外部システムを URL 起動処理の例外及びエラーを通知する対象を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 外部システムを URL 起動処理の例外及びエラーを通知する対象
     */
    public IExternalSystemUrlCallBack getExternalSystemUrlCallBack() {

        return externalSystemUrlCallBack;
    }


    /**
     * <p>[概 要] 外部システムを URL 起動処理の例外及びエラーを通知する対象を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newExternalSystemUrlCallBack 外部システムを URL 起動処理の例外及びエラーを通知する対象
     */
    public void setExternalSystemUrlCallBack(
                    IExternalSystemUrlCallBack newExternalSystemUrlCallBack) {

        externalSystemUrlCallBack = newExternalSystemUrlCallBack;
    }


    /**
     * <p>[概 要] 東西OPC識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    public String getOpcsbtCd() {

        return opcsbtCd;
    }


    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcsbtCd 東西OPC識別CD
     */
    public void setOpcsbtCd(String newOpcsbtCd) {

        opcsbtCd = newOpcsbtCd;
    }


    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcsbtCd 東西OPC識別CD
     */
    public void setOpcsbtCd(int newOpcsbtCd) {

        if (newOpcsbtCd == NullValueConstants.INT_NULL) {
            opcsbtCd = null;
        } else {
            opcsbtCd = String.valueOf(newOpcsbtCd);
        }
    }


    /**
     * <p>[概 要] 警報IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ID
     */
    public long getKeihoId() {

        return keihoId;
    }


    /**
     * <p>[概 要] 警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoId 警報ID
     */
    public void setKeihoId(long newKeihoId) {

        keihoId = newKeihoId;
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("opcsbtCd = ");
        sb.append(opcsbtCd);
        sb.append(", keihoId = ");
        sb.append(keihoId);
        sb.append(", externalSystemUrlCallBack = ");
        sb.append(externalSystemUrlCallBack);
        return sb.toString();
    }

}

/*
 * $Log$
 */