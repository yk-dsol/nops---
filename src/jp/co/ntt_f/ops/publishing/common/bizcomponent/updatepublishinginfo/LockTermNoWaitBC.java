package jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtilJdk14;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.LockTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.severedestruction.SevereDestructionManager;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 端末管理をレコードロックします。</p>
 * <p>[詳 細] 端末管理がレコードロック中の場合、ＮＯＷＡＩＴ指定により、エラーを返します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2009/03/09 故障管理ID:0000578 新規</p>
 * <p>[履 歴] 2017/06/06 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2009,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.12 $</p>
 * @author 2009/03/09 山田 直樹 初版
 * @author 2017/06/06 田頭 翼 III-V1-5-1 変更
 * @see AbstractPublishingBC
 */
public final class LockTermNoWaitBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LockTermNoWaitBC.java,v 1.12 2017/06/26 00:13:46 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */

    private static final String FUNCTION_NAME = "端末管理レコードロック(NoWait)処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(LockTermNoWaitBC.class);

    // III-V1-5-1 追加開始
    /**
     * 東西OPC識別コード です。
     */
    private int opcSbtCd;
    // III-V1-5-1 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public LockTermNoWaitBC(BusinessComponentContext componentContext) {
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

        // III-V1-5-1 修正開始
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //int primeOpcSbtCd = dscProxy.getPrimaryOpcSbtCd();
        opcSbtCd = ((Integer)context.get(OPC_SBT_CD_KEY)).intValue();
        // III-V1-5-1 修正終了

        LockTermBO param = (LockTermBO)context.get(LockTermBO.LOCK_INFO);

        try {
            if (MHH.isDebug()) {
                MHH.debug("★ロックパラメータ = " + param);
                MHH.debug("★激甚フラグ = " + SevereDestructionManager.getInstance().getGekijinFlg());
            }
            // 東西の順に端末管理をロックします。
            // III-V1-5-1 削除開始
            //if (param.getReverseLockFlg() && !PublishingUtil.isSvreOpretion()) {
            //    AbstractCsMessage reqMessage = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            //    String userId = reqMessage.getPersonalUserId();
            //    // 自OPC = 東OPC の場合
            //    if (primeOpcSbtCd == OpsSbtCdConstants.EAST) {
            //        // 自OPCの端末管理をロックします。
            //        lockTermWithoutDbLink(conn, param);
            //        // 対向OPCの端末管理をロックします。
            //        lockTermWithDbLink(conn, param, userId);
            //    // 自OPC = 西OPCの場合
            //    } else {
            //        // 対向OPCの端末管理をロックします。
            //        lockTermWithDbLink(conn, param, userId);
            //        // 自OPCの端末管理をロックします。
            //        lockTermWithoutDbLink(conn, param);
            //    }
            //// 自OPCの端末管理のみをロックする。
            //} else {
            //    // 自OPCの端末管理をロックします。
            //    lockTermWithoutDbLink(conn, param);
            //    }
            // III-V1-5-1 削除終了
            AbstractCsMessage reqMessage = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            String userId = reqMessage.getPersonalUserId();
            // 全国の場合
            if (opcSbtCd == OpsSbtCdConstants.OTHERS) {
                // 東スキーマの端末管理をロックします。
                lockTermWithoutDbLink(conn, param);
                // 西スキーマの端末管理をロックします。
                lockTermWithDbLink(conn, param, userId);
            // 東または西スキーマの端末管理のみをロックする。
            } else {
                // 東または西スキーマの端末管理をロックします。
                lockTermWithoutDbLink(conn, param);
            }
        } finally {
            if (MHH.isDebug()) {
                MHH.debug("★" + getFunctionName() + " 終了");
            }
        }
    }

    /**
     * <p>[概 要] 自OPCの端末管理ロック処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データベースコネクション
     * @param param ロックデータ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void lockTermWithoutDbLink(DBConnection conn, LockTermBO param)
        throws BusinessComponentException, EscapeBusinessComponentException {
        ISelectDataAccessObject lockTerm = new LockTermNoWaitDAO(null);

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
     * @param conn データベースコネクション
     * @param param ロックデータ
     * @param userId ユーザＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void lockTermWithDbLink(DBConnection conn, LockTermBO param, String userId)
        throws BusinessComponentException, EscapeBusinessComponentException {
        ISelectDataAccessObject lockTerm = new LockTermNoWaitDAO(null);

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
 * $Log: LockTermNoWaitBC.java,v $
 * Revision 1.12  2017/06/26 00:13:46  t.tagashira
 * 製造レビュー＿コメント票（様式）V4 - 端末接続処理関連（サーバ側）.xls No63の対応
 *
 */