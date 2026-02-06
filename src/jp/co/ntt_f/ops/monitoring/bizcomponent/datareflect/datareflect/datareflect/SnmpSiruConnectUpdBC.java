package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.DataSasbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SvrJotaiFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] SNMP/SIRU接続更新処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/12/25 広瀬 直之 初版
 */
final class SnmpSiruConnectUpdBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SnmpSiruConnectUpdBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SnmpSiruConnectUpdBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SNMP/SIRU接続更新処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "SnmpSiruConnectUpdBC";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", PG_NAME);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SnmpSiruConnectUpdBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        DataSakuseiBO dbo = (DataSakuseiBO)context.get(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);

        String userId = dbo.getSenderFunctionId();

        ArrayList list = null;
        DBConnection conn = null;

        long servermId = NullValueConstants.LONG_NULL;

        try {
            conn = (DBConnection)context.get(DB_CONNECTION_KEY);


            AbstractSelectDAO selDao = null;
            AbstractUpdateDAO updDao = null;

            if (dbo.getDataSasbtCd() == DataSasbtCdConstants.BILL_EN) {

                selDao = new AddSiruServerMgrInfoGetDAO(userId);
                updDao = new SiruServerMgrUpdDAO(userId);

            } else if (dbo.getDataSasbtCd() == DataSasbtCdConstants.SNMP_EN) {

                selDao = new AddSnmpServerMgrInfoGetDAO(userId);
                updDao = new SnmpServerMgrUpdDAO(userId);

            } else {
                return;
            }

            // 通信サーバのサーバ状態フラグ及び代替サーバ管理IDを取得
            ServerMgrInfoGetBO selBo = new ServerMgrInfoGetBO();
            selBo.setDataSakuseiId(dbo.getDataSakuseiId());

            list = (ArrayList) selDao.select(conn, selBo);
            if (list.size() > 0) {
                ServerMgrInfoGetBO row = (ServerMgrInfoGetBO) list.get(0);
                if (row.getSvrJotaiFlg() == SvrJotaiFlgConstants.NORMAL) {
                    return;
                } else {
                    if (row.getSubId() == NullValueConstants.LONG_NULL) {
                        return;
                    }
                    servermId = getSubId(conn, row.getSubId(), row.getServermId());
                }
            } else {
                return;
            }

            // 簡易RE/SNMP・通信サーバ管理更新
            ServerMgrInfoGetBO updBo = new ServerMgrInfoGetBO();
            updBo.setServermId(servermId);
            updBo.setDataSatblId(dbo.getDataSatblId());
            updDao.update(conn, updBo, true);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] サーバ管理ID(代替)を戻します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param servermId サーバ管理ID
     * @param motoId 元サーバ管理ID
     * @return サーバ管理ID
     * @throws SQLException データベースエラーが発生した場合
     */
    private long getSubId(DBConnection conn, long servermId, long motoId) throws SQLException {

        long subId = servermId;

        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();

        select.column("A_SVR_JOTAI_FLG");
        select.column("A_SUB_ID");
        hint.setComment(PG_NAME);

        while (true) {
            where.clear();
            where.longColumn("A_SERVERM_ID").equal(subId);
            Iterator it = SimpleSQLExecuter.select(conn, "E_SERVER", select, where, hint).iterator();

            if (it.hasNext()) {
                HashMap row = (HashMap) it.next();
                int svrJotaiFlg = ((BigDecimal) row.get("A_SVR_JOTAI_FLG")).intValue();
                if (svrJotaiFlg == SvrJotaiFlgConstants.NORMAL) {
                    return subId;
                }
                if (row.get("A_SUB_ID") == null) {
                    return subId;
                }
                long nextSubId = ((BigDecimal) row.get("A_SUB_ID")).longValue();
                if (motoId == nextSubId) {
                    return subId;
                }
                subId = nextSubId;
            } else {
                break;
            }
        }
        return NullValueConstants.LONG_NULL;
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
 * $Log: SnmpSiruConnectUpdBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
