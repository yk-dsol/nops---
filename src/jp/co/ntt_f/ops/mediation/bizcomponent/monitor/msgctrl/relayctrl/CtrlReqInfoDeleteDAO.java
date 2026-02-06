package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.relayctrl;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 制御依頼情報の削除永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public class CtrlReqInfoDeleteDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CtrlReqInfoDeleteDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "制御依頼情報削除";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("",
                    "CtrlReqInfoDeleteDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(CtrlReqInfoDeleteDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "DELETE "
                    + HINT
                    + "FROM"
                    + " E_SEIGYO_REQ"
                    + " WHERE"
                    + " A_SEIGYO_MDT = ?"
                    + " AND"
                    + " A_SEIGYO_GID = ?";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public CtrlReqInfoDeleteDAO(String userId) {

        super(FUNCTION_NAME, userId);

    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        return SQL;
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
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        CtrlReqInfoDeleteBO paramBO = (CtrlReqInfoDeleteBO) bo;

        ps.setString(1, paramBO.getSeigyoMdt());        // 制御依頼日時
        ps.setLong(2, paramBO.getSeigyoGid());          // 制御依頼グループＩＤ

        return ps;
    }
}

/*
 * $Log: CtrlReqInfoDeleteDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
