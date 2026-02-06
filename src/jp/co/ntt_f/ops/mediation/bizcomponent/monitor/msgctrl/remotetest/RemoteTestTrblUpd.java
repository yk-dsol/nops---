package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.remotetest;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 遠隔試験異常更新永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/6/26 CWK2-0248 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 * @author 2006/6/26 野崎 啓史 CWK2-0248 PT2 故障対応
 */
public final class RemoteTestTrblUpd {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestTrblUpd.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RemoteTestTrblUpd.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RemoteTestTrblUpd";

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PG_NAME);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private RemoteTestTrblUpd() {
    }


    /**
     * <p>[概 要] 遠隔試験管理の更新です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param userID ユーザID
     * @param ensknId 遠隔試験管理ID
     * @param sknJisCd 試験状態CD
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public static void updateRemSiken(DBConnection conn, String userID, long ensknId,
                                        int sknJisCd) throws SQLException {

        UpdateClause update = new UpdateClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);

        // 遠隔試験管理の更新
        update.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.MURE_COMM_ERROR);
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(userID);
        update.longColumn("A_SKNJIS_CD").setValue(sknJisCd);
        where.longColumn("A_ENSKN_ID").equal(ensknId);

        // CWK2-0248PT2 修正開始
        // SimpleSQLExecuter.update(conn, "E_REMSIKEN", update, where, hint, true);
        SimpleSQLExecuter.updateWait(conn, "E_REMSIKEN", update, where, hint);
        // CWK2-0248PT2 修正終了
    }
}

/*
 * $Log: RemoteTestTrblUpd.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
