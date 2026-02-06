package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 自OPC内の停電警報詳細から最新発生・復旧警報ＩＤを取得するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/01/31 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/31 山田 直樹 v2_2-18 初版
 * @see AbstractSelectDAO
 */
public final class SelectKeihoIdPowerfailDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectKeihoIdPowerfailDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ログに出力する実行機能名です。
     */
    private static final String FUNCTION_NAME = "自OPC内停電最新発生復旧警報ID検索";

    /**
     * 監視装置用ヒント句です。
     */
    private static final String HINT =
        DBUtil.createSelHint("INDEX(TEIDEN E_BILTEIDEN_MNG_U1)", "SelectKeihoIdPowerfailDAO");


    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SelectKeihoIdPowerfailDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectKeihoIdPowerfailDAO(String newUserId) {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ibo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject ibo) {

        PublisherParameterBO bo = (PublisherParameterBO)ibo;

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(HINT + " ");

        sb.append("TEIDEN.A_SAI_TKEIHO_HAT_ID, ");
        sb.append("TEIDEN.A_SAI_TKEIHO_FUK_ID ");

        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_BILTEIDEN_MNG TEIDEN ");

        sb.append("WHERE ");
        sb.append("TEIDEN.A_BILL_ID = ? ");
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

        PublisherParameterBO bo = (PublisherParameterBO)ibo;

        int index = 1;
        ps.setString(index++, bo.getBillId());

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
        ResultSetWrap rsw = new ResultSetWrap(rs);

        while (rs.next()) {

            ResultPowerfailDetailBO row = new ResultPowerfailDetailBO();

            row.setLatestGenId(rsw.getLongNull("A_SAI_TKEIHO_HAT_ID"));
            row.setLatestRestId(rsw.getLongNull("A_SAI_TKEIHO_FUK_ID"));

            if (MHH.isDebug()) {
                MHH.debug("A_SAI_TKEIHO_HAT_ID = " + rsw.getLongNull("A_SAI_TKEIHO_HAT_ID")
                + ", A_SAI_TKEIHO_FUK_ID = " + rsw.getLongNull("A_SAI_TKEIHO_FUK_ID"));
            }

            list.add(row);
        }

        return list;
    }
}

/*
 * $Log: SelectKeihoIdPowerfailDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.3  2007/02/24 11:04:06  n-yamada
 * UT Complete(停電SQL修正)
 *
 * Revision 1.2  2007/02/23 06:29:02  n-yamada
 * UT Complete(停電)
 *
 * Revision 1.1  2007/02/23 02:33:21  n-yamada
 * UT Complete
 *
 */