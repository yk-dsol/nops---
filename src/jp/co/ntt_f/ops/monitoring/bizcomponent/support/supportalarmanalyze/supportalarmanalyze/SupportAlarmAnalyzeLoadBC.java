package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.sql.SQLException;
import java.util.Iterator;

import javax.jms.JMSException;
import javax.naming.NamingException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractByteItem;
import jp.co.ntt_f.ops.base.message.eis.items.AbstractShortItem;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.AutoTaioFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
// CW32-0384 SI削除開始
//import jp.co.ntt_f.ops.common.constants.HoudenFlgConstants;
//import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
// CW32-0384 SI削除終了
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//CW32-0384 SI削除開始
//import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
//import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
//CW32-0384 SI削除終了
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.common.util.GetMsgInstance;
import jp.co.ntt_f.ops.message.eis.node.group.BkupREAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.GroundAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.MURECommAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.MeasAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.MeasValAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.MeasValAlarmInfoList;
import jp.co.ntt_f.ops.message.eis.node.group.RECommAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.SubstrtTrblAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.UNITCommAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditBkupREAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditGroundAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditMURECommAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditMeasAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditRECommAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditSubstrtTrblAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditUNITCommAlarmInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 非同期処理を呼び出すビジネスコンポーネントです。</p>
 * <p>[詳 細] 監視装置から通知された警報情報を分析する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2005/11/19 CWK2-0039PT 対応。
 *            2005/11/30 CWK2-0234PT 対応。
 *            2005/11/30 CWK2-0235PT 対応。
 *            2006/03/15 CWK2-0001SP 対応。
 *            2006/04/06 CWK2-0107SI4 対応。
 *            2006/05/09 CWK2-0018SP,CWK2-0101SI4,CWK2-0106SI4,CWK2-0171SI4 対応。
 *            2006/06/28 CWK2-0115PT2,CWK2-0190PT2 対応。
 *            2007/02/07 v2_2-23 変更。
 *            2008/03/22 CW32-0384 SIバグ修正。</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 邊 煕福 初版
 * @author 2006/03/15 内海 淳 CWK2-0001SP 対応
 * @author 2006/04/06 内海 淳 CWK2-0107SI4 対応
 * @author 2006/05/09 藤本 勇人 CWK2-0018SP,CWK2-0101SI4,CWK2-0106SI4,CWK2-0171SI4 対応
 * @author 2006/06/28 藤本 勇人 CWK2-0115PT2,CWK2-0190PT2 対応
 * @author 2007/02/07 寺下 真理子 v2_2-23 変更
 * @author 2008/03/22 山田 直樹 CW32-0384 SIバグ修正
 */
public class SupportAlarmAnalyzeLoadBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportAlarmAnalyzeLoadBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SupportAlarmAnalyzeLoadBC.class);

    /**
     * 開始ログのメッセージID です。
     */
    private static final String START = "LZ00106";

    /**
     * 終了ログのメッセージID です。
     */
    private static final String END = "LZ00107";

    // CWK2-0190 PT2 追加開始
    /**
     * 汎用コードマスタ取得異常のメッセージID です。
     */
    private static final String MULTIPURP_ERROR = "LZ00120";
    // CWK2-0190 PT2 追加終了
    /**
     * 実行機能名。
     */
    private static final String FUNCTION_NAME = "非同期処理を呼び出す";

    /**
     * クラスの名です。
     */
    private static final String CLASSNAME = "SupportAlarmAnalyzeLoadBC";

    // CWK2-0190 PT2 追加開始
    /**
     * 対応警報分析ＭＤＢのキューリストです。<br>
     * 初回実行に汎用コードマスタよりリストが設定されます。
     */
    private static String [] supportJudgeMDBList = null;
    // CWK2-0190 PT2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SupportAlarmAnalyzeLoadBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * 対応発行者です。
     */
    private static final String USERNAME = "システム自動";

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

        SupportAlarmAnalyzeLogUtil log = new SupportAlarmAnalyzeLogUtil();
        // 開始ログを出力する
        log.writeStartLog(context, FUNCTION_NAME, START, CLASSNAME);

        // シリアライズ可能なオブジェクトを送信します。

        if (context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY) != null) {
            if (MHH.isDebug()) {
                MHH.debug("警報情報電文受信(通信サーバ)");
            }

            // 通信サーバから送信された警報情報電文を受信
            EditMsgAlarmInfoBO eMsgAlarmInfoBO =
                (EditMsgAlarmInfoBO) context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

            // 通信サーバから送信された警報電文を受信
            MsgAlarmInfoBO msgAlarmInfoBO = null;
            MeasValAlarmInfoList measValAlarmInfoList = null;
            // 時間閾値警報の場合は計測値が設定されていない為、計測値の存在チェック判定を行う。
            if (context.get(IEisMessage.RECEIVED_MESSAGE_KEY) != null) {
                msgAlarmInfoBO = (MsgAlarmInfoBO) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
                measValAlarmInfoList = msgAlarmInfoBO.getMeasValAlarmInfoList();
            }

            // アラーム情報です。
            EditInfoAlarmBO editMessage = null;
            //CWK2-0001SP 追加開始
            // アラームリスト情報です。
            EditInfoAlarmListBO editMessageList = new EditInfoAlarmListBO();
            // 警報情報のリストです。
            List lstAlarmInfo = new ArrayList();
            // 警報グループリストです。
            List lstAlarmGroup = new ArrayList();
            //CWK2-0001SP 追加終了

            if (MHH.isDebug()) {
                MHH.debug("■電文件数：" + eMsgAlarmInfoBO.getEditAlarmInfoList().size());
            }

//          CWK2-0018SP 追加開始
            for (int i = 0; i < eMsgAlarmInfoBO.getEditAlarmInfoList().size(); i++) {
                // アラーム情報初期化
                editMessage = new EditInfoAlarmBO();

                //CWK2-0018SP 追加開始
                editMessage.setUserId(USERNAME);
                editMessage.setPersonalUserId(USERNAME);
                editMessage.setPersonalUserName(USERNAME);
                //CWK2-0018SP 追加終了

                // 警報情報を取得
                AbstractEditAlarmInfoGroup alarmEditInfoGroup =
                    (AbstractEditAlarmInfoGroup)eMsgAlarmInfoBO.getEditAlarmInfoList().get(i);

                // 判定後発生復旧フラグ null値判定
                if (alarmEditInfoGroup.getHanteiHeHuFlg() == NullValueConstants.INT_NULL) {
                    if (MHH.isDebug()) {
                        MHH.debug("□判定後発生復旧フラグ = null");
                    }
                    continue;
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("■判定後発生復旧フラグ = " + alarmEditInfoGroup.getHanteiHeHuFlg());
                    }
                }

                editMessage.setKeihoId(alarmEditInfoGroup.getKeihoId());
                editMessage.setGenRestFlgHchkAfter(alarmEditInfoGroup.getHanteiHeHuFlg());
                editMessage.setTidenmskcFlg(alarmEditInfoGroup.getTidenMskcFlg());
                editMessage.setKeihoMskcFlg(alarmEditInfoGroup.getKeihoMskcFlg());
                editMessage.setBkeiFlg(alarmEditInfoGroup.getBkeiFlg());
                editMessage.setResikenFlg(alarmEditInfoGroup.getReSikenFlg());
                editMessage.setSikenFlg(alarmEditInfoGroup.getSikenFlg());
                editMessage.setEnsikenFlg(alarmEditInfoGroup.getEnSikenFlg());
                editMessage.setTushincFlg(alarmEditInfoGroup.getTushincFlg());
                editMessage.setHoudenFlg(alarmEditInfoGroup.getHoudenFlg());
                editMessage.setTime(alarmEditInfoGroup.getTourokuMdt());
                editMessage.setKyoyuFlg(alarmEditInfoGroup.getKyoyuFlg());
                editMessage.setKeihouNm(alarmEditInfoGroup.getEditKeihouNm());
                editMessage.setHAKeihoId(alarmEditInfoGroup.getHAKeihoId());

                AbstractAlarmInfoGroup alarmInfoGroup = (AbstractAlarmInfoGroup)alarmEditInfoGroup.getAlarmInfoGroup();

                editMessage.setOpcSbtCd(eMsgAlarmInfoBO.getOpcSbtCd());
                //CWK2-0101SI4 修正開始
                //editMessage.setHeHuFlg(intValue(alarmInfoGroup.getHeHuFlg()));
                // 発生・復旧フラグには、判定後発生復旧フラグを設定する。
                editMessage.setHeHuFlg(alarmEditInfoGroup.getHanteiHeHuFlg());
                //CWK2-0101SI4 修正終了
                editMessage.setKeihouCd(alarmInfoGroup.getKeihouCd().getValue());
                editMessage.setKeihousbtCd(intValue(alarmInfoGroup.getKeihouSbtCd()));
                editMessage.setKeihousbtNm(alarmInfoGroup.getKeihouSbtNm().getValue());
                editMessage.setKeihodtSbt(intValue(alarmInfoGroup.getKeihodtSbt()));
                editMessage.setKeihoSibtCd(intValue(alarmInfoGroup.getKeihoSibtCd()));
                editMessage.setKeihoSistCd(intValue(alarmInfoGroup.getKeihoSistCd()));
                editMessage.setTikitansisbtCd(intValue(alarmInfoGroup.getTikitansiSbtCd()));
                editMessage.setTaioubunruiNm(alarmInfoGroup.getTaioubunruiNm().getValue());
                editMessage.setTaioubunruiCd(intValue(alarmInfoGroup.getTaioubunruiCd()));
                editMessage.setTidenmskFlg(intValue(alarmInfoGroup.getTidenMskFlg()));
                editMessage.setKeihoMskFlg(intValue(alarmInfoGroup.getKeihoMskFlg()));
                editMessage.setAutoDelivFlg(intValue(alarmInfoGroup.getAutoDevFlg()));
                editMessage.setAutoTaioFlg(intValue(alarmInfoGroup.getAutoTaioFlg()));
                editMessage.setMbFlg(intValue(alarmInfoGroup.getMbFlg()));
                editMessage.setXferId(alarmInfoGroup.getXferId().getValue());
                editMessage.setBillId(alarmInfoGroup.getBillId().getValue());
                editMessage.setBillRid(alarmInfoGroup.getBillRid().getValue());
                editMessage.setBlbankCd(intValue(alarmInfoGroup.getBlrankCd()));
                editMessage.setSisnkaiBkRid(alarmInfoGroup.getSisnkaiBkRid().getValue());
                editMessage.setSotiId(alarmInfoGroup.getSotiId().getValue());
                editMessage.setKsouchiRid(alarmInfoGroup.getKsouchiRid().getValue());
                editMessage.setSitenCd(intValue(alarmInfoGroup.getSitenCd()));
                editMessage.setSitenRid(alarmInfoGroup.getSitenRid().getValue());
                editMessage.setEigyoCd(intValue(alarmInfoGroup.getEigyoCd()));
                editMessage.setEigyoRid(alarmInfoGroup.getEigyoRid().getValue());
                editMessage.setScCd(intValue(alarmInfoGroup.getScCd()));
                editMessage.setScRid(alarmInfoGroup.getScRid().getValue());
                editMessage.setFloorCd(intValue(alarmInfoGroup.getFloorCd()));
                editMessage.setFloorNm(alarmInfoGroup.getFloorNm().getValue());
                editMessage.setSisnkaiSoCd(intValue(alarmInfoGroup.getSisnkaiSoCd()));
                editMessage.setSisnkaiSoRid(alarmInfoGroup.getSisnkaiSoRid().getValue());
                editMessage.setSisnjghbCd(intValue(alarmInfoGroup.getSisnjghbCd()));
                editMessage.setSisnjgbuCd(intValue(alarmInfoGroup.getSisnjgbuCd()));
                editMessage.setSisnjgshCd(alarmInfoGroup.getSisnjgshCd().getValue());
                editMessage.setSisnjgshRid(alarmInfoGroup.getSisnjgshRid().getValue());
                editMessage.setSinsetuFlg(intValue(alarmInfoGroup.getSinsetuFlg()));
                editMessage.setUnitSu(intValue(alarmInfoGroup.getUnitSu()));
                editMessage.setKeisokuGid(alarmEditInfoGroup.getKeisokuGid());

                // 電文種別を取得
                MsgKind msgKind = alarmInfoGroup.getMsgKind();

                // 編集用警報情報を作成
                if (GetMsgInstance.isGroundAlarmInfo(msgKind)) {
                    if (MHH.isDebug()) {
                        MHH.debug("■編集用警報情報：警報情報（地気）");
                    }
                    // 電文種別が地気変化の場合、警報情報（地気）
                    EditGroundAlarmInfoBO editAlarmInfo = (EditGroundAlarmInfoBO) alarmEditInfoGroup;
                    GroundAlarmInfoBO gAlarmInfo = (GroundAlarmInfoBO)editAlarmInfo.getAlarmInfoGroup();

                    editMessage.setChikiId(gAlarmInfo.getChikiId().getValue());
                    editMessage.setTm1Value(gAlarmInfo.getTmValue1().getValue());
                    editMessage.setTm2Value(gAlarmInfo.getTmValue2().getValue());

                    editMessage.setMacroFlg(intValue(gAlarmInfo.getMacroFlg()));
                    editMessage.setProcSvre(intValue(gAlarmInfo.getProcResult()));
                    editMessage.setErrCd(intValue(gAlarmInfo.getErrCd()));
                    editMessage.setCenterDivId(gAlarmInfo.getCenterDivId().getValue());

                } else if (GetMsgInstance.isMeasAlarmInfo(msgKind)) {
                    if (MHH.isDebug()) {
                        MHH.debug("■編集用警報情報：警報情報（計測）");
                    }
                    // 警報情報（計測）グループの場合、
                    EditMeasAlarmInfoBO editAlarmInfo = (EditMeasAlarmInfoBO) alarmEditInfoGroup;
                    MeasAlarmInfoBO mAlarmInfo = (MeasAlarmInfoBO)editAlarmInfo.getAlarmInfoGroup();

                    editMessage.setProcSvre(intValue(mAlarmInfo.getProcResult()));
                    editMessage.setErrCd(intValue(mAlarmInfo.getErrCd()));
                    editMessage.setCenterDivId(mAlarmInfo.getCenterDivId().getValue());
                    editMessage.setMacroFlg(intValue(mAlarmInfo.getMacroFlg()));

                    editMessage.setKeisokuId(mAlarmInfo.getKeisokuId().getValue());
                    editMessage.setKeisokutansisbtCd(intValue(mAlarmInfo.getKeisokutansisbtCd()));
                    editMessage.setKeisokutaniCd(intValue(mAlarmInfo.getKeisokutaniCd()));
                    editMessage.setKeisokutaniNm(mAlarmInfo.getKeisokutaniNm().getValue());
                    editMessage.setKyokusei(mAlarmInfo.getKyokusei().getValue());
                    editMessage.setKeisoku(mAlarmInfo.getKeisoku().getValue());
                    editMessage.setSikiValue(mAlarmInfo.getSikiValue().getValue());
                    editMessage.setKeisokuErrCd(intValue(mAlarmInfo.getKeisokuErrCd()));
                    editMessage.setSetteisbtCd(intValue(mAlarmInfo.getSetteisbtCd()));

                } else if (GetMsgInstance.isMURECommAlarmInfo(msgKind)) {
                    if (MHH.isDebug()) {
                        MHH.debug("■編集用警報情報：警報情報（ＭＵＲＥ通信）");
                    }
                    // 電文種別が警報情報（ＭＵＲＥ通信）の場合
                    EditMURECommAlarmInfoBO editAlarmInfo = (EditMURECommAlarmInfoBO) alarmEditInfoGroup;
                    MURECommAlarmInfoBO mrAlarmInfo = (MURECommAlarmInfoBO)editAlarmInfo.getAlarmInfoGroup();

                    editMessage.setProcSvre(intValue(mrAlarmInfo.getProcResult()));
                    editMessage.setErrCd(intValue(mrAlarmInfo.getErrCd()));
                    editMessage.setCenterDivId(mrAlarmInfo.getCenterDivId().getValue());

                } else if (GetMsgInstance.isRECommAlarmInfo(msgKind)) {
                    if (MHH.isDebug()) {
                        MHH.debug("■編集用警報情報：ＲＥ通信異常");
                    }
                    // 電文種別がＲＥ通信異常の場合
                    EditRECommAlarmInfoBO editAlarmInfo = (EditRECommAlarmInfoBO) alarmEditInfoGroup;
                    RECommAlarmInfoBO rAlarmInfo = (RECommAlarmInfoBO)editAlarmInfo.getAlarmInfoGroup();

                    editMessage.setProcSvre(intValue(rAlarmInfo.getProcResult()));
                    editMessage.setErrCd(intValue(rAlarmInfo.getErrCd()));
                    editMessage.setCenterDivId(rAlarmInfo.getCenterDivId().getValue());
                } else if (GetMsgInstance.isUNITCommAlarmInfo(msgKind)) {
                    if (MHH.isDebug()) {
                        MHH.debug("■編集用警報情報：警報情報（ＵＮＩＴ通信）");
                    }
                    // 警報情報（ＵＮＩＴ通信）グループ
                    EditUNITCommAlarmInfoBO editAlarmInfo = (EditUNITCommAlarmInfoBO) alarmEditInfoGroup;
                    UNITCommAlarmInfoBO unAlarmInfo = (UNITCommAlarmInfoBO)editAlarmInfo.getAlarmInfoGroup();

                    editMessage.setProcSvre(intValue(unAlarmInfo.getProcResult()));
                    editMessage.setErrCd(intValue(unAlarmInfo.getErrCd()));
                    editMessage.setCenterDivId(unAlarmInfo.getCenterDivId().getValue());

                } else if (GetMsgInstance.isSubstrtTrblAlarmInfo(msgKind)) {
                    if (MHH.isDebug()) {
                        MHH.debug("■編集用警報情報：警報情報（基板異常）");
                    }
                    // 警報情報（基板異常）グループ
                    EditSubstrtTrblAlarmInfoBO editAlarmInfo = (EditSubstrtTrblAlarmInfoBO) alarmEditInfoGroup;
                    SubstrtTrblAlarmInfoBO subAlarmInfo = (SubstrtTrblAlarmInfoBO)editAlarmInfo.getAlarmInfoGroup();

                    editMessage.setProcSvre(intValue(subAlarmInfo.getProcResult()));
                    editMessage.setErrCd(intValue(subAlarmInfo.getErrCd()));
                    editMessage.setCenterDivId(subAlarmInfo.getCenterDivId().getValue());
                } else if (GetMsgInstance.isBkupREAlarmInfo(msgKind)) {
                    if (MHH.isDebug()) {
                        MHH.debug("■編集用警報情報：警報情報（簡易ＲＥ）");
                    }
                    // 警報情報（簡易ＲＥ）グループ
                    EditBkupREAlarmInfoBO editAlarmInfo = (EditBkupREAlarmInfoBO) alarmEditInfoGroup;
                    BkupREAlarmInfoBO bkAlarmInfo = (BkupREAlarmInfoBO)editAlarmInfo.getAlarmInfoGroup();

                }  else {
                    if (MHH.isDebug()) {
                        MHH.debug("■編集用警報情報：不正電文");
                    }
                    // 不正な電文種別の場合は電文の妥当性エラー
                    throw new EscapeBusinessComponentException();
                }

                // 時間閾値の場合は計測情報が存在しない為、計測情報の積み込み処理を行わない。
                if (measValAlarmInfoList != null) {
                    // アラーム情報に計測情報の積み込みを行う。
                    addKeisokuInfoList(editMessage, measValAlarmInfoList);
                }

                // SNMP判定値の設定を行う。
                editMessage.setSnmpFlg(getSnmpFlg(alarmEditInfoGroup));

                // 対応警報分析対象の警報かどうかを判断し、警報情報リストに追加する。
                // CWK2-0171SI4 修正開始
                // 復旧警報の場合は、復旧日時更新のため解析結果に関わらず処理対象とする
                //if (checkAlarmInfo(editMessage)) {
                if (checkAlarmInfo(editMessage) || editMessage.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                // CWK2-0171SI4 修正終了
                    // 警報情報をリストに格納する。
                    lstAlarmInfo.add(editMessage);
                }

            }
//          CWK2-0018SP 追加終了

            //CWK2-0001SP 追加開始
            // 警報情報リストから、対応情報の登録単位に情報をグルーピングを行う。
            lstAlarmGroup = sortAlarmGroup(lstAlarmInfo);

            if (MHH.isDebug()) {
                MHH.debug("■■総警報グループ数：" + lstAlarmGroup.size());
            }

            try {
                // 対応情報の登録単位にMDBを使用して、グルーピング単位に対応警報分析を起動する。
                for (int i = 0; i < lstAlarmGroup.size(); i++) {
                    editMessageList.setAlarmInfoList((ArrayList)lstAlarmGroup.get(i));
                    editMessageList.setOpcSbtCd(eMsgAlarmInfoBO.getOpcSbtCd());

                    if (MHH.isDebug()) {
                        MHH.debug("■警報グループ№" + (i + 1));
                        MHH.debug("■editMessageList：" + editMessageList.toString());
                    }
                    // CWK2-0190PT2 修正開始
                    //sendJmsQueueMessage("weblogic.jms.ConnectionFactory", "jms/SupportJudgeMDBQueue", editMessageList);
                    sendJmsQueueMessage("weblogic.jms.ConnectionFactory",
                            getSupportJudgeMDB(context, ((EditInfoAlarmBO)editMessageList.getAlarmInfoList().get(0)).getBillId()), 
                            editMessageList);
                    // CWK2-0190PT2 修正終了
                }
            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            } catch (NamingException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            } catch (JMSException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }
            //CWK2-0001SP 追加終了
        }

        // 終了ログを出力する。
        log.writeEndLog(context, FUNCTION_NAME, END, CLASSNAME);
    }

    /**
     * <p>[概 要] アラーム情報に計測情報の積み込みを行う。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param editMessage アラーム情報
     * @param measValAlarmInfoList 計測情報リスト
     */
    private void addKeisokuInfoList(EditInfoAlarmBO editMessage, MeasValAlarmInfoList measValAlarmInfoList) {

        if (MHH.isDebug()) {
            MHH.debug("#### 計測情報設定処理開始");
        }

        MeasValAlarmInfoBO measValAlarmInfoBO = null;
        int iCount = 0;

        if (measValAlarmInfoList == null) {
            if (MHH.isDebug()) {
                MHH.debug("#### measValAlarmInfoList = null");
                MHH.debug("#### 計測情報設定処理終了");
            }
            return;
        } else if (measValAlarmInfoList.size() <= 0) {
            if (MHH.isDebug()) {
                MHH.debug("#### measValAlarmInfoList.size <= 0");
                MHH.debug("#### 計測情報設定処理終了");
            }
            return;
        }

        for (iCount = 0; iCount < measValAlarmInfoList.size(); iCount++) {
            measValAlarmInfoBO = (MeasValAlarmInfoBO)measValAlarmInfoList.get(iCount);
            if (editMessage.getSotiId().equals(measValAlarmInfoBO.getSotiIdKeisoku().toString())) {
                editMessage.addListKeisoku(measValAlarmInfoBO);
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("#### measValAlarmInfoList.size = " + iCount);
            MHH.debug("#### 計測情報設定処理終了");
        }
    }

    /**
     * <p>[概 要] SNMP判定値を行う。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param editAlarmInfoGroup 編集警報情報
     * @return boolean SNMP判定値 true:SNMP false:SNMP以外
     */
    private boolean getSnmpFlg(AbstractEditAlarmInfoGroup editAlarmInfoGroup) {

        // 編集用警報情報より警報情報を取得
        AbstractAlarmInfoGroup alarmInfoGroup
            = editAlarmInfoGroup.getAlarmInfoGroup();

        // 警報情報より電文種別を取得
        MsgKind msgKind = alarmInfoGroup.getMsgKind();

        // 電文種別がＳＮＭＰなのか判定
        if (msgKind.isSnmpGroundChg() || msgKind.isSnmpMeasChg()
                || msgKind.isSnmpTrap()) {
            // ＳＮＭＰの警報
            if (MHH.isDebug()) {
                MHH.debug("#### ＳＮＭＰの警報");
            }
            return true;
        } else {
            // ＳＮＭＰ以外の警報
            if (MHH.isDebug()) {
                MHH.debug("#### ＳＮＭＰ以外の警報");
            }
            return false;
        }
    }

    //CWK2-0001SP 追加開始
    /**
     * <p>[概 要] 対応情報より、対応登録情報の対象かどうかの判断を行う。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0001SP対応により追加。
     *            CW32-0384 SIバグ修正。</p>
     * @param editMessage 警報情報
     * @return 警報情報判定 true:対応登録対象 false:対応登録対象外
     */
    private boolean checkAlarmInfo(EditInfoAlarmBO editMessage) {

        boolean returnFlg = false;
        int keihousbtCd = editMessage.getKeihousbtCd();
        int keihouSistCd = editMessage.getKeihoSistCd();

        if (MHH.isDebug()) {
            MHH.debug("#### 対応警報分析判定開始");
        }

        // M系警報判定、警報種別ＣＤを行う
        // 配信側警報情報パラメータ中のＭ系・簡易ＲＥ識別フラグに０以外が設定されていた場合、または
        // 配信側警報情報パラメータ中の警報種別名称が、(SMJ MJ 通信異常 停電 MN ST US)以外が設定されていた場合
        // 当処理を終了する
        // USの対象は警報識別詳細が保全上限あるいは保全下限とする。
        if (editMessage.getMbFlg() == MbFlgConstants.M
                && (KeihouSbtCdConstants.SMJ == keihousbtCd
                    || KeihouSbtCdConstants.MJ == keihousbtCd
                    || KeihouSbtCdConstants.COMM_TROUBLE == keihousbtCd
                    || KeihouSbtCdConstants.POWER_FAILURE == keihousbtCd
                    || KeihouSbtCdConstants.MN == keihousbtCd
                    || KeihouSbtCdConstants.ST == keihousbtCd
                    || (KeihouSbtCdConstants.US == keihousbtCd
                        && (KeihoSistCdConstants.MAINTENANCE_MAX == keihouSistCd
                         || KeihoSistCdConstants.MAINTENANCE_MIN == keihouSistCd)))) {
            // CW32-0384 SI修正開始
            ////v2_2-23 修正開始
            
            returnFlg = true;
            ////停電の場合、
            //if (KeihouSbtCdConstants.POWER_FAILURE == keihousbtCd) {
            //    returnFlg = true;
            //} else {
            ////v2_2-23 修正終了

            //// マスク判定処理を行う
            //// 作業警報マスク中,停電マスク中,放電マスク中,通信異常警報マスク中
            //// 配信側警報情報パラメータ中に０以外が設定されていた場合は当処理を終了する
            //if (KeihoMskcFlgConstants.NOMAL == editMessage.getKeihoMskcFlg()
            //        && TidenMskcFlgConstants.FLG_GENERAL == editMessage.getTidenmskcFlg()
            //        && HoudenFlgConstants.GENERAL == editMessage.getHoudenFlg()
            //        && TushinCFlgConstants.NORMAL == editMessage.getTushincFlg()) {

            //    returnFlg = true;
            //} else {
            //   if (MHH.isDebug()) {
            //        MHH.debug("#### 対応警報分析対象外判定 【KeihoMskcFlg:" + editMessage.getKeihoMskcFlg()
            //                + ",TidenmskcFlg:" + editMessage.getTidenmskcFlg()
            //                + ",HoudenFlg:" + editMessage.getHoudenFlg()
            //                + ",TushincFlg:" + editMessage.getTushincFlg() + "】");
            //    }
            //}
            ////v2_2-23 修正開始
            //}
            ////v2_2-23 修正終了
            
            // CW32-0384 SI修正終了
        } else {
            if (MHH.isDebug()) {
                MHH.debug("#### 対応警報分析対象外判定 【MbFlg:" + editMessage.getMbFlg()
                        + ",KeihousbtCd:" + keihousbtCd + "】");
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("#### 対応警報分析判定終了 【" + returnFlg + "】");
        }

        // １次解析結果を設定する
        editMessage.setAlarmAnalyzeFlg(returnFlg);

        return returnFlg;
    }

    //CWK2-0001SP 追加開始
    /**
     * <p>[概 要] 警報情報リストをグルーピング、ソート処理を行う。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] グループは、設備(停電)単位 ソート順は、発生復旧フラグ(降順),警報種別(昇順)</p>
     * <p>[履 歴] CWK2-0001SP対応により追加。</p>
     * @param lstAlarm 警報情報
     * @return 警報グループリスト List{List{EditInfoAlarmBO}}
     */
    private List sortAlarmGroup(List lstAlarm) {
        List lstReturn = new ArrayList();
        EditInfoAlarmBO alarmBo = null;

        if (MHH.isDebug()) {
            MHH.debug("#### グルーピング処理開始。");
        }

        int iGID = 0;
        // グルーピング処理
        for (int i = 0; i < lstAlarm.size(); i++) {
            alarmBo = (EditInfoAlarmBO)lstAlarm.get(i);

            // 既に対象グループが存在するかを判定します。
            iGID = getAlarmG(lstReturn, alarmBo);
            if (iGID == -1) {
                // 対象グループが無ければ、新しくレコードを登録する。
                List lstWork = new ArrayList();
                lstReturn.add(lstWork);
                iGID = lstReturn.size() - 1;
            }

            // 警報情報のリスト追加。
            ((List) lstReturn.get(iGID)).add(alarmBo);
        }

        if (MHH.isDebug()) {
            MHH.debug("#### グルーピング処理終了。【" + lstReturn.size() + "】");
        }

        if (MHH.isDebug()) {
            MHH.debug("#### 並べ替え１処理開始。");
        }

        // 並べ替え処理 警報情報
        for (int i = 0; i < lstReturn.size(); i++) {
            Collections.sort((List)lstReturn.get(i), new AlarmInfoComparator());
        }

        if (MHH.isDebug()) {
            MHH.debug("#### 並べ替え２処理開始。");
        }

        // 並べ替え処理 警報グループ
        Collections.sort(lstReturn, new AlarmGroupComparator());

        if (MHH.isDebug()) {
            MHH.debug("#### 並べ替え処理終了。");
        }

        return lstReturn;
    }
    //CWK2-0001SP 追加終了

    //CWK2-0001SP 追加開始
    /**
     * <p>[概 要] 同一の対応警報分析グループの番号を取得する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0001SP対応により追加。</p>
     * @param lstAlarmG 警報グループ
     * @param alarmBo 警報情報
     * @return 警報グループ番号 対象が存在しない場合は -1
     */
    private int getAlarmG(List lstAlarmG, EditInfoAlarmBO alarmBo) {
        int returnGID = -1;
        EditInfoAlarmBO alarmG = null;

        for (int i = 0; i < lstAlarmG.size(); i++) {
            alarmG = (EditInfoAlarmBO)((List)lstAlarmG.get(i)).get(0);
//          CWK2-0018SP 修正開始
//            if ((Integer.toString(KeihouSbtCdConstants.POWER_FAILURE).equals(alarmG.getKeihousbtCd())
//                    && Integer.toString(KeihouSbtCdConstants.POWER_FAILURE).equals(alarmBo.getKeihousbtCd())
//                    && alarmG.getBillId().equals(alarmBo.getBillId()))
//                    || (!Integer.toString(KeihouSbtCdConstants.POWER_FAILURE).equals(alarmG.getKeihousbtCd())
//                    && !Integer.toString(KeihouSbtCdConstants.POWER_FAILURE).equals(alarmBo.getKeihousbtCd())
//                    && alarmG.getSotiId().equals(alarmBo.getSotiId()))) {
                if ((KeihouSbtCdConstants.POWER_FAILURE == alarmG.getKeihousbtCd()
                        && KeihouSbtCdConstants.POWER_FAILURE == alarmBo.getKeihousbtCd()
                        && alarmG.getBillId().equals(alarmBo.getBillId()))
                        || (KeihouSbtCdConstants.POWER_FAILURE != alarmG.getKeihousbtCd()
                        &&  KeihouSbtCdConstants.POWER_FAILURE != alarmBo.getKeihousbtCd()
                        &&  alarmG.getSotiId().equals(alarmBo.getSotiId()))) {
//              CWK2-0018SP 修正終了
                returnGID = i;
                break;
            }
        }

        return returnGID;
    }
    //CWK2-0001SP 追加終了

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

    //CWK2-0018SP 追加開始
    /**
     * <p>[概 要] AbstractByteItemをint変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value AbstractByteItem
     * @return intvalue
     */
    public int intValue(AbstractByteItem value) {
        if (value == null || value.isNull()) {
            return NullValueConstants.INT_NULL;
        }
        return (int)value.getValue();
    }
    //CWK2-0018SP 追加終了

    //CWK2-0018SP 追加開始
    /**
     * <p>[概 要] AbstractByteItemをint変換します</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value AbstractShortItem
     * @return intvalue
     */
    public int intValue(AbstractShortItem value) {
        if (value == null || value.isNull()) {
            return NullValueConstants.INT_NULL;
        }
        return (int)value.getValue();
    }
    //CWK2-0018SP 追加終了

    /**
     * <p>[概 要] 対応警報分析ＭＤＢ名称を取得します</p>
     * <p>[詳 細] ビルＩＤを元にＭＤＢ名称を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0190PT2対応により追加。</p>
     * @param context コンテキスト情報
     * @param billID  ビルＩＤ
     * @return JmsName
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public String getSupportJudgeMDB(BusinessComponentContext context, String billID) throws SQLException {

        // ビルＩＤのバイト値をint変換して、各ビットの合計を取得する。
        // 先頭ビットのみで判定しないのは、ビルの分散を平準化するため。
        byte [] buf = billID.getBytes();
        int intBill = 0;
        for (int i = 0; i < buf.length; i++) {
            intBill += (int)buf[i];
        }
        // MDBキューリストを取得する。
        String [] queList = getSupportJudgeMDBList(context);
        // ビルＩＤのバイト加算値をMDBキューリスト数で割った余りを
        // 利用対象キューのINDEXとする。
        if (MHH.isDebug()) {
            MHH.debug("sendJmsQueueMessage for " + queList[intBill % queList.length]);
        }
        return queList[intBill % queList.length];

    }

    /**
     * <p>[概 要] 対応警報分析ＭＤＢ管理情報を取得します</p>
     * <p>[詳 細] 汎用コードマスタ（003022）のリストを返却します。<br>
     *            データが存在しない場合、<br>
     *            デフォルト値（jms/SupportJudgeMDBQueue）を返却します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0190PT2対応により追加。</p>
     * @param context コンテキスト情報
     * @return supportJudgeMDBList
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public String [] getSupportJudgeMDBList(BusinessComponentContext context) throws SQLException {

        // すでに取得していた場合は、再取得しない。
        if (supportJudgeMDBList != null) {
            return supportJudgeMDBList;
        }

        // データコネクション取得
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        Iterator itl = MultipurpCodeManager.getMultipurpCodeIt(conn, MultipurpCodeManager.SUPPORT_JUDGE_MDB);

        List wkList = new ArrayList();

        // 汎用コードマスタが存在しない場合
        if (itl == null || !itl.hasNext()) {
            // 汎用コードマスタの未設定のエラーを出力
            String [] msgValues = {MultipurpCodeManager.SUPPORT_JUDGE_MDB};
            WarningLogHelper logHelper = new WarningLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId("システム自動");
            logHelper.setMessageId(MULTIPURP_ERROR);
            logHelper.setMessageValues(msgValues);
            logHelper.writeLog();
            // デフォルトのキューとして設定
            wkList.add("jms/SupportJudgeMDBQueue");
        } else {

            while (itl.hasNext()) {
                wkList.add(((String) ((HashMap) itl.next()).get(MultipurpCodeManager.CODE_PROP3)));
            }

        }

        // 初回コストのみなので、String配列に詰め替える
        String [] supportJudgeMDBBuffer = new String[wkList.size()];
        for (int i = 0; i < supportJudgeMDBBuffer.length; i++) {
            supportJudgeMDBBuffer[i] = (String)wkList.get(i);
        }

        // 取得値でリストを置き換える
        supportJudgeMDBList = supportJudgeMDBBuffer;

        return supportJudgeMDBList;
    }

    //CWK2-0001SP 追加開始
    /**
     * <p>[概 要] 警報グループのソート。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0001SP対応により追加。</p>
     */
    class AlarmGroupComparator implements Comparator {
        /**
         * <p>[概 要] 警報グループのソート。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param o1 情報１
         * @param o2 情報２
         * @return 判定結果
         */
        public int compare(Object o1, Object o2) {
            EditInfoAlarmBO s1 = (EditInfoAlarmBO)((List) o1).get(0);
            EditInfoAlarmBO s2 = (EditInfoAlarmBO)((List) o2).get(0);

//CWK2-0018SP 変更開始
//            if (Integer.toString(KeihouSbtCdConstants.POWER_FAILURE).equals(s1.getKeihousbtCd())
//                    && Integer.toString(KeihouSbtCdConstants.POWER_FAILURE).equals(s2.getKeihousbtCd())) {
//                // 停電の警報の場合はビルＩＤ順とする。
//                return s1.getBillId().compareTo(s2.getBillId());
//            } else if (Integer.toString(KeihouSbtCdConstants.POWER_FAILURE).equals(s1.getKeihousbtCd())) {
//                return 1;
//            } else if (Integer.toString(KeihouSbtCdConstants.POWER_FAILURE).equals(s2.getKeihousbtCd())) {
//                return -1;
//            } else {
//                // 停電以外の警報の場合は装置ＩＤ順とする。
//                return s1.getSotiId().compareTo(s2.getSotiId());
//            }
            if (KeihouSbtCdConstants.POWER_FAILURE == s1.getKeihousbtCd()
                    && KeihouSbtCdConstants.POWER_FAILURE == s2.getKeihousbtCd()) {
                // 停電の警報の場合はビルＩＤ順とする。
                return s1.getBillId().compareTo(s2.getBillId());
            } else if (KeihouSbtCdConstants.POWER_FAILURE == s1.getKeihousbtCd()) {
                return 1;
            } else if (KeihouSbtCdConstants.POWER_FAILURE == s2.getKeihousbtCd()) {
                return -1;
            } else {
                // 停電以外の警報の場合は装置ＩＤ順とする。
                return s1.getSotiId().compareTo(s2.getSotiId());
            }
//CWK2-0018SP 変更終了
        }
    }
    //CWK2-0001SP 追加終了

    //CWK2-0001SP 追加開始
    /**
     * <p>[概 要] 警報情報のソート。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0001SP対応により追加。</p>
     */
    class AlarmInfoComparator implements Comparator {
        /**
         * <p>[概 要] 警報グループのソート。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param o1 情報１
         * @param o2 情報２
         * @return 判定結果
         */
        public int compare(Object o1, Object o2) {
            EditInfoAlarmBO s1 = (EditInfoAlarmBO)o1;
            EditInfoAlarmBO s2 = (EditInfoAlarmBO)o2;

            //CWK2-0018SP 削除開始
            //if (Integer.toString(KeihouSbtCdConstants.RE_TESTING).equals(s1.getKeihousbtCd())
            //        == Integer.toString(KeihouSbtCdConstants.RE_TESTING).equals(s2.getKeihousbtCd())) {
            //CWK2-0018SP 削除終了
            //CWK2-0018SP 修正開始
            //if (s1.getAutoTaioFlg().equals(s2.getAutoTaioFlg())) {
            //    if (s1.getKeihousbtCd().equals(s2.getKeihousbtCd())) {
            //        if (Integer.toString(HeHuFlgConstants.GENERATING).equals(s1.getHeHuFlg())) {
            //            // 発生復旧フラグが発生警報の警報を優先とする。
            //            return -1;
            //        } else {
            //            return 1;
            //        }
            //    } else {
            //        return s1.getKeihousbtCd().compareTo(s2.getKeihousbtCd());
            //    }
            //} else {
            //    // 自動対応区分がＯＮの警報を優先とする。
            //    if (Integer.toString(AutoTaioFlgConstants.AUTO_SUPPORT).equals(s1.getAutoTaioFlg())) {
            //        return -1;
            //    } else {
            //        return 1;
            //    }
            //}
            if (s1.getAutoTaioFlg() == s2.getAutoTaioFlg()) {
                if (s1.getKeihousbtCd() == s2.getKeihousbtCd()) {
                    if (HeHuFlgConstants.GENERATING  == s1.getHeHuFlg()) {
                        // 発生復旧フラグが発生警報の警報を優先とする。
                        return -1;
                    } else {
                        return 1;
                    }
                } else {
                    return (s1.getKeihousbtCd() < s2.getKeihousbtCd() ? -1 : (s1.getKeihousbtCd() == s2.getKeihousbtCd() ? 0 : 1));
                }
            } else {
                // 自動対応区分がＯＮの警報を優先とする。
                if (AutoTaioFlgConstants.AUTO_SUPPORT == s1.getAutoTaioFlg()) {
                    return -1;
                } else {
                    return 1;
                }
            }
            //CWK2-0018SP 修正終了
            //CWK2-0018SP 削除開始
            //} else {
            //    // 警報種別ＣＤがＲＥ試験中の警報以外を優先とする。
            //    if (Integer.toString(KeihouSbtCdConstants.RE_TESTING).equals(s1.getKeihousbtCd())) {
            //        return 1;
            //    } else {
            //        return -1;
            //    }
            //}
            //CWK2-0018SP 削除終了
        }
    }
    //CWK2-0001SP 追加終了
}

/*
 * $Log: SupportAlarmAnalyzeLoadBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
