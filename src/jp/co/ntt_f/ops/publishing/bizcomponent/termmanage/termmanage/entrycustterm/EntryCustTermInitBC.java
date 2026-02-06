package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.entrycustterm;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.entrycustterm.EntryCustTermBO;

/**
 * <p>[概 要] お客様端末登録初期表示情報取得ビジネスコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 服部 真一
 */
public final class EntryCustTermInitBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EntryCustTermInitBC.java,v 1.4 2017/06/26 09:27:20 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ENTRY_CUST_TERM_INIT_BC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EntryCustTermInitBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     */
    public EntryCustTermInitBC(BusinessComponentContext newContext) {
        super(newContext);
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
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            // 電文返信用BOの作成
            EntryCustTermBO custBo = new EntryCustTermBO();
            custBo = (EntryCustTermBO)req;
            if (req != null) {
                custBo.setUserId(req.getUserId());
            }
            if (MHH.isDebug()) {
                MHH.debug("ENTRY_CUST_TERM_INIT_BC お客様端末登録情報取得:");
            }

            // 通常運用中の場合、ＤＢリンクフラグを true にする
            if (!PublishingUtil.isSvreOpretion()) {
                dblinkFlg = new Boolean(true);
            }

            // 初期表示情報取得処理
            SelectEntryCustTermInitInfoDAO getCustTermDao =
                new SelectEntryCustTermInitInfoDAO(req.getPersonalUserId());
            custBo.setDetail((List)getCustTermDao.select(conn, custBo));

            // お客様端末登録情報をコンテキストにPUT
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, custBo);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

    }

    /**
     * <p>[概 要] エラー電文を生成する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param custBo     ビジネスオブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @param dialogMessageID ダイアログメッセージＩＤ
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setErrDialogMessage(EntryCustTermBO custBo,
                                        BusinessComponentContext context,
                                        String dialogMessageID)
                                        throws EscapeBusinessComponentException {
        custBo.setDialogMessageId(dialogMessageID);
        custBo.setDialogMessage(MessageHandlerUtil.getMessage(dialogMessageID));
        custBo.setProcessResult(ProcessResultConstants.ERROR);
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, custBo);
        throw new EscapeBusinessComponentException();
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
 * $Log: EntryCustTermInitBC.java,v $
 * Revision 1.4  2017/06/26 09:27:20  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */
