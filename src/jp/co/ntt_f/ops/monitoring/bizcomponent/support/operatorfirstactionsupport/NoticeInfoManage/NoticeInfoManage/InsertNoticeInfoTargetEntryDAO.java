package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoManage.NoticeInfoManage;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] アラーム対象警報登録DAOです。</p>
 * <p>[詳 細] アラーム対象警報を登録します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/28 v3_2-35 対応。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/28 井堀 亮佑 初版
 */
public final class InsertNoticeInfoTargetEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InsertNoticeInfoTargetEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム対象警報登録DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "InsertNoticeInfoTargetEntryDAO");

    /**
     * 更新用ユーザIDです。
     */
    private String insertUserId = FunctionConstants.NOTICEINFO_MANAGE_ID;

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(InsertNoticeInfoTargetEntryDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public InsertNoticeInfoTargetEntryDAO(String newUserId) {
         super(FUNCTION_NAME, newUserId);
     }

     /**
      * <p>[概 要] 実行するSQLを作成します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param bo ビジネスオブジェクト
      * @return 実行するSQL
      */
     protected String createSql(IBusinessObject bo) {

         String insertSql =
             "INSERT "
                + HINT + " "
             + "INTO "
                + "E_ALM_TAISYO_MGT ( "
                + "A_ALM_TAISYO_ID, "
                + "A_ALM_ID, "
                + "A_BILL_ID, "
                + "A_KEIHO_ID, "
                + "A_ALM_THCHI_TIME, "
                + "A_ENT_TIME, "
                + "A_REC_TIMESTAMP, "
                + "A_REC_UPDATE_ID "
                + ") VALUES( "
                + "A_ALM_TAISYO_ID_SEQ.NEXTVAL, "
                + "?, "
                + "?, "
                + "?, "
                + "?, "
                + "?, "
                + "SYSDATE, "
                + "? )";

         return insertSql;
     }

     /**
      * <p>[概 要] SQLのパラメータを設定します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param ps パラメタを設定するプリペアドステートメント
      * @param ibo ビジネスオブジェクト
      * @return パラメタが設定されたプリペアドステートメント
      * @throws SQLException データベースアクセスエラーが発生した場合
      */
     protected PreparedStatement setParameter(PreparedStatement ps,
             IBusinessObject ibo) throws SQLException {


            NoticeInfoTargetManageEntryBO alarmBo = (NoticeInfoTargetManageEntryBO)ibo;

            ps.setLong(1, alarmBo.getAlarmId());
            ps.setString(2, alarmBo.getBillId());
            ps.setLong(3, alarmBo.getKeihoId());
            ps.setTimestamp(4, alarmBo.getTuchiTime());
            ps.setTimestamp(5, alarmBo.getEntTime());
            ps.setString(6, insertUserId);

            return ps;
     }
}
