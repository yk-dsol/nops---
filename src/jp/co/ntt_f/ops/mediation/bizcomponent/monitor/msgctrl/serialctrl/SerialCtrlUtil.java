package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.serialctrl;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.IraiStsCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] シリアル制御機能のユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/19 CWK2-0078 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/06/19 梅崎 聡 CWK2-0078 PT2 故障対応
 */
final class SerialCtrlUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SerialCtrlUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SerialCtrlUtil.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "SerialCtrlUtil";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createSelHintComment(PG_NAME);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SerialCtrlUtil() {
    }


    /**
     * <p>[概 要] 一般設備遠隔制御結果の存在チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param enkseId 遠隔制御設定ID
     * @return 一般設備遠隔制御結果ID
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    static final long checkGeneralEquipRemoteCtrlResultExist(
            DBConnection conn,
            long enkseId)
    throws SQLException {

        // 制御依頼情報を取得する
        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);
        OrderByClause orderby = new OrderByClause();

        select.column("A_IPAN_REMCONTL_ID");

        where.longColumn("A_ENKSE_ID").equal(enkseId);
        where.stringColumn("A_ERROR_CD").equal(ErrorCdConstants.ERROR_CD_UNSET);  // エラーCD未取得

        Iterator it = SimpleSQLExecuter.select(conn, "E_IPAN_REMCONTL_K", select, where, orderby, hint).iterator();

        long ipanRemcontlId = NullValueConstants.LONG_NULL;

        if (it.hasNext()) {
            ipanRemcontlId = ((BigDecimal)((HashMap)it.next()).get("A_IPAN_REMCONTL_ID")).longValue();
        }

        return ipanRemcontlId;
    }


    /**
     * <p>[概 要] 制御依頼を完了に更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param seigyoMdt 制御依頼日時
     * @param seigyoGid 制御依頼グループID
     * @return 更新件数
     * @throws SQLException 終了処理の実行に失敗した場合
     */
    static final int updateCtrlReqInfoComp(
            DBConnection conn,
            String seigyoMdt,
            long seigyoGid)
    throws SQLException {

        // 制御依頼情報を取得する
        UpdateClause update = new UpdateClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);

        update.intColumn("A_IRAI_STS_CD").setValue(IraiStsCdConstants.FIN);
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(SerialCtrlConstants.FUNCTION_ID);

        where.longColumn("A_SEIGYO_GID").equal(seigyoGid);
        where.stringColumn("A_SEIGYO_MDT").equal(seigyoMdt);
        where.intColumn("A_IRAI_STS_CD").equal(IraiStsCdConstants.REQUEST);

        // CWK2-0078 PT2 修正開始
//      return SimpleSQLExecuter.update(conn, "E_SEIGYO_REQ", update, where, hint, true);
        return SimpleSQLExecuter.updateWait(conn, "E_SEIGYO_REQ", update, where, hint);
        // CWK2-0078 PT2 修正終了
    }
}

/*
 * $Log: SerialCtrlUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
