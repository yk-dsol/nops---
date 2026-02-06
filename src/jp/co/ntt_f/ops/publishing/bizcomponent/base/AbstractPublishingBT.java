
package jp.co.ntt_f.ops.publishing.bizcomponent.base;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.util.db.AlterSessionCloseDblinkDAO;
//CWK2-0023S後 追加行
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;

/**
 * <p>[概 要] コンポーネントの抽象クラスの配信サーバ用ラッパクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/12/01 CWK2-0023S後 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @author 2006/12/01 上間 祐芳 CWK2-0023S後 イベント履歴修正
 * @see AbstractBusinessTransactionComponent
 */
public abstract class AbstractPublishingBT extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractPublishingBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * DBLINKフラグのキーです。
     */
    public static final String DBLINK_FLG = "DBLINK_FLG";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected AbstractPublishingBT() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 親クラスのコンストラクタを実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    protected AbstractPublishingBT(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] DBLINKのセッションをクローズします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] DBLINKフラグを参照し、実行可否を決定します。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    protected final void closeDblinkCursor(BusinessComponentContext context) {

        Boolean dblinkFlg = (Boolean)context.get(DBLINK_FLG);

          // CWK2-0023S後 修正開始
//        if (dblinkFlg.booleanValue()) {
          if (!PublishingUtil.isSvreOpretion() && dblinkFlg.booleanValue()) {
          // CWK2-0023S後 修正終了

            DBConnection conn = (DBConnection)context.get(IBusinessComponent.DB_CONNECTION_KEY);
            String functionName = getFunctionName();

            String userId = null;
            AbstractCsMessage message = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            if (message != null) {
                userId = message.getPersonalUserId();
            }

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
 * $Log: AbstractPublishingBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */