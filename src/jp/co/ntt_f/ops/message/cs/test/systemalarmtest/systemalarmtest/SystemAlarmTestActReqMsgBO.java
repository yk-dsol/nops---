package jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] システム警報試験実施依頼要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/08 v3_1-56 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2007/11/08 原口 雅則 v3_1-56 変更
 */
public final class SystemAlarmTestActReqMsgBO extends AbstractSystemAlarmTestRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestActReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ユーザ区分名称です。
     */
    private String userkbnNm = null;

    /**
     * サービスセンタ情報です。
     */
    private ServcntInfoBO servcntInfoBO = null;

    /**
     * 情報転送装置情報です。
     */
    private InfoTransEquipInfoBO infoTransEquipInfoBO = null;

    /**
     * 強制実行フラグです。
     */
    private int compulActFlag = NullValueConstants.INT_NULL;

    // v3_1-56 追加開始
    /**
     * TBSE-B警報通知有無です。
     */
    private boolean tbseBAlarmNoticeUm = false;

    /**
     * M/Bの警報通知があったREは試験をスキップするチェックボックスの選択状態です。
     */
    private boolean alarmNoticeTestSkipFlg = false;

    /**
     * 有効範囲日付です。
     */
    private String yukoFromDate = null;
    // v3_1-56 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     */
    public SystemAlarmTestActReqMsgBO() {

    }


    /**
     * <p>[概 要] ユーザ区分名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ区分名称
     */
    public String getUserkbnNm() {
        return userkbnNm;
    }


    /**
     * <p>[概 要] ユーザ区分名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserkbnNm ユーザ区分名称
     */
    public void setUserkbnNm(String newUserkbnNm) {
        userkbnNm = newUserkbnNm;
    }


    /**
     * <p>[概 要] サービスセンタ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ情報
     */
    public ServcntInfoBO getServcntInfoBO() {

        return servcntInfoBO;
    }


    /**
     * <p>[概 要] サービスセンタ情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newServcntInfoBO サービスセンタ情報
     */
    public void setServcntInfoBO(ServcntInfoBO newServcntInfoBO) {

        servcntInfoBO = newServcntInfoBO;
    }


    /**
     * <p>[概 要] 情報転送装置情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報転送装置情報
     */
    public InfoTransEquipInfoBO getInfoTransEquipInfoBO() {

        return infoTransEquipInfoBO;
    }


    /**
     * <p>[概 要] 情報転送装置情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInfoTransEquipInfoBO 情報転送装置情報
     */
    public void setInfoTransEquipInfoBO(InfoTransEquipInfoBO newInfoTransEquipInfoBO) {

        infoTransEquipInfoBO = newInfoTransEquipInfoBO;
    }


    /**
     * <p>[概 要] 強制実行フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 強制実行フラグ
     */
    public int getCompulActFlag() {
        return compulActFlag;
    }


    /**
     * <p>[概 要] 強制実行フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCompulActFlag 強制実行フラグ
     */
    public void setCompulActFlag(int newCompulActFlag) {

        compulActFlag = newCompulActFlag;
    }

    /**
     * <p>[概 要] TBSE-B警報通知有無を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return TBSE-B警報通知有無
     */
    public boolean isTbseBAlarmNoticeUm() {
        return tbseBAlarmNoticeUm;
    }

    /**
     * <p>[概 要] TBSE-B警報通知有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @param newTbseBAlarmNoticeUm TBSE-B警報通知有無
     */
    public void setTbseBAlarmNoticeUm(boolean newTbseBAlarmNoticeUm) {
        tbseBAlarmNoticeUm = newTbseBAlarmNoticeUm;
    }

    /**
     * <p>[概 要] M/Bの警報通知があったREは試験をスキップするチェックボックスの選択状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return 警報通知有り時試験スキップフラグ
     */
    public boolean isAlarmNoticeTestSkipFlg() {
        return alarmNoticeTestSkipFlg;
    }

    /**
     * <p>[概 要] M/Bの警報通知があったREは試験をスキップするチェックボックスの選択状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @param newAlarmNoticeTestSkipFlg 警報通知有り時試験スキップフラグ
     */
    public void setAlarmNoticeTestSkipFlg(boolean newAlarmNoticeTestSkipFlg) {
        alarmNoticeTestSkipFlg = newAlarmNoticeTestSkipFlg;
    }

    /**
     * <p>[概 要] 有効範囲日付を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return 有効範囲日付
     */
    public String getYukoFromDate() {
        return yukoFromDate;
    }

    /**
     * <p>[概 要] 有効範囲日付を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @param newYukoFromDate 有効範囲日付
     */
    public void setYukoFromDate(String newYukoFromDate) {
        yukoFromDate = newYukoFromDate;
    }

    /**
     * <p>[概 要] システム警報試験実施依頼応答電文のインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return システム警報試験実施依頼応答電文
     */
    public AbstractSystemAlarmTestResponseMsgBO getResponseMessage() {

        return new SystemAlarmTestActReplyMsgBO(this);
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
        sb.append(", userkbnNm = ");
        sb.append(userkbnNm);
        sb.append(", servcntInfoBO = ");
        sb.append(servcntInfoBO);
        sb.append(", infoTransEquipInfoBO = ");
        sb.append(infoTransEquipInfoBO);
        sb.append(", compulActFlag = ");
        sb.append(compulActFlag);
        // v3_1-56 追加開始
        sb.append(", tbseBAlarmNoticeUm = ");
        sb.append(tbseBAlarmNoticeUm);
        sb.append(", alarmNoticeTestSkipFlg = ");
        sb.append(alarmNoticeTestSkipFlg);
        sb.append(", yukoFromDate = ");
        sb.append(yukoFromDate);
        // v3_1-56 追加終了

        return sb.toString();
    }

}

/*
 * $Log: SystemAlarmTestActReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */