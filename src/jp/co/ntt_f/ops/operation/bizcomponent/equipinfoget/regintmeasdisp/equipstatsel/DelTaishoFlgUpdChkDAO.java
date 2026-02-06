package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.equipstatsel;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.DelTaishoFlgConstants;
import jp.co.ntt_f.ops.common.constants.SnapSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 削除対象フラグ更新可否チェックの永続化データアクセスオブジェクトクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] J2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public class DelTaishoFlgUpdChkDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DelTaishoFlgUpdChkDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "削除対象外レコード件数取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "DelTaishoFlgUpdChkDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(DelTaishoFlgUpdChkDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
        + HINT
        + " COUNT(A_SNAP_GID) AS COUNT"
        + " FROM E_SNAP_G";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public DelTaishoFlgUpdChkDAO(String newUserId) {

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

        SnapGroupManageSrchBO paramBO = (SnapGroupManageSrchBO) bo;
        StringBuffer sb = new StringBuffer(SQL);
        // ビルＩＤを設定
        sb.append(" WHERE A_BILL_ID = '");
        sb.append(paramBO.getBillId());
        sb.append("'");

        // スナップ種別を取得
        String snapSbt = paramBO.getSnapSbt();
        if (snapSbt.equals(SnapSbtConstants.TEMP)) {
            // 組織アカウントＩＤを設定
            sb.append(" AND A_STR_ID = '");
            sb.append(paramBO.getUserId());
            sb.append("'");
        }
        // 削除対象フラグを設定
        sb.append(" AND A_DEL_TAISHO_FLG = ");
        sb.append(DelTaishoFlgConstants.FLAG_OFF);
        // スナップ種別を設定
        sb.append(" AND A_SNAP_SBT = '");
        sb.append(snapSbt);
        sb.append("'");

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
            while (rs.next()) {

                DelTaishoFlgUpdChkRsltBO rec = new DelTaishoFlgUpdChkRsltBO();

                // 削除対象外レコードの件数を設定
                rec.setSnapGCount(rs.getInt("COUNT"));

                list.add(rec);
            }
        }
        return list;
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

        return ps;
    }

}

/*
 * $Log: DelTaishoFlgUpdChkDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */