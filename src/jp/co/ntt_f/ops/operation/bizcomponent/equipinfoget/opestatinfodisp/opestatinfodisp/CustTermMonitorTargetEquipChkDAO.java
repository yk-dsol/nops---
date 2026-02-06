package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfodisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoItemGetReqMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] お客様端末監視対象装置チェック永続化クラスです。</p>
 * <p>[詳 細] #select() は、レコード件数を返すだけなので必ずList#size() = 1 に
 *            なり、エレメントは Integer です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public class CustTermMonitorTargetEquipChkDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CustTermMonitorTargetEquipChkDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "お客様端末監視対象装置チェック";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "CustTermMonitorTargetEquipChkDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(CustTermMonitorTargetEquipChkDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + "COUNT(A.A_SOTI_ID)"
                    + " FROM E_SOTI A"
                    + " ,E_OK_KOAREA B"
                    + " WHERE A.A_SOTI_ID = ?"
                    + " AND A.A_GENYOU_FLG = "
                    + GenyouFlgConstants.FLAG_ON
                    + " AND B.A_TERM_ID = ?"
                    + " AND A.A_BILL_ID = B.A_BILL_ID"
                    + " AND ("
                    + "  ("
                    + "   B.A_TERM_ID IN ("
                    + "    SELECT C.A_TERM_ID FROM E_OK_KAN_SET_SISN C WHERE C.A_SETTEI_CD != "
                    + SetteiCdConstants.ALL
                    + " AND C.A_SISNKAI_CD = A.A_SISNKAI_CD"
                    + "   )"
                    + "  ) OR ("
                    + "   B.A_TERM_ID IN ("
                    + "    SELECT D.A_TERM_ID FROM E_OK_KAN_SET_SISN D WHERE D.A_SETTEI_CD = "
                    + SetteiCdConstants.ALL + ")))";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public CustTermMonitorTargetEquipChkDAO(String newUserId) {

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

        return SQL;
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

        ArrayList list = new ArrayList();

        if (rs != null) {
            int columnIndex;
            while (rs.next()) {

                columnIndex = 1;
                // 件数を取得
                int num = rs.getInt(columnIndex);

                list.add(new Integer(num));
            }
        }
        return list;
    }


    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] static フィールド SQL の "?" を bo から設定します。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        OpeStatInfoItemGetReqMsgBO paramBO = (OpeStatInfoItemGetReqMsgBO) bo;
        int index = 0;
        // 監視装置IDを設定
        ps.setString(++index, paramBO.getSotiId());
        // 端末管理IDを設定
        ps.setString(++index, paramBO.getTermId());
        return ps;
    }
}

/*
 * $Log: CustTermMonitorTargetEquipChkDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */