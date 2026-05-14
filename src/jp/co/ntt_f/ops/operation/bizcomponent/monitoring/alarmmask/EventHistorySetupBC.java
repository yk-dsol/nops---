package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.alarmmask;

// CWK2-0141 MA 追加開始
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
// CWK2-0141 MA 追加終了

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
// CWK2-0141 MA 追加行
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.eventhistory.EventHistoryManageBO;
import jp.co.ntt_f.ops.common.util.db.EventHistoryUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.common.constants.AlarmMaskUpdKindConstants;
import jp.co.ntt_f.ops.operation.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.operation.soap.monitoring.AlarmMaskSetupReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] イベント履歴設定処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE21.0.8, Raspberry 1.4.2, WebLogic 14.1.2, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/09/06 CWK2-0141 MA 対応。</p>
 * <p>        2026/03/17 IV-V1-2-1 対応。</p>
 * <p>Copyright(c) 2005, 2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 * @author 2006/09/06 鈴木 加奈 CWK2-0141 MA 故障対応
 */
final class EventHistorySetupBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistorySetupBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EventHistorySetupBC.class);

    /**
     * 実行機能名。
     */
    private static final String FUNCTION_NAME = "イベント履歴設定処理";

    /**
     * 電文ＩＤ。
     */
    private static final String MASSAGE_ID = "YX0001";

    /**
     * 内容置換文字列（追加）。
     */
    private static final String EVENTCONTENTS_ADD = "警報マスク設定";

    /**
     * 内容置換文字列（変更）。
     */
    private static final String EVENTCONTENTS_UPDATE = "警報マスク変更";

    /**
     * 内容置換文字列（削除）。
     */
    private static final String EVENTCONTENTS_DELETE = "警報マスク削除";

    /**
     * 項番ＩＤ（追加）。
     */
    private static final String ITEMNUM_ADD = "1";

    /**
     * 項番ＩＤ（変更）。
     */
    private static final String ITEMNUM_UPDATE = "2";

    /**
     * 項番ＩＤ（削除）。
     */
    private static final String ITEMNUM_DELETE = "3";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public EventHistorySetupBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("[EHSBC_Start] " + this.getClass().getName());
        }

        AlarmMaskSetupReqBO alarmMaskSetupReqBO
            = (AlarmMaskSetupReqBO)context.get(ISoapMessage.REQUEST_MESSAGE_KEY);

        // CWK2-0141 MA 修正開始
        //// BOの作成
        //EventHistoryManageBO eventHistoryManageBO = new EventHistoryManageBO();
        //
        //int updKind = Integer.parseInt(alarmMaskSetupReqBO.getUpdKind());
        //
        //// 電文（共通ヘッダー）の設定
        //eventHistoryManageBO.setMessageId(MASSAGE_ID);                              // 電文ＩＤ
        //eventHistoryManageBO.setOpcSbtCd(Integer.parseInt(
        //        alarmMaskSetupReqBO.getOpcSbtCd()));                                // 東西ＯＰＣ識別ＣＤ
        //eventHistoryManageBO.setUserId(alarmMaskSetupReqBO.getUserId());            // ユーザＩＤ
        //eventHistoryManageBO.setPersonalUserId(alarmMaskSetupReqBO.getUserId());    // 個人ユーザＩＤ
        //eventHistoryManageBO.setPersonalUserName(
        //        alarmMaskSetupReqBO.getUserName());                                 // 個人氏名
        //eventHistoryManageBO.setCompanyNm(alarmMaskSetupReqBO.getCompanyNm());      // 会社
        //eventHistoryManageBO.setBusyoNm(alarmMaskSetupReqBO.getBusyoNm());          // 部署
        //eventHistoryManageBO.setSenderFunctionId(
        //        FunctionConstants.ALARMMSK_MANAGE_ID);                              // 送信元機能ＩＤ
        //eventHistoryManageBO.setSenderFunctionName(
        //        FunctionConstants.ALARMMSK_MANAGE_NM);                              // 送信元機能名
        //eventHistoryManageBO.setSenderIpAddress(
        //        alarmMaskSetupReqBO.getIpAddress());                                // 送信元IPアドレス

        //// 電文（イベント履歴項目）の設定
        //追加の場合
        //if (updKind == AlarmMaskUpdKindConstants.ADD) {
        //    eventHistoryManageBO.setItemNumId(ITEMNUM_ADD);                         // 項番ＩＤ
        //    eventHistoryManageBO.setEventContentsValues(
        //            new String[]{EVENTCONTENTS_ADD});                               // 使用する内容置換文字列
        ////変更の場合
        //} else if (updKind == AlarmMaskUpdKindConstants.UPDATE) {
        //    eventHistoryManageBO.setItemNumId(ITEMNUM_UPDATE);                      // 項番ＩＤ
        //    eventHistoryManageBO.setEventContentsValues(
        //            new String[]{EVENTCONTENTS_UPDATE});                            // 使用する内容置換文字列
        ////削除の場合
        //} else if (updKind == AlarmMaskUpdKindConstants.DELETE) {
        //    eventHistoryManageBO.setItemNumId(ITEMNUM_DELETE);                      // 項番ＩＤ
        //    eventHistoryManageBO.setEventContentsValues(
        //            new String[]{EVENTCONTENTS_DELETE});                            // 使用する内容置換文字列
        //}
        //
        //if (MHH.isDebug()) {
        //    MHH.debug("イベント履歴管理電文" + eventHistoryManageBO);
        //}

        //// イベント履歴登録処理
        //EventHistoryUtil.addEventHistory(eventHistoryManageBO);

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        // 変更、削除、登録された監視装置IDの取得
        AlarmMaskSetupEndYmdDeleteBO alarmMaskSetupEndYmdDeleteBO =
            (AlarmMaskSetupEndYmdDeleteBO)context.get(AlarmMaskSetupEndYmdDeleteBO.MESSAGE_KEY);
        // IV-V1-2-1 変更開始　String[]→SotiIdArrayBO
        // String[] sotiId = alarmMaskSetupEndYmdDeleteBO.getSotiId();
        String[] sotiId = new String[alarmMaskSetupEndYmdDeleteBO.getSotiId().getSotiId().size()];
        for (int i = 0; i < alarmMaskSetupEndYmdDeleteBO.getSotiId().getSotiId().size(); i++) {
            sotiId[i] = alarmMaskSetupEndYmdDeleteBO.getSotiId().getSotiId().get(i);
        }
        // IV-V1-2-1 変更終了　String[]→SotiIdArrayBO

        try {
            EventHistorySotiInfoBO sotiInfoBo = null;
            EventHistorySotiInfoSelectDAO sotiInfoSelDao = null;
            List eventHistoryManageList = new ArrayList();
            for (int i = 0; i < sotiId.length; i++) {
                // 監視装置情報の取得
                sotiInfoBo = new EventHistorySotiInfoBO();
                sotiInfoBo.setSotiId(sotiId[i]);
                sotiInfoSelDao = new EventHistorySotiInfoSelectDAO(alarmMaskSetupReqBO.getUserId());
                List list = (List)sotiInfoSelDao.select(conn, sotiInfoBo);

                // イベント履歴管理電文編集
                EventHistoryManageBO eventHistoryManageBO =
                    editEventHistoryManageBO(alarmMaskSetupReqBO, (EventHistorySotiInfoBO)list.get(0));
                eventHistoryManageList.add(eventHistoryManageBO);
            }

            // イベント履歴登録処理
            EventHistoryUtil.addEventHistory(eventHistoryManageList);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        // CWK2-0141 MA 修正終了

        if (MHH.isDebug()) {
            MHH.debug("[EHSBC_End]   " + this.getClass().getName());
        }
    }

    /**
     * <p>[概 要] イベント履歴管理電文を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/09/06 CWK2-0141 MA 対応により追加。</p>
     * @param alarmMaskSetupReqBO 警報マスク設定要求
     * @param sotiInfoBO 監視装置情報
     * @return 操作履歴登録パラメータ
     */
    private EventHistoryManageBO editEventHistoryManageBO(AlarmMaskSetupReqBO alarmMaskSetupReqBO,
                                                           EventHistorySotiInfoBO sotiInfoBO) {
        // BOの作成
        EventHistoryManageBO eventHistoryManageBO = new EventHistoryManageBO();

        int updKind = Integer.parseInt(alarmMaskSetupReqBO.getUpdKind());

        // 電文（共通ヘッダー）の設定
        // 電文ＩＤ
        eventHistoryManageBO.setMessageId(MASSAGE_ID);
        // 東西ＯＰＣ識別ＣＤ
        eventHistoryManageBO.setOpcSbtCd(Integer.parseInt(alarmMaskSetupReqBO.getOpcSbtCd()));
        // ユーザＩＤ
        eventHistoryManageBO.setUserId(alarmMaskSetupReqBO.getUserId());
        // 個人ユーザＩＤ
        eventHistoryManageBO.setPersonalUserId(alarmMaskSetupReqBO.getUserId());
        // 個人氏名
        eventHistoryManageBO.setPersonalUserName(alarmMaskSetupReqBO.getUserName());
        // 会社
        eventHistoryManageBO.setCompanyNm(alarmMaskSetupReqBO.getCompanyNm());
        // 部署
        eventHistoryManageBO.setBusyoNm(alarmMaskSetupReqBO.getBusyoNm());
        // 送信元機能ＩＤ
        eventHistoryManageBO.setSenderFunctionId(FunctionConstants.ALARMMSK_MANAGE_ID);
        // 送信元機能名
        eventHistoryManageBO.setSenderFunctionName(FunctionConstants.ALARMMSK_MANAGE_NM);
        // 送信元IPアドレス
        eventHistoryManageBO.setSenderIpAddress(alarmMaskSetupReqBO.getIpAddress());

        // 電文（イベント履歴項目）の設定
        // ブロック支店ＣＤ
        eventHistoryManageBO.setSitenCd(sotiInfoBO.getSitenCd());
        // 県域支店ＣＤ
        eventHistoryManageBO.setEigyoCd(sotiInfoBO.getEigyoCd());
        // サービスセンタＣＤ
        eventHistoryManageBO.setScCd(sotiInfoBO.getScCd());
        // ビルＩＤ
        eventHistoryManageBO.setBillId(sotiInfoBO.getBillId());
        // ビル名称（混在）
        eventHistoryManageBO.setBillTaNm(sotiInfoBO.getBillTaNm());
        // 装置フロアＣＤ
        eventHistoryManageBO.setFloorCd(sotiInfoBO.getFloorCd());
        // 装置フロア名称
        eventHistoryManageBO.setFloorNm(sotiInfoBO.getFloorNm());
        // 装置フロア名称（混在）
        eventHistoryManageBO.setFloorTaNm(sotiInfoBO.getFloorNm());
        // 監視装置ＩＤ
        eventHistoryManageBO.setSotiId(sotiInfoBO.getSotiId());
        // 監視装置履歴ＩＤ
        eventHistoryManageBO.setKsouchiRid(sotiInfoBO.getKsouchiRid());
        // 資産管理会社ＣＤ（ビル）
        eventHistoryManageBO.setSisnkaiBiCd(sotiInfoBO.getSisnkaiBillCd());
        // 資産管理会社ＣＤ（装置・混在）
        eventHistoryManageBO.setSisnkaiSotaCd(sotiInfoBO.getSisnkaiSotiCd());
        // 資産管理会社名称（混在）
        eventHistoryManageBO.setSisnkaiTaNm(sotiInfoBO.getSisnkaiNm());
        // 資産管理事業所ＣＤ
        eventHistoryManageBO.setSisnjgshCd(sotiInfoBO.getSisnjgshCd());

        //追加の場合
        if (updKind == AlarmMaskUpdKindConstants.ADD) {
            eventHistoryManageBO.setItemNumId(ITEMNUM_ADD);                         // 項番ＩＤ
            eventHistoryManageBO.setEventContentsValues(
                    new String[]{EVENTCONTENTS_ADD});                               // 使用する内容置換文字列
        //変更の場合
        } else if (updKind == AlarmMaskUpdKindConstants.UPDATE) {
            eventHistoryManageBO.setItemNumId(ITEMNUM_UPDATE);                      // 項番ＩＤ
            eventHistoryManageBO.setEventContentsValues(
                    new String[]{EVENTCONTENTS_UPDATE});                            // 使用する内容置換文字列
        //削除の場合
        } else if (updKind == AlarmMaskUpdKindConstants.DELETE) {
            eventHistoryManageBO.setItemNumId(ITEMNUM_DELETE);                      // 項番ＩＤ
            eventHistoryManageBO.setEventContentsValues(
                    new String[]{EVENTCONTENTS_DELETE});                            // 使用する内容置換文字列
        }

        if (MHH.isDebug()) {
            MHH.debug("イベント履歴管理電文" + eventHistoryManageBO);
        }
        return eventHistoryManageBO;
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
 * $Log: EventHistorySetupBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
