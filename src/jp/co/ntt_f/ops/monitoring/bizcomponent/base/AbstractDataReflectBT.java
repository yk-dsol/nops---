package jp.co.ntt_f.ops.monitoring.bizcomponent.base;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.util.db.AlterSessionCloseDblinkDAO;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;

/**
 * <p>[概 要] DBリンクを使用するトランザクションの抽象クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @see AbstractBusinessTransactionComponent
 */
public abstract class AbstractDataReflectBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractDataReflectBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * DBLINKフラグのキーです。
     */
    public static final String DBLINK_FLG = "DBLINK_FLG";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 親クラスのコンストラクタを実行します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractDataReflectBT() {
        super(new BusinessComponentContext());
        getBusinessComponentContext().put(DBLINK_FLG, new Boolean(false));
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 親クラスのコンストラクタを実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    protected AbstractDataReflectBT(BusinessComponentContext context) {
        super(context);
        context.put(DBLINK_FLG, new Boolean(false));
    }

    /**
     * <p>[概 要] DBLINKのセッションをクローズします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] DBLINKフラグを参照し、実行可否を決定します。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    protected final void closeDblinkCursor(BusinessComponentContext context) {

        Boolean dblinkFlg = (Boolean)context.get(DBLINK_FLG);

        if (dblinkFlg.booleanValue()) {

            DBConnection conn = (DBConnection)context.get(IBusinessComponent.DB_CONNECTION_KEY);
            String functionName = getFunctionName();

            AbstractNodeMessage message =
                (AbstractNodeMessage)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
            String userId = message.getUserId();

            try {
                AlterSessionCloseDblinkDAO.execute(functionName, userId, conn);

            } catch (Exception e) {
                WarningLogHelper logHelper = new WarningLogHelper();
                logHelper.setExecutorName(functionName);
                logHelper.setUserId(userId);
                logHelper.setMessageId("LZ00110");
                logHelper.setException(e);
                logHelper.writeLog();
            }
        }
    }

}

/*
 * $Log: AbstractDataReflectBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */