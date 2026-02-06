package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ＭＡＣＳ空調遠隔制御結果の登録永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public final class MACSAirconRemoteCtrlResultEntryDAO
        extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconRemoteCtrlResultEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＡＣＳ空調遠隔制御結果の登録";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "MACSAirconRemoteCtrlResultEntryDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconRemoteCtrlResultEntryDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL
            = "INSERT "
            + HINT
            + " INTO"
            + " E_MACS_REMCONTL_K"
            + " ("
            + "A_MACS_SEIGYOK_ID"
            + ",A_MACS_SEIGYOS_ID"
            + ",A_TIME"
            + ",A_ERROR_CD"
            + ",A_ONDO_SET"
            + ",A_STE_HUKA_CD"
            + ",A_SEIGYOFUKAINFO_CD"
            + ",A_REC_TIMESTAMP"
            + ",A_REC_UPDATE_ID"
            + ")"
            + " VALUES"
            + " ("
            + "?"
            + ",?"
            + ",SYSDATE"
            + ",?"
            + ",NULL"
            + ",NULL"
            + ",NULL"
            + ",SYSDATE"
            + ",?"
            + ")";


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MACSAirconRemoteCtrlResultEntryDAO(String newUserId) {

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

        MACSAirconRemoteCtrlResultEntryBO paramBO = (MACSAirconRemoteCtrlResultEntryBO) bo;

        // パラメータインデックス
        int index = 0;
        // MACS空調遠隔制御結果ID
        ps.setLong(++index, paramBO.getMacsSeigyokId());
        // MACS空調遠隔制御設定ID
        ps.setLong(++index, paramBO.getMacsSeigyosId());
        // エラーCD
        ps.setString(++index, ErrorCdConstants.ERROR_CD_UNSET);
        // レコード更新者
        ps.setString(++index, paramBO.getRecUpdateId());

        return ps;
    }
}
/*
 * $Log: MACSAirconRemoteCtrlResultEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
