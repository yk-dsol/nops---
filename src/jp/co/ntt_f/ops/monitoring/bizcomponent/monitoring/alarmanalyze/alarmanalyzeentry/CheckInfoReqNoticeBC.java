package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzeentry;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.node.DiAlarmNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.group.DiAlarmNoticeGroup;
import jp.co.ntt_f.ops.message.eis.node.group.DiAlarmNoticeGroupList;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.mediationcomm.MsgSendReqMediationBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.SendMessageKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 診断情報要求通知処理クラスです。</p>
 * <p>[詳 細] 地気警報に、警報種別がＤＩである警報が含まれている場合、
 *            通信サーバにＤＩ発生警報通知電文を送信します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/02/17 CWK2-0089 SI3 対応。
 *            2006/08/26 CWK2-0144PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 * @author 2006/2/20 伴 宏瑛 CWK2-0089 SI3 バグ修正
 * @author 2006/08/26 広瀬 直之 CWK2-0144PT2 対応
 */
public final class CheckInfoReqNoticeBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoReqNoticeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "診断情報要求通知処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(CheckInfoReqNoticeBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public CheckInfoReqNoticeBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 編集用警報情報電文の取得
        EditMsgAlarmInfoBO editMsgAlarmInfoBO
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

        // 警報一覧を取得
        EditAlarmInfoList editAlarmInfoList = editMsgAlarmInfoBO.getEditAlarmInfoList();

        // 送信予定の警報をキャッシュするためのマップを作成
        Map hshMsgCache = new HashMap();
        // チェック用のＤＩ警報をキャッシュするためのマップを作成
        Set setDiKeihou = new HashSet();

        // 警報数を取得
        int intEditAlarmCount = editAlarmInfoList.size();

