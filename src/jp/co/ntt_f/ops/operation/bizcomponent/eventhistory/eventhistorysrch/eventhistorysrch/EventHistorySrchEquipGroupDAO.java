package jp.co.ntt_f.ops.operation.bizcomponent.eventhistory.eventhistorysrch.eventhistorysrch;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComDBAccessBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComDBAccessDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 設備群情報を取得のためのデータベースアクセスクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/12 CWK2-0123MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/09/12 山口 優 CWK2-0123MA 設備群取得対応
 */

public class EventHistorySrchEquipGroupDAO extends SComDBAccessDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistorySrchEquipGroupDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * クラス名称です。
     */
    private static final String CLASS_NAME = "EventHistorySrchEquipGroupDAO";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備群情報取得DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
            "EventHistorySrchEquipGroupDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.
            getMessageHandlingHelper(EventHistorySrchEquipGroupDAO.class);

    // CWK2-0123MA 修正開始
//    /**
//     * 検索用の SQL 文です。
//     */
//    private static final String SELECT_SQL = "SELECT " + HINT
//            + " A.A_SOTIGN_CD, "
//            + " A.A_SOTIGN_NM "
//            + " FROM E_SOTIGN A "
//            + " ORDER BY A_SOTIGN_CD ";
    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT " + HINT
            + " A.A_SOTIGN_CD, "
            + " A.A_SOTIGN_NM "
            + " FROM E_SOTIGN A "
            + " WHERE A.A_SOTIGN_CD <> 17"
            + " ORDER BY A_SOTIGN_CD ";
    // CWK2-0123MA 修正終了

    /**
     * <p>[概 要] 検索結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public List getList(DBConnection conn)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }

        SComDBAccessBO bo = new SComDBAccessBO();
        bo.setSql(SELECT_SQL);
        select(conn, bo);

        if (MHH.isDebug()) {
            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        return bo.getResultList();
    }
}

/*
 * $Log: EventHistorySrchEquipGroupDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
