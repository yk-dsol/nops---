package jp.co.ntt_f.ops.switchsiteclient.base.log;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.switchsiteclient.support.general.switchsite.SwitchSiteCL;

import java.sql.SQLException;

/**
 * <p>[概 要] DBログの登録クラス。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/28 III-V1-5-1 新規。</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1 $</p>
 * @author 2017/06/28 土屋 裕児
 */
public class BaseDBLog {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BaseDBLog.java,v 1.1 2017/06/29 09:00:38 y-tuchiya Exp $";
    
    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "BaseDBLog";
    
    /**
     * 端末共通情報を取得です。
     */
    public static ClientCommonInfo comInfo = ClientCommonInfo.getInstance();
    
    /**
     * ログ出力用インスタンス
     */
    private final LogHelperWrapper logHelper = new LogHelperWrapper();
    
    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/28 III-V1-5-1 新規。</p>
     * @param conct DBコネクション
     * @param message ログメッセージ
     * @return recordCount 登録したレコード数
     */
    int insertDBLog(DBConnection conct, String message) {
        
        int recordCount = 0;
        
        try {
            
            // シンプルSQLupdate節を設定します。
            InsertClause insert = new InsertClause();
            insert.longColumn("A_LOG_ID").setValue(OracleSequenceGenerator.nextLongValue(conct, "A_LOG_ID_SEQ"));
            insert.stringColumn("A_LOG").setValue(message);
            insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            insert.stringColumn("A_REC_UPDATE_ID").setValue(comInfo.getUserId());
            
            // シンプルSQLHINT節を設定します。
            HintClause hintClauseSel = new HintClause();
            hintClauseSel.setComment(DBUtil.createSelHintComment(CLASS_NAME));
            recordCount = SimpleSQLExecuter.insert(conct, "E_CHANGE_SITE_LOG", insert, hintClauseSel);
            conct.commit();
        
        } catch (SQLException e) {
            logHelper.writeWarningLog(SwitchSiteCL.functionName, "LY00014", e);
            try {
                conct.rollback();
            } catch (SQLException e1) {
                logHelper.writeWarningLog(SwitchSiteCL.functionName, "LY00015", e1);
            }
            e.printStackTrace();
        } catch ( Exception e) {
            logHelper.writeWarningLog(SwitchSiteCL.functionName, "LY00014", e);
            try {
                conct.rollback();
            } catch (SQLException e1) {
                logHelper.writeWarningLog(SwitchSiteCL.functionName, "LY00015", e1);
            }
        }

        return recordCount;
    }
}
