package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.severedestruction;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.ChatteringCancelInfoBO;

/**
 * <p>[概 要] 多発警報設定解除情報を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/9/25 CWK2-0169MA 機能改善。
 *            2007/7/6 故障管理ID:0000375 対応。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/9/25 上間 祐芳 CWK2-0169MA 機能改善
 * @author 2007/7/6 山田 直樹 故障管理ID:0000375 対応
 * @see AbstractSelectDAO
 */
public final class SelectManyMaskHistoryDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectManyMaskHistoryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "多発警報設定解除情報検索処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectManyMaskHistoryDAO.class);
    
    // 故障管理ID:0000375追加開始
    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SelectManyMaskHistoryDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_SOTI = 
        DBUtil.createSelHint("LEADING(CHATTERING) INDEX(CHATTERING E_CHATTERING_N2) INDEX(SOTI E_SOTI_N1) USE_NL(SOTI)", CLASS_NAME);
    
    /**
     * ヒント句です。
     */
    private static final String HINT_KNRE = 
        DBUtil.createSelHint("LEADING(CHATTERING) INDEX(CHATTERING E_CHATTERING_N2) INDEX(KNRE E_KANNIRE_N1) USE_NL(KNRE)", CLASS_NAME);
    // 故障管理ID:0000375追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public SelectManyMaskHistoryDAO(String newFunctionName, String newUserId) {
         super(newFunctionName, newUserId);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        DataSourceControllerProxy dbproxy = DataSourceControllerProxy.getInstance();

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        // 故障管理ID:0000375変更行
        //sb.append(DBUtil.createSelHint("", "SelectManyMaskHistoryDAO") + " ");
        sb.append(HINT_SOTI + " ");
        sb.append("SOTI.A_BILL_ID, ");
        sb.append("CHATTERING.A_CHATTERING_ID, ");
        sb.append("CHATTERING.A_GEN_ID ");

        sb.append("FROM ");
        sb.append("E_CHATTERING CHATTERING, ");
        sb.append(dbproxy.getSecondarySchema() + ".E_SOTI SOTI ");

        sb.append("WHERE ");
        sb.append("CHATTERING.A_TERM_ID = ? AND ");
        sb.append("CHATTERING.A_SOTI_ID = SOTI.A_SOTI_ID AND ");
        sb.append("SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

//        CWK2-0169MA 削除行
//        sb.append("FOR UPDATE ");
        
        // 故障管理ID:0000375追加開始
        sb.append(" UNION ALL ");
        
        sb.append("SELECT ");
        sb.append(HINT_KNRE + " ");
        sb.append("KNRE.A_BILL_ID, ");
        sb.append("CHATTERING.A_CHATTERING_ID, ");
        sb.append("CHATTERING.A_GEN_ID ");

        sb.append("FROM ");
        sb.append("E_CHATTERING CHATTERING, ");
        sb.append(dbproxy.getSecondarySchema() + ".E_KANNIRE KNRE ");

        sb.append("WHERE ");
        sb.append("CHATTERING.A_TERM_ID = ? AND ");
        sb.append("CHATTERING.A_SOTI_ID = KNRE.A_KANNIRE_ID AND ");
        sb.append("KNRE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        // 故障管理ID:0000375追加終了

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

        TerminalBO param = (TerminalBO)ibo;

        int index = 1;
        ps.setString(index++, param.getTermId());
        // 故障管理ID:0000375追加行
        ps.setString(index++, param.getTermId());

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

            ChatteringCancelInfoBO row = new ChatteringCancelInfoBO();

            row.setChatteringId(rs.getLong("A_CHATTERING_ID"));
            row.setBillId(rs.getString("A_BILL_ID"));
            row.setHaKeihoId(rs.getLong("A_GEN_ID"));

            if (MHH.isDebug()) {
                MHH.debug(row.toString());
            }

            list.add(row);
        }

        return list;
    }
}

/*
 * $Log: SelectManyMaskHistoryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */