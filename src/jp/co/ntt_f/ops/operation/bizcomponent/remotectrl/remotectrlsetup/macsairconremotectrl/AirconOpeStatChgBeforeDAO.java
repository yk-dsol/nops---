package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0142 FC 追加開始
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
// CWK2-0142 FC 追加終了
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 空調運転状態変更前チェック永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/03 CWK2-0142 FC 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/05/03 梅崎 聡 CWK2-0142 FC 故障対応
 */
public final class AirconOpeStatChgBeforeDAO
        extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AirconOpeStatChgBeforeDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "空調運転状態変更前チェック";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "AirconOpeStatChgBeforeDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(AirconOpeStatChgBeforeDAO.class);

    // CWK2-0142 FC 修正開始
//  /**
//   * SQLです。
//   */
//  private static final String SQL
//          = "SELECT "
//          + HINT
//          + " A.A_SIKEN_FLG AS COLUMN1"
//          + " FROM"
//          + " E_KEIHOR A"
//          + " , E_KEIHO B"
//          + " WHERE"
//          + " B.A_SOTI_ID = ?"
//          + " AND B.A_KEIHO_ID = A.A_KEIHO_ID";
    /**
     * SQLです。
     */
    private static final String SQL
            = "SELECT "
            + HINT
            + " COUNT(A_KEIHO_ID) AS CNT"
            + " FROM"
            + " E_KEIHO"
            + " WHERE"
            + " A_SOTI_ID = ?"
            + " AND A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.CHANGE_GROUND
            + " AND A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.DT;
    // CWK2-0142 FC 修正終了


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public AirconOpeStatChgBeforeDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);
    }


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {

        // SQL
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

        AirconOpeStatChgBeforeBO paramBO = (AirconOpeStatChgBeforeBO) bo;

        // パラメータインデックス
        int index = 0;
        // 監視装置ID
        ps.setString(++index, paramBO.getSotiId());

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

        // CWK2-0142 FC 修正開始
//      // 検索結果
//      if (rs != null) {
//          ResultSetWrap rsWrap = new ResultSetWrap(rs);
//          while (rsWrap.next()) {
//              AirconOpeStatChgBeforeBO resultBO = new AirconOpeStatChgBeforeBO();
//
//              // 装置試験中フラグ
//              resultBO.setSikenFlg(rsWrap.getInt("COLUMN1"));
//
//              list.add(resultBO);
//          }
//      }
        ResultSetWrap rsWrap = new ResultSetWrap(rs);
        rsWrap.next();
        // 件数
        list.add(rsWrap.getBigDecimal("CNT"));
        // CWK2-0142 FC 修正終了

        return list;
    }
}
/*
 * $Log: AirconOpeStatChgBeforeDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
