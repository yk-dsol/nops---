package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.snmpconnectinfoupd;

import java.sql.SQLException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinfocollect.CommonMemoryHolder;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 簡易ＲＥ接続設定処理クラスです。</p>
 * <p>[詳 細] 以下の処理を行います。<br>
 *            １．当該センタ接続装置または、それに収容される情報転送装置を収容する簡易ＲＥを特定します。<br>
 *            ２．当該センタ接続装置と同一のサーバグループに収容されていない場合、
 *                簡易ＲＥ・通信サーバ管理テーブルを更新します。<br>
 * </p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8</p>
 * <p>[履 歴] 2017/09/25 CWIII-0127 SIバグ修正。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2017/09/25 陳 ろ CWIII-0127 SIバグ修正
 */
final class BkupREConnectSetupBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkupREConnectSetupBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易ＲＥ接続設定処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(BkupREConnectSetupBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public BkupREConnectSetupBC(BusinessComponentContext context) {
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
     * <p>[履 歴] 2017/09/25 CWIII-0127 SIバグ修正。</p>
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
            // センタ接続装置収容通信サーバ共通情報を取得
            MUREEntryCommCommonBO commonInfo =
                (MUREEntryCommCommonBO)context.get(SNMPConnectInfoUpdBC.MURE_ENTRY_COMM_COMMON_BO);

            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 簡易ＲＥ管理対象装置取得
            BkupREManageTargetGetDAO bkupREManageTargetGetDAO = new BkupREManageTargetGetDAO(null);
            List lst = (List)bkupREManageTargetGetDAO.select(conn, commonInfo);
            // レコードがない場合は、処理終了
            if (lst.size() <= 0) {
                if (MHH.isDebug()) {
                    MHH.debug("簡易ＲＥ管理対象装置が取得できなかったため、" + getFunctionName() + "を終了します。");
                }
                return;
            }

            Iterator itr = lst.iterator();

            CommonMemoryHolder comMem = CommonMemoryHolder.getInstance(context);
            // 共有メモリ削除の該当データ格納用
            Set kannireIdSet = new HashSet();

            // 簡易ＲＥ収容通信サーバ取得（ロック）
            BkupREEntryCommGetDAO bkupREEntryCommGetDAO = new BkupREEntryCommGetDAO(null);
            // 簡易ＲＥ・通信サーバ登録
            BkupRECommEntryDAO bkupRECommEntryDAO = new BkupRECommEntryDAO(null);
            // 簡易ＲＥ・通信サーバ更新
            BkupRECommUpdDAO bkupRECommUpdDAO = new BkupRECommUpdDAO(null);

            while (itr.hasNext()) {

                BkupREBO bkupREBO = (BkupREBO)itr.next();
                // 簡易ＲＥ収容通信サーバ取得（ロック）
                lst = (List)bkupREEntryCommGetDAO.select(conn, bkupREBO);
                if (lst.size() <= 0) {
                    // 簡易ＲＥ・通信サーバ登録
                    bkupRECommEntryDAO.insert(conn, getBkupRECommEntryBO(commonInfo, bkupREBO));
                } else {
                    ServerManageBO serverManageBO = (ServerManageBO)lst.get(0);
                    if (commonInfo.getBkupServermId() != serverManageBO.getServermId()) {
                        // 簡易ＲＥ・通信サーバ更新
                        bkupRECommUpdDAO.update(conn, getBkupRECommEntryBO(commonInfo, bkupREBO));
                        // 共有メモリ削除の該当データを設定していきます。
                        kannireIdSet.add(bkupREBO.getKannireId());
                    }
                }
            }

            // 共有メモリに存在する該当データを削除します。
            // CWIII-0127 SI 修正行
            //comMem.removeKannireId(kannireIdSet);
            comMem.removeKannireId(kannireIdSet, (Integer) context.get(OPC_SBT_CD_KEY));

            if (MHH.isDebug()) {
                MHH.debug(getFunctionName() + " 終了");
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }


    /**
     * <p>[概 要] センタ接続装置収容通信サーバ共通情報、簡易ＲＥ情報より
     *            簡易ＲＥ・通信サーバ登録情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param commonInfo センタ接続装置収容通信サーバ共通情報
     * @param bkupREInfo 簡易ＲＥ情報
     * @return 簡易ＲＥ・通信サーバ登録情報
     */
     private BkupRECommEntryBO getBkupRECommEntryBO(MUREEntryCommCommonBO commonInfo, BkupREBO bkupREInfo) {

        BkupRECommEntryBO bkupRECommEntryBO = new BkupRECommEntryBO();
        bkupRECommEntryBO.setKannireId(bkupREInfo.getKannireId());
        bkupRECommEntryBO.setServermId(commonInfo.getBkupServermId());

        return bkupRECommEntryBO;
    }

}

/*
 * $Log: BkupREConnectSetupBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
