package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetup;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.IBarcdEquipInfoGetBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視対象装置取得チェックデータアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class MonitorTargetEquipGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorTargetEquipGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視対象装置取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
        "MonitorTargetEquipGetDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(MonitorTargetEquipGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT " + HINT
        + " DISTINCT A.A_SOTI_ID FROM E_SOTI A";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MonitorTargetEquipGetDAO(String newUserId) {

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

        IBarcdEquipInfoGetBO barcdEquipInfoGetBO = (IBarcdEquipInfoGetBO) bo;
        StringBuffer sb = new StringBuffer(SQL);

        sb.append(" WHERE A.A_SOTI_ID IN (");
        String[] sotiId = barcdEquipInfoGetBO.getSotiId();
        int length = 0;
        if (sotiId != null) {
            length = sotiId.length;
        }
        for (int i = 0; i < length; i++) {
            if (0 < i) {
                sb.append(", ");
            }
            sb.append("?");
        }
        sb.append(")");
        sb.append(" AND A.A_GENYOU_FLG = ");
        sb.append(GenyouFlgConstants.FLAG_ON);

        return sb.toString();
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
            ResultSetWrap resultSetWrap = new ResultSetWrap(rs);
            while (resultSetWrap.next()) {
                // 監視装置ＩＤを設定
                String sotiId = resultSetWrap.getString("A_SOTI_ID");
                list.add(sotiId);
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

        IBarcdEquipInfoGetBO barcdEquipInfoGetBO = (IBarcdEquipInfoGetBO) bo;

        int index = 0;

        String[] sotiId = barcdEquipInfoGetBO.getSotiId();
        int length = 0;
        if (sotiId != null) {
            length = sotiId.length;
        }
        for (int i = 0; i < length; i++) {
            ps.setString(++index, sotiId[i]);
        }

        return ps;
    }
}

/*
 * $Log: MonitorTargetEquipGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */