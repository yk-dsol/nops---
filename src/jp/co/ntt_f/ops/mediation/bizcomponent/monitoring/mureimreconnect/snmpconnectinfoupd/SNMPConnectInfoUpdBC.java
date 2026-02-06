package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.snmpconnectinfoupd;

// CWK2-0043S後 追加行
import java.math.BigDecimal;
import java.sql.SQLException;
// CWK2-0043S後 追加開始
import java.util.HashMap;
import java.util.Iterator;
// CWK2-0043S後 追加終了
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// CWK2-0043S後 追加開始
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
// CWK2-0043S後 追加終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0043S後 追加開始
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SvrJotaiFlgConstants;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
// CWK2-0043S後 追加終了
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.mureimreconnect.MUREInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＳＮＭＰ接続情報更新処理クラスです。</p>
 * <p>[詳 細] 以下の処理を行います。<br>
 *            １．ＭＵＲＥ／ＩＭＲＥ接続機能より、ＭＵＲＥ情報電文を受信し、
 *                当該センタ接続装置の設置ビルと収容通信サーバを特定します。<br>
 *            ２．ＳＮＭＰ装置接続設定処理を行います。<br>
 *            ３．簡易ＲＥ接続設定処理を行います。<br>
 * </p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8</p>
 * <p>[履 歴] 2006/12/25 CWK2-0043S後 対応。<br>
 *            2017/07/10 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 榎本 只広
 * @author 2006/12/25 広瀬 直之 CWK2-0043S後
 * @author 2017/07/10 陳 ろ III-V1-5-1 変更。
 */
public final class SNMPConnectInfoUpdBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SNMPConnectInfoUpdBC.java,v 1.2 2017/07/10 04:42:56 chin Exp $";

    /**
     * センタ接続装置収容通信サーバ共通情報 をコンテキストに設定する際のキーです。
     */
    public static final String MURE_ENTRY_COMM_COMMON_BO = "MURE_ENTRY_COMM_COMMON_BO";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＳＮＭＰ接続情報更新処理";

    // CWK2-0043S後 追加開始
    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "SNMPConnectInfoUpdBC";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", PG_NAME);
    // CWK2-0043S後 追加終了

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SNMPConnectInfoUpdBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SNMPConnectInfoUpdBC(BusinessComponentContext context) {
        super(context);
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

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/07/10 III-V1-5-1 変更。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {
            if (MHH.isDebug()) {
                MHH.debug(getFunctionName() + " 開始");
            }

            // BOの作成
            MUREInfoBO receivedMessage =
                    (MUREInfoBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            // センタ接続装置収容通信サーバ取得処理
            MUREEntryCommGetDAO mureEntryCommGetDAO = new MUREEntryCommGetDAO(null);
            List lst = (List)mureEntryCommGetDAO.select(conn, receivedMessage);
            // レコードがない場合は、処理終了
            if (lst.size() <= 0) {
                if (MHH.isDebug()) {
                    MHH.debug("センタ接続装置の収容される通信サーバ情報が特定できなかったため、"
                            + getFunctionName() + "を終了します。");
                }
                return;
            }
            MUREEntryCommBO mureEntryCommBO = (MUREEntryCommBO)lst.get(0);
            // センタ接続装置収容通信サーバ共通情報へ取得した情報を格納
            MUREEntryCommCommonBO commonInfo = new MUREEntryCommCommonBO();
            commonInfo.setCenterDivId(receivedMessage.getCenterDivId().getValue()); // センタ接続装置ＩＤ
            commonInfo.setBillId(mureEntryCommBO.getBillId());                      // センタ接続装置のビルＩＤ
            commonInfo.setServermId(mureEntryCommBO.getServermId());                // サーバＩＤ
            context.put(MURE_ENTRY_COMM_COMMON_BO, commonInfo);
            // ＳＮＭＰ装置接続設定処理
            IBusinessComponent bc = new SNMPEquipConnectSetupBC(context);
            bc.action();

            // III-V1-5-1 追加開始
            int opcSbtCd = NullValueConstants.INT_NULL;
            try {
                // サーバ管理検索のため、自サーバの東西OPC識別CDを取得
                opcSbtCd = OperatingSiteStateManager.getSiteSbtCd(conn);
                mureEntryCommBO.setOpcSbtCd(opcSbtCd);;
            } catch (SQLException e1) {
                throw new BusinessComponentException(e1.getMessage(), e1);
            }
            // III-V1-5-1 追加終了
            // 簡易ＲＥ通信サーバ取得処理
            BkupRECommGetDAO bkupRECommGetDAO = new BkupRECommGetDAO(null);
            lst = (List)bkupRECommGetDAO.select(conn, mureEntryCommBO);
            // レコードがない場合は、処理終了
            if (lst.size() <= 0) {
                if (MHH.isDebug()) {
                    MHH.debug("簡易ＲＥの収容される通信サーバ情報が特定できなかったため、"
                            + getFunctionName() + "を終了します。");
                }
                return;
            }
            ServerManageBO serverBkupRE = (ServerManageBO)lst.get(0);
            // CWK2-0043S後 修正開始
            long servermId = NullValueConstants.LONG_NULL;
            if (serverBkupRE.getSvrJotaiFlg() == SvrJotaiFlgConstants.NORMAL) {
                servermId = serverBkupRE.getServermId();
            } else {
                if (serverBkupRE.getSubId() == NullValueConstants.LONG_NULL) {
                    servermId = serverBkupRE.getServermId();
                } else {
                    servermId = getSubId(conn, serverBkupRE.getSubId(), serverBkupRE.getServermId());
                }
            }
            commonInfo.setBkupServermId(servermId);
            // CWK2-0043S後 修正終了

            context.put(MURE_ENTRY_COMM_COMMON_BO, commonInfo);
            // 簡易ＲＥ接続設定処理
            bc = new BkupREConnectSetupBC(context);
            bc.action();

            if (MHH.isDebug()) {
                MHH.debug(getFunctionName() + " 終了");
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    // CWK2-0043S後 追加開始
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
    // CWK2-0043S後 追加終了

}

/*
 * $Log: SNMPConnectInfoUpdBC.java,v $
 * Revision 1.2  2017/07/10 04:42:56  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
