package jp.co.ntt_f.ops.common.util.db;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageListBO;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageListBT;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] イベント履歴管理起動用ユーティリティクラスです。</p>
 * <p>[詳 細] 業務処理を実施します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 内海 淳
 */

public final class EventHistoryUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistoryUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "イベント履歴管理機能";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(EventHistoryUtil.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private EventHistoryUtil() {
    }

    /**
     * <p>[概 要] イベント履歴登録処理起動。</p>
     * <p>[詳 細] イベント履歴登録処理を起動する。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 操作履歴登録パラメータクラス
     */
    public static final void addEventHistory(EventHistoryManageBO bo) {

        // 操作履歴登録パラメータクラスのリストを生成します。
        List list = new ArrayList();
        list.add(bo);

        // Listを引数にするメソッドaddEventHistoryを呼び出します。
        addEventHistory(list);
    }

    /**
     * <p>[概 要] イベント履歴登録処理起動。</p>
     * <p>[詳 細] イベント履歴登録処理を起動する。</p>
     * <p>[備 考] 特にありません。</p>
     * @param list 操作履歴登録パラメータクラスのリスト
     */
    public static final void addEventHistory(List list) {

        // リストが設定されていない場合は処理を行いません。
        if (list == null || list.size() <= 0) {
            if (MHH.isDebug()) {
                MHH.debug("操作履歴登録パラメータクラスのリストがありません。");
            }
            return;
        } else {
            if (MHH.isDebug()) {
                MHH.debug("操作履歴登録件数 = " + list.size());
            }
        }

        // 先頭の操作履歴登録パラメータクラスを取得します。
        EventHistoryManageBO bo = (EventHistoryManageBO)list.get(0);
        // 操作履歴登録パラメータリストクラスを生成します。
        EventHistoryManageListBO listBo = new EventHistoryManageListBO(bo);
        listBo.setEventHistoryManageBoList(list);

        // 操作履歴登録パラメータリストクラスを設定します。
        BusinessComponentContext context = new BusinessComponentContext();
        context.put(EventHistoryManageBO.EVENT_HISTORY_MANAGE_KEY, listBo);

        try {
            // ビジネストランザクションの実行
            EventHistoryManageListBT bt = new EventHistoryManageListBT(context);
            bt.action();
        } catch (EscapeBusinessComponentException e) {
            // 何もしない
        } catch (BusinessComponentException e) {
            // エラーログ
            FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(
                                FUNCTION_NAME, listBo.getUserId(), e);
            logHelper.writeLog();
        }
    }
}

/*
 * $Log: EventHistoryUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
