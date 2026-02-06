package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 遠隔制御設定の取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/7 CWK2-0094 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/3/7 藤本 薫 CWK2-0094 SI3 SQL改善
 */
public final class RemoteCtrlSetupGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteCtrlSetupGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "遠隔制御設定の取得";

    // CWK2-0094 SI3 修正開始
    // /**
    //  * ヒント句です。
    //  */
    // private static final String HINT = DBUtil.createSelHint("", "RemoteCtrlSetupGetDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint
        ("USE_NL(a b) INDEX(a E_REQUEST_N6) INDEX(b E_REMCONTL_P)", "RemoteCtrlSetupGetDAO");
    // CWK2-0094 SI3 修正終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(RemoteCtrlSetupGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL
            = "SELECT"
            + HINT
            + " a.A_YOUKYUK_ID AS COLUMN1"
            + ",b.A_ENKSE_ID AS COLUMN2"
            + " FROM"
            + " E_REQUEST a"
            + ",E_REMCONTL b"
            + " WHERE"
            + " b.A_ENKSE_ID = a.A_ENKSE_ID"
            + " AND a.A_SOTI_ID = ?"
            + " AND a.A_YOUKYU_SBT = ?"
            + " AND b.A_CONTL_KBN = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public RemoteCtrlSetupGetDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {

        // SQLの作成
        StringBuffer sql = new StringBuffer(SQL);

        return sql.toString();
    }


    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
            throws SQLException {

        RemoteCtrlSetupGetBO paramBO = (RemoteCtrlSetupGetBO) bo;

        // パラメータインデックス
        int index = 0;
        // 監視装置ID
        ps.setString(++index, paramBO.getSotiId());
        // 要求種別CD（遠隔制御）
        ps.setLong(++index, YoukyuSbtConstants.REMOTE_CONTROL);
        // 制御区分（初期値）
        ps.setLong(++index, ContlKbnCdConstants.INITIAL_VALUE);

        return ps;
    }


    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs)
            throws SQLException {

        List list = new ArrayList();

        // 検索結果
        if (rs != null) {
            ResultSetWrap rsWrap = new ResultSetWrap(rs);
            while (rs.next()) {
                RemoteCtrlSetupGetBO resultBO = new RemoteCtrlSetupGetBO();

                // 要求管理ID
                resultBO.setYoukyukId(rsWrap.getLong("COLUMN1"));
                // 遠隔制御設定ID（結果）
                resultBO.setEnkseId(rsWrap.getLong("COLUMN2"));

                list.add(resultBO);
            }
        }

        return list;
    }
}
/*
 * $Log: RemoteCtrlSetupGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
