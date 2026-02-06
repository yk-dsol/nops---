package jp.co.ntt_f.ops.operation.bizcomponent.support.alarm.systemalarmsetup;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComDBAccessBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComDBAccessDAO;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.message.cs.support.alarm.systemalarmsetup.SystemAlarmSetupReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 資産管理会社情報を取得のためのDAOクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 */
public class SystemAlarmSetupPortMngDAO extends SComDBAccessDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmSetupPortMngDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "資産管理会社情報取得DAO";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SystemAlarmSetupPortMngDAO";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
            "SystemAlarmSetupPortMngDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.
            getMessageHandlingHelper(SystemAlarmSetupPortMngDAO.class);

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT " + HINT;

    /**
     * <p>[概 要] 検索結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param ibo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public List getList(DBConnection conn, IBusinessObject ibo)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("bo:" + ibo);
        }

        SystemAlarmSetupReqBO req = (SystemAlarmSetupReqBO) ibo;

        String sql = "";
        String tableName = "";
        String fildName = "";

        // 監視装置があるかどうか
        String sotiId = req.getSotiId();
        if (sotiId != null && sotiId.length() > 0) {
            // 対応装置種別ＣＤによって、SQL文を決めます。
            int taiouKind = req.getTaiouKind();
            if (taiouKind == SystemAlarmSetupReqBO.TAIOU_SOUTI_SHUBETU_EQUIP) {
                // 監視装置
                tableName = "E_SOTI";
                fildName = "A_SOTI_ID";
            } else if (taiouKind == SystemAlarmSetupReqBO.TAIOU_SOUTI_SHUBETU_CENTER_CONNECT) {
                // センタ接続装置
                tableName = "E_CENTER_DIV";
                fildName = "A_CENTER_DIV_ID";
            } else if (taiouKind == SystemAlarmSetupReqBO.TAIOU_SOUTI_SHUBETU_INFO_TRANS) {
                // 情報転送装置
                tableName = "E_XFER";
                fildName = "A_XFER_ID";
            } else if (taiouKind == SystemAlarmSetupReqBO.TAIOU_SOUTI_SHUBETU_INFO_TRANS_UNIT) {
                // 情報転送装置ユニット
                tableName = "E_XFERUNIT";
                fildName = "A_XFERUNIT_ID";
            } else if (taiouKind == SystemAlarmSetupReqBO.TAIOU_SOUTI_SHUBETU_BKUP_RE) {
                // 簡易ＲＥ
                tableName = "E_KANNIRE";
                fildName = "A_KANNIRE_ID";
            }

            sql = SELECT_SQL + " A.A_SISNKAI_CD, " + " A.A_SISNKAI_NM "
                    + " FROM E_SISNKAI A," + tableName + " B "
                    + " WHERE A.A_SISNKAI_CD = B.A_SISNKAI_CD "
                    + " AND A.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
                    + " AND B.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
                    + " AND B." + fildName + " = '" + sotiId.trim() + "' ";
        } else {
            sql = SELECT_SQL + " A.A_SISNKAI_CD, " + " A.A_SISNKAI_NM "
                + " FROM E_SISNKAI A "
                + " WHERE A.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON;
        }
        sql = sql + " ORDER BY A_SISNKAI_CD ";
        SComDBAccessBO bo = new SComDBAccessBO();

        bo.setSql(sql);
        select(conn, bo);

        if (MHH.isDebug()) {
            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        return bo.getResultList();
    }
}

/*
 * $Log: SystemAlarmSetupPortMngDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */