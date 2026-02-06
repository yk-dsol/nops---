package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;
import jp.co.ntt_f.ops.base.message.rmi.IRmiMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.ntt_f.ops.measurement.rmi.equipinfoget.ReqChgBaseInfo;
import jp.co.ntt_f.ops.measurement.rmi.equipinfoget.ReqChgEquipChg;
import jp.co.ntt_f.ops.measurement.rmi.equipinfoget.ReqDeleteScdul;
import jp.co.ntt_f.ops.measurement.rmi.equipinfoget.ReqStopScdul;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] イベント履歴管理用ビルＩＤ取得処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/7/19 CWK2-0061 PT3 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 */

public class FixtimeMeasEventHistoryManageItemGetBC extends
        AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasEventHistoryManageItemGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "イベント履歴管理用ビルＩＤ取得処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(FixtimeMeasEventHistoryManageItemGetBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "FixtimeMeasEventHistoryManageItemGetBC";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    static final String BILLIDKEY = "FIXTIMEMEASEVENTHISTORYMANAGEITEMGETBC_BILLID_KEY";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasEventHistoryManageItemGetBC() {
        super();

    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public FixtimeMeasEventHistoryManageItemGetBC(
            BusinessComponentContext context) {
        super(context);

    }

    /**
     * <p>[概 要] イベント履歴管理用ビルＩＤ取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            String teijiScheId = null;
            AbstractRmiRequestMessage mes = (AbstractRmiRequestMessage)context.get(IRmiMessage.REQUEST_MESSAGE_KEY);

            if (mes instanceof ReqChgBaseInfo) {

                // 定時計測採取基本情報変更要求
                teijiScheId = ((ReqChgBaseInfo)mes).getTeijiScheId();
            } else if (mes instanceof ReqChgEquipChg) {

                // 定時計測採取設備変更要求
                teijiScheId = ((ReqChgEquipChg)mes).getTeijiScheId();
            } else if (mes instanceof ReqStopScdul) {

                // 定時計測採取スケジュール停止要求を取得
                teijiScheId = ((ReqStopScdul)mes).getTeijiScheId();
            } else if (mes instanceof ReqDeleteScdul) {

                // 定時計測採取スケジュール削除要求を取得
                teijiScheId = ((ReqDeleteScdul)mes).getTeijiScheId();
            }

            if (MHH.isDebug()) {
                MHH.debug("＊定時計測スケジュールID：" + teijiScheId);
            }

            SelectClause selClause = new SelectClause();
            selClause.column("A_BILL_ID");           // 状態フラグ

            WhereClause where = new WhereClause();
            where.longColumn("A_TEIJI_SCHE_ID").equal(new Long(teijiScheId).longValue());

            HintClause hint = new HintClause();
            hint.setComment(DBUtil.createSelHintComment(PG_NAME));

            Iterator it = SimpleSQLExecuter.select(conn, "E_TEIIJ_TIME_LINE", selClause,
                    where, new OrderByClause(), hint).iterator();

            if (it.hasNext()) {

                Map record = (HashMap)it.next();
                context.put(BILLIDKEY, record.get("A_BILL_ID"));
            }
            if (MHH.isDebug()) {
                MHH.debug("＊ビルID：" + context.get(BILLIDKEY));
            }
        } catch (SQLException e) {

            throw new BusinessComponentException(e.getMessage(), e);
        }

    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

}

/*
 * $Log: FixtimeMeasEventHistoryManageItemGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
