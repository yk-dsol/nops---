package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing;

import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingCommunicationBC;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.message.cs.common.StatChgBO;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 状態変化電文配信機能抽象クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @see AbstractPublishingCommunicationBC
 */
public abstract class AbstractStatChgPublishingBC extends AbstractPublishingCommunicationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractStatChgPublishingBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AbstractStatChgPublishingBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "状態変化電文配信機能抽象クラス";

    /**
     * コネクションです。
     */
    protected DBConnection conn;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    protected AbstractStatChgPublishingBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 状態変化電文配信機能抽象クラスを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始<<<<<<<<");
        }

        // コネクションを取得
        conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 電文を解析
        TerminalBO termInfo = (TerminalBO)context.get(TerminalBO.TERM_INFO);
        AlarmBO alarm = (AlarmBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // 電文単位の情報を検索パラメータに設定
        PublisherParameterBO param
                = setParamAlarmInfo(termInfo, alarm);

        if (MHH.isDebug()) {
            MHH.debug("param(alarm)=" + param.toString());
        }

        // 警報電文の配信有無チェック
        if (!checkAlarm(param)) {
            return;
        }
        if (MHH.isDebug()) {
            MHH.debug("[配信][電文配信有無チェック]  " + param.getTermId());
        }

        // 状態変化情報リストを取得
        List detailList = alarm.getDetailList();

        List publishDetailList = new ArrayList();
        StatChgBO resultDetail = null;

        // 警報単位の警報配信処理
        int detailCount = detailList.size();
        for (int i = 0; i < detailCount; i++) {
            if (MHH.isDebug()) {
                MHH.debug("処理対象警報情報（" + i + ")[" + termInfo.getTermId() + "] = "
                        + ((StatChgBO)detailList.get(i)).toString());
            }
            try {
                resultDetail = editDetail(param, (StatChgBO)detailList.get(i));
                if (resultDetail != null) {
                    publishDetailList.add(resultDetail);
                }

            } catch (BusinessComponentException bcEx) {
                writeFatalErrorLog(bcEx);
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("配信状態変化情報数[" + termInfo.getTermId() + "] = " + publishDetailList.size());
        }

        // 警報を配信
        if (publishDetailList.size() > 0) {
            alarm.setMessageId(AlarmBO.MESSAGE_ID);
            alarm.setDetailList(publishDetailList);
            if (MHH.isDebug()) {
                MHH.debug("状態変化電文[" + termInfo.getTermId() + "] = " + alarm.toString());
            }
            sendSpecificTerminal(termInfo.getTermId(), alarm);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了>>>>>>>>");
        }
    }

    /**
     * <p>[概 要] 状態変化電文を配信サーバ用検索パラメータに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param termInfo 端末情報
     * @param alarm 警報電文
     * @return 配信サーバ用検索パラメータ
     */
    private PublisherParameterBO setParamAlarmInfo(TerminalBO termInfo, AlarmBO alarm) {

        PublisherParameterBO param = new PublisherParameterBO();

        param.setMessageKind(alarm.getMessageKind());

        param.setSitenCd(alarm.getSitenCd());
        param.setEigyoCd(alarm.getEigyoCd());
        param.setScCd(alarm.getScCd());
        param.setBillId(alarm.getBillId());

        param.setTermId(termInfo.getTermId());
        param.setTermSbt(termInfo.getTermSbt());
        param.setKtermSbt(termInfo.getKtermSbt());
        param.setKansiFlg(termInfo.getKansiFlg());

        return param;
    }

    /**
     * <p>[概 要] 警報情報を配信サーバ用検索パラメータに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ
     * @param detail 警報情報
     * @return 配信サーバ用検索パラメータ
     */
    protected abstract PublisherParameterBO setParamDetailInfo(
            PublisherParameterBO param, StatChgBO detail);

    /**
     * <p>[概 要] 警報電文の配信有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ格納クラス
     * @return 配信有無フラグ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected abstract boolean checkAlarm(PublisherParameterBO param)
            throws BusinessComponentException;

    /**
     * <p>[概 要] 警報単位の警報配信処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ
     * @param detail 警報情報
     * @return 警報情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private StatChgBO editDetail(PublisherParameterBO param, StatChgBO detail)
            throws BusinessComponentException {

        // 警報単位の警報情報を検索パラメータに設定
        param = setParamDetailInfo(param, detail);

        // 警報の配信有無チェック
        if (!checkDetail(param, detail)) {
            return null;
        }

        if (MHH.isDebug()) {
            MHH.debug("[配信][詳細配信有無チェック]  " + param.getTermId());
        }

        return detail;
    }

    /**
     * <p>[概 要] 警報電文の配信有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ格納クラス
     * @param detail 警報情報
     * @return 配信有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected abstract boolean checkDetail(PublisherParameterBO param, StatChgBO detail)
            throws BusinessComponentException;

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId エラーメッセージID
     * @param e 例外
     * @param strList 置換文字列
     */
    protected void writeErrorLog(String messageId, String[] strList, Throwable e) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setException(e);
        logHelper.setExecutorName(getFunctionName());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(strList);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 予期できないシステム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 例外
     */
    protected void writeFatalErrorLog(Exception e) {

        FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(
                getFunctionName(),
                null,
                new BusinessComponentException(e.getMessage(), e)
                );

        logHelper.writeLog();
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
 * $Log: AbstractStatChgPublishingBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */