package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl;

// CWK2-0151 SP 追加開始
import java.sql.Timestamp;
// CWK2-0151 SP 追加終了

import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 一般設備実行ボタン押下要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>[履 歴] 2006/04/11 CWK2-0012SP 対応。
              2006/05/26 CWK2-0151 SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/04/11 伊藤正顕 CWK2-0012 SP 故障改修
 * @author 2006/05/26 梅崎 聡 CWK2-0151 SP 故障対応
 */
public class GeneralEquipActButtonPushReqMsgBO extends AbstractGeneralEquipRemoteCtrlReqMsgBO implements
                IReqRemoteCtrlStartParamBO, IReqGeneralEquipRemoteCtrlParamBO, IReqRegIntMeasResultGetParamBO,
                IReqAlarmHistoryGetParamBO, IReqScrInitInfoGetParamBO, IReplyRegIntMeasStartParamBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipActButtonPushReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実施者所属会社名称です。
     */
    private String jissiKaiNm = null;

    /**
     * 実施者所属部署名称です。
     */
    private String jissiBunmNm = null;

    /**
     * 実施者名です。
     */
    private String jissiNm = null;

    /**
     * 実施者ＩＤです。
     */
    private String jissiId = null;

    /**
     * 端末種別名称です。
     */
    private String termSbtNm = null;

    /**
     * 監視装置IDです。
     */
    private String sotiId = null;

    /**
     * 要求管理IDです。
     */
    private long youkyukId = NullValueConstants.LONG_NULL;

    /**
     * 定間隔計測IDです。
     */
    private long teikankId = NullValueConstants.LONG_NULL;

    /**
     * 起動元区分です。
     */
    private int startKbn = NullValueConstants.INT_NULL;

    /**
     * ビルIDです。
     */
    private String billId = null;

    /**
     * 前回最終発生日時です。
     */
    private String lastGenDate = null;

    /**
     * 制御区分です。
     */
    private int contlKbn = NullValueConstants.INT_NULL;

    /**
     * 制御･リレー番号です。
     */
    private int seigyoRelayNo = NullValueConstants.INT_NULL;

    /**
     * 遠隔制御項目です。
     */
    private String seigyoKomoku = null;

    /**
     * 強制フラグです。
     */
    private int compulActFlg = 0;

    /**
     * 計測端子有無フラグです。
     */
    private int keisokuTansiFlg = 0;

    /**
     * 遠隔制御設定ＩＤです。
     */
    private long enkseId = NullValueConstants.LONG_NULL;

    //CWK2-0012SP 追加開始
    /**
     * 要求制限有無フラグです。
     */
    private boolean requestLimitFlg = false;

    /**
     * 要求制限エラー内容です。
     */
    private String requestLimitErrorNaiyo = null;
    //CWK2-0012SP 追加終了

    // CWK2-0151 SP 追加開始
    /**
     * 前回取得日時です。
     */
    private Timestamp beforeGetTime;
    // CWK2-0151 SP 追加終了


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GeneralEquipActButtonPushReqMsgBO() {

        super();
    }


    /**
     * <p>[概 要] 実施者所属会社名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実施者所属会社名称
     */
    public String getJissiKaiNm() {

        return jissiKaiNm;
    }


    /**
     * <p>[概 要] 実施者所属会社名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJissiKaiNm 実施者所属会社名称
     */
    public void setJissiKaiNm(String newJissiKaiNm) {

        jissiKaiNm = newJissiKaiNm;
    }


    /**
     * <p>[概 要] 実施者所属部署名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実施者所属部署名称
     */
    public String getJissiBunmNm() {

        return jissiBunmNm;
    }


    /**
     * <p>[概 要] 実施者所属部署名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJissiBunmNm 実施者所属部署名称
     */
    public void setJissiBunmNm(String newJissiBunmNm) {

        jissiBunmNm = newJissiBunmNm;
    }


    /**
     * <p>[概 要] 実施者名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実施者名
     */
    public String getJissiNm() {

        return jissiNm;
    }


    /**
     * <p>[概 要] 実施者名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJissiNm 実施者名
     */
    public void setJissiNm(String newJissiNm) {

        jissiNm = newJissiNm;
    }


    /**
     * <p>[概 要] 実施者ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実施者ＩＤ
     */
    public String getJissiId() {

        return jissiId;
    }


    /**
     * <p>[概 要] 実施者ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newJissiId 実施者ＩＤ
     */
    public void setJissiId(String newJissiId) {

        jissiNm = newJissiId;
    }


    /**
     * <p>[概 要] 端末種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末種別名称
     */
    public String getTermSbtNm() {

        return termSbtNm;
    }


    /**
     * <p>[概 要] 端末種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermSbtNm 端末種別名称
     */
    public void setTermSbtNm(String newTermSbtNm) {

        termSbtNm = newTermSbtNm;
    }


    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {

        return billId;
    }


    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {

        billId = newBillId;
    }


    /**
     * <p>[概 要] 前回最終発生日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 前回最終発生日時
     */
    public String getLastGenDate() {

        return lastGenDate;
    }


    /**
     * <p>[概 要] 前回最終発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLastGenDate 前回最終発生日時
     */
    public void setLastGenDate(String newLastGenDate) {

        lastGenDate = newLastGenDate;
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
     * <p>[概 要] 要求管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理ID
     */
    public long getYoukyukId() {

        return youkyukId;
    }


    /**
     * <p>[概 要] 要求管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyukId 要求管理ID
     */
    public void setYoukyukId(long newYoukyukId) {

        youkyukId = newYoukyukId;
    }


    /**
     * <p>[概 要] 定間隔計測管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測管理ID
     */
    public long getTeikankId() {

        return teikankId;
    }


    /**
     * <p>[概 要] 定間隔計測管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeikankId 定間隔計測管理ID
     */
    public void setTeikankId(long newTeikankId) {

        teikankId = newTeikankId;

    }


    /**
     * <p>[概 要] 起動元区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 起動元区分
     */
    public int getStartKbn() {

        return startKbn;
    }


    /**
     * <p>[概 要] 起動元区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStartKbn 起動元区分
     */
    public void setStartKbn(int newStartKbn) {

        startKbn = newStartKbn;
    }


    /**
     * <p>[概 要] 制御区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御区分
     */
    public int getContlKbn() {

        return contlKbn;
    }


    /**
     * <p>[概 要] 制御区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContlKbn 制御区分
     */
    public void setContlKbn(int newContlKbn) {

        contlKbn = newContlKbn;

    }


    /**
     * <p>[概 要] 制御･リレー番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御･リレー番号
     */
    public int getSeigyoRelayNo() {

        return seigyoRelayNo;
    }


    /**
     * <p>[概 要] 制御･リレー番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoRelayNo 制御･リレー番号
     */
    public void setSeigyoRelayNo(int newSeigyoRelayNo) {

        seigyoRelayNo = newSeigyoRelayNo;
    }


    /**
     * <p>[概 要] 遠隔制御項目を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御項目
     */
    public String getSeigyoKomoku() {

        return seigyoKomoku;
    }


    /**
     * <p>[概 要] 遠隔制御項目を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoKomoku 遠隔制御項目
     */
    public void setSeigyoKomoku(String newSeigyoKomoku) {

        seigyoKomoku = newSeigyoKomoku;

    }


    /**
     * <p>[概 要] 強制フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 強制フラグ
     */
    public int getCompulActFlg() {

        return compulActFlg;
    }


    /**
     * <p>[概 要] 強制フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCompulActFlg 強制フラグ
     */
    public void setCompulActFlg(int newCompulActFlg) {

        compulActFlg = newCompulActFlg;

    }


    /**
     * <p>[概 要] 計測端子有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測端子有無フラグ
     */
    public int getKeisokuTansiFlg() {

        return keisokuTansiFlg;
    }


    /**
     * <p>[概 要] 計測端子有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeisokuTansiFlg 計測端子有無フラグ
     */
    public void setKeisokuTansiFlg(int newKeisokuTansiFlg) {

        keisokuTansiFlg = newKeisokuTansiFlg;
    }


    /**
     * <p>[概 要] 遠隔制御設定ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 遠隔制御設定ＩＤ
     */
    public long getEnkseId() {

        return enkseId;
    }


    /**
     * <p>[概 要] 遠隔制御設定ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEnkseId 遠隔制御設定ＩＤ
     */
    public void setEnkseId(long newEnkseId) {

        enkseId = newEnkseId;
    }


    /**
     * <p>[概 要] 要求制限有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0012SP対応により追加。</p>
     * @return 要求制限有無フラグ
     */
    public boolean getRequestLimitFlg() {

        return requestLimitFlg;
    }


    /**
     * <p>[概 要] 要求制限有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0012SP対応により追加。</p>
     * @param newRequestLimitFlg 要求制限有無フラグ
     */
    public void setRequestLimitFlg(boolean newRequestLimitFlg) {

        requestLimitFlg = newRequestLimitFlg;
    }


    /**
     * <p>[概 要] 要求制限エラー内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0012SP対応により追加。</p>
     * @return 要求制限エラー内容
     */
    public String getRequestLimitErrorNaiyo() {

        return requestLimitErrorNaiyo;
    }


    /**
     * <p>[概 要] 要求制限エラー内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0012SP対応により追加。</p>
     * @param newRequestLimitErrorNaiyo 要求制限エラー内容
     */
    public void setRequestLimitErrorNaiyo(String newRequestLimitErrorNaiyo) {

        requestLimitErrorNaiyo = newRequestLimitErrorNaiyo;
    }


    /**
     * <p>[概 要] 前回取得日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0151SP対応により追加。</p>
     * @return 前回取得日時
     */
    public Timestamp getBeforeGetTime() {

        return beforeGetTime;
    }


    /**
     * <p>[概 要] 前回取得日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0151SP対応により追加。</p>
     * @param newBeforeGetTime 前回取得日時
     */
    public void setBeforeGetTime(Timestamp newBeforeGetTime) {

        beforeGetTime = newBeforeGetTime;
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
        sb.append(", jissiKaiNm = ");
        sb.append(jissiKaiNm);
        sb.append(", jissiBunmNm = ");
        sb.append(jissiBunmNm);
        sb.append(", jissiNm = ");
        sb.append(jissiNm);
        sb.append(", jissiId = ");
        sb.append(jissiId);
        sb.append(", termSbtNm = ");
        sb.append(termSbtNm);
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", youkyukId = ");
        sb.append(youkyukId);
        sb.append(", teikankId = ");
        sb.append(teikankId);
        sb.append(", startKbn = ");
        sb.append(startKbn);
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", lastGenDate = ");
        sb.append(lastGenDate);
        sb.append(", contlKbn = ");
        sb.append(contlKbn);
        sb.append(", seigyoRelayNo = ");
        sb.append(seigyoRelayNo);
        sb.append(", seigyoKomoku = ");
        sb.append(seigyoKomoku);
        sb.append(", compulActFlg = ");
        sb.append(compulActFlg);
        sb.append(", keisokuTansiFlg = ");
        sb.append(keisokuTansiFlg);
        sb.append(", enkseId = ");
        sb.append(enkseId);
        //CWK2-0012SP 追加開始
        sb.append(", requestLimitFlg = ");
        sb.append(requestLimitFlg);
        sb.append(", requestLimitErrorNaiyo = ");
        sb.append(requestLimitErrorNaiyo);
        //CWK2-0012SP 追加終了
        // CWK2-0151 SP 追加開始
        sb.append(", beforeGetTime = ");
        sb.append(beforeGetTime);
        // CWK2-0151 SP 追加終了
        return sb.toString();
    }
}

/*
 * $Log: GeneralEquipActButtonPushReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */