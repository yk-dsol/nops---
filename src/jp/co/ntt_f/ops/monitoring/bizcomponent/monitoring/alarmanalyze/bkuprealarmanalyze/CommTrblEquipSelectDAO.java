package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.bkuprealarmanalyze;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
// CWK2-0165 SI4 削除行
//import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
//import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
// CWK2-0165 SI4 追加行
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
// CWK2-0165 SI4 削除行
//import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtNm;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 通信異常Ｍ系設備情報を検索するクラスです。</p>
 * <p>[詳 細] 検索キーは <li>簡易ＲＥＩＤ</li> です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/01/25 CWK2-0006 SI3 対応。</p>
 * <p>        2006/05/01 CWK2-0165 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 * @author 2006/05/01 鈴木 加奈 CWK2-0165 SI4 故障対応
 */
final class CommTrblEquipSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommTrblEquipSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "通信異常Ｍ系設備情報取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "CommTrblEquipSelectDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT1 = "/*+ USE_NL(E_XFER E_KANNI_SYUU E_KEIHO)"
            + " INDEX(E_KEIHO E_KEIHO_N2) INDEX(E_XFER E_XFER_N2)"
            + " INDEX_SS(E_KANNI_SYUU E_KANNI_SYUU_N1) */ ";

    /**
     * ヒント句です。
     */
    private static final String HINT2 =
        "/*+ USE_NL(E_KANNI_SYUU E_KEIHO) INDEX(E_KEIHO E_KEIHO_N3)"
            + " INDEX_SS(E_KANNI_SYUU E_KANNI_SYUU_N1) */ ";

    /**
     * ヒント句です。
     */
    private static final String HINT3 =
            "/*+ USE_NL(E_KANNI_SYUU E_KEIHO) INDEX(E_KEIHO E_KEIHO_N2)"
            + " INDEX_SS(E_KANNI_SYUU E_KANNI_SYUU_N1) */ ";

    /**
     * 通信異常Ｍ系設備情報検索ＳＱＬ文です。
     */
    private static final String SELECT_SQL =
        "SELECT " + HINT
        + " (SELECT " + HINT1
        + " COUNT(E_KEIHO.A_KEIHO_ID)"
        + " FROM"
        + " E_XFER INNER JOIN E_KANNI_SYUU ON E_KANNI_SYUU.A_XFER_ID = E_XFER.A_XFER_ID"
        + " INNER JOIN E_KEIHO ON E_KEIHO.A_SOTI_ID = E_XFER.A_CENTER_DIV_ID"
        + " WHERE"
        + " E_KANNI_SYUU.A_KANNIRE_ID = ?"
        + " AND"
        // CWK2-0165 SI4 修正行
//        + " E_KEIHO.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE
        + " E_KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE
        + " AND"
        + " E_XFER.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")"
        + " +"
        + " (SELECT " + HINT2
        + " COUNT(E_KEIHO.A_KEIHO_ID)"
        + " FROM"
        + " E_KANNI_SYUU INNER JOIN E_KEIHO ON E_KEIHO.A_XFER_ID = E_KANNI_SYUU.A_XFER_ID"
        + " WHERE"
        + " E_KANNI_SYUU.A_KANNIRE_ID = ?"
        + " AND"
        // CWK2-0165 SI4 修正行
//        + " E_KEIHO.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + ")"
        + " E_KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE + ")"
        + " +"
        + " (SELECT " + HINT3
        + " COUNT(E_KEIHO.A_KEIHO_ID)"
        + " FROM"
        + " E_KANNI_SYUU INNER JOIN E_KEIHO ON E_KANNI_SYUU.A_SNMP_SOTI_ID = E_KEIHO.A_SOTI_ID"
        + " WHERE"
        + " E_KANNI_SYUU.A_KANNIRE_ID = ?"
        + " AND"
        // CWK2-0165 SI4 修正開始
//        + " (E_KEIHO.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SOTI_COMM_ERROR
//        + " OR"
//        + " E_KEIHO.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SNMP_COMM_ERROR + ")) AS COUNT_KEIHO_ID"
        + " E_KEIHO.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE + ") AS COUNT_KEIHO_ID"
        // CWK2-0165 SI4 修正終了
        + " FROM DUAL";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CommTrblEquipSelectDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public CommTrblEquipSelectDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }

    /**
     * <p>[概 要] 通信異常Ｍ系設備情報を取得するＳＱＬ文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBo 通信異常Ｍ系設備検索ビジネスオブジェクト
     * @return 通信異常Ｍ系設備情報検索ＳＱＬ文
     */
    protected String createSql(IBusinessObject newBo) {
        return SELECT_SQL;
    }

    /**
     * <p>[概 要] ＳＱＬ文にパラメタを設定します。</p>
     * <p>[詳 細] 検索キーは 簡易ＲＥＩＤ です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPs パラメタを設定するプリペアドステートメント
     * @param newBo パラメタ設定用ビジネスオブジェクト
     * @return パラメタ設定済みのプリペアドステートメント
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    protected PreparedStatement setParameter(PreparedStatement newPs, IBusinessObject newBo)
        throws SQLException {

        final int paramMureBkupREId = 1;
        final int paramReBkupREId = 2;
        final int paramSotiReBkupREId = 3;

        PreparedStatementWrap wrap = new PreparedStatementWrap(newPs);

        CommTrblEquipSelectBO selectBO = (CommTrblEquipSelectBO) newBo;
        wrap.setString(paramMureBkupREId, selectBO.getBkupREId());
        wrap.setString(paramReBkupREId, selectBO.getBkupREId());
        wrap.setString(paramSotiReBkupREId, selectBO.getBkupREId());

        return newPs;
    }

    /**
     * <p>[概 要] ＳＱＬ実行結果を取得します。</p>
     * <p>[詳 細] 通信異常Ｍ系設備情報を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRs ＳＱＬ実行結果
     * @return 検索結果
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    protected List getResult(ResultSet newRs) throws SQLException {

        List list = new ArrayList();
        ResultSetWrap wrap = new ResultSetWrap(newRs);

        while (wrap.next()) {

            CommTrblEquipSelectBO selectBO = new CommTrblEquipSelectBO();
            selectBO.setKeihoIdCount(wrap.getIntNull("COUNT_KEIHO_ID"));

            list.add(selectBO);
        }

        return list;
    }

}

/*
 * $Log: CommTrblEquipSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */