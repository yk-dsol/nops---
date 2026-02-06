package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdAllValConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
// CWK2-0102PT2 追加行
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.datareflect.datareflect.datareflect.InitLoadTermBO;

/**
 * <p>[概 要] 初期ロード対象の基本監視端末を検索します。</p>
 * <p>[詳 細] 検索対象となるユーザ区分は、災害対策用端末、情報表示端末、お客様監視端末です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/5/15 CWK2-0145SP 対応。
 *            2006/09/14 CWK2-0102PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/5/15 西田 淳 CWK2-0145SP バグ修正
 * @author 2006/09/14 鈴木 加奈 CWK2-0102PT2 故障対応
 * @see AbstractSelectDAO
 */
public final class SelectInitLoadTermBasicDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectInitLoadTermBasicDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "初期ロード対象基本監視端末検索処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SelectInitLoadTermBasicDAO");

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectInitLoadTermBasicDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public SelectInitLoadTermBasicDAO(String newUserId) {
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

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(HINT + " ");
        sb.append("    USE.A_TERM_ID, ");
        sb.append("    USE.A_USERKBN_CD ");

        sb.append("FROM ");
        sb.append("    E_KIKIBILL BILL, ");
        sb.append("    E_USER USE, ");
        sb.append("    E_TERM TERM ");

        sb.append("WHERE ");
        sb.append("    BILL.A_BILL_ID = ? AND ");
        sb.append("    BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("    ( ");
        sb.append("        ( ");
        // CWK2-0145SP 修正開始
        //sb.append("            USE.A_SITEN_CD = " + SetteiCdAllValConstants.ALL_VAL);
        //sb.append("        ) OR ( ");
        // CWK2-0145SP 修正終了
        sb.append("            USE.A_SITEN_CD = BILL.A_SITEN_CD AND ");
        sb.append("            USE.A_EIGYO_CD = " + SetteiCdAllValConstants.ALL_VAL + " AND ");
        sb.append("            USE.A_SC_CD = " + SetteiCdAllValConstants.ALL_VAL);
        sb.append("        ) OR ( ");
        sb.append("            USE.A_SITEN_CD = BILL.A_SITEN_CD AND ");
        sb.append("            USE.A_EIGYO_CD = BILL.A_EIGYO_CD AND ");
        sb.append("            USE.A_SC_CD = " + SetteiCdAllValConstants.ALL_VAL);
        sb.append("        ) OR ( ");
        sb.append("            USE.A_SITEN_CD = BILL.A_SITEN_CD AND ");
        sb.append("            USE.A_EIGYO_CD = BILL.A_EIGYO_CD AND ");
        sb.append("            USE.A_SC_CD = BILL.A_SC_CD ");
        sb.append("        ) ");
        sb.append("    ) AND ");
        sb.append("    TERM.A_KANSI_FLG = " + KansiFlagConstants.BASIC + " AND ");
        sb.append("    TERM.A_TERM_ID = USE.A_TERM_ID AND ");
        // CWK2-0102PT2 修正開始
        //sb.append("    TERM.A_USERKBN_CD = USE.A_USERKBN_CD ");
        sb.append("    TERM.A_USERKBN_CD = USE.A_USERKBN_CD AND ");
        sb.append("    ( ");
        sb.append("        TERM.A_USERKBN_CD = " + UserDivCdConstants.RESCUE_TERMINAL_USER);
        sb.append("        OR TERM.A_USERKBN_CD = " + UserDivCdConstants.INFO_TERMINAL_USER);
        sb.append("        OR TERM.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER);
        sb.append("        OR TERM.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_USER);
        sb.append("    ) ");
        // CWK2-0102PT2 修正終了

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

        InitLoadBillBO param = (InitLoadBillBO)ibo;

        int index = 1;
        ps.setString(index++, param.getInitLoadBillId());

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
 * $Log: SelectInitLoadTermBasicDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */