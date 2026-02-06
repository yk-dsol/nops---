package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.severedestruction;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBT;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;

/**
 * <p>[概 要] 激甚処理機能コンポーネントクラスです。</p>
 * <p>[詳 細] 前状態激甚フラグの値が５でかつ激甚フラグ更新要求の値が５の場合に
 *            このコンポーネントクラスが呼び出されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 後藤 正樹
 * @see AbstractPublishingBT
 */
public final class SevereDestructionReturnReceiptBT extends AbstractPublishingBT {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SevereDestructionReturnReceiptBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = PublishingFunctionNameConstants.SVRE_CHANGE_MANAGER;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SevereDestructionReturnReceiptBT() {
    }

    /**
     * <p>[概 要] 前状態激甚フラグの値が５でかつ激甚フラグ更新要求の値が５の場合</p>
     * <p>        の処理を管理します。</p>
     * <p>[詳 細] 激甚フラグ更新→配信情報取得→端末配信→DBコピーを行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        DBConnection conn = null;
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();

        try {
            //データベース接続を取得
            conn = dscProxy.getPrimaryDBConnection();
            if (conn == null) {
                FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                logHelper.setExecutorName(getFunctionName());
                logHelper.setMessageId("LZ00112");
                logHelper.writeLog();
                throw new BusinessComponentException("LZ00112");
            }

            context.put(DB_CONNECTION_KEY, conn);
            IBusinessComponent component = new SevereDestructionReturnReceiptBC(context);
            component.action();
            conn.commit();

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw new BusinessComponentException(e.getMessage(), e);

        } catch (BusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw e;

        } finally {
            if (conn != null) {
                try {
                    closeDblinkCursor(context);
                    conn.close();
                } catch (SQLException closeEx) {
                    WarningLogHelper logHelper = new WarningLogHelper();
                    logHelper.setExecutorName(getFunctionName());
                    logHelper.setMessageId("LZ00110");
                    logHelper.setException(closeEx);
                    logHelper.writeLog();
                }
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
 * $Log: SevereDestructionReturnReceiptBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */