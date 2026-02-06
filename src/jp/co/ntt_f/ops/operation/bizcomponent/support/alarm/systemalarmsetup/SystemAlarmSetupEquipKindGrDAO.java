package jp.co.ntt_f.ops.operation.bizcomponent.support.alarm.systemalarmsetup;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComDBAccessBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComDBAccessDAO;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.alarm.systemalarmsetup.SystemAlarmSetupReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備種別群を取得のためのDAOクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author  宋 万発
 */
public class SystemAlarmSetupEquipKindGrDAO extends SComDBAccessDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmSetupEquipKindGrDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備種別群取得DAO";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SystemAlarmSetupEquipKindGrDAO";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.
            getMessageHandlingHelper(SystemAlarmSetupEquipKindGrDAO.class);

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
            "SystemAlarmSetupEquipKindGrDAO");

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

        // 装置群ＣＤ
        int sotignCd = req.getSotignCd();
        String sql = SELECT_SQL
                + " A.A_SOTISBT_CD, "
                + " A.A_SOTISBT_NM "
                + " FROM E_SOTISBT A ";

        // 装置群ＣＤがあるかどうか
        if (sotignCd != NullValueConstants.INT_NULL) {
            sql = sql + " WHERE A.A_SOTIGN_CD = " + sotignCd + " ";
        }
        sql = sql + " ORDER BY A.A_SOTISBT_CD ";

        SComDBAccessBO bo = new SComDBAccessBO();
        bo.setSql(sql);
        select(conn, bo);

        if (MHH.isDebug()) {
            MHH.debug("result:" + bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        return bo.getResultList();
    }
}

/*
 * $Log: SystemAlarmSetupEquipKindGrDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */