package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.sparetermchangerequest;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.YobiTermSwCdConstants;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingCommunicationBC;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.messagenotice.MessageNoticeRequestBC;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.ServerBO;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;
import jp.co.ntt_f.ops.message.eis.node.SpareTermChangeRequestMessageBO;
import jp.co.ntt_f.ops.message.eis.node.items.TroubleTermIpAddress;
import jp.co.ntt_f.ops.message.eis.node.items.TroubleTermNm;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo.RemakeKtermKoAreaBC;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.eis.items.node.TermId;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisUserId;
import jp.co.ntt_f.ops.base.message.eis.items.node.UserName;
import jp.co.ntt_f.ops.base.message.eis.items.node.CompanyNm;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.BusyoNm;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.message.eis.items.node.UserKbnCd;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.messagenotice.MessageNoticeBO;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionIdConstants;

/**
 * <p>[概 要] 予備端末切替要求機能のコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/01 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 戸谷 孝太郎
 * @author 2017/06/01 陳 ろ III-V1-5-1 変更。
 * @see AbstractPublishingCommunicationBC
 */
public final class SpareTermChangeRequestBC extends AbstractPublishingCommunicationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SpareTermChangeRequestBC.java,v 1.4 2017/07/10 03:49:12 t.tagashira Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SpareTermChangeRequestBC.class);

    /**
     * 実行機能IDです。
     */
    private static final String FUNCTION_ID = PublishingFunctionIdConstants.SPARE_CHANGE_REQUEST;

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = PublishingFunctionNameConstants.SPARE_CHANGE_REQUEST;

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "SpareTermChangeRequestBC";

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD =
        DBUtil.createUpdHintComment(PGNAME);

    /**
     * コネクションです。
     */
    private DBConnection conn;

    /**
     * 予備端末が正常な状態です。
     */
    private static final int SPARE_NORMAL = 1;

    /**
     * 予備端末が異常な状態です。
     */
    private static final int SPARE_TROUBLE = 2;

    /**
     * 予備端末が未登録の状態です。
     */
    private static final int SPARE_NO_ENTRY = 9;

    // III-V1-5-1 追加開始
    /**
     * 東西OPC識別コードです。
     */
    private Integer opcSbtCd;
    // III-V1-5-1 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public SpareTermChangeRequestBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 予備端末切替要求機能を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        // コネクションの取得
        conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 予備端末切替を行う端末の情報を取得
        SpareTermChangeRequestBO changeTermInfo
                = (SpareTermChangeRequestBO)context.get(SpareTermChangeRequestBO.SPARE_TERM_CHANGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("changeTermInfo:" + changeTermInfo.toString());
        }

        // 要求電文を取得
        Object obj = context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        AbstractCsMessage reqMessage = null;

        if (obj != null) {
            reqMessage = (AbstractCsMessage)obj;
            changeTermInfo.setRecUpdateId(reqMessage.getPersonalUserId());

        } else {
            changeTermInfo.setRecUpdateId(FUNCTION_ID);
        }

        // 予備端末情報を検索
        ArrayList resultAl = null;
        TerminalBO spareTermInfo = null;
        SelectSpareTermDAO selSpareTerm = new SelectSpareTermDAO(FUNCTION_NAME, changeTermInfo.getRecUpdateId());

        try {
            resultAl = (ArrayList)selSpareTerm.select(conn, null);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (resultAl.size() > 0) {
            spareTermInfo = (TerminalBO)resultAl.get(0);
            if (MHH.isDebug()) {
                MHH.debug("spareTermInfo=" + spareTermInfo.toString());
            }
        }

        if (spareTermInfo != null) {
            SelectSpareTermPublishingDAO selSpareTermPublishing
                = new SelectSpareTermPublishingDAO(changeTermInfo.getRecUpdateId());

            try {
                resultAl = (ArrayList)selSpareTermPublishing.select(conn, spareTermInfo);
            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }

            if (resultAl.size() > 0) {
                ServerBO serverInfo = (ServerBO)resultAl.get(0);
                spareTermInfo.setPublishingIpAddress(serverInfo.getIpAdress());
                if (MHH.isDebug()) {
                    MHH.debug("serverInfo=" + serverInfo.toString());
                }
            }
        }

        // 処理パターンを取得
        int pattern = getPattern(spareTermInfo);

        if (MHH.isDebug()) {
            MHH.debug("pattern=" + pattern);
        }

        // III-V1-5-1 追加開始
        opcSbtCd = (Integer)context.get(OPC_SBT_CD_KEY);
        if(opcSbtCd == null) {
            // 端末配信機能格納クラスから東西OPC識別コードを取得
            AlarmPublisherManager publishManager = AlarmPublisherManager.getInstance();
            opcSbtCd = new Integer(publishManager.getOpcSbtCd(spareTermInfo.getTermId()));
        }
        // III-V1-5-1 追加終了

        // 予備端末切替を通知
        noticeMessageRequest(pattern, changeTermInfo);

        // 端末管理を更新
        updateTerm(pattern, changeTermInfo);

        // 予備端末が登録されている場合
        if (pattern != SPARE_NO_ENTRY) {
            // 監視端末用配信情報更新機能
            RemakeKtermKoAreaBC remakeKtermKoarea = new RemakeKtermKoAreaBC(context);
            remakeKtermKoarea.action();
        }

        // 予備端末が正常な状態の場合
        if (pattern == SPARE_NORMAL) {
            // 予備端末切替要求
            sendSpareTermChangeRequest(changeTermInfo, spareTermInfo, reqMessage);
        }
    }

    /**
     * <p>[概 要] 処理パターンを判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param spareTermInfo 予備端末情報
     * @return 処理パターン
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private int getPattern(TerminalBO spareTermInfo)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (spareTermInfo == null) {
            return SPARE_NO_ENTRY;

        } else if (spareTermInfo.getTermPosCd() == TermPosCdConstants.BASIC
                || spareTermInfo.getTermPosCd() == TermPosCdConstants.INDIVIDUAL) {
            return SPARE_NORMAL;

        } else {
            return SPARE_TROUBLE;
        }
    }

    /**
     * <p>[概 要] 予備端末切替を通知します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pattern 処理パターン
     * @param changeTermInfo 予備端末切替を行う端末の情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void noticeMessageRequest(int pattern, SpareTermChangeRequestBO changeTermInfo)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 通知メッセージを設定
        MessageNoticeBO messageInfo = new MessageNoticeBO();

        if (pattern == SPARE_NO_ENTRY) {
            messageInfo.setNoticeMessageId("CB23003");

        } else if (pattern == SPARE_NORMAL) {
            messageInfo.setNoticeMessageId("CB23001");

        } else {
            messageInfo.setNoticeMessageId("CB23002");
        }

        messageInfo.setNoticeMessageValues(new String[]{
                changeTermInfo.getSpareChangeTermNm(),
                changeTermInfo.getSpareChangeIpAddress()
        });

        getBusinessComponentContext().put(MessageNoticeBO.NOTICE_MESSAGE_KEY, messageInfo);

        // III-V1-5-1 追加行
        getBusinessComponentContext().put(OPC_SBT_CD_KEY, opcSbtCd);

        // 配信SVメッセージ通知機能
        MessageNoticeRequestBC messageNoticeReq = new MessageNoticeRequestBC(getBusinessComponentContext());
        messageNoticeReq.action();
    }

    /**
     * <p>[概 要] 端末管理の予備端末切替状況CDを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pattern 処理パターン
     * @param changeTermInfo 予備端末切替を行う端末の情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void updateTerm(int pattern, SpareTermChangeRequestBO changeTermInfo)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 予備端末切替状況CDを設定
        if (pattern == SPARE_NO_ENTRY) {
            changeTermInfo.setYobiTermSwId(YobiTermSwCdConstants.DURING_TROUBLE);

        } else if (pattern == SPARE_NORMAL) {
            changeTermInfo.setYobiTermSwId(YobiTermSwCdConstants.DURING_CHANGE);

        } else {
            changeTermInfo.setYobiTermSwId(YobiTermSwCdConstants.DURING_TROUBLE);
        }

        UpdateTermDAO updTerm = new UpdateTermDAO(FUNCTION_NAME, changeTermInfo.getRecUpdateId());
        try {
            updTerm.update(conn, changeTermInfo);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
    }

    /**
     * <p>[概 要] 予備端末切替要求電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 変更。</p>
     * @param changeTermInfo 予備端末切替を行う端末の情報
     * @param spareTermInfo 予備端末情報
     * @param reqMessage 要求電文
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void sendSpareTermChangeRequest(
            SpareTermChangeRequestBO changeTermInfo,
            TerminalBO spareTermInfo,
            AbstractCsMessage reqMessage)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 予備端末切替要求電文を作成
        SpareTermChangeRequestMessageBO sendMessage = new SpareTermChangeRequestMessageBO();

        // 電文共通ヘッダを設定
        createPublishingEisMessage(sendMessage);

        if (reqMessage != null) {
            sendMessage.setEisUserId(new EisUserId(reqMessage.getUserId()));
            sendMessage.setPersonalUserId(new EisUserId(reqMessage.getPersonalUserId()));
            sendMessage.setPersonalUserName(new UserName(reqMessage.getPersonalUserName()));
            sendMessage.setCompanyNm(new CompanyNm(reqMessage.getCompanyNm()));
            sendMessage.setBusyoNm(new BusyoNm(reqMessage.getBusyoNm()));
            sendMessage.setTermId(new TermId(reqMessage.getTermId()));
            sendMessage.setUserKbnCd(new UserKbnCd(reqMessage.getUserKbnCd()));

        }
        sendMessage.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
        sendMessage.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));
        // III-V1-5-1 追加開始
        // 東西OPC識別CDを取得
        sendMessage.setOpcSbtCd(new OpcSbtCd(opcSbtCd.intValue()));
        // III-V1-5-1 追加終了

        // 業務個別部を設定
        sendMessage.setSpareTermChangeTermId(new TermId(changeTermInfo.getSpareChangeTermId()));
        sendMessage.setSpareTermChangeUserKbnCd(new UserKbnCd(changeTermInfo.getSpareChangeUserKbnCd()));
        sendMessage.setSpareTermId(new TermId(spareTermInfo.getTermId()));
        sendMessage.setSpareTermChangeIpAddress(new TroubleTermIpAddress(changeTermInfo.getSpareChangeIpAddress()));
        sendMessage.setSpareTermChangeTermNm(new TroubleTermNm(changeTermInfo.getSpareChangeTermNm()));

        // 予備端末の接続配信サーバに予備端末切替要求を送信
        try {
            sendSpecificPublishing(spareTermInfo.getPublishingIpAddress(), sendMessage);

        // 電文の送信でエラーが発生しても、異常終了しない
        } catch (EscapeBusinessComponentException escEx) {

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
 * $Log: SpareTermChangeRequestBC.java,v $
 * Revision 1.4  2017/07/10 03:49:12  t.tagashira
 * 製造レビュー＿コメント票（様式）V4 - 端末接続処理関連（サーバ側）.xlsの項番65の反映
 *
 */
