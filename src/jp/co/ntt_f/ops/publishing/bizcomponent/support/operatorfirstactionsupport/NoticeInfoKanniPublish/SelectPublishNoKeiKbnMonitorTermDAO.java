package jp.co.ntt_f.ops.publishing.bizcomponent.support.operatorfirstactionsupport.NoticeInfoKanniPublish;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouKbnConstants;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;

/**
 * <p>[概 要] 配信先監視端末取得(監視警報区分なし)を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2008/01/18 v3_2-35 新規
 *            2008/03/22 CW32-0393SI 修正
 *            2008/04/01 CW32-0418SI 修正</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/18 宮澤 宇寛 初版
 * @author 2008/03/22 宮澤 宇寛 CW32-0393SI 修正
 * @author 2008/04/01 宮澤 宇寛 CW32-0418SI 修正
 */
public final class SelectPublishNoKeiKbnMonitorTermDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectPublishNoKeiKbnMonitorTermDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "配信先監視端末取得(監視警報区分なし)";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("LEADING(KEIKBNA) INDEX(KEIKBNA E_KNS_KEI_KBN_N3)"
        +                     " INDEX(KEIKBNB E_KNS_KEI_KBN_N1)"
        +                     " INDEX(KEIKBNC E_KNS_KEI_KBN_N1)"
        +                     " INDEX(DELY E_DELY_TERM_N1 )"
        +                     " INDEX(TERM E_TERM_U1)"
        +                     " INDEX(SERVER E_SERVER_P )"
        +                     " USE_NL(DELY TERM SERVER KEIKBNB KEIKBNC)", "SelectPublishNoKeiKbnMonitorTermDAO");

    /**
     * 検索用のSQL文です。
     */
    private static final String SELECT_SQL

        // 配信先監視端末取得(監視警報区分なし)を取得する。
        = "SELECT " + HINT
        +       "DISTINCT TERM.A_TERM_ID,"     //端末管理・端末管理ＩＤ

        //CW32-0418SI 変更開始
        //+       " TERM.A_KTERM_SBT,"           //端末管理・監視端末種別ＣＤ
        +       " TERM.A_USERKBN_CD,"           //端末管理・ユーザ区分ＣＤ
        +       " TERM.A_IP_ADDRESS"
        +       " AS TERM_IP_ADDRESS,"         //端末管理・ＩＰアドレス
        //CW32-0418SI 変更終了

        +       " SERVER.A_IP_ADDRESS"         //サーバ管理・ＩＰアドレス

        +  " FROM E_KNS_KEI_KBN KEIKBNA,"      //監視警報区分En
        +       " E_KNS_KEI_KBN KEIKBNB,"      //監視警報区分En
        +       " E_KNS_KEI_KBN KEIKBNC,"      //監視警報区分En
        +       " E_DELY_TERM DELY,"           //配信サーバ・接続端末管理En
        +       " E_TERM      TERM,"           //端末管理En
        +       " E_SERVER    SERVER"          //サーバ管理En
        + " WHERE KEIKBNA.A_TERM_GID = ?"
        +   " AND KEIKBNA.A_KANSIP_CD ="
        +           "'" + KansipCdConstants.USINGPATTERN + "'"
        +   " AND KEIKBNA.A_KEIHO_KAKUNIN_FLG ="
        +           KeihoKakuninFlgConstants.FLAG_OFF
        +   " AND KEIKBNA.A_KEIHOU_KBN ="
        +           KeihouKbnConstants.COMM_TROUBLE
        +   " AND DELY.A_TERM_ID = KEIKBNA.A_TERM_ID"
        +   " AND TERM.A_TERM_ID = DELY.A_TERM_ID"
        +   " AND TERM.A_USERKBN_CD IN("
        +           UserDivCdConstants.MONITORING_TERMINAL_USER + ", "
        +           UserDivCdConstants.REGULATION_TERMINAL_USER + ")"
        +   " AND TERM.A_TERM_POS_CD = " + TermPosCdConstants.INDIVIDUAL
        +   " AND SERVER.A_SERVERM_ID = DELY.A_SERVERM_ID"
        +   " AND KEIKBNB.A_TERM_ID = TERM.A_TERM_ID"
        //CW32-0393SI 追加開始
        +   " AND KEIKBNB.A_KANSIP_CD ="
        +           "'" + KansipCdConstants.USINGPATTERN + "'"
        //CW32-0393SI 追加終了
        +   " AND KEIKBNB.A_KEIHO_KAKUNIN_FLG ="
        +           KeihoKakuninFlgConstants.FLAG_OFF
        +   " AND KEIKBNB.A_KEIHOU_KBN ="
        +           KeihouKbnConstants.POWER_FAILURE
        +   " AND KEIKBNC.A_TERM_ID = TERM.A_TERM_ID"
        //CW32-0393SI 追加開始
        +   " AND KEIKBNC.A_KANSIP_CD ="
        +           "'" + KansipCdConstants.USINGPATTERN + "'"
        //CW32-0393SI 追加終了
        +   " AND KEIKBNC.A_KEIHO_KAKUNIN_FLG ="
        +           KeihoKakuninFlgConstants.FLAG_OFF
        +   " AND KEIKBNC.A_KEIHOU_KBN ="
        +           KeihouKbnConstants.TROUBLE;
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
     public SelectPublishNoKeiKbnMonitorTermDAO() {
         super(FUNCTION_NAME, null);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return SELECT_SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(
            PreparedStatement ps,
            IBusinessObject bo
    ) throws SQLException {

        PublishingDecideInputBO param = (PublishingDecideInputBO)bo;

        ps.setLong(1, param.getTermGroupId()); //端末グループID
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ResultSetWrap rsWrap = new ResultSetWrap(rs);
        List ret = new ArrayList();

        while (rsWrap.next()) {

            // 返却領域に設定する。
            PublishingTerminalBO group = new PublishingTerminalBO();

            group.setTermId(rsWrap.getString("A_TERM_ID"));              // 端末管理ＩＤ

            //CW32-0418SI 変更開始
            //group.setKtermSbt(rsWrap.getIntNull("A_KTERM_SBT"));         // 監視端末種別ＣＤ
            group.setUserKbnCd(rsWrap.getIntNull("A_USERKBN_CD"));         // ユーザ区分ＣＤ
            group.setTermIpAddress(rsWrap.getString("TERM_IP_ADDRESS"));    // 監視端末ＩＰアドレス
            //CW32-0418SI 変更終了

            group.setPublishIpAddress(rsWrap.getString("A_IP_ADDRESS")); // ＩＰアドレス
            ret.add(group);
        }
        return ret;
    }
}

/*
 * $Log: SelectPublishNoKeiKbnMonitorTermDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */