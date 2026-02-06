package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.util.ArrayList;
import java.util.List;

//CWK2-0136SI3 修正開始
//import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.publishing.common.constants.InitialLoadingPriorityConstants;
//CWK2-0136SI3 修正終了
// CWK2-0046SP 追加開始
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
// CWK2-0046SP 追加終了
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;

/**
 * <p>[概 要] 初期ロードに必要な項目を保持するビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/02/27 CWK2-0136SI3 対応。<br>
 *            2006/04/06 CWK2-0046SP 対応。<br>
 *            2017/06/09 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 大藪 有理
 * @author 2006/2/27 大藪 有理 CWK2-0136SI3 バグ修正
 * @author 2006/4/6 西田 淳 CWK2-0046SP 性能改善
 * @author 2017/06/09 飯島 健一 III-V1-5-1 変更
 * @see PublisherParameterBO
 */
public final class InitialLoadingBO extends PublisherParameterBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 初期ロードモードです。
     */
    private String loadMode;

    /**
     * ユーザ区分CDです。
     */
    private int userkbnCd;

    /**
     * 初期ロード区分CDです。
     */
    private int initLoadKbnCd;

    /**
     * ユーザIDです。
     */
    private String userId;

    /**
     * 故障端末の端末管理IDです。
     */
    private String troubleTermId;

    /**
     * 故障端末のユーザ区分CDです。
     */
    private int troubleUserkbnCd;

    /**
     * 故障端末のIPアドレスです。
     */
    private String troubleIpAddress;

    /**
     * 故障端末の端末名称です。
     */
    private String troubleTermNm;

    //CWK2-0136SI3 修正開始
    //private int opcSbtCd = NullValueConstants.INT_NULL;
    //CWK2-0136SI3 修正終了

    /**
     * 予備端末切替情報リストです。
     */
    private List spareInfoList = new ArrayList();

    /**
     * データ反映ビルリストです。
     */
    private List dataRefBuildList = new ArrayList();

    //CWK2-0136SI3 修正開始
    /**
     * 引継ぎ用初期ロードビル情報オブジェクトです。
     */
    private InitialLoadingBillBO storedBillBO;

    /**
     * 初期ロード優先度です。
     */
    private String loadPriority;

    /**
     * 再接続フラグです。
     */
    private boolean reconnectFlg;
    //CWK2-0136SI3 修正終了

// CWK2-0046SP 追加開始
    /**
     * 全国端末フラグです。
     */
    private boolean allLoadFlg = false;
