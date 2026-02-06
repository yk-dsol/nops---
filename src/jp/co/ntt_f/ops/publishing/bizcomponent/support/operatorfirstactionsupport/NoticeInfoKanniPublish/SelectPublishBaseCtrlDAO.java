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
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;

/**
 * <p>[概 要] 配信先基本統制端末を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2008/01/18 v3_2-35 新規
 *            2008/04/01  CW32-0418SI 修正</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/18 宮澤 宇寛 初版
 * @author 2008/04/01 宮澤 宇寛 CW32-0418SI 修正
 */
public final class SelectPublishBaseCtrlDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectPublishBaseCtrlDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "配信先基本統制端末取得";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("LEADING(SERVER) INDEX(TERM E_TERM_U1)"
        +                     " INDEX(DELY E_DELY_TERM_N2)"
        +                     " INDEX(SERVER E_SERVER_P)"
        +                     " USE_NL(DELY TERM)", "SelectPublishBaseCtrlDAO");

    /**
     * 検索用のSQL文です。
     */
    private static final String SELECT_SQL

        // 配信先基本統制端末を取得する。
        = "SELECT " + HINT
        +       " TERM.A_TERM_ID,"             //端末管理・端末管理ＩＤ

        //CW32-0418SI 変更開始
        //+       " TERM.A_KTERM_SBT,"           //端末管理・監視端末種別ＣＤ
        +       " TERM.A_USERKBN_CD,"           //端末管理・ユーザ区分ＣＤ
        +       " TERM.A_IP_ADDRESS"
        +       " AS TERM_IP_ADDRESS,"         //端末管理・ＩＰアドレス
        //CW32-0418SI 変更終了

        +       " SERVER.A_IP_ADDRESS"         //サーバ管理・ＩＰアドレス

        +  " FROM E_DELY_TERM DELY,"           //配信サーバ・接続端末管理En
        +       " E_TERM      TERM,"           //端末管理En
        +       " E_SERVER    SERVER"          //サーバ管理En
        + " WHERE TERM.A_USERKBN_CD = "
        +       UserDivCdConstants.REGULATION_TERMINAL_USER
        +   " AND TERM.A_TERM_POS_CD IN("
        +       TermPosCdConstants.INDIVIDUAL + ", "
        +       TermPosCdConstants.BASIC + ")"
        +   " AND DELY.A_TERM_ID = TERM.A_TERM_ID"
        +   " AND SERVER.A_SERVERM_ID = DELY.A_SERVERM_ID"
        +   " AND SERVER.A_OPSSBT_CD = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
     public SelectPublishBaseCtrlDAO() {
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

        ps.setLong(1, param.getOpcSbtCd()); //東西OPC識別CD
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
 * $Log: SelectPublishBaseCtrlDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */