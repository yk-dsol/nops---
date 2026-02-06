package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoTimerManage.NoticeInfoTimerManage;


import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.timer.ITimeoutMessage;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.IDeleteDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
import jp.co.ntt_f.ops.common.constants.TaioBunruiNoticeInfoCondFlgConstants;
import jp.co.ntt_f.ops.message.cs.common.NoticeInfoPublishBO;
import jp.co.ntt_f.ops.message.cs.common.NoticeInfoPublishListBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.BillInfoGetBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.EquipinfoGetBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.NoticeInfoCommonBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.NoticeInfoManageTokuiBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.ResultNoticeInfoSetupCondBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.SelectNoticeInfoBillInfoDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.TokuiInfoUmuInputBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.EditInfoAlarmBO;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.message.NoticeInfoTimeoutBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] アラームタイマタイムアウト時機能ビジネスコンポーネントです。</p>
 * <p>[詳 細] タイムアウトしたアラームのアラーム対象警報を配信ＳＶへ送信します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/09 v3_2-35 新規
 *            2008/03/28 CW32-0405 SI修正。
 *            2008/03/29 CW32-0407SI バグ改修
 *            2008/04/04 CW32-0440SI バグ改修
 *            2008/04/04 CW32-0433SI バグ改修
 *            2008/04/07 CW32-0438SI バグ改修
 *            2008/06/09 CW32-0512SI バグ改修<</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/09 山田 直樹 初版
 * @author 2008/02/15 山田 直樹 STEP3-2仕様変更対応
 * @author 2008/03/28 山田 直樹 CW32-0405 SI修正
 * @author 2008/03/31 井堀 亮佑 CW32-0407SI バグ改修
 * @author 2008/04/04 井堀 亮佑 CW32-0440SI バグ改修
 * @author 2008/04/04 井堀 亮佑 CW32-0433SI バグ改修
 * @author 2008/04/07 井堀 亮佑 CW32-0438SI バグ改修
 * @author 2008/06/09 山田 直樹 CW32-0512SI バグ改修
 */
