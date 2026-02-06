package jp.co.ntt_f.ops.publishing.bizcomponent.remotectrl.remotectrlsetup.aircontemptsetupvaltrblpublish;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouKbnConstants;
// CWK2-0234 SI4 追加開始
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
// CWK2-0234 SI4 追加終了
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 監視端末情報の取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/15 CWK2-0234 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/05/15 梅崎 聡 CWK2-0234 SI4 故障対応
 */
public class MonitorTermInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorTermInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "監視端末情報の取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "MonitorTermInfoGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MonitorTermInfoGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
        + HINT
        // CWK2-0234 SI4 修正開始
//      + " A.A_TERM_ID"                    // 端末管理ＩＤ
        + " C.A_TERM_ID TERM_ID"            // 端末管理ＩＤ
        + ", D.A_IP_ADDRESS IP_ADDRESS"     // ＩＰアドレス
        // CWK2-0234 SI4 修正終了
        + " FROM"
        + " E_KTERM_KOAREA A"               // 監視端末用個別区域
        + ", E_KNS_KEI_KBN B"               // 監視警報区分
        // CWK2-0234 SI4 追加開始
        + ", E_DELY_TERM C"                 // 配信サーバ・接続端末管理
        + ", E_SERVER D"                    // サーバ管理
        // CWK2-0234 SI4 追加終了
        + " WHERE"
        + " A.A_SITEN_CD = ?"               // ブロック支店ＣＤ
        + " AND"
        + " A.A_EIGYO_CD = ?"               // 営業支店ＣＤ
        + " AND"
        + " A.A_SC_CD = ?"                  // サービスセンタＣＤ
        + " AND"
        + " A.A_BILL_ID = ?"                // ビルＩＤ
        + " AND"
        + " B.A_TERM_ID = A.A_TERM_ID"      // 端末管理ＩＤ
        + " AND"
        + " B.A_KANSIP_CD = ?"              // 監視パターンＣＤ
        + " AND"
        + " B.A_KEIHOU_KBN = ?"             // 警報区分ＣＤ
        + " AND"
        // CWK2-0234 SI4 修正開始
//      + " B.A_KEIHO_KAKUNIN_FLG = ?";     // 警報確認フラグ
        + " B.A_KEIHO_KAKUNIN_FLG = ?"      // 警報確認フラグ
        + " AND"
        + " C.A_TERM_ID = B.A_TERM_ID"      // 端末管理ID
        + " AND"
        + " D.A_SERVERM_ID = C.A_SERVERM_ID"    // サーバ管理ID
        + " AND"
        + " D.A_SERVER_SBT = ?";            // サーバ種別
        // CWK2-0234 SI4 修正終了


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public MonitorTermInfoGetDAO(String userId) {

        super(FUNCTION_NAME, userId);

    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        return SQL;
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
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        MonitorTermInfoGetBO paramBO = (MonitorTermInfoGetBO) bo;
        int index = 0;

        ps.setLong(++index, paramBO.getSitenCd());              // ブロック支店ＣＤ
        ps.setLong(++index, paramBO.getEigyoCd());              // 県域支店ＣＤ
        ps.setLong(++index, paramBO.getScCd());                 // サービスセンタＣＤ
        ps.setString(++index, paramBO.getBillId());             // ビルＩＤ
        ps.setString(++index, KansipCdConstants.USINGPATTERN);  // 監視パターンＣＤ：０
        ps.setInt(++index, KeihouKbnConstants.POWER_FAILURE);   // 警報区分ＣＤ：停電警報
        ps.setInt(++index, KeihoKakuninFlgConstants.FLAG_ON);   // 警報確認フラグ：警報確認有り
        // CWK2-0234 SI4 追加開始
        ps.setString(++index, ServerSbtConstants.PUBLISHING);   // サーバ種別：配信サーバ
        // CWK2-0234 SI4 追加終了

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

        ArrayList lst = new ArrayList();
        while (rs.next()) {
            MonitorTermInfoGetBO record = new MonitorTermInfoGetBO();
            // CWK2-0234 SI4 修正開始
//          record.setTermId(rs.getString("A_TERM_ID"));
            record.setTermId(rs.getString("TERM_ID"));
            record.setIpAddress(rs.getString("IP_ADDRESS"));
            // CWK2-0234 SI4 修正終了
            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: MonitorTermInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
