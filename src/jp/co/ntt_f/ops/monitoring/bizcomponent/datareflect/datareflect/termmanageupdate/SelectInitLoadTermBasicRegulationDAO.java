package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.GykFlgConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.datareflect.datareflect.datareflect.InitLoadReqBO;
import jp.co.ntt_f.ops.message.cs.datareflect.datareflect.datareflect.InitLoadTermBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 初期ロード対象の基本監視統制端末を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/5/15 CWK2-0145SP 対応により追加。
 *            2006//9/12 CWK2-0102PT2 機能改善</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/5/15 西田 淳 初版
 * @author 2006/9/12 西田 淳 CWK2-0102PT2 機能改善
 * @see AbstractSelectDAO
 */
public final class SelectInitLoadTermBasicRegulationDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectInitLoadTermBasicRegulationDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "初期ロード対象基本監視統制端末検索処理";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createSelHint("", "SelectInitLoadTermBasicRegulationDAO");

    /**
     * 検索用のSQL文です。
     */
    private static final String SQL1 =
        "SELECT " + HINT + " A.A_TERM_ID A_TERM_ID, " +
        "       A.A_USERKBN_CD A_USERKBN_CD" + 
        "  FROM E_TERM A " + 
        " WHERE A.A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER +
        "   AND A.A_KANSI_FLG = " + KansiFlagConstants.BASIC +
// CWK2-0102PT2 追加開始
        "   AND (" +
        "        SELECT COUNT(A.A_TERM_ID) TERM_COUNT " +
        "          FROM E_KIKIBILL B, E_SC C " +
        "         WHERE B.A_SC_CD = C.A_SC_CD " +
// CWK2-0102PT2 追加終了
        "";

// CWK2-0102PT2 追加開始
    /**
     * 検索用のSQL文です。
     */
    private static final String SQL2 =
        "           AND B.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON +
        "           AND C.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON +
        "           AND C.A_GYKKNS_FLG = " + GykFlgConstants.FLAG_OFF +
        "    ) > 0" +
        "";
// CWK2-0102PT2 追加終了

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectInitLoadTermBasicRegulationDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public SelectInitLoadTermBasicRegulationDAO(String newUserId) {
         super(FUNCTION_NAME, newUserId);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
// CWK2-0102PT2 修正開始
//        return SQL;
        InitLoadReqBO param = (InitLoadReqBO)bo;
        StringBuffer sb = new StringBuffer();
        sb.append(SQL1);
        List initLoadBillIdList = param.getInitLoadBillIdList();
        if (initLoadBillIdList.size() > 0) {
            sb.append(" AND B.A_BILL_ID IN (");
            for (int i = 0; i < initLoadBillIdList.size(); i++) {
                if (i == 0) {
                    sb.append("?");
                } else {
                    sb.append(", ?");
                }
            }
            sb.append(" ) ");
        }
        sb.append(SQL2);
        return sb.toString();
// CWK2-0102PT2 修正終了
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
// CWK2-0102PT2 追加開始
        InitLoadReqBO param = (InitLoadReqBO)ibo;
        int index = 1;
        List updateBillList = param.getInitLoadBillIdList();
        for (int i = 0; i < updateBillList.size(); i++) {
            String billId = (String)updateBillList.get(0);
            ps.setString(index++, billId);
        }
// CWK2-0102PT2 追加終了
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
            InitLoadTermBO row = new InitLoadTermBO();

            row.setTermId(rs.getString("A_TERM_ID"));
            row.setUserkbnCd(rs.getInt("A_USERKBN_CD"));

            if (MHH.isDebug()) {
                MHH.debug(row.toString());
            }

            list.add(row);
        }

        return list;
    }
}

/*
 * $Log: SelectInitLoadTermBasicRegulationDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */