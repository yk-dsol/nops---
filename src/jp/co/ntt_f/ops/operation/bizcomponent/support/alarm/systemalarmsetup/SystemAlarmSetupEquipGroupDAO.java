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
 * <p>[概 要] 設備群情報を取得するDAOクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 */
public class SystemAlarmSetupEquipGroupDAO extends SComDBAccessDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmSetupEquipGroupDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備群情報取得DAO";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SystemAlarmSetupEquipGroupDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
            "SystemAlarmSetupEquipGroupDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
    = MessageHandlerUtil.getMessageHandlingHelper(SystemAlarmSetupEquipGroupDAO.class);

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

        // 監視装置ID
        String sotiId = req.getSotiId();

        // 対応装置種別ＣＤ
        int taiouKind = req.getTaiouKind();

        // 監視装置IDがある、かつ対応装置種別ＣＤ＝１（監視装置）
        if (sotiId != null && sotiId.length() > 0
                && taiouKind == SystemAlarmSetupReqBO.TAIOU_SOUTI_SHUBETU_EQUIP) {
            sql = SELECT_SQL + " A.A_SOTIGN_CD, " + " A.A_SOTIGN_NM "
                    + " FROM E_SOTIGN A, E_SOTI B "
                    + " WHERE A.A_SOTIGN_CD = B.A_SOTIGN_CD "
                    + " AND B.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " "
                    + " AND B.A_SOTI_ID = '" + sotiId.trim() + "' ";
        } else {
            // 監視装置IDがない、または対応装置種別ＣＤ <> １
            sql = SELECT_SQL + " A.A_SOTIGN_CD, "
                    + " A.A_SOTIGN_NM "
                    + " FROM E_SOTIGN A ";
        }

        sql = sql + " ORDER BY A_SOTIGN_CD ";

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
 * $Log: SystemAlarmSetupEquipGroupDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */