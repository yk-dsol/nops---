package jp.co.ntt_f.ops.switchsiteclient.support.general.switchsite;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;

import java.sql.SQLException;

/**
 * <p>[概 要] 運用中サイトフフラグ更新クラスです。</p>
 * <p>[詳 細] 処理実行時の運用中サイトフラグと、サイト切替切戻処理の種類から、<br>
 *           更新対象のDBを特定して、運用中サイトフラグを更新する。</p>
 * <p>[備 考] 更新対象のDBにアクセスできない場合は異常終了とします。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/01 III-V1-5-1 新規。</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 2017/06/01 土屋 裕児
 */
public class SwitchOperatingSiteFlg extends AbstractSwitchSiteComponent  {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SwitchOperatingSiteFlg.java,v 1.3 2017/06/29 09:00:38 y-tuchiya Exp $";
    
    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SwitchOperatingSiteFlg";
    
    /**
     * 運用中サイトフフラグ更新処理の実行結果判定用フラグ
     * ※デフォルトはfalse:失敗
     */
    private boolean isProcessSuccess = false;
    
    /**
     * 端末共通情報を取得です。
     */
    private ClientCommonInfo comInfo = ClientCommonInfo.getInstance();

    /**
     * <p>[概 要] コンストラクタ。</p>
     * <p>[詳 細] インスタンスのパラメータ(サイト切替切戻の処理(CD))をスーパークラスに引き継ぐ。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 新規</p>
     * @param processingCD サイト切替切戻の処理(CD)
     */
    public SwitchOperatingSiteFlg(int processingCD) {
        super(processingCD);
    }

    /**
     * <p>[概 要] 更新対象のDB(現用または予備サイト)の運用中サイトフラグを更新する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] サイト切替切戻の各処理で継承します。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 新規</p>
     */
    protected void doMain() {
        
        DBConnection conct = null;
        String functionName = SwitchSiteCL.functionName;
        String[] processName = new String[] {(String) switchSiteCL.getSwitchProcessingItemList().get(processingCD - 1)};
        
        try {
            
            // 運用中サイトフラグを更新する側のDBコネクションを取得する。
            // 取得できない場合、運用中サイトの運用中サイトフラグ更新処理なら完了
            // その他は異常終了とする。
            conct = getCorrectDBConnection();
            if (conct == null) {
                if (processingCD == SwitchSiteCL.OPERATION_FLG_CHANGE) {
                    isProcessSuccess = true;
                } else {
                    isProcessSuccess = false;
                }
                return;
            }

            // 更新する運用中サイトフラグの値を取得する。
            // ※現在の運用中サイトフラグが0の場合は1、1の場合は0を取得
            int operatingSiteFlg = switchSiteCL.getResultOperatingSiteFlg() == SwitchSiteCL.GENYOU_OPERATING
                            ? SwitchSiteCL.YOBI_OPERATING : SwitchSiteCL.GENYOU_OPERATING;

            // 運用中サイトフラグを更新して、実行結果を更新する。
            // １件以上、レコードが更新できた場合、成功とする。
            isProcessSuccess = updateOperatingSiteFlg(conct, operatingSiteFlg) == 0 ? false : true;
            conct.commit();
            
        } catch (SQLException e) {
            logHelper.writeErrorLog(functionName, "LY00018", processName, e);
            try {
                conct.rollback();
            } catch (SQLException e1) {
                logHelper.writeErrorLog(functionName, "LY00013", processName, e1);
            }
            // 例外が発生した場合は、強制的に実行結果を失敗とする。
            isProcessSuccess = false;
        }
    }
    
    /**
     * <p>[概 要] 更新対象のDBコネクションを取得。</p>
     * <p>[詳 細] 運用中サイトフラグ及び、サイト切替切戻の処理(CD)から<br>
     *           接続先のDBコネクションを特定、取得する。</p>
     * <p>[備 考] 対象のDBコネクションが取得できない場合、nullを返す。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 新規</p>
     * @return DBConnection 更新対象のDBのコネクション
     */
    private DBConnection getCorrectDBConnection() {
        
        // サイト切替切戻の処理(CD)判定
        if (SwitchSiteCL.OPERATION_FLG_CHANGE == processingCD) {
            // サイト切替切戻の処理(CD)が運用中サイトの運用中サイトフラグ更新処理の場合
            if (switchSiteCL.getResultOperatingSiteFlg() == SwitchSiteCL.GENYOU_OPERATING && switchSiteCL.canGenyouDataSource()) {
                // サイト切替の場合、現用サイトのDBコネクションを返す。
                return switchSiteCL.getGenyouDBconct();
            } 
            else if (switchSiteCL.getResultOperatingSiteFlg() == SwitchSiteCL.YOBI_OPERATING && switchSiteCL.canYobiDataSource()) {
                // サイト切戻の場合、予備サイトのDBコネクションを返す。
                return switchSiteCL.getYobiDBconct();
            }
        } 
        else if (SwitchSiteCL.OPPOSITE_FLG_CHANGE == processingCD) {
            // サイト切替切戻の処理(CD)が対向サイトの運用中サイトフラグ更新処理の場合
            if (switchSiteCL.getResultOperatingSiteFlg() == SwitchSiteCL.GENYOU_OPERATING && switchSiteCL.canYobiDataSource()) {
                // サイト切替の場合、予備サイトのDBコネクションを返す。
                return switchSiteCL.getYobiDBconct();
            } 
            else if (switchSiteCL.getResultOperatingSiteFlg() == SwitchSiteCL.YOBI_OPERATING && switchSiteCL.canGenyouDataSource()) {
                // サイト切戻の場合、現用サイトのDBコネクションを返す。
                return switchSiteCL.getGenyouDBconct();
            }
        }
        
        return null;
    }
    
    /**
     * <p>[概 要] 運用中サイトフラグを更新する。</p>
     * <p>[詳 細] 引数の運用中サイトフラグの値で運用中サイトフラグを更新する。</p>
     * <p>[備 考] 対象のDBコネクションが取得できない場合、nullを返す。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 新規</p>
     * @param conct 更新対象のDBのコネクション
     * @param operatingSiteFlg 更新する運用中サイトフラグの値
     * @return int 更新したレコード数
     * @throws SQLException SQL実行時の例外
     */
    int updateOperatingSiteFlg(DBConnection conct, int operatingSiteFlg) throws SQLException {
        
        // シンプルSQLupdate節を設定します。
        UpdateClause update = new UpdateClause();
        update.intColumn("A_OPERATING_SITE_FLG").setValue(operatingSiteFlg);
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(comInfo.getUserId());
        
        // シンプルSQLwhere節を設定します。
        WhereClause where = new WhereClause();
        
        // シンプルSQLHINT節を設定します。
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(DBUtil.createSelHintComment(CLASS_NAME));
        int recordCount = SimpleSQLExecuter.update(conct, "E_OPERATING_SITE", update, where, hintClauseSel, true);

        return recordCount;
    }

    /**
     * <p>[概 要] 運用中サイトフフラグ更新処理の結果の確認メソッド。</p>
     * <p>[詳 細] 処理の実行結果としてbooleanを返す。</p>
     * <p>[備 考] treu:成功, false:失敗。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @return boolean 処理の実行結果
     */
    protected boolean checkResult() {
        return isProcessSuccess;
    }
}
