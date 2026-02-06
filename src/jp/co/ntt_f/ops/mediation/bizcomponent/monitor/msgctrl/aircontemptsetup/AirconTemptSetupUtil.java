package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.aircontemptsetup;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.IraiStsCdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 空調温度設定機能のユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/19 CWK2-0078 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/06/19 梅崎 聡 CWK2-0078 PT2 故障対応
 */
final class AirconTemptSetupUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AirconTemptSetupUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(AirconTemptSetupUtil.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "AirconTemptSetupUtil";

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createSelHintComment(PG_NAME);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private AirconTemptSetupUtil() {
    }


    /**
     * <p>[概 要] 制御依頼を完了に更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param seigyoGid 制御依頼グループID
     * @param seigyoMdt 制御依頼日時
     * @param zoneNo ゾーン番号
     * @return 更新件数
     * @throws SQLException 制御依頼の更新に失敗した場合
     */
    static final int updateCtrlReqInfoComp(
            DBConnection conn,
            long seigyoGid,
            String seigyoMdt,
            String zoneNo)
    throws SQLException {

        // 制御依頼情報を更新する
        UpdateClause update = new UpdateClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);

        update.intColumn("A_IRAI_STS_CD").setValue(IraiStsCdConstants.FIN);
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(AirconTemptSetupConstants.FUNCTION_ID);

        where.longColumn("A_SEIGYO_GID").equal(seigyoGid);
        if (seigyoMdt != null) {
            where.stringColumn("A_SEIGYO_MDT").equal(seigyoMdt);
        }
        if (zoneNo != null) {
            where.stringColumn("A_ZONE_NO").equal(zoneNo);
        }
        where.intColumn("A_IRAI_STS_CD").equal(IraiStsCdConstants.REQUEST);

        // CWK2-0078 PT2 修正開始
//      return SimpleSQLExecuter.update(conn, "E_SEIGYO_REQ", update, where, hint, true);
        return SimpleSQLExecuter.updateWait(conn, "E_SEIGYO_REQ", update, where, hint);
        // CWK2-0078 PT2 修正終了
    }
}

/*
 * $Log: AirconTemptSetupUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
