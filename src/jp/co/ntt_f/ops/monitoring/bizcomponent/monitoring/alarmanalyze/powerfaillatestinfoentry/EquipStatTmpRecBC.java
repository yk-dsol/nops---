package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.powerfaillatestinfoentry;

import java.sql.SQLException;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.DelTaishoFlgConstants;
import jp.co.ntt_f.ops.common.constants.OracleErrCdConstants;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 設備状態一時記録処理クラスです。</p>
 * <p>[詳 細] 発生中警報、エンジン・蓄電池運転時間を一時記録情報として保存します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 */
final class EquipStatTmpRecBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatTmpRecBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * スナップグループ管理登録情報をコンテキストにマッピングする際のキーです。
     */
    static final String SNAP_G_ENTRY_INFO_MSG_KEY = "SNAP_G_ENTRY_INFO_MSG_KEY";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備状態一時記録処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(EquipStatTmpRecBC.class);

    /**
     * 最大スナップグループ管理登録数です。
     */
    private static final int MAX_SNAM_G_ENTRY_NUM = 5;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public EquipStatTmpRecBC(BusinessComponentContext context) {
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
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {

            // ＤＢコネクション取得
            DBConnection conn = (DBConnection)context.get(IBusinessComponent.DB_CONNECTION_KEY);

            // ＤＢコネクション取得
            SnapGEntryBO snapGEntryBO = (SnapGEntryBO)context.get(SNAP_G_ENTRY_INFO_MSG_KEY);

            // スナップグループ管理登録処理
            SnapGEntryDAO snapGEntryDAO = new SnapGEntryDAO(null);
            snapGEntryDAO.insert(conn, snapGEntryBO);

            // 発生中警報スナップ登録処理
            KeihoSnapEntryDAO keihoSnapEntryDAO = new KeihoSnapEntryDAO(null);
            keihoSnapEntryDAO.insert(conn, snapGEntryBO);

            // 運転時間スナップ登録処理
            UntenTmSnapEntryDAO untenTmSnapEntryDAO = new UntenTmSnapEntryDAO(null);
            untenTmSnapEntryDAO.insert(conn, snapGEntryBO);

            // 一時記録情報取得
            SnapGTmpGetDAO snapGTmpGetDAO = new SnapGTmpGetDAO(null);
            List lst = (List)snapGTmpGetDAO.select(conn, snapGEntryBO);

            // ５件以内の場合は当処理を終了する
            if (lst.size() <= MAX_SNAM_G_ENTRY_NUM) {
                return;
            }

            Iterator itrTmp = lst.iterator();

            // ５件より上の場合はスナップ情報を削除する
            while (itrTmp.hasNext()) {
                SnapGTmpBO snapGTmpBO = (SnapGTmpBO)itrTmp.next();
                if (snapGTmpBO.getDelTaishoFlg() == DelTaishoFlgConstants.FLAG_ON
                        && snapGTmpBO.getSnapGid() != snapGEntryBO.getSnapGid()
                        && snapGTmpBO.getKirokuMdt().before(snapGEntryBO.getKirokuMdt())) {

                    try {
                        // スナップグループ管理排他検索処理を行う
                        SnapGExclusSelectDAO snapGExclusSelectDAO = new SnapGExclusSelectDAO(null);
                        List lstSnapG = (List)snapGExclusSelectDAO.select(conn, snapGTmpBO);

                        // スナップグループ管理レコードが存在しない場合
                        if (lstSnapG.isEmpty()) {
                            continue;
                        }

                    } catch (SQLException e) {
                        // 排他検索により行ロックがかかっていた場合
                        if (e.getErrorCode() == OracleErrCdConstants.ORA_00054) {
                            if (MHH.isDebug()) {
                                MHH.debug("エラーコード >>> " + e.getMessage());
                            }
                            continue;

                        } else {
                            throw e;
                        }
                    }

                    // 発生中警報スナップ削除処理を行う
                    KeihoSnapDeleteDAO keihoSnapDeleteDAO = new KeihoSnapDeleteDAO(null);
                    keihoSnapDeleteDAO.delete(conn, snapGTmpBO);

                    // 運転時間削除処理を行う
                    UntenTmSnapDeleteDAO untenTmSnapDeleteDAO = new UntenTmSnapDeleteDAO(null);
                    untenTmSnapDeleteDAO.delete(conn, snapGTmpBO);

                    // スナップグループ管理削除処理を行う
                    SnapGDeleteDAO snapGDeleteDAO = new SnapGDeleteDAO(null);
                    snapGDeleteDAO.delete(conn, snapGTmpBO);

                    break;
                }

            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

    }

}

/*
 * $Log: EquipStatTmpRecBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
