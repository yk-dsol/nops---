package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setuptermcompose;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import jp.co.nttcom.parts.io.MessageHandlingHelper;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setuptermcompose.SetupTermComposeBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;

/**
 * <p>[概 要] 操作履歴登録パラメータ作成ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0155MA 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/09/13 重井 真 初版
 */
public final class SetupTermComposeEventMakeBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupTermComposeEventMakeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このコンポーネントで作成した操作履歴登録パラメータを
     * コンテキストから取得するためのキーです。
     */
    public static final String EVENT_HISTORY_KEY = "SetupTermComposeEventMakeBC.EventHistory";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_TERM_COMPOSE_EVENT_MAKE_BC";

    /**
     * 端末グループが追加されたことを示すテキストです。
     */
    private static final String TEXT_ADD_TERM_GROUP = "端末グループ追加";

    /**
     * 端末グループに端末が追加されたことを示すイベントコンテンツ内容です。
     */
    private static final String TEXT_ADD_TERM = "端末追加";

    /**
     * 端末グループから端末が解除されたことを示すイベントコンテンツ内容です。
     */
    private static final String TEXT_REMOVE_TERM = "端末解除";

    /**
     * ある端末の警報区分 CD が変更されたことを示すイベントコンテンツ内容です。
     */
    private static final String TEXT_UPDATE_ALARM_DIV = "警報区分変更";

    /**
     * イベントコンテンツ内容の区切り文字です。
     */
    private static final char CONTENTS_SEPARATOR = '，';

    /**
     * デバッグ用の Logger です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupTermComposeEventMakeBC.class);

    /**
     * デバッグログが出力可能かどうかを示します。
     */
    private final boolean isDebug = MHH.isDebug();

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupTermComposeEventMakeBC(BusinessComponentContext context) {
        super(context);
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

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] ピンポイント設定テーブルから現時点での登録内容を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        // コンテキストから端末構成設定画面から送信された要求電文を取得する
        SetupTermComposeBO bo
            = (SetupTermComposeBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // コンテキストから前回登録分の監視警報区分情報を取得する
        List beforeDetails
            = (List)context.get(SetupTermComposeSnapGetBC.SNAPSHOT_KEY);

        EventHistoryManageBO eventHistory = null;

        if (beforeDetails.size() == 0) {
            // 前回登録分の監視警報区分情報が存在しない場合は
            // 端末グループ追加とみなす
            eventHistory = createEventHistory(bo, TEXT_ADD_TERM_GROUP);
        } else {
            // 前回登録分の監視警報区分情報が存在する場合は
            // 前回登録分と今回登録分の差分から操作履歴登録
            // パラメータを作成する
            eventHistory = mergeMonitorPattern(bo, beforeDetails);
        }

        // コンテキストに作成した操作履歴登録パラメータを設定する
        context.put(EVENT_HISTORY_KEY, eventHistory);

    }

    /**
     * <p>[概 要] 画面操作の内容から操作履歴登録パラメータを作成します。</p>
     * <p>[詳 細] 前回登録分、および今回登録分の監視警報区分情報から
     *            画面操作の内容を判別し、その結果をもとに操作履歴登録
     *            パラメータを作成します。</p>
     * <p>[備 考] 監視警報区分情報が変更されなかったと判別した場合は
     *            null を返します。</p>
     * @param bo 端末構成画面から送信された要求電文
     * @param beforeDetails 前回登録分の監視警報区分情報を格納したリスト
     * @return 操作履歴登録パラメータ
     */
    private EventHistoryManageBO mergeMonitorPattern(
        SetupTermComposeBO bo,
        List beforeDetails
    ) {

        // 今回登録分の監視警報区分情報を取得する
        List afterDetails = new ArrayList(bo.getTermTableDetail());

        // 今回登録分の監視警報区分情報を端末管理 ID の昇順でソートする
        sortAfterDetails(afterDetails);

        SetupTermComposeBO beforeDetail = null;
        SetupTermComposeBO afterDetail = null;
        String beforeTermManageId = null;
        String afterTermManageId = null;
        int beforeSize = beforeDetails.size();
        int afterSize = afterDetails.size();
        int beforeIndex = 0;
        int afterIndex = 0;

        // 前回登録分の監視警報区分情報を１件先読みする(突合せの準備)
        if (beforeSize > 0) {
            beforeDetail = (SetupTermComposeBO)beforeDetails.get(beforeIndex);
            beforeTermManageId = beforeDetail.getTermManageId();
        }

        // 今回登録分の監視警報区分情報を１件先読みする(突合せの準備)
        if (afterSize > 0) {
            afterDetail = (SetupTermComposeBO)afterDetails.get(afterIndex);
            afterTermManageId = afterDetail.getTermManageId();
        }

        boolean wasTermAdded = false;
        boolean wasTermRemoved = false;
        boolean wasAlarmDivUpdated = false;

        // 端末管理 ID をキー(HIGH-VALUE は null)として、前回登録分と
        // 今回登録分の監視警報区分情報で突合せ処理を実行する。
        // 操作履歴登録パラメータは、この突合せによって判明した画面操作を
        // 集約した結果をもとに作成する
        while ((beforeTermManageId != null) || (afterTermManageId != null)) {
            int result = 0;

            if (beforeTermManageId == null) {
                result = 1;
            } else if (afterTermManageId == null) {
                result = -1;
            } else {
                result = beforeTermManageId.compareTo(afterTermManageId);
            }

            boolean iterateBeforeDetails = false;
            boolean iterateAfterDetails = false;

            if (result < 0) {
                // 監視警報区分情報が前回登録分にのみ存在する場合は
                // 端末解除されたとみなす
                wasTermRemoved = true;
                iterateBeforeDetails = true;
            } else if (result > 0) {
                // 監視警報区分情報が今回登録分にのみ存在する場合は
                // 端末追加されたとみなす
                wasTermAdded = true;
                iterateAfterDetails = true;
            } else {
                // 監視警報区分情報が前回登録分にも今回登録分にも存在する場合は
                // 警報区分 CD が変更されたかどうかを確認する
                if ((beforeDetail.getAlarmKindCdTrbl() != afterDetail.getAlarmKindCdTrbl())
                    || (beforeDetail.getAlarmKindCdPowerfail() != afterDetail.getAlarmKindCdPowerfail())
                    || (beforeDetail.getAlarmKindCdCommTrbl() != afterDetail.getAlarmKindCdCommTrbl())) {
                    wasAlarmDivUpdated = true;
                }
                iterateBeforeDetails = true;
                iterateAfterDetails = true;
            }

            if (iterateBeforeDetails) {
                beforeIndex++;

                if (beforeIndex < beforeSize) {
                    beforeDetail = (SetupTermComposeBO)beforeDetails.get(beforeIndex);
                    beforeTermManageId = beforeDetail.getTermManageId();
                } else {
                    beforeDetail = null;
                    beforeTermManageId = null;
                }
            }

            if (iterateAfterDetails) {
                afterIndex++;

                if (afterIndex < afterSize) {
                    afterDetail = (SetupTermComposeBO)afterDetails.get(afterIndex);
                    afterTermManageId = afterDetail.getTermManageId();
                } else {
                    afterDetail = null;
                    afterTermManageId = null;
                }
            }
        }

        if (isDebug) {
            MHH.debug("端末追加あり        ：" + wasTermAdded);
            MHH.debug("端末解除あり        ：" + wasTermRemoved);
            MHH.debug("監視警報区分変更あり：" + wasAlarmDivUpdated);
        }

        EventHistoryManageBO eventHistory = null;

        // 画面操作の内容をもとに操作履歴登録パラメータを作成する
        if (wasTermAdded || wasTermRemoved || wasAlarmDivUpdated) {
            List list = new ArrayList();
            StringBuffer sb = null;

            if (wasTermAdded) {
                list.add(TEXT_ADD_TERM);
            }

            if (wasTermRemoved) {
                list.add(TEXT_REMOVE_TERM);
            }

            if (wasAlarmDivUpdated) {
                sb = new StringBuffer();
                sb.append(TEXT_UPDATE_ALARM_DIV);
                sb.append(CONTENTS_SEPARATOR);
                sb.append(bo.getMonitorPatternCd());
                sb.append(CONTENTS_SEPARATOR);
                sb.append(bo.getMonitorPatternName());
                list.add(sb.toString());
            }

            sb = new StringBuffer();
            sb.append(list.get(0));

            int size = list.size();

            for (int i = 1; i < size; i++) {
                sb.append(CONTENTS_SEPARATOR);
                sb.append(list.get(i));
            }

            eventHistory = createEventHistory(bo, sb.toString());
        }

        return eventHistory;

    }

    /**
     * <p>[概 要] 今回登録分の監視警報区分情報を端末管理 ID の昇順でソートします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ソートについては java.util.Collections.sort メソッドによって行います。
     *            このため、引数に指定したリストの要素順が直接変更されます。</p>
     * @param afterDetails 今回登録分の監視警報区分情報が格納されたリスト
     */
    private void sortAfterDetails(List afterDetails) {

        if (afterDetails.size() > 1) {
            // 端末管理 ID の自然順序付けを行うコンパレータを生成する
            Comparator c = new Comparator() {
                public int compare(Object o1, Object o2) {
                    SetupTermComposeBO bo1 = (SetupTermComposeBO)o1;
                    SetupTermComposeBO bo2 = (SetupTermComposeBO)o2;
                    return bo1.getTermManageId().compareTo(bo2.getTermManageId());
                }
            };

            Collections.sort(afterDetails, c);
        }

    }

    /**
     * <p>[概 要] 操作履歴登録パラメータを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 新設中設備監視設定画面から送信された要求電文
     * @param operationText 画面操作内容を示すテキスト
     * @return 作成した操作履歴登録パラメータ
     */
    private EventHistoryManageBO createEventHistory(
        SetupTermComposeBO bo,
        String operationText
    ) {

        String[] eventContentsValues
            = new String[] {operationText, bo.getTermGroupName()};

        EventHistoryManageBO eventHistory = new EventHistoryManageBO(bo);
        eventHistory.setItemNumId(EventHistoryManageBO.ITEMNUMID_INSERT);
        eventHistory.setMessageId(bo.getMessageId());
        eventHistory.setEventContentsValues(eventContentsValues);

        return eventHistory;

    }

}

/*
 * $Log: SetupTermComposeEventMakeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
