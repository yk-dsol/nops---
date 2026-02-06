package jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ反映中判定処理の入出力項目を保持するビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] CWK2-0169MA 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/09/07 西田 淳 初版
 * @see IBusinessObject
 */
public final class DataReflectJudgeBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataReflectJudgeBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * データ反映中判定処理パラメータ格納キー
     */
    public static final String PARAM_KEY = "DATA_REFLECT_JUDEG_PARAM";

    /**
     * <p>[概 要] 判定契機を定義します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public static final class Opportunity {
        /**
         * 開始です。
         */
        public static final int START = 1;

        /**
         * 終了です。
         */
        public static final int END = 9;
    }

    /**
     * <p>[概 要] 判定結果を定義します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public static class Result {
        /**
         * 処理続行です。
         */
        public static final int CONTINUE = 0;

        /**
         * 処理中断です。
         */
        public static final int CANCEL = 1;
    }

    /**
     * 端末管理ＩＤです。
     */
    private String termId = null;

    /**
     * ユーザ区分ＣＤです。
     */
    private int userkbnCd = NullValueConstants.INT_NULL;

    /**
     * 機能ＩＤです。
     */
    private String functionId = null;

    /**
     * 判定契機です。
     */
    private int opportunity = NullValueConstants.INT_NULL;

    /**
     * 処理開始日時です。
     */
    private Timestamp startTimestamp = null;

    /**
     * DBLink使用フラグ
     */
    private boolean dbLinkUseFlg = false;

    /**
     * スキーマです。
     */
    private String schema = "";

    /**
     * データ反映中判定処理判定結果です。
     */
    private int dataReflectJudgeResult = NullValueConstants.INT_NULL;

    /**
     * ユーザです。
     */
    private UserBO userBO = null;

    /**
     * <p>[概 要] 端末管理ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末管理ＩＤ
     */
    public String getTermId() {
        return termId;
    }

    /**
     * <p>[概 要] 端末管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermId 端末管理ＩＤ
     */
    public void setTermId(String newTermId) {
        termId = newTermId;
    }

    /**
     * <p>[概 要] ユーザ区分ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ区分ＣＤ
     */
    public int getUserkbnCd() {
        return userkbnCd;
    }

    /**
     * <p>[概 要] ユーザ区分ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserkbnCd ユーザ区分ＣＤ
     */
    public void setUserkbnCd(int newUserkbnCd) {
        userkbnCd = newUserkbnCd;
    }

    /**
     * <p>[概 要] 機能ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能ＩＤ
     */
    public String getFunctionId() {
        return functionId;
    }

    /**
     * <p>[概 要] 機能ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionId 機能ＩＤ
     */
    public void setFunctionId(String newFunctionId) {
        functionId = newFunctionId;
    }

    /**
     * <p>[概 要] 判定契機を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 判定契機
     */
    public int getOpportunity() {
        return opportunity;
    }

    /**
     * <p>[概 要] 判定契機を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpportunity 判定契機
     */
    public void setOpportunity(int newOpportunity) {
        opportunity = newOpportunity;
    }

    /**
     * <p>[概 要] 処理開始日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理開始日時
     */
    public Timestamp getStartTimestamp() {
        return startTimestamp;
    }

    /**
     * <p>[概 要] 処理開始日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStartTimestamp 処理開始日時
     */
    public void setStartTimestamp(Timestamp newStartTimestamp) {
        startTimestamp = newStartTimestamp;
    }

    /**
     * <p>[概 要] DBLink使用フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DBLink使用フラグ
     */
    public boolean getDbLinkUseFlg() {
        return dbLinkUseFlg;
    }

    /**
     * <p>[概 要] DBLink使用フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDblinkUseFlg DBLink使用フラグ
     */
    public void setDbLinkUseFlg(boolean newDblinkUseFlg) {
        dbLinkUseFlg = newDblinkUseFlg;
    }

    /**
     * <p>[概 要] スキーマを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スキーマ
     */
    public String getSchema() {
        return schema;
    }

    /**
     * <p>[概 要] スキーマを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSchema スキーマ
     */
    public void setSchema(String newSchema) {
        schema = newSchema;
    }

    /**
     * <p>[概 要] データ反映中判定処理判定結果を取得ます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ反映中判定処理判定結果
     */
    public int getDataReflectJudgeResult() {
        return dataReflectJudgeResult;
    }

    /**
     * <p>[概 要] データ反映中判定処理判定結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataReflectJudgeResult データ反映中判定処理判定結果
     */
    public void setDataReflectJudgeResult(int newDataReflectJudgeResult) {
        dataReflectJudgeResult = newDataReflectJudgeResult;
    }

    /**
     * <p>[概 要] ユーザを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ
     */
    public UserBO getUserBO() {
        return userBO;
    }

    /**
     * <p>[概 要] ユーザを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserBO ユーザ
     */
    public void setUserBO(UserBO newUserBO) {
        userBO = newUserBO;
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return オブジェクトの文字列表現
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("termId = ");
        sb.append(termId);
        sb.append(", userkbnCd = ");
        sb.append(userkbnCd);
        sb.append(", functionId = ");
        sb.append(functionId);
        sb.append(", opportunity = ");
        sb.append(opportunity);
        sb.append(", startTimestamp = ");
        sb.append(startTimestamp);
        sb.append(", dbLinkUseFlg = ");
        sb.append(dbLinkUseFlg);
        sb.append(", schema = ");
        sb.append(schema);
        sb.append(", dataReflectJudgeResult = ");
        sb.append(dataReflectJudgeResult);
        return sb.toString();
    }

}

/*
 * $Log: DataReflectJudgeBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */