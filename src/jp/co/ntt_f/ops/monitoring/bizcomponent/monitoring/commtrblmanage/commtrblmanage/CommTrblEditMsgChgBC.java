package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage;

import java.sql.Timestamp;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
//故障管理ID:0001204 追加行
import java.util.HashMap;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
//故障管理ID:0001204 追加行
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//故障管理ID:0001204 追加行
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.BkeiFlgConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TaiocyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.common.util.GetMsgInstance;
import jp.co.ntt_f.ops.message.eis.node.group.AlarmInfoList;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
//故障管理ID:0001204 追加行
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.ChkEquipGenBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditMURECommAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditRECommAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditUNITCommAlarmInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 通信異常編集用電文変換処理クラスです。</p>
 * <p>[詳 細] 警報情報電文を元に、編集用警報情報電文を作成します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2010/10/28 故障管理ID:0001204 対応。</p>
 * <p>Copyright(c) 2005,2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 * @author 2010/10/28 方 頴慧 故障管理ID:0001204 対応
 */
final class CommTrblEditMsgChgBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommTrblEditMsgChgBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "通信異常編集用電文変換処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(CommTrblEditMsgChgBC.class);

    // 故障管理ID:0001204 追加開始
    /**
     * 装置現用チェック用装置格納マップのキーです。
     */
    public static final String SOTI_KEY = "SOTI_KEY";
    //  故障管理ID:0001204 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public CommTrblEditMsgChgBC(BusinessComponentContext context) {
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

        // 警報情報電文の取得
        MsgAlarmInfoBO msgAlarmInfoBO = (MsgAlarmInfoBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 時計情報よりTimestampを生成
        SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");
        format.setLenient(false);
        Date date = format.parse(msgAlarmInfoBO.getClockInfo().getValue(), new ParsePosition(0));
        Timestamp ts = new Timestamp(date.getTime());

        // 故障管理ID:0001204 追加開始
        // ビジネスコンポーネント
        IBusinessComponent chkEquipGenbc;
        // 装置現用チェック用装置格納マップ
        HashMap sotiMap = new HashMap();
        // 故障管理ID:0001204 追加終了

        // 編集用警報情報電文の作成
        EditMsgAlarmInfoBO editMsgAlarmInfoBO = new EditMsgAlarmInfoBO();

        // 警報情報電文より東西ＯＰＣ識別ＣＤを編集用警報情報電文にコピー
        editMsgAlarmInfoBO.setOpcSbtCd(msgAlarmInfoBO.getOpcSbtCd().getValue());

        // 警報一覧を取得
        AlarmInfoList alarmInfoList = msgAlarmInfoBO.getAlarmInfoList();

        // 警報数を取得
        int intAlarmCount = alarmInfoList.size();

        // 以下、警報数分だけ繰り返す
        for (int i = 0; i < intAlarmCount; i++) {

            // 警報情報を取得
            AbstractAlarmInfoGroup alarmInfoGroup = (AbstractAlarmInfoGroup)alarmInfoList.get(i);

            // 電文種別を取得
            MsgKind msgKind = alarmInfoGroup.getMsgKind();

            // 編集用警報情報を作成
            AbstractEditAlarmInfoGroup editAlarmInfoGroup;
            if (GetMsgInstance.isMURECommAlarmInfo(msgKind)) {
                // 電文種別がＭＵＲＥ通信異常の場合
                editAlarmInfoGroup = new EditMURECommAlarmInfoBO();
            } else if (GetMsgInstance.isRECommAlarmInfo(msgKind)) {
                // 電文種別がＲＥ通信異常の場合
                editAlarmInfoGroup = new EditRECommAlarmInfoBO();
            } else if (GetMsgInstance.isUNITCommAlarmInfo(msgKind)) {
                // 電文種別がＵＮＩＴ通信異常の場合
                editAlarmInfoGroup = new EditUNITCommAlarmInfoBO();
            } else {
                // 不正な電文種別の場合は電文の妥当性エラー
                writeMsgValidLog();
                throw new EscapeBusinessComponentException();
            }

            // 警報情報を編集用警報情報に設定
            editAlarmInfoGroup.setAlarmInfoGroup(alarmInfoGroup);

            // 編集用警報情報のフラグに初期値を設定
            editAlarmInfoGroup.setTourokuMdt(ts);
            editAlarmInfoGroup.setBkeiFlg(BkeiFlgConstants.FLG_GENERAL);
            editAlarmInfoGroup.setTushincFlg(TushinCFlgConstants.NORMAL);
            editAlarmInfoGroup.setTaiocyuFlg(TaiocyuFlgConstants.FLG_BEFORE);
            editAlarmInfoGroup.setMikakuFlg(MikakuFlgConstants.NOT_CONFIRMED);
            editAlarmInfoGroup.setRecUpdateId(FunctionConstants.COMM_TRBL_MANAGE_ID);

            // 編集用警報情報を編集用警報情報電文に設定
            editMsgAlarmInfoBO.getEditAlarmInfoList().add(editAlarmInfoGroup);

            // 故障管理ID:0001204 追加開始
            // 警報の装置重複チェックし、装置現用チェック用装置格納マップに追加
            if (sotiMap.isEmpty() || !sotiMap.containsKey(getMapKey(alarmInfoGroup))) {
                sotiMap.put(getMapKey(alarmInfoGroup), alarmInfoGroup);
            }
            // 故障管理ID:0001204 追加終了

        }
        // 故障管理ID:0001204 追加開始
        if (MHH.isDebug()) {
            MHH.debug("電文変換後警報>" + editMsgAlarmInfoBO);
        }
        // 故障管理ID:0001204 追加終了

        // 作成した編集用警報情報電文をコンテキストに設定
        context.put(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY, editMsgAlarmInfoBO);

        // 故障管理ID:0001204 追加開始
        // 装置現用チェック格納マップをコンテキストに設定
        context.put(SOTI_KEY, sotiMap);
        // 装置現用チェック処理を呼び出す
        chkEquipGenbc = new ChkEquipGenBC(context);
        chkEquipGenbc.action();
        // 故障管理ID:0001204 追加終了
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] キー：情報転送装置ＩＤ＋監視装置ＩＤ</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 故障管理ID:0001204 新規。</p>
     * @param alarmInfoGroup 警報情報
     * @return 装置格納マップのキー文字列
     */
    private String getMapKey(AbstractAlarmInfoGroup alarmInfoGroup) {
        StringBuffer sbfRetrun = new StringBuffer();
        String sotiId = alarmInfoGroup.getSotiId().getValue();
        String xferId = alarmInfoGroup.getXferId().getValue();

        sbfRetrun.append(StringUtil.leftPadding(xferId, "Z", 32))
        .append(StringUtil.leftPadding(sotiId, "Z", 32));
        // 装置ＩＤの文字列表現をキーとする
        return sbfRetrun.toString();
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
 * $Log: CommTrblEditMsgChgBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
