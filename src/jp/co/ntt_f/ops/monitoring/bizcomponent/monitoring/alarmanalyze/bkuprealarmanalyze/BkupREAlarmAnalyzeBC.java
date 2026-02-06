package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.bkuprealarmanalyze;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.BkeiFlgConstants;
import jp.co.ntt_f.ops.common.constants.EnsikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.HoudenFlgConstants;
import jp.co.ntt_f.ops.common.constants.HoudenmatiFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
//v3_1-43 追加開始
import jp.co.ntt_f.ops.common.constants.MainDuringTrblFlagConstants;
//v3_1-43 追加終了
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ReSikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.SikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.TaiocyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenmatiFlgConstants;
import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
import jp.co.ntt_f.ops.common.constants.YokukaiSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.BkupREAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzeentry.AlarmIdNumGetBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.bkuprecomalarmanalyze.BkupREComAlarmEntryDeleteBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.publishcomm.MsgSendReqPublishingBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmpublishing.changemonitoralarm.ChangeMonitorAlarmBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
// CWK2-0298 SI4 追加行
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.SupportAlarmAnalyzeLoadBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.SendMessageKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditBkupREAlarmInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 簡易ＲＥ警報分析機能ビジネスコンポーネントです。</p>
 * <p>[詳 細] 簡易ＲＥ警報分析処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/05/15 CWK2-0298 SI4 対応。</p>
 * <p>[履 歴] 2007/11/6 v3_1-43 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 * @author 2006/05/15 伴 宏瑛 CWK2-0298 SI4 バグ修正
 * @author 2007/11/06 宮澤 宇寛 v3_1-43 変更
 */
public final class BkupREAlarmAnalyzeBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkupREAlarmAnalyzeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 簡易ＲＥ警報分析機能をコンテキストにマッピングする際のキーです。
     */
    public static final String BKUP_RE_ALARM_ANALYZE = "BKUP_RE_ALARM_ANALYZE";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易ＲＥ警報分析処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(BkupREAlarmAnalyzeBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     */
    public BkupREAlarmAnalyzeBC(BusinessComponentContext newContext) {
        super(newContext);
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
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext newContext)
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {

            //コネクション取得
            DBConnection conn = (DBConnection) newContext.get(DB_CONNECTION_KEY);

            //通信サーバから送信された警報情報電文を受信
            MsgAlarmInfoBO msgAlarmInfoBO =
                (MsgAlarmInfoBO) newContext.get(IEisMessage.RECEIVED_MESSAGE_KEY);

            if (MHH.isDebug()) {
                MHH.debug("警報情報電文受信：" + msgAlarmInfoBO.toString());
            }

            IBusinessComponent bc = null;
            bc = new BkRETargetServerJudgeBC(newContext);
            bc.action();

            // 時計情報よりタイムスタンプを生成
            SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");
            format.setLenient(false);
            Date date = format.parse(msgAlarmInfoBO.getClockInfo().getValue(), new ParsePosition(0));
            Timestamp ts = new Timestamp(date.getTime());

            //Ｍ系通信異常判定のため警報情報電文から警報情報（簡易ＲＥ）グループを取得
            BkupREAlarmInfoBO bkupRE =
                (BkupREAlarmInfoBO) msgAlarmInfoBO.getAlarmInfoList().get(0);

            //Ｍ系通信異常判定処理実行
            //検索ＢＯ設定しコンテキスト設定
            CommTrblEquipSelectBO equipSelectBO = new CommTrblEquipSelectBO();
            equipSelectBO.setBkupREId(bkupRE.getSotiId().getValue());
            newContext.put(CommTrblEquipSelectBO.COMM_TRBL_SELECT, equipSelectBO);
            bc = new CommTrblJudegBC(newContext);
            bc.action();

            //警報ＩＤ件数が設定されたＢＯを取得
            equipSelectBO =
                (CommTrblEquipSelectBO) newContext.get(CommTrblEquipSelectBO.COMM_TRBL_COUNT);

            //警報ＩＤ件数によりＢ系マスクフラグを設定
            int bkeiFlg = NullValueConstants.INT_NULL;

            //v3_1-43 追加開始
            ///警報ＩＤ件数によりＭ系異常中フラグを設定
            int mTrblFlg = NullValueConstants.INT_NULL;
            //v3_1-43 追加終了

            //該当データあり⇒Ｂ系マスク中フラグ：０（通常）
            if (equipSelectBO.getKeihoIdCount() != 0) {
                bkeiFlg = BkeiFlgConstants.FLG_GENERAL;

                //v3_1-43 追加開始
                //警報情報のＭ系異常中フラグに「２：Ｂ系監視中」を設定
                mTrblFlg = MainDuringTrblFlagConstants.BKUP_MONITORING;
                //v3_1-43 追加終了

            //該当データなし⇒Ｂ系マスクフラグ：１（マスク中）
            } else if (equipSelectBO.getKeihoIdCount() == 0) {
                bkeiFlg = BkeiFlgConstants.FLG_MASK;

                //v3_1-43 追加開始
                //警報情報のＭ系異常中フラグに「０（通常）」を設定
                mTrblFlg = MainDuringTrblFlagConstants.NORMAL;
                //v3_1-43 追加終了
            }

            //編集用警報電文
            EditMsgAlarmInfoBO editMsgAlarmInfoBO = new EditMsgAlarmInfoBO();
            //東西ＯＰＣ識別ＣＤ設定
            editMsgAlarmInfoBO.setOpcSbtCd(msgAlarmInfoBO.getOpcSbtCd().getValue());

            // 電文に設定するＢ系マスク中フラグ
            int setBkeiFlg = NullValueConstants.INT_NULL;

            //v3_1-43 追加開始
            //電文に設定するＭ系異常中フラグ
            int setmTrblFlg = NullValueConstants.INT_NULL;
            //v3_1-43 追加終了

            for (int i = 0; i < msgAlarmInfoBO.getAlarmInfoList().size(); i++) {

                EditBkupREAlarmInfoBO editBkupREAlarmInfoBO = new EditBkupREAlarmInfoBO();

                //警報情報電文から警報情報（簡易ＲＥ）グループを取得
                BkupREAlarmInfoBO bkupREAlarmInfoBO =
                    (BkupREAlarmInfoBO) msgAlarmInfoBO.getAlarmInfoList().get(i);

                //発生中警報の発生・復旧状態を取得
                GenRestStatUdgenSelectBO statUdgenSelectBO = new GenRestStatUdgenSelectBO();
                statUdgenSelectBO.setBilId(bkupREAlarmInfoBO.getBillId().getValue());
                statUdgenSelectBO.setSotiId(bkupREAlarmInfoBO.getSotiId().getValue());
                statUdgenSelectBO.setKeihouCd(bkupREAlarmInfoBO.getKeihouCd().getValue());
                statUdgenSelectBO.setKeihouSbtCd(bkupREAlarmInfoBO.getKeihouSbtCd().getValue());
                statUdgenSelectBO.setKeihoSibtCd(bkupREAlarmInfoBO.getKeihoSibtCd().getValue());
                statUdgenSelectBO.setKeihoSistCd(bkupREAlarmInfoBO.getKeihoSistCd().getValue());
                GenRestStatUdgenSelectDAO statUdgenSelectDAO = new GenRestStatUdgenSelectDAO();
                List statList = (List) statUdgenSelectDAO.select(conn, statUdgenSelectBO);

                setBkeiFlg = bkeiFlg;

                //v3_1-43 追加開始
                setmTrblFlg = mTrblFlg;
                //v3_1-43 追加終了

                //発生中警報に存在しない場合
                if (statList.isEmpty()) {

                    //発生・復旧フラグ ＝ 発生 ならば、判定後発生・復旧フラグ ⇒ 発生 とする
                    if (bkupREAlarmInfoBO.getHeHuFlg().isGen()) {
                        editBkupREAlarmInfoBO.setHanteiHeHuFlg(HeHuFlgConstants.GENERATING);
                    }

                //発生中警報に存在する場合
                } else {
                    statUdgenSelectBO = (GenRestStatUdgenSelectBO) statList.get(0);

                    //発生・復旧フラグ ＝ 復旧 ならば、判定後発生・復旧フラグ ⇒ 復旧 とする
                    if (bkupREAlarmInfoBO.getHeHuFlg().isRest()) {
                        editBkupREAlarmInfoBO.setHanteiHeHuFlg(HeHuFlgConstants.RESTORATION);
                        //発生中警報ＩＤ設定
                        editBkupREAlarmInfoBO.setHAKeihoId(statUdgenSelectBO.getKeihoId());
                    }

                    // 発生中警報のＢ系マスクフラグがマスク中でない場合
                    if (statUdgenSelectBO.getBkeiFlg() == BkeiFlgConstants.FLG_GENERAL) {
                        setBkeiFlg = BkeiFlgConstants.FLG_GENERAL;
                    }
                }
                // 警報種別ＣＤが通信異常の場合は無条件でＢ系マスク中フラグを通常で設定する
                if (bkupREAlarmInfoBO.getKeihouSbtCd().isCommTrbl()) {
                    setBkeiFlg = BkeiFlgConstants.FLG_GENERAL;

                    //v3_1-43 追加開始
                    //警報種別ＣＤが通信異常の場合は無条件でＭ系異常中フラグに２を設定する
                    setmTrblFlg = MainDuringTrblFlagConstants.BKUP_MONITORING;
                    //v3_1-43 追加終了
                }

                //各警報情報を編集
                editBkupREAlarmInfoBO.setAlarmInfoGroup(bkupREAlarmInfoBO);
                editBkupREAlarmInfoBO.setTourokuMdt(ts);
                editBkupREAlarmInfoBO.setTidenmatiFlg(TidenmatiFlgConstants.FLG_NOT_WAIT);
                editBkupREAlarmInfoBO.setTidenMskcFlg(TidenMskcFlgConstants.FLG_GENERAL);
                editBkupREAlarmInfoBO.setKeihoMskcFlg(KeihoMskcFlgConstants.NOMAL);
                editBkupREAlarmInfoBO.setBkeiFlg(setBkeiFlg);
                editBkupREAlarmInfoBO.setReSikenFlg(ReSikenFlgConstants.FLAG_OFF);
                editBkupREAlarmInfoBO.setSikenFlg(SikenFlgConstants.FLAG_OFF);
                editBkupREAlarmInfoBO.setEnSikenFlg(EnsikenFlgConstants.FLG_NON_TEST);
                editBkupREAlarmInfoBO.setTushincFlg(TushinCFlgConstants.NORMAL);
                editBkupREAlarmInfoBO.setHoudenmatiFlg(HoudenmatiFlgConstants.NOT_HOUDEN_MATI);
                editBkupREAlarmInfoBO.setHoudenFlg(HoudenFlgConstants.GENERAL);
                editBkupREAlarmInfoBO.setTaiocyuFlg(TaiocyuFlgConstants.FLG_BEFORE);
                editBkupREAlarmInfoBO.setYokukaiSbtCd(YokukaiSbtCdConstants.NON_SETUP);
                editBkupREAlarmInfoBO.setEditKeihouNm(bkupREAlarmInfoBO.getKeihouNm().toString());
                //v3_1-43 追加開始
                editBkupREAlarmInfoBO.setMTroublecFlg(setmTrblFlg);
                if (MHH.isDebug()) {
                    MHH.debug("Ｍ系異常中フラグ［" + editBkupREAlarmInfoBO.getMTroublecFlg() + "]");
                }
                //v3_1-43 追加終了

                //確認決定日時はＢ系マスク中フラグが０：（通常）の場合、ＳＹＳＤＡＴＥを登録
                //配信対象区分は０：（確認していない） を登録
                if (setBkeiFlg == BkeiFlgConstants.FLG_GENERAL) {
                    Calendar calendar = Calendar.getInstance();
                    Timestamp timestamp = new Timestamp(calendar.getTimeInMillis());
                    editBkupREAlarmInfoBO.setYokukaiMdt(timestamp);
                    editBkupREAlarmInfoBO.setMikakuFlg(MikakuFlgConstants.NOT_CONFIRMED);
                    //Ｂ系マスク中フラグが１：（マスク中）の場合、
                    //配信対象区分は１：（確認した）を登録
                    //（確認決定日時は登録なし）
                } else if (setBkeiFlg == BkeiFlgConstants.FLG_MASK) {
                    editBkupREAlarmInfoBO.setMikakuFlg(MikakuFlgConstants.CONFIRMED);
                }

                //編集用警報情報電文に設定
                editMsgAlarmInfoBO.getEditAlarmInfoList().add(editBkupREAlarmInfoBO);

            }

            //警報ＩＤ採番のため編集用警報情報電文をコンテキストに設定
            newContext.put(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY, editMsgAlarmInfoBO);

            //採番処理実行
            IBusinessComponent bcg = new AlarmIdNumGetBC(newContext);
            bcg.action();

            //簡易ＲＥ共有警報分析機能に編集用警報情報電文を送信
            IBusinessComponent bcc = new BkupREComAlarmEntryDeleteBC(newContext);
            bcc.action();

            //発生中警報Ｅ登録処理実行
            IBusinessComponent bch = new UdgenAlarmEntryBC(newContext);
            bch.action();

            //警報履歴Ｅ登録処理実行
            IBusinessComponent bci = new AlarmHistoryEntryBC(newContext);
            bci.action();

            if (MHH.isDebug()) {
                MHH.debug("編集用警報情報電文送信：" + editMsgAlarmInfoBO.toString());
            }

            // CWK2-0298 SI4 追加開始
            // 対応状況管理機能へ編集用警報電文を渡して処理を依頼
            bc = new SupportAlarmAnalyzeLoadBC(newContext);
            bc.action();
            // CWK2-0298 SI4 追加終了

            //電文変換機能に編集用警報情報電文を送信
            IBusinessComponent bcj = new ChangeMonitorAlarmBC(newContext);
            bcj.action();

            //変換された配信用警報情報を取得
            List list = (List) newContext.get(ChangeMonitorAlarmBC.CHANGE_ALARM_LIST_KEY);

            //サーバ間通信機能（監視・対配信）に送信
            for (int i = 0; i < list.size(); i++) {
                AlarmBO alarmBO = (AlarmBO) list.get(i);
                alarmBO.setSenderFunctionId(FunctionConstants.BKUP_RE_ALARM_ANALYZE_ID);
                alarmBO.setSenderFunctionName(FunctionConstants.BKUP_RE_ALARM_ANALYZE_NM);

                if (MHH.isDebug()) {
                    MHH.debug("配信用警報情報電文送信：" + alarmBO.toString());
                }

                newContext.put(SendMessageKeyConstants.PUBLISHING_SEND_MSG_KEY, alarmBO);
                IBusinessComponent bck = new MsgSendReqPublishingBC(newContext);
                bck.action();
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

    }

}

/*
 * $Log: BkupREAlarmAnalyzeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */