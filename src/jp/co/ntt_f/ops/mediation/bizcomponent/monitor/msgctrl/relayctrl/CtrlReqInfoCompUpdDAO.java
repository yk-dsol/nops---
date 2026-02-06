package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.relayctrl;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.IraiStsCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 制御依頼情報の完了更新永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/19 CWK2-0078 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/06/19 梅崎 聡 CWK2-0078 PT2 故障対応
 */
public class CtrlReqInfoCompUpdDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CtrlReqInfoCompUpdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "制御依頼情報の完了更新";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("",
                    "CtrlReqInfoCompUpdDAO");

    /**
     * SELECTのヒント句です。
     */
    private static final String HINT_LOCK = DBUtil.createSelHint("",
                    "CtrlReqInfoCompUpdDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(CtrlReqInfoCompUpdDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "UPDATE "
                    + HINT
                    + "E_SEIGYO_REQ"
                    + " SET"
                    + " A_IRAI_STS_CD = ?"              // 依頼状態ＣＤ
                    + ", A_REC_TIMESTAMP = SYSDATE"     // レコード更新日時
                    + ", A_REC_UPDATE_ID = ?"           // レコード更新者
                    + " WHERE"
                    + " A_SEIGYO_MDT = ?"
                    + " AND"
                    + " A_SEIGYO_GID = ?"
                    + " AND"
                    + " A_IRAI_STS_CD = ?";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public CtrlReqInfoCompUpdDAO(String userId) {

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
     * <p>[概 要] 実行するテーブルロック用のSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createLockSql(IBusinessObject bo) {

        StringBuffer sql = new StringBuffer();
        sql.append("SELECT ");
        sql.append(HINT_LOCK);
        sql.append(" A_SEIGYO_GID");
        sql.append(", A_SEIGYO_MDT");
        sql.append(" FROM");
        sql.append(" E_SEIGYO_REQ");                // 制御依頼
        sql.append(" WHERE ");
        sql.append(" A_SEIGYO_MDT = ?");            // 制御依頼日時
        sql.append(" AND");
        sql.append(" A_SEIGYO_GID = ?");            // 制御依頼グループ
        sql.append(" AND");
        sql.append(" A_IRAI_STS_CD = ?");           // 依頼状況CD
        // CWK2-0078 PT2 修正開始
//      sql.append(" FOR UPDATE NOWAIT");
        sql.append(" FOR UPDATE");
        // CWK2-0078 PT2 修正終了

        return sql.toString();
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

        CtrlReqInfoCompUpdBO paramBO = (CtrlReqInfoCompUpdBO) bo;

        ps.setInt(1, IraiStsCdConstants.FIN);           // 依頼状態ＣＤ（完了）
        ps.setString(2, paramBO.getRecUpdateId());      // レコード更新者
        ps.setString(3, paramBO.getSeigyoMdt());        // 制御依頼日時
        ps.setLong(4, paramBO.getSeigyoGid());          // 制御依頼グループＩＤ
        ps.setInt(5, IraiStsCdConstants.REQUEST);       // 依頼状態ＣＤ（依頼中）

        return ps;
    }


    /**
     * <p>[概 要] レコードロック用SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
      */
    protected PreparedStatement setLockParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        CtrlReqInfoCompUpdBO paramBO = (CtrlReqInfoCompUpdBO) bo;

        ps.setString(1, paramBO.getSeigyoMdt());        // 制御依頼日時
        ps.setLong(2, paramBO.getSeigyoGid());          // 制御依頼グループＩＤ
        ps.setInt(3, IraiStsCdConstants.REQUEST);       // 依頼状態ＣＤ（依頼中）

        return ps;
    }
}

/*
 * $Log: CtrlReqInfoCompUpdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
