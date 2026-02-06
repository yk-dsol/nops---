package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupnewequipmonitor;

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
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupnewequipmonitor.SetupNewEquipMonitorBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;

/**
 * <p>[概 要] 操作履歴登録パラメータ作成ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0135MA 対応により追加。</p>
 * <p>[履 歴] 2007/01/15 v2_2-20 変更 </p>
 * <p>Copyright(c) 2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/09/07 重井 真 初版
 * @author 2007/01/15 小西仁志 v2_2-20変更
 */
public final class SetupNewEquipMonitorEventMakeBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupNewEquipMonitorEventMakeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このコンポーネントで作成した操作履歴登録パラメータを
     * コンテキストから取得するためのキーです。
     */
    public static final String EVENT_HISTORY_KEY = "SetupNewEquipMonitorEventMakeBC.EventHistories";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_NEW_EQUIP_MONITOR_EVENT_MAKE_BC";

    /**
     * 全表示を示すイベントコンテンツ内容です。
     */
    //v2_2-20削除行
    //private static final String[] CONTENTS_WHOLE_DISPLAY = new String[] {"全表示"};

    /**
     * 個別表示を示すイベントコンテンツ内容です。
     */
    private static final String[] CONTENTS_INDIV_DISPLAY = new String[] {"個別表示"};

    /**
     * 操作履歴登録パラメータの作成パターンが作成不要であることを示します。
     */
    private static final int PATTERN_NONE = 0;

    /**
     * 操作履歴登録パラメータの作成パターンが全表示登録であることを示します。
     */
    //v2_2-20削除行
    //private static final int PATTERN_INSERT_WHOLE = 1;

    /**
     * 操作履歴登録パラメータの作成パターンが全表示解除であることを示します。
     */
    //v2_2-20削除行
    //private static final int PATTERN_DELETE_WHOLE = 2;

    /**
     * 操作履歴登録パラメータの作成パターンが個別表示登録であることを示します。
     */
    private static final int PATTERN_INSERT_INDIV = 3;

    /**
     * 操作履歴登録パラメータの作成パターンが新設中設備マージであることを示します。
     */
    private static final int PATTERN_MERGE_INDIV = 4;

    /**
     * デバッグ用の Logger です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupNewEquipMonitorEventMakeBC.class);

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
    public SetupNewEquipMonitorEventMakeBC(BusinessComponentContext context) {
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

        // コンテキストから新設中設備監視設定画面から送信された要求電文を取得する
        SetupNewEquipMonitorBO bo
            = (SetupNewEquipMonitorBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // コンテキストから前回登録された新設中設備情報を取得する
        List beforeDetails
            = (List)context.get(SetupNewEquipMonitorSnapGetBC.SNAPSHOT_KEY);

        List eventHistories = new ArrayList();

        // 操作履歴登録パラメータの作成パターンを決定し、パターンに応じた
        // 操作履歴登録パラメータ作成処理を実行する
        switch (getCreationPattern(bo, beforeDetails)) {
        //v2_2-20削除開始
        //case PATTERN_INSERT_WHOLE:
        //    createWholeDisplay(bo, EventHistoryManageBO.ITEMNUMID_UPDATE, eventHistories);
        //    break;
        //case PATTERN_DELETE_WHOLE:
        //    createWholeDisplay(bo, EventHistoryManageBO.ITEMNUMID_DELETE, eventHistories);
        //    break;
        //v2_2-20削除終了
        case PATTERN_INSERT_INDIV:
            createIndividualDisplay(bo, EventHistoryManageBO.ITEMNUMID_UPDATE, eventHistories);
            break;
        case PATTERN_MERGE_INDIV:
            mergeIndividualDisplay(bo, beforeDetails, eventHistories);
            break;
        default:
            // falls through
        }

        // コンテキストに作成した操作履歴登録パラメータを設定する
        context.put(EVENT_HISTORY_KEY, eventHistories);

    }

    /**
     * <p>[概 要] 操作履歴登録パラメータの作成パターンを決定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 新設中設備監視設定画面から送信された要求電文
     * @param beforeDetails 前回登録分の新設中設備情報を格納したリスト
     * @return 作成パターンを示す定数 (PATTERN_* のいずれか)
     */
    private int getCreationPattern(
        SetupNewEquipMonitorBO bo,
        List beforeDetails
    ) {

        int beforeSetteiCd = NullValueConstants.INT_NULL;

        // 前回登録された新設中設備情報に設定されている設定状況 CD を取得する
        if (!beforeDetails.isEmpty()) {
            // 新設中設備情報が複数あっても設定状況 CD は全て同じなので
            // 先頭の 1 件から取得すればよい
            SetupNewEquipMonitorBO firstDetail
                = (SetupNewEquipMonitorBO)beforeDetails.get(0);
            beforeSetteiCd = firstDetail.getSetteiCd();
        }

        int afterSetteiCd = bo.getSetteiCdRadio();
        List afterDetails = bo.getSetUpTableDetail();

        // 今回登録する新設中設備情報に関する判定を行う
        // (コードの重複を避けるため判定箇所を一つにまとめる)
        //v2_2-20削除行
        //boolean isAfterSetteiCdWhole = (afterSetteiCd == SetteiCdConstants.ALL);
        boolean isAfterSetteiCdIndiv = (afterSetteiCd == SetteiCdConstants.INDIVIDUAL);
        boolean isAfterDetailsEmpty = (afterDetails.isEmpty());

        if (isDebug) {
            MHH.debug("【更新前】設定状況CD    ：" + beforeSetteiCd);
            MHH.debug("【更新後】設定状況CD    ：" + afterSetteiCd);
            MHH.debug("【更新後】新設中設備有無：" + (isAfterDetailsEmpty ? "無" : "有"));
        }

        int pattern = PATTERN_NONE;

        //v2_2-20変更開始
        //if (beforeSetteiCd == SetteiCdConstants.ALL) {
        //    if (isAfterSetteiCdIndiv) {
        //        // 全表示→個別表示の場合
        //        if (isAfterDetailsEmpty) {
        //            // 登録対象となる新設中設備がない場合は
        //            // 全表示解除を示す操作履歴を登録する
        //            pattern = PATTERN_DELETE_WHOLE;
        //        } else {
        //            // 登録対象となる新設中設備がある場合は
        //            // 個別登録を示す操作履歴を登録する
        //            pattern = PATTERN_INSERT_INDIV;
        //        }
        //    }
        //} else if (beforeSetteiCd == SetteiCdConstants.INDIVIDUAL) {
        //    if (isAfterSetteiCdWhole) {
        //        // 個別表示→全表示の場合は全表示登録を示す操作履歴を登録する
        //        pattern = PATTERN_INSERT_WHOLE;
        //    } else if (isAfterSetteiCdIndiv) {
        //        // 個別表示→個別表示の場合は更新前後の内容をマージして
        //        // 個別登録、または個別解除を示す操作履歴を登録する
        //        pattern = PATTERN_MERGE_INDIV;
        //    }
        //} else {
        //    // 更新前の設定状況 CD を取得できない場合は初回設定とみなす
        //    if (isAfterSetteiCdWhole) {
        //        // 全表示の場合は全表示登録を示す操作履歴を登録する
        //        pattern = PATTERN_INSERT_WHOLE;
        //    } else if (isAfterSetteiCdIndiv) {
        //        // 個別表示の場合
        //        if (!isAfterDetailsEmpty) {
        //            // 登録対象となる新設中設備がある場合は
        //            // 個別登録を示す操作履歴を登録する
        //            pattern = PATTERN_INSERT_INDIV;
        //        }
        //    }
        //}
        if (isAfterSetteiCdIndiv) {
        //個別表示の場合
            if (isAfterDetailsEmpty) {
                // 登録対象となる新設中設備がない場合は
                // 個別登録を示す操作履歴を登録する
                pattern = PATTERN_INSERT_INDIV;
            } else {
                // 登録対象となる新設中設備がある場合は更新前後の内容をマージして
                // 個別登録、または個別解除を示す操作履歴を登録する
                pattern = PATTERN_MERGE_INDIV;
            }
        }
        //v2_2-20変更終了

        if (isDebug) {
            MHH.debug("【作成パターン】：" + pattern);
        }

        return pattern;

    }

    /**
     * <p>[概 要] 全表示用の操作履歴登録パラメータを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-20 削除</p>
     * @param bo 新設中設備監視設定画面から送信された要求電文
     * @param itemNumId 項番 ID
     * @param eventHistories 作成した操作履歴登録パラメータを格納するリスト
     */
    //private void createWholeDisplay(
    //    SetupNewEquipMonitorBO bo,
    //    String itemNumId,
    //    List eventHistories
    //) {
    //
    //    EventHistoryManageBO eventHistory
    //        = createEventHistory(bo, itemNumId, CONTENTS_WHOLE_DISPLAY, null);
    //
    //    eventHistories.add(eventHistory);
    //
    //}

    /**
     * <p>[概 要] 個別表示用の操作履歴登録パラメータを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 新設中設備監視設定画面から送信された要求電文
     * @param itemNumId 項番 ID
     * @param eventHistories 作成した操作履歴登録パラメータを格納するリスト
     */
    private void createIndividualDisplay(
        SetupNewEquipMonitorBO bo,
        String itemNumId,
        List eventHistories
    ) {

        List afterDetails = bo.getSetUpTableDetail();
        int detailCount = afterDetails.size();

        for (int i = 0; i < detailCount; i++) {
            SetupNewEquipMonitorBO detail = (SetupNewEquipMonitorBO)afterDetails.get(i);

            EventHistoryManageBO eventHistory
                = createEventHistory(bo, itemNumId, CONTENTS_INDIV_DISPLAY, detail);

            eventHistories.add(eventHistory);
        }

    }

    /**
     * <p>[概 要] 個別表示用の操作履歴登録パラメータを作成します。</p>
     * <p>[詳 細] 前回登録分、および今回登録分の新設中設備から追加、または
     *            解除された新設中設備を判別し、その結果を元に操作履歴登録
     *            パラメータを生成します。</p>
     * <p>[備 考] 前回と今回で登録内容に差がない場合は何もしません。</p>
     * @param bo 新設中設備監視設定画面から送信された要求電文
     * @param beforeDetails 前回登録分の新設中設備情報を格納したリスト
     * @param eventHistories 作成した操作履歴登録パラメータを格納するリスト
     * @return 操作履歴登録パラメータを格納したリスト
     */
    private List mergeIndividualDisplay(
        SetupNewEquipMonitorBO bo,
        List beforeDetails,
        List eventHistories
    ) {

        // 今回登録分の新設中設備情報を取得する
        List afterDetails = new ArrayList(bo.getSetUpTableDetail());

        // 今回登録分の新設中設備情報を監視装置 ID の昇順でソートする
        sortAfterDetails(afterDetails);

        SetupNewEquipMonitorBO beforeDetail = null;
        SetupNewEquipMonitorBO afterDetail = null;
        String beforeSotiId = null;
        String afterSotiId = null;
        int beforeSize = beforeDetails.size();
        int afterSize = afterDetails.size();
        int beforeIndex = 0;
        int afterIndex = 0;

        // 前回登録分の新設中設備情報を１件先読みする(突合せの準備)
        if (beforeSize > 0) {
            beforeDetail = (SetupNewEquipMonitorBO)beforeDetails.get(beforeIndex);
            beforeSotiId = beforeDetail.getSotiId();
        }

        // 今回登録分の新設中設備情報を１件先読みする(突合せの準備)
        if (afterSize > 0) {
            afterDetail = (SetupNewEquipMonitorBO)afterDetails.get(afterIndex);
            afterSotiId = afterDetail.getSotiId();
        }

        // 監視装置 ID をキー(HIGH-VALUE は null)として、前回登録分と
        // 今回登録分の新設中設備情報で突合せ処理を実行する。
        // 操作履歴登録パラメータは、この突合せによって登録、または
        // 解除されたことが判明した新設中設備情報についてのみ作成する
        while ((beforeSotiId != null) || (afterSotiId != null)) {
            int result = 0;

            if (beforeSotiId == null) {
                result = 1;
            } else if (afterSotiId == null) {
                result = -1;
            } else {
                result = beforeSotiId.compareTo(afterSotiId);
            }

            SetupNewEquipMonitorBO detail = null;
            String itemNumId = null;
            boolean iterateBeforeDetails = false;
            boolean iterateAfterDetails = false;

            if (result < 0) {
                // 前回登録分にのみ存在する新設中設備情報は解除されたとみなす
                detail = beforeDetail;
                itemNumId = EventHistoryManageBO.ITEMNUMID_DELETE;
                iterateBeforeDetails = true;
            } else if (result > 0) {
                // 今回登録分にのみ存在する新設中設備情報は追加されたとみなす
                detail = afterDetail;
                itemNumId = EventHistoryManageBO.ITEMNUMID_UPDATE;
                iterateAfterDetails = true;
            } else {
                // 前回登録分にも今回登録分にも存在する新設中設備情報は
                // 更新された(変動がなかった)とみなす
                iterateBeforeDetails = true;
                iterateAfterDetails = true;
            }

            if (detail != null) {
                EventHistoryManageBO eventHistory
                    = createEventHistory(bo, itemNumId, CONTENTS_INDIV_DISPLAY, detail);
                eventHistories.add(eventHistory);
            }

            if (iterateBeforeDetails) {
                beforeIndex++;

                if (beforeIndex < beforeSize) {
                    beforeDetail = (SetupNewEquipMonitorBO)beforeDetails.get(beforeIndex);
                    beforeSotiId = beforeDetail.getSotiId();
                } else {
                    beforeDetail = null;
                    beforeSotiId = null;
                }
            }

            if (iterateAfterDetails) {
                afterIndex++;

                if (afterIndex < afterSize) {
                    afterDetail = (SetupNewEquipMonitorBO)afterDetails.get(afterIndex);
                    afterSotiId = afterDetail.getSotiId();
                } else {
                    afterDetail = null;
                    afterSotiId = null;
                }
            }
        }

        return eventHistories;

    }

    /**
     * <p>[概 要] 今回登録分の新設中設備情報を監視装置 ID の昇順でソートします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] ソートについては java.util.Collections.sort メソッドによって行います。
     *            このため、引数に指定したリストの要素順が直接変更されます。</p>
     * @param afterDetails 今回登録分の新設中設備情報が格納されたリスト
     */
    private void sortAfterDetails(List afterDetails) {

        if (afterDetails.size() > 1) {
            // 監視装置 ID の自然順序付けを行うコンパレータを生成する
            Comparator c = new Comparator() {
                public int compare(Object o1, Object o2) {
                    SetupNewEquipMonitorBO bo1 = (SetupNewEquipMonitorBO)o1;
                    SetupNewEquipMonitorBO bo2 = (SetupNewEquipMonitorBO)o2;
                    return bo1.getSotiId().compareTo(bo2.getSotiId());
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
     * @param itemNumId 項番 ID
     * @param eventContentsValues イベントコンテンツ内容
     * @param detail 新設中設備監視情報
     * @return 作成した操作履歴登録パラメータ
     */
    private EventHistoryManageBO createEventHistory(
        SetupNewEquipMonitorBO bo,
        String itemNumId,
        String[] eventContentsValues,
        SetupNewEquipMonitorBO detail
    ) {

        EventHistoryManageBO eventHistory = new EventHistoryManageBO(bo);
        eventHistory.setItemNumId(itemNumId);
        eventHistory.setMessageId(bo.getMessageId());
        //v2_2-20削除行
        //eventHistory.setEventContentsValues(eventContentsValues);

        if (detail != null) {
            eventHistory.setSitenCd(detail.getBlockCd());
            eventHistory.setEigyoCd(detail.getPrefCd());
            eventHistory.setScCd(detail.getScCd());
            eventHistory.setBillId(detail.getBillId());
            eventHistory.setBillTaNm(detail.getBillName());
            eventHistory.setSotiId(detail.getSotiId());
            //v2_2-20追加行
            eventHistory.setFloorNm(detail.getFloorName());
        }

        return eventHistory;

    }

}

/*
 * $Log: SetupNewEquipMonitorEventMakeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
