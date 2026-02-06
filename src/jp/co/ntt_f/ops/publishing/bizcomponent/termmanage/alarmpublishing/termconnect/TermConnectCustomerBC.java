package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termconnect;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.publishingconnect.PublishingConnectReqBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.publishingconnect.PublishingConnectReplyBO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.LockTermBO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.common.constants.InitLoadKbnCdConstants;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingConstants;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;

/**
 * <p>[概 要] お客様端末接続処理のコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2011/08/30 故障管理ID:0000909 対応。
 *           2017/06/30 III-V1-5-1 変更
 *           2017/11/02 CWIII-0322SI 対応</p>
 * <p>Copyright(c) 2011,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.7 $</p>
 * @author 戸谷 孝太郎
 * @author 2011/08/30 渋谷 克則 故障管理ID:0000909 対応
 * @author 2017/06/30 田頭 翼 III-V1-5-1 変更
 * @author 2017/11/02 田頭 翼 CWIII-0322SI バグ修正
 * @see AbstractTermConnectBC
 */
public final class TermConnectCustomerBC extends AbstractTermConnectBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TermConnectCustomerBC.java,v 1.7 2017/06/30 11:33:24 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "お客様端末接続処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TermConnectCustomerBC.class);

    /**
     * コネクションです。
     */
    private DBConnection conn;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public TermConnectCustomerBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] お客様端末接続処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        try {
            // コネクションの取得
            conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 電文を解析
            PublishingConnectReqBO reqMessage
                    = (PublishingConnectReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);


            // 東西の端末情報を取得
            SelectTermEastWestBC selTermEastWest = new SelectTermEastWestBC(context);
            selTermEastWest.action();

            HashMap termInfoEastWest = null;
            termInfoEastWest = (HashMap)context.get(SelectTermEastWestBC.EASTWEST_TERM_INFO);

            TerminalBO termInfoNormal = null;
            TerminalBO termInfoReverse = null;

            termInfoNormal = (TerminalBO)termInfoEastWest.get(SelectTermEastWestBC.NORMAL_OPC);
            termInfoReverse = (TerminalBO)termInfoEastWest.get(SelectTermEastWestBC.REVERSE_OPC);


            // 端末が未登録の場合
            if (termInfoNormal == null && termInfoReverse == null) {
                if (MHH.isDebug()) {
                    MHH.debug("接続OPCに端末が登録されていない為、処理を終了します。");
                }
                createResMessage(reqMessage, "CB22001");
                throw new EscapeBusinessComponentException();
            }


            // 最新情報をチェック ※激甚運用中は接続OPCの情報を選択
            TerminalBO latestTermInfo;

            // 接続OPCに端末が登録されていない場合
            if (termInfoNormal == null) {
                // 逆側OPCの情報で、非接続OPCを検索先に指定
                latestTermInfo = termInfoReverse;
                latestTermInfo.setReverseOpcAccessFlg(true);

                dblinkFlg = new Boolean(true);

            // 逆側OPCに端末が登録されていない場合
            // 激甚運用中の場合
            } else if (termInfoReverse == null) {
                // 接続OPCの情報で、接続OPCを検索先に指定
                latestTermInfo = termInfoNormal;
                latestTermInfo.setReverseOpcAccessFlg(false);

            // 接続OPCの情報が逆側OPCの情報と同じ、もしくは新しい情報の場合
            } else if (termInfoNormal.getRecTimestamp().compareTo(termInfoReverse.getRecTimestamp()) >= 0) {
                // 接続OPCの情報で、接続OPCを検索先に指定
                latestTermInfo = termInfoNormal;
                latestTermInfo.setReverseOpcAccessFlg(false);

            // 逆側OPCの情報が接続OPCの情報より新しい情報の場合
            } else {
                // 逆側OPCの情報で、非接続OPCを検索先に指定
                latestTermInfo = termInfoReverse;
                latestTermInfo.setReverseOpcAccessFlg(true);

                dblinkFlg = new Boolean(true);
            }


            // お客様用監視区域設定を検索
            int count = 0;
            SelectOkKanAreaDAO selOkKanArea
                    = new SelectOkKanAreaDAO(FUNCTION_NAME, reqMessage.getPersonalUserId());
            count = ((Integer)(((ArrayList)selOkKanArea.select(conn, latestTermInfo)).get(0))).intValue();

            // 監視設定が無い場合
            if (count == 0) {
                if (MHH.isDebug()) {
                    MHH.debug("監視設定が無い為、処理を終了します。");
                }
                createResMessage(reqMessage, "CB22002");
                throw new EscapeBusinessComponentException();
            }


            // 端末管理への登録、更新情報を設定
            latestTermInfo = editTermInfo(reqMessage, latestTermInfo);

            //接続OPCに端末が登録されている場合
            if (termInfoNormal != null) {
                // 端末管理を更新
                latestTermInfo.setReverseOpcAccessFlg(false);
                UpdateTermDAO updTerm = new UpdateTermDAO(FUNCTION_NAME, reqMessage.getPersonalUserId());
                updTerm.update(conn, latestTermInfo);
            }


            InsertTermDAO insTerm = new InsertTermDAO(FUNCTION_NAME, latestTermInfo.getRecUpdateId());

            //接続OPCに端末が登録されていない場合
            if (termInfoNormal == null) {
                // 接続OPCに端末登録
                latestTermInfo.setReverseOpcAccessFlg(false);
                insTerm.insert(conn, latestTermInfo);
            }

            //逆側OPCに端末が登録されていない場合
            if (termInfoReverse == null) {
                //激甚運用中で無い場合かつ、対向センタＤＢロック取得正常の場合
                //故障管理ID:0000909 修正開始
                boolean reverseDbErrorFlg = ((LockTermBO)context.get(LockTermBO.LOCK_INFO)).getDbLinkErrorFlg();
                //if (!PublishingUtil.isSvreOpretion()) {
                if (!PublishingUtil.isSvreOpretion() && !reverseDbErrorFlg) {
                //故障管理ID:0000909 修正終了
                    dblinkFlg = new Boolean(true);

                    // 逆側OPCに端末登録
                    latestTermInfo.setReverseOpcAccessFlg(true);
                    insTerm.insert(conn, latestTermInfo);
                }
            }

            // III-V1-5-1 追加開始
            // 共通端末接続処理で逆側を更新するためのフラグをtueに設定
            context.put(REVERSE_ACCESS_FLG, new Boolean(true));
            //逆側に端末が登録されている場合
            if (termInfoReverse != null) {
                // 端末管理を更新
                latestTermInfo.setReverseOpcAccessFlg(true);
                UpdateTermDAO updTerm = new UpdateTermDAO(FUNCTION_NAME, reqMessage.getPersonalUserId());
                updTerm.update(conn, latestTermInfo);
            }
            // III-V1-5-1 追加終了

            // CWIII-0322SI 追加開始
            // 要求電文に端末管理IDを設定
            reqMessage.setTermId(latestTermInfo.getTermId());

            // ユーザに基本監視区域を再登録(逆OPC)
            reqMessage.setReverseOpcAccessFlg(true);
            PublishingUtil.remakeUser(reqMessage, conn);
            // CWIII-0322SI 追加終了
            
            if (MHH.isDebug()) {
                MHH.debug("End " + this.getClass().getName());
            }

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
    }

    /**
     * <p>[概 要] 応答電文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @param messageId 画面表示メッセージID
     */
    private void createResMessage(AbstractCsMessage reqMessage, String messageId) {

        PublishingConnectReplyBO errorResMessage
                = new PublishingConnectReplyBO(reqMessage);
        errorResMessage.setDialogMessageId(messageId);
        errorResMessage.setDialogMessage(
                MessageHandlerUtil.getMessage(messageId));
        errorResMessage.setProcessResult(ProcessResultConstants.ERROR);

        getBusinessComponentContext().put(ICsMessage.RESPONSE_MESSAGE_KEY, errorResMessage);
    }

    /**
     * <p>[概 要] 端末管理への登録、更新情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @param termInfo 端末情報
     * @return termInfo 端末情報
     */
    private TerminalBO editTermInfo(PublishingConnectReqBO reqMessage, TerminalBO termInfo) {

        termInfo.setYobiTermSwId(PublishingConstants.DB_INT_NULL);
        termInfo.setInitLoadKbnCd(InitLoadKbnCdConstants.ALL);
        termInfo.setTermPosCd(TermPosCdConstants.INDIVIDUAL);
        termInfo.setUserId(reqMessage.getUserId());
        termInfo.setRecUpdateId(reqMessage.getPersonalUserId());

        return termInfo;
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
 * $Log: TermConnectCustomerBC.java,v $
 * Revision 1.7  2017/06/30 11:33:24  t.tagashira
 * UT故障一覧005の対応
 *
 */