public class NoticeInfoTimerTimeoutBC extends NoticeInfoCommonBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeInfoTimerTimeoutBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = FunctionConstants.INFO_NOTICEINFOTIMER_NM;

    /**
     * 実行機能ＩＤです。
     */
    private static final String FUNCTION_ID = FunctionConstants.INFO_NOTICEINFOTIMER_ID;

    /**
     * 最大配信警報数です。
     */
    private static final String NOTICEINFO_MAX = "NOTICEINFO_MAX_OBJECTS";

    /**
     * 監視装置を表す定数です。
     */
    private static final int E_SOTI = 1;

    /**
     * 情報転送装置を表す定数です。
     */
    private static final int E_XFER = 2;

    /**
     * 情報転送装置ユニットを表す定数です。
     */
    private static final int E_XFERUNIT = 3;

    /**
     * センタ接続装置を表す定数です。
     */
    private static final int E_CENTER_DIV = 4;

    /**
     * アラーム条件に警報の指定なしを表す定数です。
     */
    private static final int NO_COND_ALARM = 5;

    // CW32-0512SI 追加開始
    /**
     * 即時通知を表す定数です。
     */
    private static final int IMD_NOTICE = 0;

    /**
     * 繰り返し通知なしを表す定数です。
     */
    private static final int NO_INTVAL = 0;
    // CW32-0512SI 追加終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(NoticeInfoTimerTimeoutBC.class);

    /**
     * クラス名です。
     */
    private static final String CLASSNAME = "NoticeInfoTimerTimeoutBC.java";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public NoticeInfoTimerTimeoutBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public NoticeInfoTimerTimeoutBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 業務処理を実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws
                BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "：開始");
        }

        try {
            // CW32-0438SI 追加開始
            // 処理開始日時としてシステム日時取得
            Timestamp ts = systemDateGet();

            if (MHH.isDebug()) {
                MHH.debug("処理開始日時【" + ts.toString() + "】");
            }
            // CW32-0438SI 追加終了

            // アラーム配信要求電文
            NoticeInfoPublishBO publishBO = new NoticeInfoPublishBO();

            // アラーム配信要求電文リスト
            ArrayList publishNoticeInfoList = new ArrayList();

            // アラーム設定情報
            ResultSetupNoticeInfoBO resultNoticeInfoSetupBO = new ResultSetupNoticeInfoBO();
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 最大配信警報数を取得
            String maxNoticeInfo = (String)AdhocConfigMap.get(NOTICEINFO_MAX);
            // 最大配信警報数をINT型に変換
            int maxNoticeInfoCnt = Integer.parseInt(maxNoticeInfo);

            // アラームタイマタイムアウト電文を取得
            NoticeInfoTimeoutBO timeoutBO = (NoticeInfoTimeoutBO)context.get(ITimeoutMessage.TIMEOUT_MESSAGE_KEY);

            // アラームＩＤ
            long noticeInfoId = timeoutBO.getNoticeInfoId();
            // タスクＩＤ
            String taskId = timeoutBO.getCurrentTaskId();
            // ビルＩＤ
            String billId = "";
            // ビルリスト（監視端末）
            ArrayList monBilList = new ArrayList();
            // ビルリスト（ピンポイント）
            ArrayList pinAddBilList = new ArrayList();

            // CW32-0407SI 追加開始
            // ビルリスト（予備端末）
            ArrayList yobiAddBilList = new ArrayList();
            // CW32-0407SI 追加終了

            if (MHH.isDebug()) {
                MHH.debug("タイムアウトタスクＩＤ【" + taskId + "】");
                MHH.debug("タイムアウトアラームＩＤ【" + noticeInfoId + "】");
            }

            // アラームタイマタスクＩＤ管理Ｅｎに管理されているかチェックする。
            if (checkInjstTimer(conn, taskId)) {
                // 不正なタイマの場合、タイマをキャンセルする。
                cancelTimer(conn, taskId);
                if (MHH.isDebug()) {
                    MHH.debug("不正タイマのため、処理を終了します。");
                }
                return;
            }

            // 共通アラーム情報取得
            resultNoticeInfoSetupBO = selectSetupNoticeInfo(conn , noticeInfoId);

            // アラームが存在するかチェックする。
            // CW32-0433SI 変更開始
            // if (resultNoticeInfoSetupBO == null) {
            // アラーム名称が存在しない場合は、アラームが存在しないと判定する。
            if (resultNoticeInfoSetupBO.getNoticeInfoNm() == null) {
            // CW32-0433SI 変更終了
                // アラームが存在しない場合、 アラーム対象警報管理Ｅｎから対象アラームの警報全てを削除する。
                deleteAllNoticeInfo(conn, noticeInfoId, CLASSNAME);
                // タイマをキャンセルする。
                cancelTimer(conn, taskId);
                if (MHH.isDebug()) {
                    MHH.debug("アラームＩＤ【" + noticeInfoId + "】は存在しないため、処理を終了します。");
                }
                return;
            }

            // CW32-0438SI 削除開始
            // // 処理開始日時としてシステム日時取得
            // Timestamp ts = systemDateGet();

            // if (MHH.isDebug()) {
            //     MHH.debug("処理開始日時【" + ts.toString() + "】");
            // }
            // CW32-0438SI 削除終了

            InputNoticeInfoBO inputBO = new InputNoticeInfoBO();

            // 入力情報を設定
            // アラームＩＤ
            inputBO.setNoticeInfoId(noticeInfoId);
            // 処理開始日時
            inputBO.setStartDt(ts);
            // 処理対象区分に「アラームタイマタイムアウト警報」を設定
            inputBO.setProcKbnFlg(InputNoticeInfoBO.TIMEOUT_NOTICE_INFO);

            // STEP3-2仕様変更対応 追加開始(Mantis0000387)
            // 通信異常マスク復旧削除処理
            DeleteRestCommTrblmaskNoticeInfoDAO delRestTrblmaskDAO = new DeleteRestCommTrblmaskNoticeInfoDAO(null);
            delRestTrblmaskDAO.delete(conn, inputBO);
            // STEP3-2仕様変更対応 追加終了(Mantis0000387)

            // 無効アラーム対象警報を削除する。
            deleteInvalidNoticeInfo(conn, inputBO);

            // CW32-0438SI 修正開始
            // 通知日時更新時の値をシステム日時＋アラーム通知間隔で設定
            // Timestamp updTs = systemDateAdd(resultNoticeInfoSetupBO.getNoticeInfoTuchintv());
            Timestamp updTs = systemDateAdd(resultNoticeInfoSetupBO.getNoticeInfoTuchintv(), ts);
            // CW32-0438SI 修正終了

            // 通知日時（システム日時＋アラーム通知間隔）を入力情報に設定
            inputBO.setNoticeInfoStartDt(updTs);

            if (MHH.isDebug()) {
                MHH.debug("通知日時（システム日時＋アラーム通知間隔）【" + inputBO.getNoticeInfoStartDt() + "】");
            }

            // タイムアウトアラーム対象警報を持つビル内のマスク中アラーム対象警報判定処理
            judgeMaskNoticeInfo(conn, inputBO);

            // 通知対象のアラーム対象警報抽出
            SelectNoticeInfoTargetDAO selNoticeInfoTargetDAO = new SelectNoticeInfoTargetDAO(null);
            ArrayList noticeInfoTargetList = (ArrayList)selNoticeInfoTargetDAO.select(conn, inputBO);

            if (MHH.isDebug()) {
                MHH.debug("通知アラーム対象警報数【" + noticeInfoTargetList.size() + "】");
            }

            // アラーム対象警報が存在しない場合、処理を終了する。
            if (noticeInfoTargetList.isEmpty()) {
                if (MHH.isDebug()) {
                    MHH.debug("アラーム対象警報が存在しないため、処理を終了します。");
                }
                return;
            }

            SelectNoticeInfoSetupCondDAO selNoticeInfoSetupCondDAO = new SelectNoticeInfoSetupCondDAO(null);
            // アラーム条件リスト抽出
            ArrayList noticeInfoSetupCndList = (ArrayList)selNoticeInfoSetupCondDAO.select(conn, inputBO);

            // CW32-0433SI 変更開始
            // アラーム条件が存在しない場合
            // if (noticeInfoSetupCndList.isEmpty()) {
            //     // アラーム対象警報管理Ｅｎから対象アラームの警報全てを削除する。
            //     deleteAllNoticeInfo(conn, inputBO.getNoticeInfoId(), CLASSNAME);
            //     // タイマをキャンセルする。
            //     cancelTimer(conn, taskId);
            //     if (MHH.isDebug()) {
            //         MHH.debug("アラーム条件が存在しないため、処理を終了します。");
            //     }
            //     return;
            // }
            // CW32-0433SI 変更終了

            // アラーム条件に一致する通知対象のアラーム対象警報を取得、一致しない警報を削除。
            noticeInfoTargetList = getSetupCondKeihoId(conn, noticeInfoSetupCndList, noticeInfoTargetList, inputBO);

            // アラーム条件一致通知対象アラームなし
            if (noticeInfoTargetList.isEmpty()) {
                if (MHH.isDebug()) {
                    MHH.debug("アラーム条件に一致する通知対象アラームがないため、処理を終了します。");
                }
                return;
            }

            // 監視端末、ピンポイント端末、予備端末が格納しているビルIDをそれぞれ格納する。
            HashMap monTmOutMap = new HashMap();
            HashMap pinTmOutMap = new HashMap();
            // CW32-0407SI 追加開始
            HashMap yobiTmOutMap = new HashMap();
            // CW32-0407SI 追加終了
            Iterator editBilItr = noticeInfoTargetList.iterator();

            // ビルＩＤ毎に通知対象のタイムアウトアラーム対象警報をまとめる。
            while (editBilItr.hasNext()) {
                ResultPublishTargetNoticeInfoBO bilEditBO = (ResultPublishTargetNoticeInfoBO)editBilItr.next();

                String editBilId = bilEditBO.getBillId();
                inputBO.setBillId(bilEditBO.getBillId());

                // ピンポイント端末に監視されているビルの場合
                if (checkPinTerm(conn, inputBO.getBillId(), pinTmOutMap, monTmOutMap)) {
                    ArrayList pinTmOutMapList = new ArrayList();
                    // ビルＩＤをキーに、そのビルに属するアラーム対象警報をＭＡＰに格納する。
                    if (pinTmOutMap.containsKey(editBilId)) {
                        // 一回取り出して追加
                        pinTmOutMapList = (ArrayList)pinTmOutMap.get(editBilId);
                        pinTmOutMapList.add(bilEditBO);
                    } else {
                        pinTmOutMapList.add(bilEditBO);
                        pinTmOutMap.put(editBilId, pinTmOutMapList);
                    }
                // 監視端末に監視されているビルの場合
                } else {
                    ArrayList monTmOutMapList = new ArrayList();
                    // ビルＩＤをキーに、そのビルに属するアラーム対象警報をＭＡＰに格納する。
                    if (monTmOutMap.containsKey(editBilId)) {
                        // 一回取り出して入れなおし
                        monTmOutMapList = (ArrayList)monTmOutMap.get(editBilId);
                        monTmOutMapList.add(bilEditBO);
                    } else {
                        monTmOutMapList.add(bilEditBO);
                        monTmOutMap.put(editBilId, monTmOutMapList);
                    }
                }
            }

            if (MHH.isDebug()) {
                MHH.debug("タイムアウトビル(ピンポイント)【" + pinTmOutMap.entrySet() + "】");
                MHH.debug("タイムアウトビル(監視端末)【" + monTmOutMap.entrySet() + "】");
            }

            SelectPinpointBillDAO selPinBillDAO = new SelectPinpointBillDAO(null);

            // ピンポイント端末が監視しているビルが存在し、かつ、まとめ対象の場合
            // CW32-0512SI 変更行
            //if (!(pinTmOutMap.isEmpty())) {
            if (!(pinTmOutMap.isEmpty()) && isAddTarget(resultNoticeInfoSetupBO)) {
                if (MHH.isDebug()) {
                    MHH.debug("アラームまとめ対象ビル取得（ピンポイント）");
                }
                Iterator pinTmOutMapItr = pinTmOutMap.keySet().iterator();
                inputBO.setKTermSbt(KTermSbtConstants.PINPOINT);
                inputBO.setBilItr(pinTmOutMapItr);

                // ピンポイント端末に監視されており、まとめ対象アラームを持つビルＩＤを取得する。
                pinAddBilList.addAll((ArrayList)selPinBillDAO.select(conn, inputBO));
            }

            HashMap tmOutGroupMap = new HashMap();
            HashMap addGroupMap = new HashMap();
            // CW32-0407SI 追加開始
            HashMap yobiOutbillMap = new HashMap();
            // CW32-0407SI 追加終了

            // 監視端末が監視しているビルが存在していた場合
            if (!(monTmOutMap.isEmpty())) {
                Iterator monTmOutMapItr = monTmOutMap.keySet().iterator();
                SelectTermgroupGetDAO termGroupDAO = new SelectTermgroupGetDAO(null);

                // タイムアウトしたアラームのビルID毎にグループIDを取得し、グループ単位にまとめる。
                while (monTmOutMapItr.hasNext()) {
                    String tmOutBilId = (String)monTmOutMapItr.next();
                    // ビルＩＤ取得
                    inputBO.setBillId(tmOutBilId);
                    // グループＩＤ取得
                    ArrayList termGroupList = (ArrayList)termGroupDAO.select(conn, inputBO);

                    if (termGroupList.isEmpty()) {
                        // CW32-0407SI 追加開始
                        // 監視端末用のアラーム情報を抽出し、予備端末用に設定
                        ArrayList yobiTmOutMapList = (ArrayList)monTmOutMap.get(tmOutBilId);
                        yobiTmOutMap.put(tmOutBilId, yobiTmOutMapList);
                        // 端末グループＩＤが取得できなかったビルＩＤをまとめ対象の場合、予備端末用マップに格納
                        // CW32-0512SI 変更開始
                        //yobiOutbillMap = new HashMap();
                        //yobiOutbillMap.put("A_BILL_ID", tmOutBilId);
                        //yobiAddBilList.add(yobiOutbillMap);
                        if (isAddTarget(resultNoticeInfoSetupBO)) {
                            yobiOutbillMap = new HashMap();
                            yobiOutbillMap.put("A_BILL_ID", tmOutBilId);
                            yobiAddBilList.add(yobiOutbillMap);
                        }
                        // CW32-0512SI 変更終了
                        // CW32-0407SI 追加終了
                        continue;
                    }
                    ArrayList tmOutNoticeInfoList = (ArrayList)monTmOutMap.get(inputBO.getBillId());
                    HashMap tmOutMonGroupIdMap = (HashMap)termGroupList.get(0);
                    String editGroupId = (String)tmOutMonGroupIdMap.get("A_TERM_GID");
                    ArrayList tmOutGroupMapList = new ArrayList();
                    ArrayList tmOutBilMapList = new ArrayList();
                    HashMap tmOutBilMap = new HashMap();

                    // グループＩＤ毎に管理されているＭＡＰに既に同一グループＩＤのキーが存在した場合
                    if (tmOutGroupMap.containsKey(editGroupId)) {
                        // グループに属するビル毎に管理されているＭＡＰを取得
                        tmOutBilMap = (HashMap)tmOutGroupMap.get(editGroupId);

                        // ビル毎に管理されているＭＡＰに既に同一ビルＩＤのキーが存在した場合
                        if (tmOutBilMap.containsKey(tmOutBilId)) {
                            tmOutBilMapList = (ArrayList)tmOutBilMap.get(tmOutBilId);
                            tmOutBilMapList.addAll(tmOutNoticeInfoList);
                        } else {
                            tmOutBilMapList = tmOutNoticeInfoList;
                            tmOutBilMap.put(tmOutBilId, tmOutBilMapList);
                        }
                    } else {
                        tmOutGroupMapList = tmOutNoticeInfoList;
                        tmOutBilMap.put(tmOutBilId, tmOutGroupMapList);
                        tmOutGroupMap.put(editGroupId, tmOutBilMap);
                    }
                }

                Iterator tmOutGroupMapItr = tmOutGroupMap.keySet().iterator();

                SelectTermgroupBillDAO selTermBillDAO = new SelectTermgroupBillDAO(null);

                // まとめ対象のアラーム設定の場合、端末グループ毎に追加アラームビルＩＤを取得する。
                // CW32-0512SI変更開始
                //while (tmOutGroupMapItr.hasNext()) {
                //    // グループＩＤ取得
                //    String groupId = (String)tmOutGroupMapItr.next();
                //    inputBO.setTermGID(Long.parseLong(groupId));
                //    // まとめアラームビルＩＤ一覧取得
                //    addGroupMap.put(groupId, (ArrayList)selTermBillDAO.select(conn, inputBO));
                //}
                if (isAddTarget(resultNoticeInfoSetupBO)) {
                    while (tmOutGroupMapItr.hasNext()) {
                        // グループＩＤ取得
                        String groupId = (String)tmOutGroupMapItr.next();
                        inputBO.setTermGID(Long.parseLong(groupId));
                        // まとめアラームビルＩＤ一覧取得
                        addGroupMap.put(groupId, (ArrayList)selTermBillDAO.select(conn, inputBO));
                    }
                }

                if (MHH.isDebug()) {
                    MHH.debug("まとめアラームの端末グループ【" + addGroupMap.entrySet() + "】");
                }
            }

            //処理対象区分に「配信先アラームまとめ警報」を設定
            inputBO.setProcKbnFlg(InputNoticeInfoBO.ADD_NOTICE_INFO);

            // 電文ヘッダ情報設定
            publishBO.setAlarmID(noticeInfoId); // アラームＩＤ
            publishBO.setAlarmNM(resultNoticeInfoSetupBO.getNoticeInfoNm()); // アラーム名称
            // CW32-0438SI 修正開始
            // publishBO.setNoticeTime(systemDateGet()); // 通知日時
            publishBO.setNoticeTime(ts); // 通知日時
            // CW32-0438SI 修正終了
            publishBO.setNoticeIntv(resultNoticeInfoSetupBO.getNoticeInfoTuchintv()); // 繰り返し通知間隔
            publishBO.setContactSaki(resultNoticeInfoSetupBO.getRenrakuNm()); // 連絡先
            publishBO.setNotifyContents(resultNoticeInfoSetupBO.getNoticeInfoNaiyo()); // アラーム内容
            publishBO.setOpcSbtCd(timeoutBO.getOpcSbtCd()); // ＯＰＣ識別
            publishBO.setSenderFunctionId(FunctionConstants.INFO_NOTICEINFOTIMER_ID); // 機能ＩＤ
            publishBO.setMessageId(NoticeInfoPublishBO.MONITORING_MESSAGE_ID); // 電文ＩＤ
            publishBO.setTermTuchi(resultNoticeInfoSetupBO.getTuchiTermSbtCd()); // 通知端末種別ＣＤ

            // ピンポイント端末が監視しているビルが存在していた場合
            if (!(pinAddBilList.isEmpty())) {
                // ピンポイント端末に監視されているまとめアラーム対象警報の再評価とタイムアウト分とのマージをする。
                margeAddPinNoticeInfo(conn, pinTmOutMap, pinAddBilList, inputBO, noticeInfoSetupCndList);
            }

            if (!(pinTmOutMap.isEmpty())) {
                // ピンポイント端末に配信するアラーム配信要求電文を作成する。
                publishNoticeInfoList.addAll(createPinNoticeInfo(conn, inputBO, publishBO,
                        maxNoticeInfoCnt, pinTmOutMap));
            }

            // 監視端末が監視しているまとめ対象アラームが存在していた場合
            if (!(addGroupMap.isEmpty())) {
                // 監視端末に監視されているまとめアラーム対象警報の再評価とタイムアウト分とのマージをする。
                margeAddMonNoticeInfo(conn, tmOutGroupMap, addGroupMap, inputBO, noticeInfoSetupCndList);
            }

            if (!(tmOutGroupMap.isEmpty())) {
                // 監視端末に配信するアラーム配信要求電文を作成する。
                publishNoticeInfoList.addAll(createMonNoticeInfo(conn, inputBO, publishBO,
                        maxNoticeInfoCnt, tmOutGroupMap));
            }

            // CW32-0407SI 追加開始
            // 予備端末が監視しているビルが存在していた場合
            if (!(yobiAddBilList.isEmpty())) {
                // 予備端末に監視されているまとめアラーム対象警報の再評価とタイムアウト分とのマージをする。
                margeAddYobiNoticeInfo(conn, yobiTmOutMap, yobiAddBilList, inputBO, noticeInfoSetupCndList);
            }

            if (!(yobiTmOutMap.isEmpty())) {
                if (MHH.isDebug()) {
                    MHH.debug("■予備端末用電文作成処理■ ");
                }
                // 予備端末に配信するアラーム配信要求電文を作成する。
                // 配信の仕方はピンポイントと同じビル単位の為、同メソッドを使用
                publishNoticeInfoList.addAll(createPinNoticeInfo(conn, inputBO, publishBO,
                        maxNoticeInfoCnt, yobiTmOutMap));
            }
            // CW32-0407SI 追加終了

            if (MHH.isDebug()) {
                MHH.debug("■配信ＳＶにアラーム配信要求電文送信■ ");
            }

            // 配信ＳＶへのアラーム配信要求を電文数分行う。
            for (int l = 0; l < publishNoticeInfoList.size(); l++) {

                // サーバ間通信機能（監視・対配信）に電文送信を依頼
                sendToPublishingServer((NoticeInfoPublishBO)publishNoticeInfoList.get(l));
            }

        } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "：終了");
        }
    }


    /**
     * <p>[概 要] 不正タイマチェックをします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param taskId タスクＩＤ
     * @return true  不正なタイマ
     *          false 正しいタイマ
     * @throws SQLException SQL例外の場合
     */
    private boolean checkInjstTimer(DBConnection conn , String taskId) throws SQLException {

        HintClause hint = new HintClause();
        hint.clear();
        hint.setComment("INDEX(E_ALM_TIMER E_ALM_TIMER_P) <ks:" + CLASSNAME + ":sel> ");

        WhereClause where = new WhereClause();
        where.clear();
        where.stringColumn("A_ALM_TIMER_TASK_ID").equal(taskId);

        int count = SimpleSQLExecuter.selectCount(conn, "E_ALM_TIMER", where, hint);

        if (MHH.isDebug()) {
            MHH.debug("管理されているタイマ数【" + count + "】");
        }

        if (count == 0) {
            if (MHH.isDebug()) {
                MHH.debug("不正なタイマです。");
            }
            return true;
        }

        if (MHH.isDebug()) {
            MHH.debug("正しいタイマです。");
        }

        return false;
    }

    /**
     * <p>[概 要] タイマをキャンセルします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param taskId タスクＩＤ
     * @throws SQLException SQL例外の場合
     */
    private void cancelTimer(DBConnection conn, String taskId) throws SQLException {

        // CW32-0433SI 追加開始
        // アラームタイマ管理Ｅｎよりタスクを削除する。
        HintClause hint = new HintClause();
        hint.clear();
        hint.setComment("INDEX(E_ALM_TIMER E_ALM_TIMER_P) <ks:" + CLASSNAME + ":del> ");

        WhereClause where = new WhereClause();
        where.clear();
        where.stringColumn("A_ALM_TIMER_TASK_ID").equal(taskId);

        int count = SimpleSQLExecuter.delete(conn, "E_ALM_TIMER", where, hint);

        if (MHH.isDebug()) {
            MHH.debug("アラームタイマ管理：アラームタイマ削除件数【" + count + "】");
        }
        // CW32-0433SI 追加終了

        // タスクをキャンセルする
        TimerService timer = TimerService.getInstance();
        timer.cancel(taskId, conn);
        if (MHH.isDebug()) {
            MHH.debug("タスクID:" + taskId + "のタスクをキャンセルしました。");
        }
    }

    /**
     * <p>[概 要] アラーム対象警報管理Ｅｎから警報を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn    ＤＢコネクション
     * @param noticeInfoId アラームＩＤ
     * @param keihoId      警報ＩＤ
     * @throws SQLException SQL例外の場合
     */
    public void deleteNoticeInfo(DBConnection conn , long noticeInfoId, long keihoId) throws SQLException {

        HintClause hint = new HintClause();
        hint.clear();
        // CW32-0405 SI修正行
        //hint.setComment("INDEX(E_ALM_TAISYO_MGT E_ALM_TAISYO_MGT_TEST1) <ks:" + CLASSNAME + ":del> ");
        hint.setComment("INDEX(E_ALM_TAISYO_MGT E_ALM_TAISYO_MGT_N3) <ks:" + CLASSNAME + ":del> ");

        WhereClause where = new WhereClause();
        where.clear();
        where.longColumn("A_ALM_ID").equal(noticeInfoId);
        where.longColumn("A_KEIHO_ID").equal(keihoId);

        SimpleSQLExecuter.delete(conn, "E_ALM_TAISYO_MGT", where, hint);

        if (MHH.isDebug()) {
            MHH.debug("アラーム対象警報【" + keihoId + "】削除");
        }
    }

    /**
     * <p>[概 要] 無効なアラームを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  conn    ＤＢコネクション
     * @param  inputBO 検索条件情報
     * @throws SQLException SQL例外の場合
     */
    private void deleteInvalidNoticeInfo(DBConnection conn , InputNoticeInfoBO inputBO) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("■無効アラーム削除開始■");
        }

        // 地気変化無効アラーム
        IDeleteDataAccessObject delGroundInjstDAO = new DeleteGroundInjstNoticeInfoDAO(null);
        // 時間しきい値無効アラーム
        IDeleteDataAccessObject delTimethrhldInjstDAO = new DeleteTimethrhldInjstNoticeInfoDAO(null);
        // 計測しきい値無効アラーム
        IDeleteDataAccessObject delMeasthrhldInjstDAO = new DeleteMeasthrhldInjstNoticeInfoDAO(null);
        // マクロ警報無効アラーム
        IDeleteDataAccessObject delMacroInjstDAO = new DeleteMacroInjstNoticeInfoDAO(null);
        // 通信異常無効アラーム
        IDeleteDataAccessObject delCommTrblInjstDAO = new DeleteCommTrblInjstNoticeInfoDAO(null);

        // 無効なアラームを削除
        int cntDelGround = delGroundInjstDAO.delete(conn, inputBO);
        int cntDelTimethrhld = delTimethrhldInjstDAO.delete(conn, inputBO);
        int cntDelMeasthrhld = delMeasthrhldInjstDAO.delete(conn, inputBO);
        int cntDelMacro = delMacroInjstDAO.delete(conn, inputBO);
        int cntDelCommTrbl = delCommTrblInjstDAO.delete(conn, inputBO);

        if (MHH.isDebug()) {
            MHH.debug("地気変化無効アラーム削除数【" + cntDelGround + "】");
            MHH.debug("時間しきい値無効アラーム削除数【" + cntDelTimethrhld + "】");
            MHH.debug("計測しきい値無効アラーム削除数【" + cntDelMeasthrhld + "】");
            MHH.debug("マクロ警報無効アラーム削除数【" + cntDelMacro + "】");
            MHH.debug("通信異常無効アラーム削除数【" + cntDelCommTrbl + "】");
        }
        if (MHH.isDebug()) {
            MHH.debug("■無効アラーム削除終了■");
        }
    }

    /**
     * <p>[概 要] 検索パターンフラグ値を判定します。</p>
     * <p>[詳 細] ＤＢ検索時に用いる検索パターンをアラーム条件情報の
     *            警報識別ＣＤと警報識別詳細ＣＤから判定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  setupCondBO    アラーム条件情報
     * @return 検索パターンフラグ値
     */
    private int judgeCondNoticeInfo(ResultNoticeInfoSetupCondBO setupCondBO) {

        // 警報識別ＣＤ
        int sibtCd = setupCondBO.getKeihoSibtCd();
        // 警報識別詳細ＣＤ
        int ststCd = setupCondBO.getKeihoSistCd();

        // 検索パターンフラグが１（E_SOTI）であるかを判定します。
        if (isSotiAlarmInfo(sibtCd, ststCd)) {
            return E_SOTI;
        }

        // 検索パターンフラグが２（E_XFER）であるかを判定します。
        if (isXferAlarmInfo(sibtCd, ststCd)) {
            return E_XFER;
        }

        // 検索パターンフラグが３（E_XFERUNIT）であるかを判定します。
        if (this.isUnitAlarmInfo(sibtCd, ststCd)) {
            return E_XFERUNIT;
        }

        // 検索パターンフラグが４（E_CENTERDIV）であるかを判定します。
        if (isCenterAlarmInfo(sibtCd, ststCd)) {
             return E_CENTER_DIV;
        }

        return NO_COND_ALARM;
    }

    /**
     * <p>[概 要] アラーム条件に一致する通知対象のアラーム対象警報を取得します。</p>
     * <p>[詳 細] アラーム条件に一致する条件一致警報を取得し、通知対象のアラーム対象警報と
     *            比較し、条件に一致する警報のみを取得します。条件に一致しない警報は
     *            アラーム対象警報管理Enより削除します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn    ＤＢコネクション
     * @param noticeInfoSetupCndList アラーム条件のリスト
     * @param noticeInfoTargetList アラーム通知対象のリスト
     * @param inputBO 検索条件情報
     * @return アラーム条件に一致する警報ＩＤ
     * @throws SQLException SQL例外の場合
     */
    private ArrayList getSetupCondKeihoId(DBConnection conn , ArrayList noticeInfoSetupCndList ,
            ArrayList noticeInfoTargetList , InputNoticeInfoBO inputBO) throws SQLException {

        //条件一致警報リスト
        ArrayList condKeihoList = new ArrayList();
        HashMap condKeihoMap = new HashMap();

        if (MHH.isDebug()) {
            MHH.debug("■アラーム条件判定前通知対象警報数【" + noticeInfoTargetList.size() + "】■");
        }

        // アラーム条件に一致する警報をアラーム条件数分行う。
        for (int i = 0; i < noticeInfoSetupCndList.size(); i++) {
            ResultNoticeInfoSetupCondBO resultSetupCondBO = new ResultNoticeInfoSetupCondBO();
            resultSetupCondBO = (ResultNoticeInfoSetupCondBO)noticeInfoSetupCndList.get(i);

            // 検索パターンフラグと処理対象区分を設定する。
            resultSetupCondBO.setSrhPtnFlg(judgeCondNoticeInfo(resultSetupCondBO));
            resultSetupCondBO.setProcKbnFlg(inputBO.getProcKbnFlg());
            if (MHH.isDebug()) {
                MHH.debug("検索パターンフラグ【" + resultSetupCondBO.getSrhPtnFlg() + "】");
                MHH.debug("条件区分【" + resultSetupCondBO.getJokenKbn() + "】");
            }

            // 検索条件となるアラームＩＤと処理開始日時を設定する。
            resultSetupCondBO.setNoticeInfoId(inputBO.getNoticeInfoId());
            resultSetupCondBO.setStartDt(inputBO.getStartDt());

            ISelectDataAccessObject setupCond = null;

            //アラーム設定条件の内容から、アラーム条件となっている警報ＩＤを取得する。
            // 条件区分が３（対応分類指定）の場合
            if (resultSetupCondBO.getJokenKbn() == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_SUPPORT) {
                setupCond = new SelectSupportNoticeInfoSetupCondDAO(null);
            } else {
                // 条件区分が２（装置別）の場合
                if (resultSetupCondBO.getJokenKbn() == TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_SOTI) {
                    setupCond = new SelectEquipNoticeInfoSetupCondDAO(null);
                // 条件区分が０（共通）、または１（ビル別）の場合
                } else {
                    setupCond = new SelectCommonNoticeInfoSetupCondDAO(null);
                }
            }

            // 取得結果を条件一致警報リストに設定する。
            ArrayList  condList = new ArrayList();
            condList = (ArrayList)setupCond.select(conn, resultSetupCondBO);
            for (int l = 0; l < condList.size(); l++) {
                condKeihoMap.putAll((HashMap)condList.get(l));
            }
        }

        // アラーム通知対象リストと条件一致警報リストを比較する。
        for (int j = 0; j < noticeInfoTargetList.size(); j++) {
            ResultPublishTargetNoticeInfoBO resultTgtNoticeInfoBO =
                (ResultPublishTargetNoticeInfoBO)noticeInfoTargetList.get(j);

            String keihoId = String.valueOf(resultTgtNoticeInfoBO.getKeihoId());
            // アラーム通知対象リストの警報が条件一致警報リストに存在する場合
            if ((condKeihoMap.containsKey(keihoId))) {
                // 条件一致リストに追加
                condKeihoList.add(resultTgtNoticeInfoBO);
            } else {
                // アラーム対象警報管理Ｅｎから条件不一致警報を削除
                if (MHH.isDebug()) {
                    MHH.debug("条件不一致アラーム対象警報【" + resultTgtNoticeInfoBO.getKeihoId() + "】削除");
                }
                deleteNoticeInfo(conn, inputBO.getNoticeInfoId(), resultTgtNoticeInfoBO.getKeihoId());
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("■アラーム条件判定後通知対象警報数【" + condKeihoList.size() + "】■");
        }

        return condKeihoList;
    }

    /**
     * <p>[概 要] アラームＥｎからアラーム設定情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn    ＤＢコネクション
     * @param noticeInfoId アラームＩＤ
     * @return アラーム設定情報
     * @throws SQLException SQL例外の場合
     */
    private ResultSetupNoticeInfoBO selectSetupNoticeInfo(DBConnection conn , long noticeInfoId) throws SQLException {

        ResultSetupNoticeInfoBO resultSetupBO = new ResultSetupNoticeInfoBO();

        HintClause hint = new HintClause();
        hint.clear();
        hint.setComment("INDEX(E_SYALM E_SYALM_P) <ks:" + CLASSNAME + ":sel> ");

        // select節
        SelectClause select = new SelectClause();
        select.column("A_ALM_NM");
        select.column("A_RENRAKU_NM");
        select.column("A_ALM_NAIYO");
        select.column("A_ALM_TUCHI_TIME");
        select.column("A_TUCHI_INTV");
        select.column("A_TUCHI_KAIJO");
        select.column("A_TERM_TUCHI");

        // where節
        WhereClause where = new WhereClause();
        where.clear();
        where.longColumn("A_ALM_ID").equal(noticeInfoId);

        Iterator it = SimpleSQLExecuter.select(conn, "E_SYALM", select, where, hint).iterator();

        if (it.hasNext()) {
            HashMap map = (HashMap) it.next();
            resultSetupBO.setNoticeInfoNm((String)map.get("A_ALM_NM")); //アラーム名称
            resultSetupBO.setRenrakuNm((String)map.get("A_RENRAKU_NM")); //連絡先
            resultSetupBO.setNoticeInfoNaiyo((String)map.get("A_ALM_NAIYO")); // アラーム内容
            resultSetupBO.setNoticeInfoTuchitime(((BigDecimal)map.get("A_ALM_TUCHI_TIME")).intValue()); //通知開始時間
            resultSetupBO.setNoticeInfoTuchintv(((BigDecimal)map.get("A_TUCHI_INTV")).intValue()); //繰り返し通知間隔
            resultSetupBO.setNoticeInfoTuchikaijo(((BigDecimal)map.get("A_TUCHI_KAIJO")).intValue()); //通知解除条件
            resultSetupBO.setTuchiTermSbtCd(((BigDecimal)map.get("A_TERM_TUCHI")).intValue()); //通知端末種別ＣＤ
        }

        if (MHH.isDebug()) {
            MHH.debug("アラーム設定情報【" + resultSetupBO.toString() + "】");
        }
        return resultSetupBO;
    }

    /**
     * <p>[概 要] マスク中のアラーム対象警報を判定します。</p>
     * <p>[詳 細] マスク中で復旧状態のアラーム対象警報についてのアラーム対象警報管理EnからのDB削除と
     *            マスク中で発生状態のアラーム対象警報についてのアラーム対象警報管理EnのDB更新を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param inputBO 検索条件情報
     * @throws SQLException SQL例外の場合
     */
    private void judgeMaskNoticeInfo(DBConnection conn , InputNoticeInfoBO inputBO) throws SQLException  {

        if (MHH.isDebug()) {
            MHH.debug("■マスク中アラーム対象警報処理開始■");
        }
        // マスク中で復旧状態のアラーム対象警報の削除
        DeleteMaskNoticeInfoSetupDAO delMaskNoticeInfo = new DeleteMaskNoticeInfoSetupDAO(null);
        delMaskNoticeInfo.delete(conn, inputBO);

        // マスク中で発生状態のアラーム対象警報の通知日時を更新
        UpdateMaskNoticeInfoSetupDAO updMaskNoticeInfo = new UpdateMaskNoticeInfoSetupDAO(null);
        updMaskNoticeInfo.update(conn, inputBO, true);

        if (MHH.isDebug()) {
            MHH.debug("■マスク中アラーム対象警報処理終了■");
        }
    }

    /**
     * <p>[概 要] アラーム対象警報の設備を監視している端末がピンポイント端末であるかを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param billId ビルＩＤ
     * @param pinMap ピンポイント端末監視中のアラームタイマタイムアウトビルリスト
     * @param monMap 監視端末監視中のアラームタイマタイムアウトビルリスト
     * @return true  ピンポイント端末で監視されているビル
     *          false 監視端末で監視されているビル
     * @throws SQLException SQL例外の場合
     */
    private boolean checkPinTerm(DBConnection conn , String billId, HashMap pinMap,
            HashMap monMap) throws SQLException {

        // 判定済みのピンポイント端末監視中ビルの場合
        if (pinMap.containsKey(billId)) {
            return true;
        }
        // 判定済みの監視端末監視中ビルの場合
        if (monMap.containsKey(billId)) {
            return false;
        }

        // CW32-0440SI 変更開始
        // HintClause hint = new HintClause();
        // hint.clear();
        // hint.setComment("INDEX(E_PIN_PNT  E_PIN_PNT_N2) <ks:" + CLASSNAME + ":sel> ");
        //
        // WhereClause where = new WhereClause();
        // where.clear();
        // where.stringColumn("A_BILL_ID").equal(billId);
        //
        // int count = SimpleSQLExecuter.selectCount(conn, "E_PIN_PNT", where, hint);
        InputNoticeInfoBO insBo = new InputNoticeInfoBO();
        insBo.setBillId(billId);
        SelectJudgePinTermDAO pinDAO = new SelectJudgePinTermDAO(null);
        ArrayList pinResult = (ArrayList)pinDAO.select(conn, insBo);
        int count = ((Integer)pinResult.get(0)).intValue();
        // CW32-0440SI 変更終了

        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("【" + billId + "】はピンポイント端末で監視されているビルです。");
            }
            return true;
        }

        if (MHH.isDebug()) {
            MHH.debug("【" + billId + "】は監視端末で監視されているビルです。");
        }

        return false;
    }

    /**
     * <p>[概 要] ピンポイント端末に配信するアラーム情報を作成します。</p>
     * <p>[詳 細] ピンポイント端末が監視しているビルのアラーム対象警報に対して
     *            無効アラームチェック、マスクチェック、条件不一致チェックを行い、
     *            配信対象のアラーム対象警報を抽出し、タイムアウト配信対象のアラーム対象ビルリスト
     *            にマージします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn    ＤＢコネクション
     * @param tmOutPinMap ピンポイント端末に監視されているビルリスト（タイムアウトアラーム）
     * @param addPinBillList ピンポイント端末に監視されているビルリスト（まとめアラーム）
     * @param inputBO 検索条件情報
     * @param condList アラーム条件設定リスト
     * @throws SQLException SQL例外の場合
     */
    private void margeAddPinNoticeInfo(DBConnection conn , HashMap tmOutPinMap, ArrayList addPinBillList,
            InputNoticeInfoBO inputBO, ArrayList condList) throws SQLException {

        // ピンポイント端末を設定
        inputBO.setKTermSbt(KTermSbtConstants.PINPOINT);

        HashMap addPinBilMap = new HashMap();

        // ピンポイント端末に属するビル毎にまとめアラーム対象警報を取得する。
        for (int i = 0; i < addPinBillList.size(); i++) {
            ArrayList publishPinTermList = new ArrayList();
            // まとめアラーム対象警報リスト
            ArrayList addNoticeInfoList = new ArrayList();

            HashMap pinTermBilMap = (HashMap)addPinBillList.get(i);
            // ビルＩＤ取得
            String pinTermBilId = (String)pinTermBilMap.get("A_BILL_ID");

            if (MHH.isDebug()) {
                MHH.debug("ビルＩＤ【" + inputBO.getBillId() + "】");
            }

            // 入力情報にビルＩＤ設定
            inputBO.setBillId(pinTermBilId);

            // ビルに属する無効アラーム対象警報を削除する。
            deleteInvalidNoticeInfo(conn, inputBO);

            // マスク中のアラーム対象警報を判定
            judgeMaskNoticeInfo(conn, inputBO);

            // 追加アラーム配信対象警報取得
            SelectAddNoticeInfoDAO selAddNoticeInfoTerm = new SelectAddNoticeInfoDAO(null);
            addNoticeInfoList = (ArrayList)selAddNoticeInfoTerm.select(conn, inputBO);

            // アラーム配信対象警報が存在しない場合
            if (addNoticeInfoList.isEmpty()) {
                continue;
            }

            // アラーム条件に一致する通知対象のまとめアラーム対象警報を取得。
            publishPinTermList =
                (ArrayList)getSetupCondKeihoId(conn, condList, addNoticeInfoList, inputBO);

            if (MHH.isDebug()) {
                MHH.debug("ビルＩＤ【" + inputBO.getBillId() + "】の追加アラーム数" + publishPinTermList.size() + "件");
            }

            addPinBilMap.put(pinTermBilId, publishPinTermList);
        }

        Iterator addPinBilMapItr = addPinBilMap.keySet().iterator();
        // 取得したビル毎のまとめアラーム対象警報情報をタイムアウト分のアラーム対象警報情報にマージする。
        while (addPinBilMapItr.hasNext()) {
            String addBilId = (String)addPinBilMapItr.next();
            ArrayList pinMargeList = new ArrayList();
            if (tmOutPinMap.containsKey(addBilId)) {
                pinMargeList = (ArrayList)tmOutPinMap.get(addBilId);
                pinMargeList.addAll((ArrayList)addPinBilMap.get(addBilId));
            } else {
                tmOutPinMap.put(addBilId, (ArrayList)addPinBilMap.get(addBilId));
            }
        }
    }

    /**
     * <p>[概 要] ピンポイント端末へのアラーム配信対象となる警報の電文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn    ＤＢコネクション
     * @param inputBO 検索条件情報
     * @param publishBO アラーム配信要求電文ヘッダ情報
     * @param cntMax 最大配信警報数
     * @param pinBilMap ピンポイント端末に配信するアラーム配信対象ビルリスト
     * @return アラーム配信要求電文
     * @throws SQLException SQL例外の場合
     */
    private ArrayList createPinNoticeInfo(DBConnection conn, InputNoticeInfoBO inputBO,
            NoticeInfoPublishBO publishBO, int cntMax, HashMap pinBilMap) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("■アラーム配信要求電文（ピンポイント）作成処理開始■");
        }

        int keihoCnt = 0;
        ArrayList publishList = new ArrayList();

        Iterator noticeInfoItr = pinBilMap.keySet().iterator();
        // ビル毎にアラーム対象警報の配信要求電文リスト作成
        while (noticeInfoItr.hasNext()) {
            ArrayList keihoList = new ArrayList();
            ArrayList noticeList = (ArrayList)pinBilMap.get(noticeInfoItr.next());
            Iterator noticeListItr = noticeList.iterator();
            // アラーム対象警報リスト電文情報を取得
            keihoList.addAll(createNoticeInfoList(conn, noticeListItr));

            Iterator keihoItr = keihoList.iterator();

            NoticeInfoPublishBO newPublishBO = new NoticeInfoPublishBO();
            newPublishBO = (NoticeInfoPublishBO)publishBO.headerClone();

            // 警報毎にアラーム対象警報情報をアラーム配信要求電文の警報リストに設定する。
            while (keihoItr.hasNext()) {
                newPublishBO.addNoticeInfoPublishList((NoticeInfoPublishListBO)keihoItr.next());
                keihoCnt++;

                // アラーム対象警報リストの終わり、または最大配信警報数に達した場合
                if (!(keihoItr.hasNext()) || (keihoCnt == cntMax)) {
                    keihoCnt = 0;
                    publishList.add(newPublishBO);
                    // 初期化とヘッダ情報を再度設定
                    newPublishBO = new NoticeInfoPublishBO();
                    newPublishBO = (NoticeInfoPublishBO)publishBO.headerClone();
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("■アラーム配信要求電文（ピンポイント）作成処理終了■");
        }

        return publishList;
    }

    /**
     * <p>[概 要] 監視端末端末に配信するアラーム配信要求電文を作成します。</p>
     * <p>[詳 細] 監視端末が監視しているビルのアラーム対象警報に対して
     *            無効アラームチェック、マスクチェック、条件不一致チェックを行い、
     *            配信対象のアラーム対象警報を抽出し、タイムアウト配信対象のアラーム対象ビルリスト
     *            にマージします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn    ＤＢコネクション
     * @param tmOutMonMap 監視端末に監視されている端末グループリスト（タイムアウトアラーム）
     * @param addMonMap 監視端末に監視されている端末グループリスト（まとめアラーム）
     * @param inputBO 検索条件情報
     * @param condList アラーム条件設定リスト
     * @throws SQLException SQL例外の場合
     */
    private void margeAddMonNoticeInfo(DBConnection conn, HashMap tmOutMonMap,
            HashMap addMonMap, InputNoticeInfoBO inputBO, ArrayList condList) throws SQLException {

        // 監視端末種別を設定
        inputBO.setKTermSbt(KTermSbtConstants.MONITORING);

        Iterator addGroupItr =  addMonMap.keySet().iterator();
        // グループ毎にビルと警報をまとめるＭＡＰ
        HashMap monGroupMap = new HashMap();

        // グループＩＤ毎に処理
        while (addGroupItr.hasNext()) {
            // グループビルリスト
            ArrayList editBilList = new ArrayList();
            ArrayList groupKeihoList = new ArrayList();
            // まとめアラーム対象警報リスト
            ArrayList addNoticeInfoList = new ArrayList();
            // 配信アラーム対象警報リスト
            ArrayList publishMonList = new ArrayList();
            String groupId = (String)addGroupItr.next();

            if (MHH.isDebug()) {
                MHH.debug("グループＩＤ【" + groupId + "】");
            }

            // グループＩＤをキーにグループＩＤに属するビルのリストを取得
            editBilList = (ArrayList)addMonMap.get(groupId);

            // グループに属するビルに対して、無効アラームとマスク中アラームの評価を行う。
            for (int i = 0; i < editBilList.size(); i++) {
                HashMap editBilmap = (HashMap)editBilList.get(i);

                // ビルＩＤを入力情報に設定
                inputBO.setBillId((String)editBilmap.get("A_BILL_ID"));

                if (MHH.isDebug()) {
                    MHH.debug("ビルＩＤ【" + inputBO.getBillId() + "】");
                }

                // ビルに属する無効アラーム対象警報を削除する。
                deleteInvalidNoticeInfo(conn, inputBO);

                // マスク中のアラーム対象警報を判定
                judgeMaskNoticeInfo(conn, inputBO);
            }

            // まとめアラーム配信対象警報取得
            SelectAddNoticeInfoDAO selAddNoticeInfoTerm = new SelectAddNoticeInfoDAO(null);
            addNoticeInfoList = (ArrayList)selAddNoticeInfoTerm.select(conn, inputBO);

            // アラーム配信対象警報が存在しない場合
            if (addNoticeInfoList.isEmpty()) {
                continue;
            }

            // アラーム条件に一致する通知対象のまとめアラーム対象警報を取得。
            publishMonList =
                (ArrayList)getSetupCondKeihoId(conn, condList, addNoticeInfoList, inputBO);

            if (MHH.isDebug()) {
                MHH.debug("グループＩＤ【" + groupId + "】の追加アラーム数" + publishMonList.size() + "件");
            }


            HashMap groupBilMap = new HashMap();
            Iterator groupBilItr = publishMonList.iterator();

            // 取得したまとめアラーム対象警報をビル毎にまとめます。
            while (groupBilItr.hasNext()) {
                ResultPublishTargetNoticeInfoBO resultBO = new ResultPublishTargetNoticeInfoBO();
                ArrayList groupBilList = new ArrayList();
                resultBO = (ResultPublishTargetNoticeInfoBO)groupBilItr.next();
                // ビルＩＤをキーに、そのビルに属するアラーム対象警報をＭＡＰに格納する。
                if (groupBilMap.containsKey(resultBO.getBillId())) {
                    // 一回取り出して入れなおし
                    groupBilList = (ArrayList)groupBilMap.get(resultBO.getBillId());
                    groupBilList.add(resultBO);
                } else {
                    groupBilList.add(resultBO);
                    groupBilMap.put(resultBO.getBillId(), groupBilList);
                }
            }

            monGroupMap.put(groupId, groupBilMap);
        }

        Iterator addMonGroupMapItr = monGroupMap.keySet().iterator();
        // 取得したビル毎のまとめアラーム対象警報情報をタイムアウト分のアラーム対象警報情報にマージする。
        while (addMonGroupMapItr.hasNext()) {
            String addGroupId = (String)addMonGroupMapItr.next();
            ArrayList monMargeList = new ArrayList();
            HashMap tmOutBilMonMap = new HashMap();
            HashMap addBilMonMap = new HashMap();

            // まとめアラームの属するグループＩＤがタイムアウトアラーム情報のＭＡＰのキーとして存在する場合
            if (tmOutMonMap.containsKey(addGroupId)) {
                addBilMonMap = (HashMap)monGroupMap.get(addGroupId);

                Iterator addBilMonMapItr = addBilMonMap.keySet().iterator();
                tmOutBilMonMap = (HashMap)tmOutMonMap.get(addGroupId);

                // まとめアラームのビル分処理を行う
                while (addBilMonMapItr.hasNext()) {

                    String addBilId = (String)addBilMonMapItr.next();
                    // まとめのグループに属するビルがタイムアウトアラームに存在する場合
                    if (tmOutBilMonMap.containsKey(addBilId)) {
                        monMargeList = (ArrayList)tmOutBilMonMap.get(addBilId);
                        monMargeList.addAll((ArrayList)addBilMonMap.get(addBilId));
                    // まとめのグループに属するビルがタイムアウトアラームに存在しない場合
                    } else {
                        monMargeList = (ArrayList)addBilMonMap.get(addBilId);
                        tmOutBilMonMap.put(addBilId, monMargeList);
                    }
                }

            // まとめアラームのグループＩＤがタイムアウトアラーム情報のＭＡＰのキーとして存在しない場合
            } else {
                addBilMonMap = (HashMap)monGroupMap.get(addGroupId);

                Iterator addBilMonMapItr = addBilMonMap.keySet().iterator();

                // まとめアラームのビル分処理を行う
                while (addBilMonMapItr.hasNext()) {
                    String addBilId = (String)addBilMonMapItr.next();
                    monMargeList = (ArrayList)addBilMonMap.get(addBilId);
                    tmOutBilMonMap.put(addBilId, monMargeList);
                }
                tmOutMonMap.put(addGroupId, tmOutBilMonMap);
            }
        }
    }



    /**
    * <p>[概 要] 監視端末へのアラーム配信対象となる警報の電文を作成します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param conn    ＤＢコネクション
    * @param inputBO 検索条件情報
    * @param publishBO アラーム配信要求電文ヘッダ情報
    * @param cntMax 最大配信警報数
    * @param monGroupMap 監視端末に配信するアラーム配信対象グループリスト
    * @return アラーム配信要求電文
    * @throws SQLException SQL例外の場合
    */
   private ArrayList createMonNoticeInfo(DBConnection conn, InputNoticeInfoBO inputBO,
           NoticeInfoPublishBO publishBO, int cntMax, HashMap monGroupMap) throws SQLException {

       if (MHH.isDebug()) {
           MHH.debug("■アラーム配信要求電文（監視端末）作成処理開始■");
       }

       int keihoCnt = 0;
       ArrayList publishList = new ArrayList();

       Iterator monGroupMapItr = monGroupMap.keySet().iterator();

       // 端末グループ毎に処理を行う。
       while (monGroupMapItr.hasNext()) {

           // 端末グループＩＤ取得
           String groupId = (String)monGroupMapItr.next();

           // 配信電文ヘッダ情報として端末グループＩＤを設定
           publishBO.setTermGID(Long.parseLong(groupId));
           // 端末グループに属するビルをまとめたＭＡＰを取得する。
           HashMap monBilListMap = (HashMap)monGroupMap.get(groupId);
           ArrayList monNoticeInfoList = new ArrayList();
           Iterator monBilListItr = monBilListMap.keySet().iterator();
           while (monBilListItr.hasNext()) {
               String monbilId = (String)monBilListItr.next();
               ArrayList monGroupBilList = (ArrayList)monBilListMap.get(monbilId);
               Iterator monGroupBilListItr = monGroupBilList.iterator();
               // 端末グループに属するビルリストを渡し、各アラームの電文リスト情報を作成する。
               monNoticeInfoList.addAll(createNoticeInfoList(conn, monGroupBilListItr));
           }

           Iterator monNoticeInfoItr = monNoticeInfoList.iterator();

           NoticeInfoPublishBO newPublishBO = new NoticeInfoPublishBO();
           newPublishBO = (NoticeInfoPublishBO)publishBO.headerClone();

           // 警報毎にアラーム対象警報情報をアラーム配信要求電文の警報リストに設定する。
           while (monNoticeInfoItr.hasNext()) {
               newPublishBO.addNoticeInfoPublishList((NoticeInfoPublishListBO)monNoticeInfoItr.next());
               keihoCnt++;

               // アラーム対象警報リストの終わり、または最大配信警報数に達した場合
               if (!(monNoticeInfoItr.hasNext()) || (keihoCnt == cntMax)) {
                   keihoCnt = 0;
                   publishList.add(newPublishBO);
                   // 初期化とヘッダ情報を再度設定
                   newPublishBO = new NoticeInfoPublishBO();
                   newPublishBO = (NoticeInfoPublishBO)publishBO.headerClone();
               }
           }
       }
       if (MHH.isDebug()) {
           MHH.debug("■アラーム配信要求電文（監視端末）作成処理終了■");
       }

       return publishList;
   }


    /**
     * <p>[概 要] アラーム配信対象となる警報の電文リストを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn    ＤＢコネクション
     * @param itr アラーム通知対象警報のリスト
     * @return アラーム条件に一致する通知対象のアラーム対象警報
     * @throws SQLException SQL例外の場合
     */
    private ArrayList createNoticeInfoList(DBConnection conn , Iterator itr) throws SQLException {

        ArrayList publishList = new ArrayList();

        // アラーム配信対象の警報数分
        while (itr.hasNext()) {

            NoticeInfoPublishListBO publishListBO = new NoticeInfoPublishListBO();

            // 装置情報リスト
            ArrayList editEquipList = new ArrayList();
            // ビル情報リスト
            ArrayList editNoticeInfoBilList = new ArrayList();

            ResultPublishTargetNoticeInfoBO editNoticeInfoBO = new ResultPublishTargetNoticeInfoBO();

            TokuiInfoUmuInputBO inputTokuiBO = new TokuiInfoUmuInputBO();
            ArrayList tokuiInfoList = new ArrayList();

            TokuiInfoUmuInputBO tokuiInputBO = new TokuiInfoUmuInputBO();
            NoticeInfoManageTokuiBO resultTokuiBO = new NoticeInfoManageTokuiBO();

            editNoticeInfoBO = (ResultPublishTargetNoticeInfoBO)itr.next();

            // 警報、ビル情報取得検索条件用のＢＯにビルＩＤ設定
            EditInfoAlarmBO editInfoBO = new EditInfoAlarmBO();
            editInfoBO.setBillId(editNoticeInfoBO.getBillId());
            editInfoBO.setKeihoSibtCd(editNoticeInfoBO.getKeihoSibtCd());
            editInfoBO.setKeihoSistCd(editNoticeInfoBO.getKeihoSistCd());
            editInfoBO.setSotiId(editNoticeInfoBO.getSotiId());

            // 装置情報取得
            EquipinfoGetBO editEquipBO = new EquipinfoGetBO();
            editEquipBO = sotiInfoGet(conn, editInfoBO);

            // 装置情報が存在しない場合
            if (editEquipBO == null) {
                continue;
            }

            // 警報、ビル情報取得
            BillInfoGetBO editNoticeInfoBillBO = new BillInfoGetBO();
            SelectNoticeInfoBillInfoDAO selNoticeInfoBill = new SelectNoticeInfoBillInfoDAO(null);
            editNoticeInfoBilList = (ArrayList)selNoticeInfoBill.select(conn, editInfoBO);

            // 警報、ビル情報が存在しない場合
            if (editNoticeInfoBilList.isEmpty()) {
                continue;
            }

            // 警報、ビル情報
            editNoticeInfoBillBO = (BillInfoGetBO)editNoticeInfoBilList.get(0);

            publishListBO.setTaisyoID(editNoticeInfoBO.getTaisyoId()); //アラーム対象警報管理ＩＤ
            publishListBO.setKeihoID(editNoticeInfoBO.getKeihoId()); //警報ＩＤ
            publishListBO.setEigyoCD(editNoticeInfoBO.getEigyoCd()); //県域支店ＣＤ
            publishListBO.setEigyoNM(editNoticeInfoBillBO.getEisyoNm()); //県域支店名称
            publishListBO.setScCD(editNoticeInfoBillBO.getScCd()); //サービスセンタＣＤ
            publishListBO.setScNM(editNoticeInfoBillBO.getScNm()); //サービスセンタ名称
            publishListBO.setBillID(editNoticeInfoBO.getBillId()); //ビルＩＤ
            publishListBO.setBillNM(editNoticeInfoBillBO.getBillNm()); //ビル名称
            publishListBO.setBillKNM(editNoticeInfoBillBO.getBillKnm()); //ビル詠み仮名称
            publishListBO.setBillRank(editNoticeInfoBillBO.getBillRank()); //ビルランク記号
            publishListBO.setBillsisanNM(editNoticeInfoBillBO.getSisanNm()); //ビル資産管理会社名称
            publishListBO.setFloorCD(editEquipBO.getFloorCd()); //設置フロアＣＤ
            publishListBO.setFloorNM(editEquipBO.getFloorNm()); //設置フロア名称
            publishListBO.setKikiCD(editEquipBO.getKikiCd()); //機器品名ＣＤ
            publishListBO.setSotinameCOM(editEquipBO.getSotinmKyoyu()); //監視装置名称（共有）
            publishListBO.setSotiName(editEquipBO.getSotinmKobetu()); //監視装置名称（個別）
            publishListBO.setGoKi(editEquipBO.getSotiGoki()); //号器
            publishListBO.setSotisisanNM(editEquipBO.getSisannmSoti()); //装置資産管理会社名称
            publishListBO.setKeihousbtCD(editNoticeInfoBO.getKeihousbtCd()); //警報種別ＣＤ
            publishListBO.setKeihousbtNM(editNoticeInfoBO.getKeihousbtNm()); //警報種別名称
            publishListBO.setKeihouCD(editNoticeInfoBO.getKeihouCd()); //警報内容ＣＤ
            publishListBO.setKeihouNM(editNoticeInfoBO.getKeihouNm()); //警報内容名称
            publishListBO.setNoticeTime(systemDateGet()); //通知日時
            publishListBO.setSotiID(editNoticeInfoBO.getSotiId()); //監視装置ＩＤ

            // 特異情報取得用検索パラメータ設定
            tokuiInputBO.setBillId(publishListBO.getBillID());
            tokuiInputBO.setEigyoCd(publishListBO.getEigyoCD());
            tokuiInputBO.setScCd(publishListBO.getScCD());
            tokuiInputBO.setSotiId(publishListBO.getSotiID());
            tokuiInputBO.setKeihousbtCd(editNoticeInfoBO.getKeihousbtCd());
            tokuiInputBO.setKeihouCd(editNoticeInfoBO.getKeihouCd());
            tokuiInputBO.setKeihoSibtCd(editNoticeInfoBO.getKeihoSibtCd());
            tokuiInputBO.setKeihoSistCd(editNoticeInfoBO.getKeihoSistCd());

            // ビル・装置・警報特異情報取得
            resultTokuiBO = tokuiInfoGet(conn, tokuiInputBO);

            publishListBO.setBillTokui(resultTokuiBO.getBillTokui()); //ビル特異情報有無
            publishListBO.setSotiTokui(resultTokuiBO.getSotiTokui()); //装置特異情報有無
            publishListBO.setKeihoTokui(resultTokuiBO.getKeihoTokui()); //警報特異情報有無

            // アラーム配信要求電文にアラーム配信警報の電文リストを追加
            publishList.add(publishListBO);

        }
        return publishList;
    }

    /**
     * <p>[概 要] 予備端末に配信するアラーム情報を作成します。</p>
     * <p>[詳 細] 予備端末が監視しているビルのアラーム対象警報に対して
     *            無効アラームチェック、マスクチェック、条件不一致チェックを行い、
     *            配信対象のアラーム対象警報を抽出し、タイムアウト配信対象のアラーム対象ビルリスト
     *            にマージします。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CW32-0407SI 新規作成</p>
     * @param conn    ＤＢコネクション
     * @param tmOutYobiMap 予備端末に監視されているビルリスト（タイムアウトアラーム）
     * @param addYobiBillList 予備端末に監視されているビルリスト（まとめアラーム）
     * @param inputBO 検索条件情報
     * @param condList アラーム条件設定リスト
     * @throws SQLException SQL例外の場合
     */
    private void margeAddYobiNoticeInfo(DBConnection conn , HashMap tmOutYobiMap, ArrayList addYobiBillList,
            InputNoticeInfoBO inputBO, ArrayList condList) throws SQLException {

        // 予備端末の検索だが監視端末と同等の処理を行う為、監視端末を設定する。
        inputBO.setKTermSbt(KTermSbtConstants.MONITORING);

        HashMap addYobiBilMap = new HashMap();

        // 予備端末に属するビル毎にまとめアラーム対象警報を取得する。
        for (int i = 0; i < addYobiBillList.size(); i++) {
            ArrayList publishYobiTermList = new ArrayList();
            // まとめアラーム対象警報リスト
            ArrayList addNoticeInfoList = new ArrayList();

            HashMap yobiTermBilMap = (HashMap)addYobiBillList.get(i);
            // ビルＩＤ取得
            String yobiTermBilId = (String)yobiTermBilMap.get("A_BILL_ID");

            if (MHH.isDebug()) {
                MHH.debug("予備端末用：ビルＩＤ【" + inputBO.getBillId() + "】");
            }

            // 入力情報にビルＩＤ設定
            inputBO.setBillId(yobiTermBilId);

            // ビルに属する無効アラーム対象警報を削除する。
            deleteInvalidNoticeInfo(conn, inputBO);

            // マスク中のアラーム対象警報を判定
            judgeMaskNoticeInfo(conn, inputBO);

            // 追加アラーム配信対象警報取得
            SelectAddNoticeInfoDAO selAddNoticeInfoTerm = new SelectAddNoticeInfoDAO(null);
            addNoticeInfoList = (ArrayList)selAddNoticeInfoTerm.select(conn, inputBO);

            // アラーム配信対象警報が存在しない場合
            if (addNoticeInfoList.isEmpty()) {
                continue;
            }

            // アラーム条件に一致する通知対象のまとめアラーム対象警報を取得。
            publishYobiTermList =
                (ArrayList)getSetupCondKeihoId(conn, condList, addNoticeInfoList, inputBO);

            if (MHH.isDebug()) {
                MHH.debug("予備端末：ビルＩＤ【" + inputBO.getBillId() + "】の追加アラーム数" + publishYobiTermList.size() + "件");
            }
            addYobiBilMap.put(yobiTermBilId, publishYobiTermList);
        }

        Iterator addYobiBilMapItr = addYobiBilMap.keySet().iterator();
        // 取得したビル毎のまとめアラーム対象警報情報をタイムアウト分のアラーム対象警報情報にマージする。
        while (addYobiBilMapItr.hasNext()) {
            String addBilId = (String)addYobiBilMapItr.next();
            ArrayList yobiMargeList = new ArrayList();
            if (tmOutYobiMap.containsKey(addBilId)) {
                yobiMargeList = (ArrayList)tmOutYobiMap.get(addBilId);
                yobiMargeList.addAll((ArrayList)addYobiBilMap.get(addBilId));
            } else {
                tmOutYobiMap.put(addBilId, (ArrayList)addYobiBilMap.get(addBilId));
            }
        }
    }

    /**
     * <p>[概 要] アラーム対象警報のまとめを実施するかについて判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CW32-0512SI 新規作成</p>
     * @param resultSetupNoticeInfoBO    ＤＢコネクション
     * @return true  アラーム対象警報まとめ対象
     *          false アラーム対象警報まとめ対象外
     */
    private boolean isAddTarget(ResultSetupNoticeInfoBO resultSetupNoticeInfoBO) {

        boolean addTargetFlg = true;

        // アラーム通知時間が０（即時通知）でかつ、アラーム通知間隔が０（繰り返し無し）の場合
        // アラームまとめ処理は実施しない。
        if (resultSetupNoticeInfoBO.getNoticeInfoTuchitime() == IMD_NOTICE
                && resultSetupNoticeInfoBO.getNoticeInfoTuchintv() == NO_INTVAL) {
            addTargetFlg = false;
        }

        return addTargetFlg;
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
