package jp.co.ntt_f.ops.common.constants;

// III-V1-5-1 削除開始
//import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
// III-V1-5-1 削除終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] スキーマ名の共通クラスです。</p>
 * <p>[詳 細] 共通定数を定義します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8</p>
 * <p>[履 歴] 2017/06/23 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 松田 哲郎
 * @author 2017/06/23 陳 ろ III-V1-5-1 変更
 */
public final class DataCreateConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataCreateConstants.java,v 1.2 2017/06/23 09:58:39 chin Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(DataCreateConstants.class);

    // III-V1-5-1 削除開始
    ///**
     //* WK・差分テーブルのスキーマ名です。
     //*/
    //public static final String WK_SCHEMA_NM = getWkSchemaNm();

    ///**
     //* 設備監視のスキーマ名です。
     //*/
    //public static final String KANSHI_SCHEMA_NM = getKanshiSchemaNm();
    // III-V1-5-1 削除終了

    /**
     * 全国共通情報の設備管理のスキーマ名です。
     */
    public static final String COM_SCHEMA_NM = "REPSYS";

    /**
     * 定期取得データ反映処理の設備管理のスキーマ名です。
     */
    public static final String SOPHIA_SCHEMA_NM = "GYKADMIN";

    // III-V1-5-1 追加開始
    /**
     * 設備監視の東のスキーマ名です。
     */
    public static final String KANSHI_EAST_SCHEMA_NM = "DBKSE";

    /**
     * 設備監視の西のスキーマ名です。
     */
    public static final String KANSHI_WEST_SCHEMA_NM = "DBKSW";
    // III-V1-5-1 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private DataCreateConstants() {
    }

    /**
     * <p>[概 要] WK・差分テーブルのスキーマ名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/23 III-V1-5-1 削除。</p>
     * @return WK・差分テーブルのスキーマ名
     */
    //private static String getWkSchemaNm() {
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //int opcSbtCd = dscProxy.getPrimaryOpcSbtCd();
        //String wkSchemaNm = "scott";
        //if (opcSbtCd == OpsSbtCdConstants.EAST) {
            //wkSchemaNm = AdhocConfigMap.get("DATA_SAKUSEI_WKSCHEMA_EAST");
        //} else if (opcSbtCd == OpsSbtCdConstants.WEST) {
            //wkSchemaNm = AdhocConfigMap.get("DATA_SAKUSEI_WKSCHEMA_WEST");
        //} else {
            //if (MHH.isDebug()) {
                //MHH.debug("■想定外！スキーマ名の取得失敗■opcSbtCd = " + opcSbtCd);
            //}
        //}
        //if (MHH.isDebug()) {
            //MHH.debug("◇WK・差分テーブルのスキーマ名◇WK_SCHEMA_NM = " + wkSchemaNm);
        //}
        //return wkSchemaNm;
    //}

    /**
     * <p>[概 要] 設備監視のスキーマ名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/23 III-V1-5-1 削除。</p>
     * @return 設備監視のスキーマ名
     */
    //private static String getKanshiSchemaNm() {
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //int opcSbtCd = dscProxy.getPrimaryOpcSbtCd();
        //String kanshiSchemaNm = "scott";
        //if (opcSbtCd == OpsSbtCdConstants.EAST) {
            //kanshiSchemaNm = AdhocConfigMap.get("DATA_SAKUSEI_KANSHISCHEMA_EAST");
        //} else if (opcSbtCd == OpsSbtCdConstants.WEST) {
            //kanshiSchemaNm = AdhocConfigMap.get("DATA_SAKUSEI_KANSHISCHEMA_WEST");
        //} else {
            //if (MHH.isDebug()) {
                //MHH.debug("■想定外！スキーマ名の取得失敗■opcSbtCd = " + opcSbtCd);
            //}
        //}
        //if (MHH.isDebug()) {
            //MHH.debug("◇設備監視のスキーマ名◇KANSHI_SCHEMA_NM = " + kanshiSchemaNm);
        //}
        //return kanshiSchemaNm;
    //}
}

/*
 * $Log: DataCreateConstants.java,v $
 * Revision 1.2  2017/06/23 09:58:39  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
