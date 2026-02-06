package jp.co.ntt_f.ops.publishing.common.services.station;

import java.util.HashSet;
import java.util.Set;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 配信サーバ端末要求処理同時実行数制限機能です。</p>
 * <p>[詳 細] 端末からの要求(ヘルスチェック応答除外)における
 *            配信サーバ処理状態(動作スレッド)を管理します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7, WebLogic 10.3.5</p>
 * <p>[履 歴] 2012/03/06 II-V1-5-2 新規</p>
 * <p>Copyright(c) 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2012/02/10 林 範そく 初版
 */
public final class TermRequestLimitManager {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TermRequestLimitManager.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(TermRequestLimitManager.class);

    /**
     * 実行機能名です。
     */
    private static final String TERM_REQUEST_LIMIT =
                                    PublishingFunctionNameConstants.TERM_REQUEST_LIMIT;

    /**
     * 配信サーバの同時処理可能数の超過により、
     * 要求が受け付けられなかった場合のダイアログメッセージIDです。
     */
    public static final String FAILED_DIALOG_MESSAGE_ID = "CB00004";

    /**
     * 配信サーバの同時処理可能数の超過により、
     * 要求が受け付けられなかった場合の情報ログメッセージIDです。
     */
    public static final String FAILED_INFO_MESSAGE_ID = "LB00001";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static TermRequestLimitManager instance = new TermRequestLimitManager();

    /**
     * 処理中スレッド管理セットです。
     */
    private Set threadNameSet = new HashSet();


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private TermRequestLimitManager() {
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static TermRequestLimitManager getInstance() {
        return instance;
    }

    /**
     * <p>[概 要] 開始要求受付処理です。</p>
     * <p>[詳 細] 処理中のスレッド数と配信サーバ処理同時実行数を比較し、
     *            実行可否を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param threadName スレッド名称
     * @param functionId 機能ID
     * @return 実行可能であれば true、実行不可であれば false
     */
    public synchronized boolean entryRequest(String threadName, String functionId) {

        boolean entryFlg = true;

        if (MHH.isDebug()) {
	        MHH.debug("開始要求前のスレッドマップ");
	        MHH.debug("スレッド名："+threadName  + "     機能ID : " + functionId + "    スレッド数：" + threadNameSet.size());
        }
        if (threadNameSet.contains(threadName)) {

            if (MHH.isDebug()) {
                MHH.debug(TERM_REQUEST_LIMIT + " 機能ID : " + functionId + " 登録済み");
            }

            // すでに登録されているスレッド名の場合は実行可能状態と呼出し元機能に返します。
            return entryFlg;
        }

        // 実行可否を判定します。
        int entryThreadSize = threadNameSet.size();
        String limitNumForLog =
                            AdhocConfigMap.get(AdhocConfigMapKeys.TERM_REQUEST_LIMIT_NUM);

        int termRequestLimitNum = 0;


        try {
            termRequestLimitNum = Integer.parseInt(limitNumForLog);
        } catch (NumberFormatException e) {
            e.initCause(new Throwable("スレッド制限数の設定に誤りがあります。[TERM_REQUEST_LIMIT_NUM="+limitNumForLog+"]"));
            MHH.error(e);
            throw e;
        }

        if (entryThreadSize >= termRequestLimitNum) {

            if (MHH.isDebug()) {
                MHH.debug(TERM_REQUEST_LIMIT + " 機能ID : " + functionId + " 実行不可" + "    スレッド数：" + threadNameSet.size());
            }

            // 実行不可状態と呼出し元機能に返します。
            entryFlg = false;

            // 情報ログとして出力します。
            InformationLogHelper infoLogHelper = new InformationLogHelper();
            infoLogHelper.setExecutorName(TERM_REQUEST_LIMIT);
            infoLogHelper.setMessageId(FAILED_INFO_MESSAGE_ID);
            infoLogHelper.setMessageValues(
                                        new Object[]{
                                                    threadName,
                                                    functionId,
                                                    limitNumForLog});
            infoLogHelper.writeLog();

            return entryFlg;
        } else {
            // 処理中スレッドとして扱います。
            threadNameSet.add(threadName);

            if (MHH.isDebug()) {
                MHH.debug(TERM_REQUEST_LIMIT + " 機能ID : " + functionId
                            + " スレッド名 ： " + threadName + " 登録");
                MHH.debug(TERM_REQUEST_LIMIT + " 機能ID : " + functionId + " 実行可能");
            }

            MHH.debug("開始要求後のスレッドマップ");
            MHH.debug("スレッド名："+threadName  + "     機能ID : " + functionId + "    スレッド数：" + threadNameSet.size());

            // 実行可能状態と呼出し元機能に返します。
            return entryFlg;
        }
    }

    /**
     * <p>[概 要] 完了要求受付処理です。</p>
     * <p>[詳 細] 処理中スレッド管理セットからスレッド名を削除します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param threadName スレッド名称
     * @param functionId 機能ID
     */
    public synchronized void removeRequest(String threadName, String functionId) {

        MHH.debug("完了要求前のスレッドマップ");
        MHH.debug("スレッド名："+threadName  + "     機能ID : " + functionId + "    スレッド数：" + threadNameSet.size());

        threadNameSet.remove(threadName);

        MHH.debug("完了要求後のスレッドマップ");
        MHH.debug("スレッド名："+threadName  + "     機能ID : " + functionId + "    スレッド数：" + threadNameSet.size());

        if (MHH.isDebug()) {
            MHH.debug(TERM_REQUEST_LIMIT + " 機能ID : " + functionId + " 削除");
        }
    }
}

/*
 * $Log: TermRequestLimitManager.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
