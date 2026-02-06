package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 温度設定値の範囲チェック永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public final class MACSEquipTemptSetupValChgReqMsgContentsConfirmCondDAO
        extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSEquipTemptSetupValChgReqMsgContentsConfirmCondDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "温度設定値の範囲チェック";

    /**
     * ヒント句です。
     */
    private static final String HINT
            = DBUtil.createSelHint("", "MACSEquipTemptSetupValChgReqMsgContentsConfirmCondDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(MACSEquipTemptSetupValChgReqMsgContentsConfirmCondDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL
            = "SELECT"
            + HINT
            + " d.A_LOWLIM AS COLUMN1"
            + ",d.A_HIGLIM AS COLUMN2"
            + " FROM"
            + " E_SOTI a"
            + ",E_REQUEST b"
            + ",E_ONDO c"
            + ",E_ONDO_SET d"
            + " WHERE"
            + " b.A_SOTI_ID = a.A_SOTI_ID"
            + " AND c.A_ONDG_ID = b.A_ONDG_ID"
            + " AND d.A_SOTIKBN_CD = a.A_SOTIKBN_CD"
            + " AND d.A_SU_HU_FLG = c.A_UNTN_CD"
            + " AND a.A_GENYOU_FLG = ?"
            + " AND b.A_YOUKYU_SBT = ?"
            + " AND a.A_SOTI_ID = ?"
            + " AND c.A_ZONE_NO = ?"
            + " AND c.A_UNIT_NO = ?";


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MACSEquipTemptSetupValChgReqMsgContentsConfirmCondDAO(String newUserId) {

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

        MACSEquipTemptSetupValChgReqMsgContentsConfirmCondBO paramBO
                = (MACSEquipTemptSetupValChgReqMsgContentsConfirmCondBO) bo;

        // パラメータインデックス
        int index = 0;
        // 現用フラグ（現用）
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        // 要求種別CD（遠隔制御）
        ps.setInt(++index, YoukyuSbtConstants.REMOTE_CONTROL);
        // 監視装置ID
        ps.setString(++index, paramBO.getSotiId());
        // ゾーン番号
        ps.setString(++index, paramBO.getZoneNo());
        // ＭＡＣＳ空調ユニット番号
        ps.setString(++index, paramBO.getUnitno());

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
                MACSEquipTemptSetupValChgReqMsgContentsConfirmCondBO resultBO
                        = new MACSEquipTemptSetupValChgReqMsgContentsConfirmCondBO();

                // 下限値
                resultBO.setLowlim(rsWrap.getString("COLUMN1"));
                // 上限値
                resultBO.setHiglim(rsWrap.getString("COLUMN2"));

                list.add(resultBO);
            }
        }

        return list;
    }
}
/*
 * $Log: MACSEquipTemptSetupValChgReqMsgContentsConfirmCondDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