// CWK2-0046SP 追加終了

    // III-V1-5-1 追加開始
    /**
     * 次初期ロード用の東西OPC識別CDです。
     */
    private int nextOpcSbt;
    // III-V1-5-1 追加終了

    /**
     * <p>[概 要] 初期ロードモードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期ロードモード
     */
    public String getLoadMode() {
        return loadMode;
    }

    /**
     * <p>[概 要] 初期ロードモードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLoadMode 初期ロードモード
     */
    public void setLoadMode(String newLoadMode) {
        this.loadMode = newLoadMode;
    }

    /**
     * <p>[概 要] ユーザ区分CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ区分CD
     */
    public int getUserkbnCd() {
        return userkbnCd;
    }

    /**
     * <p>[概 要] ユーザ区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserkbnCd ユーザ区分CD
     */
    public void setUserkbnCd(int newUserkbnCd) {
        userkbnCd = newUserkbnCd;
    }

    /**
     * <p>[概 要] 初期ロード区分CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期ロード区分CD
     */
    public int getInitLoadKbnCd() {
        return initLoadKbnCd;
    }

    /**
     * <p>[概 要] 初期ロード区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInitLoadKbnCd 初期ロード区分CD
     */
    public void setInitLoadKbnCd(int newInitLoadKbnCd) {
        initLoadKbnCd = newInitLoadKbnCd;
    }

    /**
     * <p>[概 要] ユーザIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * <p>[概 要] ユーザIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public void setUserId(String newUserId) {
        userId = newUserId;
    }

    /**
     * <p>[概 要] 故障端末の端末管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 故障端末の端末管理ID
     */
    public String getTroubleTermId() {
        return troubleTermId;
    }

    /**
     * <p>[概 要] 故障端末の端末管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTroubleTermId 故障端末の端末管理ID
     */
    public void setTroubleTermId(String newTroubleTermId) {
        this.troubleTermId = newTroubleTermId;
    }

    /**
     * <p>[概 要] 故障端末のユーザ区分CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 故障端末のユーザ区分CD
     */
    public int getTroubleUserkbnCd() {
        return troubleUserkbnCd;
    }

    /**
     * <p>[概 要] 故障端末のユーザ区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTroubleUserkbnCd 故障端末のユーザ区分CD
     */
    public void setTroubleUserkbnCd(int newTroubleUserkbnCd) {
        troubleUserkbnCd = newTroubleUserkbnCd;
    }

    /**
     * <p>[概 要] 故障端末のIPアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 故障端末のIPアドレス
     */
    public String getTroubleIpAddress() {
        return troubleIpAddress;
    }

    /**
     * <p>[概 要] 故障端末のIPアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTroubleIpAddress 故障端末のIPアドレス
     */
    public void setTroubleIpAddress(String newTroubleIpAddress) {
        troubleIpAddress = newTroubleIpAddress;
    }

    /**
     * <p>[概 要] 故障端末の端末名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 故障端末の端末名称
     */
    public String getTroubleTermNm() {
        return troubleTermNm;
    }

    /**
     * <p>[概 要] 故障端末の端末名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTroubleTermNm 故障端末の端末名称
     */
    public void setTroubleTermNm(String newTroubleTermNm) {
        troubleTermNm = newTroubleTermNm;
    }

    //CWK2-0136SI3 修正開始
    //public int getOpcSbtCd() {
    //    return opcSbtCd;
    //}

    //public void setOpcSbtCd(int newOpcSbtCd) {
    //    opcSbtCd = newOpcSbtCd;
    //}
    //CWK2-0136SI3 修正終了

    /**
     * <p>[概 要] 予備端末切替情報リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 予備端末切替情報リスト
     */
    public List getSpareInfoList() {
        return spareInfoList;
    }

    /**
     * <p>[概 要] 予備端末切替情報リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSpareInfoList 予備端末切替情報リスト
     */
    public void setSpareInfoList(List newSpareInfoList) {
        spareInfoList = newSpareInfoList;
    }

    /**
     * <p>[概 要] データ反映ビルリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ反映ビルリスト
     */
    public List getDataRefBuildList() {
        return dataRefBuildList;
    }

    /**
     * <p>[概 要] データ反映ビルリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataRefBuildList データ反映ビルリスト
     */
    public void setDataRefBuildList(List newDataRefBuildList) {
        dataRefBuildList = newDataRefBuildList;
    }

    //CWK2-0136SI3 修正開始
    /**
     * <p>[概 要] 引継ぎ用初期ロードビル情報オブジェクトを設定します。</p>
     * <p>[詳 細] 次回の初期ロードに引き継ぐためのビル情報オブジェクトを設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStoredBillBO 引継ぎ用初期ロードビルオブジェクト
     */
    public void setStoredBillBO(InitialLoadingBillBO newStoredBillBO) {
        storedBillBO = newStoredBillBO;
    }

    /**
     * <p>[概 要] 引継ぎ用初期ロードビルオブジェクトを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 引継ぎ用初期ロードビルオブジェクト
     */
    public InitialLoadingBillBO getStoredBillBO() {
        return storedBillBO;
    }

    /**
     * <p>[概 要] 初期ロード優先度を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期ロード優先度
     */
    public String getLoadPriority() {
        return loadPriority;
    }

    /**
     * <p>[概 要] 初期ロード優先度を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLoadPriority 初期ロード優先度
     */
    public void setLoadPriority(String newLoadPriority) {
        loadPriority = newLoadPriority;
    }

    /**
     * <p>[概 要] 初期ロードランクが最優先であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期ロードランクが最高位の場合はtrue、そうでない場合はfalse
     */
    public boolean isFirstLoadRank() {

        if (loadPriority.equals(InitialLoadingPriorityConstants.FIRST_PRIORITY)) {
            return true;
        }
        return false;

    }

    /**
     * <p>[概 要] 初期ロードランクが最優先の後の初期ロードであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期ロードランクが最優先の後の初期ロードの場合はtrue、そうでない場合はfalse
     */
    public boolean isRestLoadRank() {

        if (loadPriority.equals(InitialLoadingPriorityConstants.REST_FIRST_PRIORITY)) {
            return true;
        }
        return false;

    }

    /**
     * <p>[概 要] 初期ロードランクがその他であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期ロードランクがその他の場合はtrue、そうでない場合はfalse
     */
    public boolean isOtherLoadRank() {

        if (loadPriority.equals(InitialLoadingPriorityConstants.SECOND_PRIORITY)
                || loadPriority.equals(InitialLoadingPriorityConstants.THIRD_PRIORITY)
                || loadPriority.equals(InitialLoadingPriorityConstants.LOWEST_PRIORITY)) {
            return true;
        }
        return false;

    }

    /**
     * <p>[概 要] 初期ロードランクが評価済みであるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期ロードランクが評価済みの場合はtrue、そうでない場合はfalse
     */
    public boolean isLoadRankEstimated() {

        if (loadPriority != null) {
            return true;
        }
        return false;

    }

    /**
     * <p>[概 要] 再接続フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 再接続フラグ
     */
    public boolean getReconnectFlg() {
        return reconnectFlg;
    }

    /**
     * <p>[概 要] 再接続フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReconnectFlg 再接続フラグ
     */
    public void setReconnectFlg(boolean newReconnectFlg) {
        reconnectFlg = newReconnectFlg;
    }
    //CWK2-0136SI3 修正終了

    /**
     * <p>[概 要] 全国端末フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0046SP対応により追加。</p>
     * @return 全国端末フラグ
     */
    public boolean getAllLoadFlg() {
        return allLoadFlg;
    }

    /**
     * <p>[概 要] 全国端末フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0046SP対応により追加。</p>
     * @param newAllLoadFlg 全国端末フラグ
     */
    public void setAllLoadFlg(boolean newAllLoadFlg) {
        allLoadFlg = newAllLoadFlg;
    }

    // III-V1-5-1 追加開始
    /**
     * <p>[概 要] 次初期ロード用の東西OPC識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    public int getNextOpcSbt() {
        return nextOpcSbt;
    }

    /**
     * <p>[概 要] 次初期ロード用の東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNextOpcSbt 東西OPC識別CD
     */
    public void setNextOpcSbt(int newNextOpcSbt) {
        nextOpcSbt = newNextOpcSbt;
    }
    // III-V1-5-1 追加終了

    /**
     * <p>[概 要] 初期ロード可能かどうかを判定します。</p>
     * <p>[詳 細] 以下のいずれかの場合初期ロード可能とみなします。
     *          <ol><li>個別監視の場合</li>
     *              <li>統制措置者端末ユーザの場合</li>
     *              <li>基本監視 かつ 全国でない かつ 災対、情報、お客様監視のいずれか の場合</li></ol></p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0046SP対応により追加。</p>
     * @return 判定結果を返します。(true: 初期ロード可 / false: 初期ロード不可)
     */
    public boolean isInitLoadable() {
        return getKansiFlg() == KansiFlagConstants.INDIVIDUAL
            || getUserkbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER
            || (getKansiFlg() == KansiFlagConstants.BASIC && !getAllLoadFlg()
                    && (getUserkbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
                    || getUserkbnCd() == UserDivCdConstants.INFO_TERMINAL_USER
                    || getUserkbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER));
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
        sb.append(", loadMode = ");
        sb.append(loadMode);
        sb.append(", userkbnCd = ");
        sb.append(userkbnCd);
        sb.append(", initLoadKbnCd = ");
        sb.append(initLoadKbnCd);
        sb.append(", userId = ");
        sb.append(userId);
        sb.append(", troubleTermId = ");
        sb.append(troubleTermId);
        sb.append(", troubleUserkbnCd = ");
        sb.append(troubleUserkbnCd);
        sb.append(", troubleIpAddress = ");
        sb.append(troubleIpAddress);
        sb.append(", troubleTermNm = ");
        sb.append(troubleTermNm);
        //CWK2-0136SI3 修正開始
        //sb.append(", opcSbtCd = ");
        //sb.append(opcSbtCd);
        //CWK2-0136SI3 修正終了

        int len;

        sb.append(", spareInfoList = {");
        len = spareInfoList.size();
        for (int i = 0; i < len; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(spareInfoList.get(i)).toString();
            sb.append("}");
        }
        sb.append("}");

        sb.append(", dataRefBuildList = {");
        len = dataRefBuildList.size();
        for (int i = 0; i < len; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(dataRefBuildList.get(i)).toString();
            sb.append("}");
        }
        sb.append("}");

        //CWK2-0136SI3 修正開始
        sb.append(", storedBillBO = ");
        sb.append(storedBillBO);
        sb.append(", loadPriority = ");
        sb.append(loadPriority);
        sb.append(", reconnectFlg = ");
        sb.append(reconnectFlg);
        //CWK2-0136SI3 修正終了
// CWK2-0046SP 追加開始
        sb.append(", allLoadFlg = ");
        sb.append(allLoadFlg);
// CWK2-0046SP 追加終了

        return sb.toString();
    }
}

/*
 * $Log$
 */