package jp.co.ntt_f.ops.common.bizcomponent.eventhistory;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractDisableStatementCacheInsertDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 操作履歴情報を登録します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] CWK2-0023S後 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/12/01 山口 優 初版
 */
public final class NonCacheInsertEventDAO extends AbstractDisableStatementCacheInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NonCacheInsertEventDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "イベント履歴管理機能";

    /**
     * INSERT用SQLです。
     */
    private static final String INSERT_SQL =
        "INSERT " + DBUtil.createInsHint("", "NonCacheInsertEventDAO")
        + " INTO E_EVENT@@@DB_LINK@@@"
        + " (A_IBNT_ID, A_EVENT_SBT, A_EVENT_NAIYO, A_EVENT_DT, A_USER_COMP_NM, "
        + "A_USER_BUMN_NM, A_USER_NM, A_IP_ADDRESS, A_USERKBN_NM, A_SITEN_CD, "
        + "A_SITEN_RID, A_EIGYO_CD, A_EIGYO_RID, A_SC_CD, A_SC_RID, "
        + "A_BILL_ID, A_BILL_RID, A_BILL_TA_NM, A_FLOOR_CD, A_FLOOR_NM, "
        + "A_FLOOR_TA_NM, A_SOTI_ID, A_KSOUCHI_RID, A_TAIOU_SOT_NM, A_SISNKAI_BI_CD, "
        + "A_SISNKAI_BK_RID, A_SISNKAI_SOTA_CD, A_SISNKAI_SO_RID, A_SISNKAI_TA_NM, A_SISNJGSH_CD, "
        + "A_SISNJGSH_RID, A_KEIHOU_NM, A_KEIHOUSBT_NM, A_TAIOUBUNRUI_NM, A_REC_TIMESTAMP, A_REC_UPDATE_ID) "
        + "VALUES("
        + "A_IBNT_ID_SEQ.NEXTVAL@@@DB_LINK@@@, ?, ?, SYSDATE, ?, "
        + "?, ?, ?, ?, ?, "
        + "?, ?, ?, ?, ?, "
        + "?, ?, ?, ?, ?, "
        + "?, ?, ?, ?, ?, "
        + "?, ?, ?, ?, ?, "
        + "?, ?, ?, ?, SYSDATE, ?)";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public NonCacheInsertEventDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        String sql = null;
        EventHistoryManageBO eventHistoryManageBO = (EventHistoryManageBO)bo;
        String dbLink = eventHistoryManageBO.getDblinkNm();

        // DBLink名称が設定されている場合は、SQL文にDBLink名称の指定を追加する
        // 操作履歴登録パラメータに設定されているDBLink名称には"@"が付いていない為、
        // SQL作成時にDBLinkに"@"を追加する。

        sql = INSERT_SQL;

        // DBリンク名が設定されている場合は、各テーブルにDBリンク名をつける。
        if (dbLink != null && dbLink.length() > 0) {
            sql = sql.replaceAll("@@@DB_LINK@@@", "@".concat(dbLink));
        } else {
            sql = sql.replaceAll("@@@DB_LINK@@@", "");
        }

        return sql.toString();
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

        EventHistoryManageBO bo = (EventHistoryManageBO) ibo;

        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        int index = 1;

        psWrap.setIntNull(index++, bo.getEventSbt());
        psWrap.setString(index++, bo.getEventNaiyo());
        psWrap.setString(index++, bo.getCompanyNm());
        psWrap.setString(index++, bo.getBusyoNm());
        psWrap.setString(index++, bo.getPersonalUserName());
        psWrap.setString(index++, bo.getSenderIpAddress());
        psWrap.setString(index++, bo.getUserkbnNm());
        psWrap.setIntNull(index++, bo.getSitenCd());
        psWrap.setLongNull(index++, bo.getSitenRid());
        psWrap.setIntNull(index++, bo.getEigyoCd());
        psWrap.setLongNull(index++, bo.getEigyoRid());
        psWrap.setIntNull(index++, bo.getScCd());
        psWrap.setLongNull(index++, bo.getScRid());
        psWrap.setString(index++, bo.getBillId());
        psWrap.setLongNull(index++, bo.getBillRid());
        psWrap.setString(index++, bo.getBillTaNm());
        psWrap.setIntNull(index++, bo.getFloorCd());
        psWrap.setString(index++, bo.getFloorNm());
        psWrap.setString(index++, bo.getFloorTaNm());
        psWrap.setString(index++, bo.getSotiId());
        psWrap.setLongNull(index++, bo.getKsouchiRid());
        psWrap.setString(index++, bo.getTaiouSotNm());
        psWrap.setIntNull(index++, bo.getSisnkaiBiCd());
        psWrap.setLongNull(index++, bo.getSisnkaiBkRid());
        psWrap.setIntNull(index++, bo.getSisnkaiSotaCd());
        psWrap.setLongNull(index++, bo.getSisnkaiSoRid());
        psWrap.setString(index++, bo.getSisnkaiTaNm());
        psWrap.setIntNull(index++, bo.getSisnjgshCd());
        psWrap.setLongNull(index++, bo.getSisnjgshRid());
        psWrap.setString(index++, bo.getKeihouNm());
        psWrap.setString(index++, bo.getKeihousbtNm());
        psWrap.setString(index++, bo.getTaioubunruiNm());
        psWrap.setString(index++, bo.getUserId());

        return null;
    }
}

/*
 * $Log: NonCacheInsertEventDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