// CWK2-0089 SI3 追加行
        try {

        // 以下、警報数分だけ繰り返す
        for (int i = 0; i < intEditAlarmCount; i++) {

            // 編集用警報情報を取得
            AbstractEditAlarmInfoGroup editAlarmInfoGroup = editAlarmInfoList.get(i);

            // 警報情報を取得
            AbstractAlarmInfoGroup alarmInfoGroup = editAlarmInfoGroup.getAlarmInfoGroup();

            if (alarmInfoGroup.getMsgKind().isGroundInit()) {
                // 電文種別が地気初期情報の場合
                if (!alarmInfoGroup.getHeHuFlg().isGen()) {
                    // 発生復旧フラグが発生以外は処理を行わない
                    continue;
                }

                if (!alarmInfoGroup.getKeihouSbtCd().isDI()) {
                    // 発生復旧フラグが発生でも警報種別ＣＤが「ＤＩ」以外は処理を行わない
                    continue;
                }
            } else if (alarmInfoGroup.getMsgKind().isGroundChg()) {
                // 電文種別が地気変化情報の場合
                if (editAlarmInfoGroup.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING) {
                    if (!alarmInfoGroup.getKeihouSbtCd().isDI()) {
                        // 判定後発生復旧フラグが発生でも警報種別ＣＤが「ＤＩ」以外は処理を行わない
                        continue;
                    }
                } else if (editAlarmInfoGroup.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                    if (!alarmInfoGroup.getKeihouSbtCd().isDT()) {
                        // 判定後発生復旧フラグが復旧でも警報種別ＣＤが「ＤＴ」以外は処理を行わない
                        continue;
                    }
                } else {
                    // 判定後発生復旧フラグが発生でも復旧でもない場合は処理を行わない
                    continue;
                }
            } else {
                // 電文種別が地気初期情報又は地気変化情報以外は処理を行わない
                continue;
            }

            // 既に同じ種類の警報通知電文を作成している場合、次の警報の処理に移る
            if (hshMsgCache.containsKey(getMapKey(alarmInfoGroup))) {
                continue;
            }

            // ＤＩ発生警報通知電文繰り返し部を作成
            DiAlarmNoticeGroup diAlarmNoticeGroup = new DiAlarmNoticeGroup();
            diAlarmNoticeGroup.setSotiId(alarmInfoGroup.getSotiId());
            diAlarmNoticeGroup.setKeihouSbtCd(alarmInfoGroup.getKeihouSbtCd());
            diAlarmNoticeGroup.setHeHuFlg(alarmInfoGroup.getHeHuFlg());

            MsgAlarmInfoBO msgAlarmInfoBO = (MsgAlarmInfoBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

            // 時計情報のフォーマット形式を生成
            SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");
            format.setLenient(false);

            // 時計情報よりTimestampを生成
            Date date = format.parse(msgAlarmInfoBO.getClockInfo().getValue(), new ParsePosition(0));
            Timestamp clockInfo = new Timestamp(date.getTime());
            diAlarmNoticeGroup.setClockInfo(new ClockInfo(clockInfo));

            if (alarmInfoGroup.getHeHuFlg().isGen()
                    && editAlarmInfoGroup.getHanteiHeHuFlg() == NullValueConstants.INT_NULL) {

                // コネクションの取得
                DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

                List lst;  // 発生中警報検索結果
                // 発生中警報より当警報の警報発生日時を取得します
// CWK2-0089 SI3 削除行
//              try {
                    UdgenAlarmClockInfoGetDAO cliockInfo = new UdgenAlarmClockInfoGetDAO(null);
                    lst = (List)cliockInfo.select(conn, alarmInfoGroup);
// CWK2-0089 SI3 削除開始
//              } catch (SQLException e) {
//                  throw new BusinessComponentException(e.getMessage(), e);
//              }
// CWK2-0089 SI3 削除終了

                if (lst.size() > 0) {
                    // 取得した警報発生日時をフォーマット形式にて警報通知電文・時計情報に格納します
                    AlarmGenDtBO alarmGenDtBO = (AlarmGenDtBO)lst.get(0);
                    Date getDate = format.parse(format.format(alarmGenDtBO.getKHatuDt()), new ParsePosition(0));
                    Timestamp getClockInfo = new Timestamp(getDate.getTime());
                    diAlarmNoticeGroup.setClockInfo(new ClockInfo(getClockInfo));
                }
            }

            // 作成したＤＩ発生警報通知電文繰り返し部をキャッシュに登録
            hshMsgCache.put(getMapKey(alarmInfoGroup), diAlarmNoticeGroup);
            if (diAlarmNoticeGroup.getKeihouSbtCd().isDI()) {
                // 警報種別ＣＤがＤＩの場合 チェック用のＤＩ警報をキャッシュに登録
                setDiKeihou.add(diAlarmNoticeGroup.getSotiId().getValue());
            }

        }

// CWK2-0089 SI3 追加開始
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
// CWK2-0089 SI3 追加終了

        // CWK2-0144PT2 追加開始
        CheckInfoPublishingStatChgBC.clearFunctionRelatedKey(context);
        // CWK2-0144PT2 追加終了

        // キャッシュに１件でも登録がある場合
        if (!hshMsgCache.isEmpty()) {
            Iterator iter = hshMsgCache.values().iterator();

            // ＤＩ発生警報通知電文を作成
            DiAlarmNoticeBO diAlarmNoticeBO = new DiAlarmNoticeBO();
            DiAlarmNoticeGroupList diAlarmNoticeGroupList = diAlarmNoticeBO.getGroupList();

            // ＤＩ発生警報通知電文の電文共通ヘッダを設定
            diAlarmNoticeBO.setOpcSbtCd(new OpcSbtCd(editMsgAlarmInfoBO.getOpcSbtCd()));
            diAlarmNoticeBO.setSenderFunctionId(
                    new SenderFunctionId(FunctionConstants.ALARM_ANALYZE_ENTRY_ID));
            diAlarmNoticeBO.setSenderFunctionName(
                    new SenderFunctionName(FunctionConstants.ALARM_ANALYZE_ENTRY_NM));

            // ＤＩ発生警報通知電文繰り返し部を電文に追加
            while (iter.hasNext()) {
                DiAlarmNoticeGroup getDiAlarmNoticeGroup = (DiAlarmNoticeGroup)iter.next();

                if (getDiAlarmNoticeGroup.getKeihouSbtCd().isDT()
                        && (!setDiKeihou.contains(getDiAlarmNoticeGroup.getSotiId().getValue()))) {
                    continue;
                }

                diAlarmNoticeGroupList.add(getDiAlarmNoticeGroup);
            }

            if (diAlarmNoticeGroupList.size() > 0) {
                // CWK2-0144PT2 追加開始
                context.put(CheckInfoPublishingStatChgBC.FUNCTION_RELATED_KEY, diAlarmNoticeBO);
                // CWK2-0144PT2 追加終了

                // サーバ間通信機能（監視・対通信）に電文送信を依頼
                MHH.debug(getFunctionName() + " 警報通知電文 >>> " + diAlarmNoticeBO.toString());

                context.put(SendMessageKeyConstants.MEDIATION_SEND_MSG_KEY, diAlarmNoticeBO);
                IBusinessComponent bc = new MsgSendReqMediationBC(context);
                bc.action();
            }

        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }

    /**
     * <p>[概 要] ハッシュマップに保存するためのキー文字列を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmInfoGroup 警報情報
     * @return キー文字列
     */
    private String getMapKey(AbstractAlarmInfoGroup alarmInfoGroup) {
        // 装置ＩＤの文字列表現をキーとする
        return alarmInfoGroup.getSotiId().toString()
                + alarmInfoGroup.getHeHuFlg().toString()
                + alarmInfoGroup.getKeihouSbtCd();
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
 * $Log: CheckInfoReqNoticeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
