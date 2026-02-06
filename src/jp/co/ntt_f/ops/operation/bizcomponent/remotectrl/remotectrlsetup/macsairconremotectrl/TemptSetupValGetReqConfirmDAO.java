package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.ZoneNoConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 温度設定値取得開始要求済みチェック永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public final class TemptSetupValGetReqConfirmDAO
        extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TemptSetupValGetReqConfirmDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "温度設定値取得開始要求済みのチェック";

    /**
     * ヒント句です。
     */
    private static final String HINT
            = DBUtil.createSelHint("", "TemptSetupValGetReqConfirmDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(TemptSetupValGetReqConfirmDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL
            = "SELECT"
            + HINT
            + " b.A_ONDG_ID AS COLUMN1"
            + " FROM"
            + " E_SEIGYO_REQ a"
            + ",E_REQUEST b"
            + " WHERE"
            + " a.A_SOTI_ID = ?";


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public TemptSetupValGetReqConfirmDAO(String newUserId) {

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

        TemptSetupValGetReqConfirmBO paramBO = (TemptSetupValGetReqConfirmBO) bo;

        // SQL
        StringBuffer sql = new StringBuffer(SQL);

        // ゾーン番号
        if (ZoneNoConstants.ALL.equals(paramBO.getZoneNo())) {
            // （全ゾーン）の場合
            sql.append(" AND a.A_CONTL_KBN = ?");
            sql.append(" AND b.A_YOUKYUK_ID = a.A_YOUKYUK_ID");
        } else {
            // 上記以外（指定ゾーン）の場合
            sql.append(" AND a.A_ZONE_NO = ?");
            sql.append(" AND a.A_CONTL_KBN = ?");
            sql.append(" AND b.A_YOUKYUK_ID = a.A_YOUKYUK_ID");
        }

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

        TemptSetupValGetReqConfirmBO paramBO
                = (TemptSetupValGetReqConfirmBO) bo;

        // パラメータインデックス
        int index = 0;
        // 監視装置ID
        ps.setString(++index, paramBO.getSotiId());
        // ゾーン番号
        if (ZoneNoConstants.ALL.equals(paramBO.getZoneNo())) {
            // （全ゾーン）の場合
            // 制御区分（温度取得）
            ps.setInt(++index, ContlKbnCdConstants.TEMPT_GET);
        } else {
            // 上記以外（指定ゾーン）の場合
            // ゾーン番号
            ps.setString(++index, paramBO.getZoneNo());
            // 制御区分（温度取得）
            ps.setInt(++index, ContlKbnCdConstants.TEMPT_GET);
        }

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
            while (rsWrap.next()) {
                TemptSetupValGetReqConfirmBO resultBO
                        = new TemptSetupValGetReqConfirmBO();

                // 温度情報グループID
                resultBO.setOndgId(rsWrap.getLongNull("COLUMN1"));

                list.add(resultBO);
            }
        }

        return list;
    }
}
/*
 * $Log: TemptSetupValGetReqConfirmDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
