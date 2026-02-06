package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoManage.NoticeInfoManage;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NoticeInfoCancelConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.EditInfoAlarmBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 復旧アラーム設定条件削除DAOです。</p>
 * <p>[詳 細] 復旧によるアラーム設定条件の削除を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/28 v3_2-35 新規
 *            2008/03/31 CW32-0405 SI修正</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/28 井堀 亮佑 初版
 * @author 2008/03/31 井堀 亮佑 CW32-0405 SI修正
 */
public final class DeleteNoticeInfoTargetDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DeleteNoticeInfoTargetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "復旧アラーム設定条件削除";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(DeleteNoticeInfoTargetDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public DeleteNoticeInfoTargetDAO(String newUserId) {
         super(FUNCTION_NAME, newUserId);
     }

    /**
     * ヒント句１です。
     */
    private static final String HINT1 =
        DBUtil.createDelHint("INDEX(TAISYO E_ALM_TAISYO_MGT_N1)",
            "DeleteNoticeInfoTargetDAO");

    /**
     * ヒント句２です。
     */
    private static final String HINT2 =
        // CW32-0405 変更開始
        // DBUtil.createSelHint("LEADING(TAISYO2) "
        //         + "INDEX(TAISYO2 E_ALM_TAISYO_MGT_TEST1) "
        //         + "INDEX(SYALM E_SYALM_P) USE_NL(SYALM)",
        //         "");
        DBUtil.createSelHint("LEADING(TAISYO2) "
            + "INDEX(TAISYO2 E_ALM_TAISYO_MGT_N3) "
            + "INDEX(SYALM E_SYALM_P) USE_NL(SYALM)",
            "");
        // CW32-0405 変更終了

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        String deleteSql =
            "DELETE " + HINT1 + " "
            + " FROM "
                + "E_ALM_TAISYO_MGT TAISYO "
            + "WHERE "
                + "TAISYO.A_ALM_ID IN "
                + "(SELECT "
                    + HINT2 + " "
                    + "SYALM.A_ALM_ID "
                + "FROM "
                    + "E_SYALM SYALM,"
                    + "E_ALM_TAISYO_MGT TAISYO2 "
                + "WHERE "
                    + "TAISYO2.A_KEIHO_ID = ? AND "
                    + "SYALM.A_ALM_ID = TAISYO2.A_ALM_ID AND "
                    + "SYALM.A_TUCHI_KAIJO  = " + NoticeInfoCancelConstants.FLG_ON + " ) "
                + "AND "
                + "TAISYO.A_KEIHO_ID = ?";
        return deleteSql;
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

        EditInfoAlarmBO alarmBO = (EditInfoAlarmBO)ibo;
        ps.setLong(1, alarmBO.getHAKeihoId());
        ps.setLong(2, alarmBO.getHAKeihoId());
        return ps;
    }
}

/*
 * $Log: DeleteNoticeInfoTargetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */