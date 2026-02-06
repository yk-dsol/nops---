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
import jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect.CommonMemoryHolder;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＳＮＭＰ装置接続設定処理クラスです。</p>
 * <p>[詳 細] 以下の処理を行います。<br>
 *            １．当該センタ接続装置または、それに収容される情報転送装置、監視装置と同一ビルに
 *                に設置されているＳＮＭＰ管理対象を特定します。<br>
 *            ２．当該センタ接続装置と異なる通信サーバに収容されている場合は、ＳＮＭＰ管理対象装置の
 *                収容通信サーバをセンタ接続装置収容通信サーバに変更します。<br>
 * </p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8</p>
 * <p>[履 歴] 2017/09/25 CWIII-0127 SIバグ修正。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2017/09/25 陳 ろ CWIII-0127 SIバグ修正
 */
final class SNMPEquipConnectSetupBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SNMPEquipConnectSetupBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＳＮＭＰ装置接続設定処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SNMPEquipConnectSetupBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SNMPEquipConnectSetupBC(BusinessComponentContext context) {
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

            // ＳＮＭＰ管理対象装置取得
            SNMPManageTargetGetDAO snmpManageTargetGetDAO = new SNMPManageTargetGetDAO(null);
            List lst = (List)snmpManageTargetGetDAO.select(conn, commonInfo);
            // レコードがない場合は、処理終了
            if (lst.size() <= 0) {
                if (MHH.isDebug()) {
                    MHH.debug("ＳＮＭＰ管理対象装置が取得できなかったため、" + getFunctionName() + "を終了します。");
                }
                return;
            }

            Iterator itr = lst.iterator();

            CommonMemoryHolder comMem = CommonMemoryHolder.getInstance(context);
            // 共有メモリ削除の該当データ格納用
            Set sotiIdSet = new HashSet();

            // ＳＮＭＰ装置収容通信サーバ取得（ロック）
            SNMPEntryCommGetDAO snmpEntryCommGetDAO = new SNMPEntryCommGetDAO(null);
            // ＳＮＭＰ装置・通信サーバ登録
            SNMPCommEntryDAO snmpCommEntryDAO = new SNMPCommEntryDAO(null);
            // ＳＮＭＰ装置・通信サーバ更新
            SNMPCommUpdDAO snmpCommUpdDAO = new SNMPCommUpdDAO(null);
            while (itr.hasNext()) {

                SNMPBO snmpBO = (SNMPBO)itr.next();
                // ＳＮＭＰ装置収容通信サーバ取得（ロック）
                lst = (List)snmpEntryCommGetDAO.select(conn, snmpBO);
                if (lst.size() <= 0) {
                    // ＳＮＭＰ装置・通信サーバ登録
                    snmpCommEntryDAO.insert(conn, getSNMPCommEntryBO(commonInfo, snmpBO));
                } else {
                    ServerManageBO serverManageBO = (ServerManageBO)lst.get(0);
                    if (commonInfo.getServermId() != serverManageBO.getServermId()) {
                        // ＳＮＭＰ装置・通信サーバ更新
                        snmpCommUpdDAO.update(conn, getSNMPCommEntryBO(commonInfo, snmpBO));
                        // 共有メモリ削除の該当データを設定していきます。
                        sotiIdSet.add(snmpBO.getSnmpSotiId());
                    }
                }
            }

            // 共有メモリに存在する該当データを削除します。
            // CWIII-0127 SI 修正行
            //comMem.removeSotiId(sotiIdSet);
            comMem.removeSotiId(sotiIdSet, (Integer) context.get(OPC_SBT_CD_KEY));

            if (MHH.isDebug()) {
                MHH.debug(getFunctionName() + " 終了");
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }


    /**
     * <p>[概 要] センタ接続装置収容通信サーバ共通情報、監視装置（ＳＮＭＰ）情報より
     *            ＳＮＭＰ装置・通信サーバ登録情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param commonInfo センタ接続装置収容通信サーバ共通情報
     * @param snmpInfo 監視装置（ＳＮＭＰ）情報
     * @return ＳＮＭＰ装置・通信サーバ登録情報
     */
    private SNMPCommEntryBO getSNMPCommEntryBO(MUREEntryCommCommonBO commonInfo, SNMPBO snmpInfo) {

            SNMPCommEntryBO snmpCommEntryBO = new SNMPCommEntryBO();
            snmpCommEntryBO.setServermId(commonInfo.getServermId());
            snmpCommEntryBO.setSotiId(snmpInfo.getSnmpSotiId());

        return snmpCommEntryBO;
    }

}

/*
 * $Log: SNMPEquipConnectSetupBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
