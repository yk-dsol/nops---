package jp.co.ntt_f.ops.operation.bizcomponent.eventhistory.eventhistorysrch.eventhistorysrch;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComDBAccessBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComDBAccessDAO;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchTeisuuBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] イベント区分リストを取得のためのデータベースアクセスクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 */
public class EventHistorySrchEventCombDAO extends SComDBAccessDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistorySrchEventCombDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * クラス名称です。
     */
    private static final String CLASS_NAME = "EventHistorySrchEventCombDAO";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "イベント区分リスト取得DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
            "EventHistorySrchEventCombDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.
            getMessageHandlingHelper(EventHistorySrchEventCombDAO.class);

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT " + HINT
            + " A.A_EVENT_M_CD, "       // イベント中区分ＣＤ
            + " B.A_EVENT_M_NM, "       // イベント中区分名称
            + " A.A_EVENT_S_CD, "       // イベント小区分ＣＤ
            + " C.A_EVENT_S_NM "        // イベント小区分名称

            + " FROM E_EVENTSBT A, "    // イベント種別
            + " E_EVENT_M B, "          // イベント履歴中区分
            + " E_EVENT_S C "           // イベント履歴小区分

            + " WHERE A.A_EVENT_M_CD = B.A_EVENT_M_CD "    // 中区分ＣＤ
            + " AND   A.A_EVENT_S_CD = C.A_EVENT_S_CD ";   // 小区分ＣＤ

    /**
     * <p>[概 要] 検索結果を返すメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param eventLCd イベント大区分ＣＤ
     * @param eventMCd イベント中区分ＣＤ
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public List getList(DBConnection conn, String eventLCd, String eventMCd)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        // 検索条件の格納用です。
        List altSearch = new ArrayList();
        // SQL文を生成します。
        StringBuffer query = new StringBuffer(SELECT_SQL);

        // イベント大区分ＣＤ条件を追加します。
        if (eventLCd != null && eventLCd.length() > 0) {
            query.append(" AND A.A_EVENT_L_CD = ?");
            altSearch.add(eventLCd);
        }

        // イベント中区分ＣＤ条件を追加します。
        if (eventMCd != null && eventMCd.length() > 0) {
            query.append(" AND A.A_EVENT_M_CD = ?");
            altSearch.add(eventMCd);
        }
        // ORDERBY順
        // 連絡配信の場合は並び替え順序を変えます。
        if (eventLCd.equals(EventHistorySrchTeisuuBO.CONTACT)) {
            query.append(" ORDER BY A_EVENT_SBT ");
        } else {
            query.append(" ORDER BY A_EVENT_M_CD, A_EVENT_S_CD ");
        }

        SComDBAccessBO bo = new SComDBAccessBO();

        // 検索条件を指定します。
        bo.setPar(altSearch.toArray());
        bo.setSql(query.toString());
        select(conn, bo);
        if (MHH.isDebug()) {
            MHH.debug("result:" +  bo.getResultList());
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
        // インスタンスを開放します。
        query = null;
        altSearch = null;

        return bo.getResultList();
    }
}

/*
 * $Log: EventHistorySrchEventCombDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
