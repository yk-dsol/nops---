package jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
// CWK2-0169MA 追加開始
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
// CWK2-0169MA 追加終了
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// CWK2-0169MA 追加行
import jp.co.ntt_f.ops.base.util.db.DBUtilJdk14;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0169MA 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.LockTermBO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.LockTermDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
// CWK2-0169MA 追加行
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.severedestruction.SevereDestructionManager;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 端末管理をレコードロックします。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/9/7 CWK2-0169MA 機能改善。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 2006/2/21 戸谷 孝太郎 初版
 * @author 2006/9/7 西田 淳 CWK2-0169MA 機能改善
 * @see AbstractPublishingBC
 */
public final class LockTermBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LockTermBC.java,v 1.3 2017/06/26 09:14:32 chin Exp $";

    /**
     * 実行機能名です。
     */
// CWK2-0169MA 修正行
//    private static final String FUNCTION_NAME = "東西端末管理ロック処理";
    private static final String FUNCTION_NAME = "端末管理レコードロック処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(LockTermBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public LockTermBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 東西端末管理ロック処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("★" + getFunctionName() + " 開始");
        }

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
// CWK2-0169MA 削除行
//        boolean svreStatFlg = PublishingUtil.isSvreOpretion();
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        int primeOpcSbtCd = dscProxy.getPrimaryOpcSbtCd();

        // 排他制御データを設定
// CWK2-0102 削除開始
//        LockTermBO param = new LockTermBO();
//        param.setLockModeKbnCd(LockTermBO.LOCK_ROW_SHARE);
//
//        ISelectDataAccessObject lockTerm = new LockTermDAO(null);
//
//        try {
//            // 東の端末管理をロック
//            if (primeOpcSbtCd == OpsSbtCdConstants.EAST) {
//                param.setReverseLockFlg(false);
//                lockTerm.select(conn, param);
//
//            } else {
//                // 激甚状態で無い場合
//                if (!svreStatFlg) {
//                    dblinkFlg = new Boolean(true);
//
//                    param.setReverseLockFlg(true);
//                    lockTerm.select(conn, param);
//                }
//            }
//
//            // 西の端末管理をロック
//            if (primeOpcSbtCd == OpsSbtCdConstants.WEST) {
//                param.setReverseLockFlg(false);
//                lockTerm.select(conn, param);
//
//            } else {
//                // 激甚状態で無い場合
//                if (!svreStatFlg) {
//                    dblinkFlg = new Boolean(true);
//
//                    param.setReverseLockFlg(true);
//                    lockTerm.select(conn, param);
//                }
//            }
//
//        } catch (SQLException e) {
//            throw new BusinessComponentException(e.getMessage(), e);
//        }
// CWK2-0102 削除終了
// CWK2-0102 追加開始
        LockTermBO param = (LockTermBO)context.get(LockTermBO.LOCK_INFO);

        try {
            if (MHH.isDebug()) {
                MHH.debug("★ロックパラメータ = " + param);
                MHH.debug("★激甚フラグ = " + SevereDestructionManager.getInstance().getGekijinFlg());
            }
            // 東西の順に端末管理をロックします。
            if (param.getReverseLockFlg() && !PublishingUtil.isSvreOpretion()) {
                AbstractCsMessage reqMessage = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
                String userId = reqMessage.getPersonalUserId();
                // 自OPC = 東OPC の場合
                if (primeOpcSbtCd == OpsSbtCdConstants.EAST) {
                    // 自OPCの端末管理をロックします。
                    lockTermWithoutDbLink(conn, param);
                    // 対向OPCの端末管理をロックします。
                    lockTermWithDbLink(conn, param, userId);
                // 自OPC = 西OPCの場合
                } else {
                    // 対向OPCの端末管理をロックします。
                    lockTermWithDbLink(conn, param, userId);
                    // 自OPCの端末管理をロックします。
                    lockTermWithoutDbLink(conn, param);
                }
            // 自OPCの端末管理のみをロックする。
            } else {
                // 自OPCの端末管理をロックします。
                lockTermWithoutDbLink(conn, param);
            }
        } finally {
// CWK2-0169MA 追加終了
            if (MHH.isDebug()) {
                MHH.debug("★" + getFunctionName() + " 終了");
            }
        }
    }

    /**
     * <p>[概 要] 自OPCの端末管理ロック処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0169MA 対応により追加。</p>
     * @param conn データベースコネクション
     * @param param ロックデータ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void lockTermWithoutDbLink(DBConnection conn, LockTermBO param)
        throws BusinessComponentException, EscapeBusinessComponentException {
        ISelectDataAccessObject lockTerm = new LockTermDAO(null);
        param.setDbLinkUseFlg(false);
        try {
            lockTerm.select(conn, param);
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("自OPCの端末管理ロック処理時、SQLExceptionが発生しました");
                MHH.debug(e);
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 対向OPCの端末管理ロック処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0169MA 対応により追加。</p>
     * @param conn データベースコネクション
     * @param param ロックデータ
     * @param userId ユーザＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void lockTermWithDbLink(DBConnection conn, LockTermBO param, String userId)
        throws BusinessComponentException, EscapeBusinessComponentException {
        ISelectDataAccessObject lockTerm = new LockTermDAO(null);
        dblinkFlg = new Boolean(true);
        param.setDbLinkUseFlg(true);
        try {
            lockTerm.select(conn, param);
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("対向OPCの端末管理ロック処理時、SQLExceptionが発生しました");
                MHH.debug(e);
            }
            if (param.getContinueFlg()) {
                if (DBUtilJdk14.isCauseDbProblem(e)) {
                    throw new BusinessComponentException(e.getMessage(), e);
                }
                WarningLogHelper logHelper = new WarningLogHelper();
                logHelper.setUserId(userId);
                logHelper.setException(e);
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setMessageId("LZ00101");
                logHelper.setMessageValues(new String[]{e.getMessage()});
                logHelper.writeLog();
                param.setDbLinkErrorFlg(true);
            } else {
                throw new BusinessComponentException(e.getMessage(), e);
            }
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
 * $Log: LockTermBC.java,v $
 * Revision 1.3  2017/06/26 09:14:32  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */