package jp.co.ntt_f.ops.publishing.bizcomponent.support.alarm.alarmpublish;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.constants.KansipUnyoFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応基本情報から取得した監視装置ID情報をキーに配信エリア情報を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/02/20 CWK2-0089SI3 リソース改善対応。
 *            2006/04/21 CWK2-0049SI4 対応。
 *            2006/05/17 CWK2-0261SI4 対応。
 *            2006/07/04 CWK2-0255PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 武正 貴嗣 初版
 * @author 2006/02/20 内海 淳 CWK2-0089SI3 リソース改善対応
 * @author 2006/04/21 内海 淳 CWK2-0049SI4 対応
 * @author 2006/05/17 内海 淳 CWK2-0261SI4 対応
 * @author 2006/07/04 内海 淳 CWK2-0255PT2 対応
 */
public final class TerminalManageDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TerminalManageDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム配信機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
     public TerminalManageDAO() {
         super(FUNCTION_NAME, null);
     }

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(TerminalManageDAO.class);

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ibo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject ibo) {

        StringBuffer sb = new StringBuffer();

        PublishTerminalCheckBO bo = (PublishTerminalCheckBO)ibo;

        // アラーム設定情報取得
        sb.append("SELECT ");
        //CWK2-0255PT2 修正開始
        //sb.append(DBUtil.createSelHint(" ", this.getClass().getName()) + " ");
        sb.append(DBUtil.createSelHint("", "TerminalManageDAO"));
        //CWK2-0255PT2 修正終了
        sb.append(" DISTINCT ");
        sb.append("T.A_IP_ADDRESS A_IP_ADDRESS, "); // IPアドレス
        //CWK2-0255PT2 修正開始
        //sb.append("T.A_TERM_ID A_TERM_ID ");        // 端末管理ＩＤ
        sb.append("T.A_TERM_ID A_TERM_ID, ");       // 端末管理ＩＤ
        sb.append("S.A_IP_ADDRESS SERVER_IP_ADDRESS "); // 管理サーバIPアドレス
        //CWK2-0255PT2 修正終了

        sb.append("FROM ");
        sb.append("E_TERM T ");         // 端末管理
        if (bo.getSelectPattern() == 2
                || bo.getSelectPattern() == 4) {
            sb.append(", E_KTERM_KOAREA K "); // 監視端末用個別区域
            sb.append(", E_KNS_KEI_KBN N ");   // 監視警報区分
        } else if (bo.getSelectPattern() == 3) {
            // ピンポイント端末の場合は、ピンポイント設定TBLを追加。
            sb.append(", E_PIN_PNT P ");
        }
        //CWK2-0049SI4 追加開始
        sb.append(", E_DELY_TERM D ");
        sb.append(", E_SERVER S ");
        //CWK2-0049SI4 追加終了

        sb.append("WHERE ");

        if (bo.getSelectPattern() == 1) {
            //CWK2-0255PT2 修正開始
            //sb.append("T.A_USERKBN_CD = ? AND ");
            //sb.append("(T.A_TERM_POS_CD = ? OR ");
            //sb.append(" T.A_TERM_POS_CD = ? ) ");
            sb.append("T.A_USERKBN_CD = ? AND ");
            sb.append("(T.A_TERM_POS_CD = ? OR ");
            sb.append(" T.A_TERM_POS_CD = ? ) AND ");
            sb.append("S.A_IP_ADDRESS = ? ");
            //CWK2-0255PT2 修正終了

        } else if (bo.getSelectPattern() == 2) {

            sb.append("K.A_BILL_ID = ? AND ");           // ビルＩＤ
            sb.append("K.A_TERM_ID = N.A_TERM_ID AND "); // ＪＯＩＮキー　端末管理ＩＤ
            sb.append("N.A_KANSIP_CD = ? AND ");
            sb.append("0 = (SELECT COUNT(A.A_TERM_ID) "); // ＪＯＩＮキー　端末管理ＩＤ
            sb.append("FROM E_KNS_KEI_KBN A ");
            sb.append("WHERE ");
            sb.append("A.A_TERM_ID = N.A_TERM_ID AND ");
            sb.append("A.A_KEIHO_KAKUNIN_FLG != ? AND ");
            sb.append("A.A_KANSIP_CD = ? ) AND ");
            // ＪＯＩＮキー　端末管理ＩＤ
            sb.append("T.A_TERM_ID = N.A_TERM_ID AND ");
            sb.append("T.A_KTERM_SBT = ? AND ");
            //CWK2-0261SI4 修正開始
            //sb.append("T.A_USERKBN_CD = ? AND ");
            sb.append("T.A_USERKBN_CD IN(?, ?) AND ");
            //CWK2-0261SI4 修正終了
            sb.append("T.A_TERM_POS_CD = ? ");

        } else if (bo.getSelectPattern() == 3) {
            sb.append("T.A_KTERM_SBT = ? AND ");
            //CWK2-0261SI4 修正開始
            //sb.append("T.A_USERKBN_CD = ? AND ");
            sb.append("T.A_USERKBN_CD IN(?, ?) AND ");
            //CWK2-0261SI4 修正終了
            sb.append("T.A_TERM_POS_CD = ? AND ");
            sb.append("P.A_TERM_ID = T.A_TERM_ID AND ");
            sb.append("P.A_BILL_ID = ? ");           // ビルＩＤ

        } else if (bo.getSelectPattern() == 4) {

            sb.append("K.A_BILL_ID = ? AND ");           // ビルＩＤ
            sb.append("K.A_TERM_ID = N.A_TERM_ID AND "); // ＪＯＩＮキー　端末管理ＩＤ
            sb.append("N.A_KANSIP_CD = ? AND ");
            sb.append("N.A_KEIHO_KAKUNIN_FLG = ? AND ");
            sb.append("N.A_KEIHOU_KBN = ? AND ");
            // ＪＯＩＮキー　端末管理ＩＤ
            sb.append("T.A_TERM_ID = N.A_TERM_ID AND ");
            sb.append("T.A_KTERM_SBT = ? AND ");
            //CWK2-0261SI4 修正開始
            //sb.append("T.A_USERKBN_CD = ? AND ");
            sb.append("T.A_USERKBN_CD IN(?, ?) AND ");
            //CWK2-0261SI4 修正終了
            sb.append("T.A_TERM_POS_CD = ? ");

        } else if (bo.getSelectPattern() == 5) {
            sb.append("T.A_KTERM_SBT = ? AND ");
            sb.append("T.A_TERM_POS_CD = ? ");
        }
        //CWK2-0049SI4 追加開始
        //CWK2-0255PT2 削除
        //sb.append("AND S.A_IP_ADDRESS = ? ");
        sb.append("AND S.A_SERVERM_ID = D.A_SERVERM_ID ");
        sb.append("AND D.A_TERM_ID = T.A_TERM_ID ");
        //CWK2-0049SI4 追加終了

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
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject ibo) throws SQLException {

        PublishTerminalCheckBO bo = (PublishTerminalCheckBO) ibo;

        // デバッグ出力
        if (MHH.isDebug()) {
            //CWK2-0255PT2 修正開始
            //MHH.debug("sql parameter" + "\n");
            //MHH.debug("\tbillId : " + bo.getBillId() + "\n"); // ビルID
            //if (bo.getKeihouKbn() != null) {
            //    MHH.debug("\tkeihouKbn : " + bo.getKeihouKbn() + "\n"); // 警報区分CD
            //}
            //
            //if (bo.getKtermSbt() != null) {
            //    MHH.debug("\tktermSbt : " + bo.getKtermSbt() + "\n");     // 監視端末種別CD
            //}
            //// 端末管理.端末状態ＣＤ
            //if (bo.getTermPosCd().length == 1) {
            //    MHH.debug("\ttermposCd : " + bo.getTermPosCd()[0] + "\n");    // 端末状態ＣＤ
            //} else if (bo.getTermPosCd().length == 2) {
            //    MHH.debug("\ttermposCd : " + bo.getTermPosCd()[0] + "\n");    // 端末状態ＣＤ
            //    MHH.debug("\ttermposCd : " + bo.getTermPosCd()[1] + "\n");    // 端末状態ＣＤ
            //}
            //
            //// 端末管理.ユーザ区分ＣＤ
            //if (bo.getUserkbnCd().length == 1) {
            //    MHH.debug("\tuserkbnCd : " + bo.getUserkbnCd()[0] + "\n");    // 監視端末種別CD
            //} else if (bo.getUserkbnCd().length == 2) {
            //    MHH.debug("\tuserkbnCd : " + bo.getUserkbnCd()[0] + "\n");    // 監視端末種別CD
            //    MHH.debug("\tuserkbnCd : " + bo.getUserkbnCd()[1] + "\n");    // 監視端末種別CD
            //}
            //
            ////CWK2-0049SI4 追加開始
            //if (bo.getHostIpAddress() != null) {
            //    MHH.debug("hostipaddress : " + bo.getHostIpAddress());  // 自ホストIPアドレス
            //}
            //MHH.debug("bo = " + bo.toString());
            ////CWK2-0049SI4 追加終了
            MHH.debug("bo = " + bo.toString());
            //CWK2-0255PT2 修正終了
        }

        int index = 1;

        if (bo.getSelectPattern() == 1) {
            //CWK2-0089 SI3 リソース改善 修正開始
            //ps.setString(index++, new Integer(bo.getUserkbnCd()[0]).toString());    // 監視端末種別CD
            //ps.setString(index++, new Integer(bo.getTermPosCd()[0]).toString());    // 端末状態CD
            //ps.setString(index++, new Integer(bo.getTermPosCd()[1]).toString());    // 端末状態CD
            ps.setString(index++, Integer.toString(bo.getUserkbnCd()[0]));  // 監視端末種別CD
            ps.setString(index++, Integer.toString(bo.getTermPosCd()[0]));  // 端末状態CD
            ps.setString(index++, Integer.toString(bo.getTermPosCd()[1]));  // 端末状態CD
            //CWK2-0089 SI3 リソース改善 修正終了
            //CWK2-0255PT2 追加
            ps.setString(index++, bo.getHostIpAddress());  // 自ホストIPアドレス

        } else if (bo.getSelectPattern() == 2) {

            ps.setString(index++, bo.getBillId());  // ビルID
            //CWK2-0089 SI3 リソース改善 修正開始
            //ps.setString(index++, new Integer(KansipUnyoFlgConstants.FLAG_OFF).toString());     // 監視パターンCD
            //ps.setString(index++, new Integer(KeihoKakuninFlgConstants.FLAG_OFF).toString());   // 警報確認フラグ
            ps.setString(index++, Integer.toString(KansipUnyoFlgConstants.FLAG_OFF));   // 監視パターンCD
            ps.setString(index++, Integer.toString(KeihoKakuninFlgConstants.FLAG_OFF)); // 警報確認フラグ
            //CWK2-0089 SI3 リソース改善 修正終了
            ps.setString(index++, KansipCdConstants.USINGPATTERN);                              // 監視パターン
            ps.setString(index++, bo.getKtermSbt());    // 監視端末種別CD
            //CWK2-0261SI4 修正開始
            ////CWK2-0089 SI3 リソース改善 修正開始
            ////ps.setString(index++, new Integer(bo.getUserkbnCd()[0]).toString());    // 監視端末種別CD
            ////ps.setString(index++, new Integer(bo.getTermPosCd()[0]).toString());    // 端末状態CD
            //ps.setString(index++, Integer.toString(bo.getUserkbnCd()[0]));  // 監視端末種別CD
            //ps.setString(index++, Integer.toString(bo.getTermPosCd()[0]));  // 端末状態CD
            ////CWK2-0089 SI3 リソース改善 修正終了
            ps.setString(index++, Integer.toString(bo.getUserkbnCd()[0]));  // 監視端末種別CD
            ps.setString(index++, Integer.toString(bo.getUserkbnCd()[1]));  // 監視端末種別CD
            ps.setString(index++, Integer.toString(bo.getTermPosCd()[0]));  // 端末状態CD
            //CWK2-0261SI4 修正終了

        } else if (bo.getSelectPattern() == 3) {
            ps.setString(index++, bo.getKtermSbt());    // 監視端末種別CD
            //CWK2-0089 SI3 リソース改善 修正開始
            //ps.setString(index++, new Integer(bo.getUserkbnCd()[0]).toString());    // 監視端末種別CD
            //ps.setString(index++, new Integer(bo.getTermPosCd()[0]).toString());    // 端末状態CD
            ps.setString(index++, Integer.toString(bo.getUserkbnCd()[0]));  // 監視端末種別CD
            //CWK2-0261SI4 追加
            ps.setString(index++, Integer.toString(bo.getUserkbnCd()[1]));  // 監視端末種別CD
            ps.setString(index++, Integer.toString(bo.getTermPosCd()[0]));  // 端末状態CD
            //CWK2-0089 SI3 リソース改善 修正終了
            ps.setString(index++, bo.getBillId());  // ビルID

        } else if (bo.getSelectPattern() == 4) {

            ps.setString(index++, bo.getBillId());  // ビルID
            //CWK2-0089 SI3 リソース改善 修正開始
            //ps.setString(index++, new Integer(KansipUnyoFlgConstants.FLAG_OFF).toString());     // 監視パターンCD
            //ps.setString(index++, new Integer(KeihoKakuninFlgConstants.FLAG_ON).toString());    // 警報確認フラグ
            ps.setString(index++, Integer.toString(KansipUnyoFlgConstants.FLAG_OFF));   // 監視パターンCD
            ps.setString(index++, Integer.toString(KeihoKakuninFlgConstants.FLAG_ON));  // 警報確認フラグ
            //CWK2-0089 SI3 リソース改善 修正終了
            ps.setString(index++, bo.getKeihouKbn());   // 警報区分CD
            ps.setString(index++, bo.getKtermSbt());    // 監視端末種別CD
            //CWK2-0261SI4 修正開始
            ////CWK2-0089 SI3 リソース改善 修正開始
            ////ps.setString(index++, new Integer(bo.getUserkbnCd()[0]).toString());    // 監視端末種別CD
            ////ps.setString(index++, new Integer(bo.getTermPosCd()[0]).toString());    // 端末状態CD
            //ps.setString(index++, Integer.toString(bo.getUserkbnCd()[0]));  // 監視端末種別CD
            //ps.setString(index++, Integer.toString(bo.getTermPosCd()[0]));  // 端末状態CD
            ////CWK2-0089 SI3 リソース改善 修正終了
            ps.setString(index++, Integer.toString(bo.getUserkbnCd()[0]));  // 監視端末種別CD
            ps.setString(index++, Integer.toString(bo.getUserkbnCd()[1]));  // 監視端末種別CD
            ps.setString(index++, Integer.toString(bo.getTermPosCd()[0]));  // 端末状態CD
            //CWK2-0261SI4 修正終了

        } else if (bo.getSelectPattern() == 5) {
            ps.setString(index++, bo.getKtermSbt());    // 監視端末種別CD
            //CWK2-0089 SI3 リソース改善 修正開始
            //ps.setString(index++, new Integer(bo.getTermPosCd()[0]).toString());    // 端末状態CD
            ps.setString(index++, Integer.toString(bo.getTermPosCd()[0]));  // 端末状態CD
            //CWK2-0089 SI3 リソース改善 修正終了

        }
        //CWK2-0255PT2 削除開始
        ////CWK2-0049SI4 追加
        //ps.setString(index++, bo.getHostIpAddress());  // 自ホストIPアドレス
        //CWK2-0255PT2 削除終了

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
            PublishTerminalCheckBO bo = new PublishTerminalCheckBO();
            bo.setIpAddress(rs.getString("A_IP_ADDRESS"));  // IPアドレス
            bo.setTermId(rs.getString("A_TERM_ID"));        // 管理端末ID
            //CWK2-0255PT2 追加
            bo.setServerIpAddress(rs.getString("SERVER_IP_ADDRESS"));  // 管理サーバIPアドレス
            list.add(bo);

            if (MHH.isDebug()) {
                //CWK2-0255PT2 修正開始
                //MHH.debug("\nipAddress: " + rs.getString("A_IP_ADDRESS"));
                //MHH.debug("\ntermId: " + rs.getString("A_TERM_ID"));
                MHH.debug("ipAddress: " + rs.getString("A_IP_ADDRESS"));
                MHH.debug("termId: " + rs.getString("A_TERM_ID"));
                MHH.debug("ServerIpAddress: " + rs.getString("SERVER_IP_ADDRESS"));
                //CWK2-0255PT2 修正終了
            }
        }
        return list;
    }
}

/*
 * $Log: TerminalManageDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
