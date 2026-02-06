package jp.co.ntt_f.ops.operation.bizcomponent.test.systemalarmtest.systemalarmtestctrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.JyotaiSbtFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.eis.node.SystemAlarmTestReplyInfoBO;


/**
 * <p>[概 要] システム警報試験管理情報取得の取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] システム警報試験管理Enに対し、WAITしてロックします。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 */
public class SystemAlarmTestCtrlInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestCtrlInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）
     */
    private static final String FUNCTION_NAME = "システム警報試験管理情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "SystemAlarmTestCtrlInfoGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(BkupRECollectInfoGetDAO.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public SystemAlarmTestCtrlInfoGetDAO(String userId) {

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
        sb.append(" A_SYTSK_ID, ");
        sb.append(" A_SIKENKB_CD ");
        sb.append("FROM ");
        sb.append(" E_SYS_SIKEN ");
        sb.append("WHERE ");
        sb.append(" A_XFER_ID = ?");
        sb.append(" AND A_JYOTAISBT_FLG = ? ");
        sb.append(" AND A_SIKEN_YOKYU_DT <= SYSDATE ");
        sb.append(" AND A_SIKEN_END_DT > SYSDATE ");
        sb.append("FOR UPDATE ");

        return sb.toString();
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {

        SystemAlarmTestReplyInfoBO paramBO = (SystemAlarmTestReplyInfoBO) bo;
        int index = 0;
        ps.setString(++index, paramBO.getXferId().getValue());
        ps.setInt(++index, JyotaiSbtFlgConstants.MID);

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

        ArrayList lst = new ArrayList(2);
        // 検索結果は1レコードのみ取得
        if (rs.next()) {
            lst.add(0, rs.getString("A_SYTSK_ID"));
            lst.add(1, rs.getString("A_SIKENKB_CD"));
        }
        return lst;
    }
}

/*
 * $Log: SystemAlarmTestCtrlInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */