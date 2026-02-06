package jp.co.ntt_f.ops.message.cs.support.alarm.systemalarmsetup;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;

/**
 * <p>[概 要] システムアラーム設定のレスポンスBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 */
public class SystemAlarmSetupResBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmSetupResBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * APエラー：支店データありません。
     */
    public static final String RESULT_NO_AREA_DATA = "AE01";

    /**
     * APエラー：ビルデータありません。
     */
    public static final String RESULT_NO_BILL_DATA = "AE02";

    /**
     * 業拡用組織フラグです。
     */
    public static final String GYK_FLG = "A_GYK_FLG";

    /**
     * ブロック支店ＣＤです。
     */
    public static final String SITEN_CD = "A_SITEN_CD";

    /**
     * ブロック支店名称です。
     */
    public static final String SITEN_NM = "A_SITEN_NM";

    /**
     * 東西ＯＰＣ識別ＣＤです。
     */
    public static final String OPSSBT_CD = "A_OPSSBT_CD";

    /**
     * 県域支店ＣＤです。
     */
    public static final String EIGYO_CD = "A_EIGYO_CD";

    /**
     * 県域支店名称です。
     */
    public static final String EIGYO_NM = "A_EIGYO_NM";

    /**
     * サービスセンタＣＤです。
     */
    public static final String SC_CD = "A_SC_CD";

    /**
     * サービスセンタ名称です。
     */
    public static final String SC_NM = "A_SC_NM";

    /**
     * 資産管理会社ＣＤです。
     */
    public static final String SISNKAI_CD = "A_SISNKAI_CD";

    /**
     * 資産管理会社名称です。
     */
    public static final String SISNKAI_NM = "A_SISNKAI_NM";

    /**
     * ビルＩＤです。
     */
    public static final String BILL_ID = "A_BILL_ID";

    /**
     * ビル名称です。
     */
    public static final String BILL_NM = "A_BILL_NM";

    /**
     * ビル読み仮名称です。
     */
    public static final String BILL_KNM = "A_BILL_KNM";

    /**
     * ビルランクＣＤです。
     */
    public static final String BLRANK_CD = "A_BLRANK_CD";

    /**
     * ビルランク名称です。
     */
    public static final String BLRANK_NM = "A_BLRANK_NM";

    /**
     * フロアＣＤです。
     */
    public static final String FLOOR_CD = "A_FLOOR_CD";

    /**
     * フロア名称です。
     */
    public static final String FLOOR_NM = "A_FLOOR_NM";

    /**
     * 監視装置IDを取得するためのキーです。
     */
    public static final String SOTI_ID = "SOUTI_ID";

    /**
     * 監視装置名称(共有)を取得するためのキーです。
     */
    public static final String SOTI_NAME1 = "SOTI_NAME1";

    /**
     * 監視装置名称(個別)を取得するためのキーです。
     */
    public static final String SOTI_NAME2 = "SOTI_NAME2";

    /**
     * 対応装置種別ＣＤを取得するためのキーです。
     */
    public static final String TAIOU_SOTI_SHUBETU_CODE = "TAIOU_SOTI_SHUBETU_CODE";

    /**
     * 号器を取得するためのキーです。
     */
    public static final String GOKI = "A_GOKI";

    /**
     * 設備・号器を取得するためのキーです。
     */
    public static final String SOTI_GOKI = "SOTI_GOKI";

    /**
     * 設備群ＣＤです。
     */
    public static final String SOTIGN_CD = "A_SOTIGN_CD";

    /**
     * 設備群名称です。
     */
    public static final String SOTIGN_NM = "A_SOTIGN_NM";

    /**
     * 設備種別群ＣＤです。
     */
    public static final String SOTISBT_CD = "A_SOTISBT_CD";

    /**
     * 設備種別群名称です。
     */
    public static final String SOTISBT_NM = "A_SOTISBT_NM";

    /**
     * 汎用項目ＣＤです。
     */
    public static final String CD = "CD";

    /**
     * 汎用項目名称です。
     */
    public static final String NM = "NM";

    /**
     * ビル情報検索結果レコード保持リストです。
     */
    private List bilResultList = null;

    /**
     * エリア検索結果レコード保持リストです。
     */
    private List areaResultList = null;

    /**
     * 県域検索結果レコード保持リストです。
     */
    private List preRegResultList = null;

    /**
     * サービスセンタ検索結果レコード保持リストです。
     */
    private List servCntResultList = null;

    /**
     * ビル資産管理会社検索結果レコード保持リストです。
     */
    private List mngCompResultList = null;

    /**
     * フロア検索結果レコード保持リストです。
     */
    private List floorResultList = null;

    /**
     * 設備・号器検索結果レコード保持リストです。
     */
    private List setubiResultList = null;

    /**
     * 通知端末検索結果レコード保持リストです。
     */
    private List termIdResultList = null;

    /**
     * 設定種別検索結果レコード保持リストです。
     */
    private List seteiSyubetuResultList = null;

    /**
     * 設定項目１１検索結果レコード保持リストです。
     */
    private List setItem11ResultList = null;

    /**
     * 設定項目１４検索結果レコード保持リストです。
     */
    private List setItem14ResultList = null;

    /**
     * 設定項目２１検索結果レコード保持リストです。
     */
    private List setItem21ResultList = null;

    /**
     * 設定項目２２検索結果レコード保持リストです。
     */
    private List setItem22ResultList = null;

    /**
     * 設定項目２３検索結果レコード保持リストです。
     */
    private List setItem23ResultList = null;

    /**
     * 設定項目２４検索結果レコード保持リストです。
     */
    private List setItem24ResultList = null;

    /**
     * 設定項目３検索結果レコード保持リストです。
     */
    private List setItem3ResultList = null;

    /**
     * 対応進捗検索結果レコード保持リストです。
     */
    private List taiouSyintyokuResultList = null;

    /**
     * 設備群検索結果レコード保持リストです。
     */
    private List equiGroupResultList = null;

    /**
     * 設備種別群検索結果レコード保持リストです。
     */
    private List equiKndGroupResultList = null;

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピーの基になるメッセージ
     */
    public SystemAlarmSetupResBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 処理結果が異常でtrueを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理結果
     */
    public boolean isProcessResultError() {
        if (!getProcessResult().equals(ProcessResultConstants.NORMAL)) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] ビル情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult ビル情報検索結果
     */
    public void setBilResultList(List newResult) {
        bilResultList = newResult;
    }

    /**
     * <p>[概 要] ビル情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報検索結果
     */
    public List getBilResultList() {
        return bilResultList;
    }

    /**
     * <p>[概 要] エリア検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult エリア情報検索結果
     */
    public void setAreaResultList(List newResult) {
        areaResultList = newResult;
    }

    /**
     * <p>[概 要] エリア情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリア情報検索結果
     */
    public List getAreaResultList() {
        return areaResultList;
    }

    /**
     * <p>[概 要] 県域情報検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 県域情報検索結果
     */
    public void setPreRegResultList(List newResult) {
        preRegResultList = newResult;
    }

    /**
     * <p>[概 要] 県域情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域情報検索結果
     */
    public List getPreRegResultList() {
        return preRegResultList;
    }

    /**
     * <p>[概 要] サービスセンタ情報検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult サービスセンタ情報検索結果
     */
    public void setServCntResultList(List newResult) {
        servCntResultList = newResult;
    }

    /**
     * <p>[概 要] サービスセンタ情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタ情報検索結果
     */
    public List getServCntResultList() {
        return servCntResultList;
    }

    /**
     * <p>[概 要] ビル資産管理会社情報検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult ビル資産管理会社情報検索結果
     */
    public void setMngCompResultList(List newResult) {
        mngCompResultList = newResult;
    }

    /**
     * <p>[概 要] ビル資産管理会社情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル資産管理会社情報検索結果
     */
    public List getMngCompResultList() {
        return mngCompResultList;
    }

    /**
     * <p>[概 要] フロア情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロア情報検索結果
     */
    public List getFloorResultList() {
        return floorResultList;
    }

    /**
     * <p>[概 要] フロア情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult フロア情報検索結果
     */
    public void setFloorResultList(List newResult) {
        floorResultList = newResult;
    }

    /**
     * <p>[概 要] 設備・号器情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器情報検索結果
     */
    public List getSetubiResultList() {
        return setubiResultList;
    }

    /**
     * <p>[概 要] 設備・号器情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 設備・号器情報検索結果
     */
    public void setSetubiResultList(List newResult) {
        setubiResultList = newResult;
    }

    /**
     * <p>[概 要] 通知端末情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知端末情報検索結果
     */
    public List getTermIdResultList() {
        return termIdResultList;
    }

    /**
     * <p>[概 要] 通知端末情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 通知端末情報検索結果
     */
    public void setTermIdResultList(List newResult) {
        termIdResultList = newResult;
    }

    /**
     * <p>[概 要] 設定種別情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定種別情報検索結果
     */
    public List getSeteiSyubetuResultList() {
        return seteiSyubetuResultList;
    }

    /**
     * <p>[概 要] 設定種別情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 設定種別情報検索結果
     */
    public void setSeteiSyubetuResultList(List newResult) {
        seteiSyubetuResultList = newResult;
    }

    /**
     * <p>[概 要] 設定項目１１情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定項目１１情報検索結果
     */
    public List getSetItem11ResultList() {
        return setItem11ResultList;
    }

    /**
     * <p>[概 要] 設定項目１１情報検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 設定項目１１情報検索結果
     */
    public void setSetItem11ResultList(List newResult) {
        setItem11ResultList = newResult;
    }

    /**
     * <p>[概 要] 設定項目１情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定項目１情報検索結果
     */
    public List getSetItem14ResultList() {
        return setItem14ResultList;
    }

    /**
     * <p>[概 要] 設定項目１４情報検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 設定項目１４情報検索結果
     */
    public void setSetItem14ResultList(List newResult) {
        setItem14ResultList = newResult;
    }

    /**
     * <p>[概 要] 設定項目２１情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定項目２１情報検索結果
     */
    public List getSetItem21ResultList() {
        return setItem21ResultList;
    }

    /**
     * <p>[概 要] 設定項目２１情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 設定項目２１情報検索結果
     */
    public void setSetItem21ResultList(List newResult) {
        setItem21ResultList = newResult;
    }

    /**
     * <p>[概 要] 設定項目２２情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定項目２２情報検索結果
     */
    public List getSetItem22ResultList() {
        return setItem22ResultList;
    }

    /**
     * <p>[概 要] 設定項目２２情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 設定項目２２情報検索結果
     */
    public void setSetItem22ResultList(List newResult) {
        setItem22ResultList = newResult;
    }

    /**
     * <p>[概 要] 設定項目２３情報検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 設定項目２３情報検索結果
     */
    public void setSetItem23ResultList(List newResult) {
        setItem23ResultList = newResult;
    }

    /**
     * <p>[概 要] 設定項目２３情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定項目２３情報検索結果
     */
    public List getSetItem23ResultList() {
        return setItem23ResultList;
    }

    /**
     * <p>[概 要] 設定項目２４情報検索結果を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 設定項目２４情報検索結果
     */
    public void setSetItem24ResultList(List newResult) {
        setItem24ResultList = newResult;
    }

    /**
     * <p>[概 要] 設定項目２４情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定項目２４情報検索結果
     */
    public List getSetItem24ResultList() {
        return setItem24ResultList;
    }

    /**
     * <p>[概 要] 設定項目３情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定項目３情報検索結果
     */
    public List getSetItem3ResultList() {
        return setItem3ResultList;
    }

    /**
     * <p>[概 要] 設定項目３情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 設定項目３情報検索結果
     */
    public void setSetItem3ResultList(List newResult) {
        setItem3ResultList = newResult;
    }

    /**
     * <p>[概 要] 対応進捗情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応進捗情報検索結果
     */
    public List getTaiouSyintyokuResultList() {
        return taiouSyintyokuResultList;
    }

    /**
     * <p>[概 要] 対応進捗情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 対応進捗情報検索結果
     */
    public void setTaiouSyintyokuResultList(List newResult) {
        taiouSyintyokuResultList = newResult;
    }

    /**
     * <p>[概 要] 設備群情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備群情報検索結果
     */
    public List getEquiGroupResultList() {
        return equiGroupResultList;
    }

    /**
     * <p>[概 要] 設備群情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 設備群情報検索結果
     */
    public void setEquiGroupResultList(List newResult) {
        equiGroupResultList = newResult;
    }

    /**
     * <p>[概 要] 設備種別群情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備種別群情報検索結果
     */
    public List getEquiKndGroupResultList() {
        return equiKndGroupResultList;
    }

    /**
     * <p>[概 要] 設備種別群情報検索結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResult 設備種別群情報検索結果
     */
    public void setEquiKndGroupResultList(List newResult) {
        equiKndGroupResultList = newResult;
    }

}

/*
 * $Log: SystemAlarmSetupResBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
