package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.IraiStsCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 制御依頼残情報の削除永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public final class CtrlReqRemainderInfoDeleteDAO
        extends AbstractDeleteDAO {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CtrlReqRemainderInfoDeleteDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "制御依頼残情報の削除";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("", "CtrlReqRemainderInfoDeleteDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(CtrlReqRemainderInfoDeleteDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL
            = "DELETE"
            + HINT
            + " FROM"
            + " E_SEIGYO_REQ A"
            + " WHERE"
            + " A.A_SEIGYO_GID = ?"
            + " AND A.A_IRAI_STS_CD = ?";


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public CtrlReqRemainderInfoDeleteDAO(String newUserId) {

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

        CtrlReqRemainderInfoDeleteBO paramBO = (CtrlReqRemainderInfoDeleteBO) bo;

        // パラメータインデックス
        int index = 0;
        // 制御依頼グループID
        ps.setLong(++index, paramBO.getSeigyoGid());
        // 依頼状態CD（待ち合わせ中）
        ps.setInt(++index, IraiStsCdConstants.CONNECTION);

        return ps;
    }
}
/*
 * $Log: CtrlReqRemainderInfoDeleteDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
