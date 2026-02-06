package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.entrymonitorterm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.entrymonitorterm.EntryMonitorTermBO;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;

/**
 * <p>[概 要] 監視端末登録初期表示情報取得DAOクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 */
public final class SelectEntryMonitorTermDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectEntryMonitorTermDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_ENTRY_MONITOR_TERM_DAO";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectEntryMonitorTermDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SelectEntryMonitorTermDAO ");

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public SelectEntryMonitorTermDAO(String userId) {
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

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(HINT);
        sb.append("RTRIM(ETM.A_TERM_ID)           A_TERM_ID "); // 端末管理ID
        sb.append(",RTRIM(ETM.A_IP_ADDRESS)       A_IP_ADDRESS "); // IPアドレス
        sb.append(",RTRIM(ETM.A_TERM_NM)          A_TERM_NM "); // 端末名称
        sb.append(",RTRIM(ETM.A_USERKBN_CD)       A_USERKBN_CD "); // ユーザ区分CD
        sb.append(",RTRIM(EKK.A_TERM_GNM)         A_TERM_GNM "); // 端末グループ名称
        sb.append(",RTRIM(nvl(EKT.A_KTERM_SBT_NM,'？？？？？？？？'))     A_KTERM_SBT_NM "); // 監視端末種別名称
        sb.append(",RTRIM(nvl(ETP.A_TERM_POS_NM,'？？？？'))      A_TERM_POS_NM "); // 端末状態名称
        sb.append("FROM ");
        sb.append("E_TERM ETM ");       // 端末管理En
        sb.append("     ,( SELECT DISTINCT ");
        sb.append("     A.A_TERM_ID A_TERM_ID, ");
        sb.append("     nvl(B.A_TERM_GNM,'？？？？？？？？？？？？？？？') A_TERM_GNM ");
        sb.append("     FROM ");
        sb.append("     E_KNS_KEI_KBN A, ");        // 監視警報区分En
        sb.append("     E_TERM_GRP B ");        // 端末グループEn
        sb.append("     WHERE ");
        sb.append("     A.A_TERM_GID = B.A_TERM_GID (+)");
        sb.append("     ) ");
        sb.append("EKK ");
        sb.append(",E_KTERMSBT EKT ");      // 監視端末種別En
        sb.append(",E_TERM_POS ETP ");      // 端末状態En
        sb.append("WHERE ");
        sb.append("ETM.A_TERM_ID = EKK.A_TERM_ID (+) ");
        sb.append("AND ");
        sb.append("ETM.A_KTERM_SBT = EKT.A_KTERM_SBT (+) ");
        sb.append("AND ");
        sb.append("ETM.A_TERM_POS_CD = ETP.A_TERM_POS_CD (+) ");
        sb.append("AND ");
        sb.append("(ETM.A_USERKBN_CD = " + UserDivCdConstants.MONITORING_TERMINAL_USER + " ");      // 監視端末ユーザ
        sb.append("OR ");
        sb.append("ETM.A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER + ") ");      // 統制措置端末ユーザ

        return sb.toString();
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo) throws SQLException {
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

        List list = new ArrayList();

        while (rs.next()) {
            EntryMonitorTermBO row = new EntryMonitorTermBO();
            // 端末管理IDの取得
            row.setTermManageId(rs.getString("A_TERM_ID"));
            // IPアドレスの取得
            row.setIpAddress(rs.getString("A_IP_ADDRESS"));
            // 端末名称の取得
            row.setTermName(rs.getString("A_TERM_NM"));
            // ユーザ区分ＣＤの取得
            row.setTermKindCd(new Integer(rs.getInt("A_USERKBN_CD")));
            // 監視端末種別名称の取得
            row.setMonitorTermKindName(rs.getString("A_KTERM_SBT_NM"));
            // 端末グループ名称の取得
            row.setTermGroupName(rs.getString("A_TERM_GNM"));
            // 端末状態名称の取得
            row.setTermStateName(rs.getString("A_TERM_POS_NM"));
            list.add(row);
        }
        return sortIpaddress(list);
    }

    /**
     * <p>[概 要] IPアドレスでソート処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param list ソート対象コレクション
     * @return ソート済コレクション
     */
    private List sortIpaddress(List list) {

        // ソート対象のサイズ
        int listSize = list.size();

        // IPアドレスの作業領域
        String workIpaddress = "";
        // ソート情報用格納領域
        List workList = new ArrayList();
        // ソート済情報用格納領域
        List rtnList = new ArrayList();

        // １件目のデータを挿入
        if (listSize > 0) {
            // １件目のデータを取得
            Object bo = list.get(0);
            rtnList.add(bo);

            // １件目のソート情報用IPアドレスを取得
            workIpaddress = ((EntryMonitorTermBO)bo).getIpAddress();
            workIpaddress = PublishingUtil.getZeroFillIpaddress(workIpaddress);
            workList.add(workIpaddress);
        }

        // ２件目以降のデータをソート
        for (int listLoop = 1; listLoop < listSize; listLoop++) {

            // ２件目以降のデータとソート用IPアドレスを取得
            Object bo = list.get(listLoop);
            workIpaddress = ((EntryMonitorTermBO)bo).getIpAddress();
            workIpaddress = PublishingUtil.getZeroFillIpaddress(workIpaddress);

            // ゼロ埋めされたIPアドレスでソート済IPアドレスとを比較する
            for (int workLoop = 0; workLoop < workList.size(); workLoop++) {
                if (workIpaddress.compareTo(workList.get(workLoop).toString()) < 0) {
                    // 挿入位置が見つかった場合
                    workList.add(workLoop, workIpaddress);
                    rtnList.add(workLoop, bo);
                    break;
                } else if (workLoop == workList.size() - 1) {
                    // 挿入位置が見つからずコレクションの最後に挿入
                    workList.add(workIpaddress);
                    rtnList.add(bo);
                    break;
                }
            }
        }
        return rtnList;
    }
}

/*
 * $Log: SelectEntryMonitorTermDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */