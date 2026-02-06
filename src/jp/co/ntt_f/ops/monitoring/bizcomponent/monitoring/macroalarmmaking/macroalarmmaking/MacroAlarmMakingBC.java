package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.macroalarmmaking.macroalarmmaking;

import java.sql.SQLException;
// CWK2-0108 FC 追加行
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
// CWK2-0108 FC 追加行
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SikikhKbnConstants;
// CWK2-0108 FC 追加行
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.common.util.GetMsgInstance;
import jp.co.ntt_f.ops.message.eis.node.group.GroundAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.MeasAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSibtCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSistCd;
// CWK2-0108 FC 追加行
import jp.co.ntt_f.ops.message.eis.node.items.KeihodtSbt;
import jp.co.ntt_f.ops.message.eis.node.items.MacroFlg;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] マクロ警報生成処理クラスです。</p>
 * <p>[詳 細] 警報分析機能より、電文を受信し、電文の警報と発生中警報を基にマクロ警報を生成します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/15 CWK2-0108 FC 対応。</p>
 * <p>        2006/05/15 CWK2-0264 SI4 対応。</p>
 * <p>        2006/05/15 CWK2-0100 PT2 対応。</p>
 * <p>        2006/07/09 CWK2-0043 PT2 対応。</p>
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2006/05/15 鈴木 加奈 CWK2-0108 FC バグ修正
 * @author 2006/05/15 鈴木 加奈 CWK2-0264 SI4 バグ修正
 * @author 2006/05/15 鈴木 加奈 CWK2-0100 PT2 バグ修正
 * @author 2006/07/09 鈴木 加奈 CWK2-0043 PT2 バグ修正
 */
public final class MacroAlarmMakingBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacroAlarmMakingBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "マクロ警報生成処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MacroAlarmMakingBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MacroAlarmMakingBC(BusinessComponentContext context) {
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

        try {

            // 編集用警報情報電文の取得
            EditMsgAlarmInfoBO editMsgAlarmInfoBO
                = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

            if (MHH.isDebug()) {
                MHH.debug("マクロ警報生成機能受信電文: " + editMsgAlarmInfoBO.toString());
            }

            // ＤＢコネクション取得
            DBConnection conn = (DBConnection)context.get(IBusinessComponent.DB_CONNECTION_KEY);

            // 警報一覧を取得
            EditAlarmInfoList editAlarmInfoList
                = editMsgAlarmInfoBO.getEditAlarmInfoList();

            // CWK2-0108 FC 修正開始
            // 警報情報電文の取得
            MsgAlarmInfoBO receivedMessage =
                (MsgAlarmInfoBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
            // CWK2-0100 PT2 削除行
//            MsgKind msgKind = receivedMessage.getMsgKind();

            Map macroKeihoMap = new HashMap();  // マクロ警報IDとマクロ条件警報IDとのマッピング情報
            Map macroKeihjMap = new HashMap();  // マクロ警報条件警報の警報情報保存用

            // 共通項目の電文種別が地気初期情報または計測しきい値逸脱初期情報の場合
            // CWK2-0100 PT2 修正開始
//            if (msgKind.isGroundInit() || msgKind.isMeasInit())) {
//                getMacroKeihoIdInit(conn, editAlarmInfoList, msgKind,
//                        macroKeihoMap, macroKeihjMap);
            if (receivedMessage != null
                    && (receivedMessage.getMsgKind().isGroundInit()
                            || receivedMessage.getMsgKind().isMeasInit())) {
                getMacroKeihoIdInit(conn, editAlarmInfoList, receivedMessage.getMsgKind(),
                                    macroKeihoMap, macroKeihjMap);
                // CWK2-0100 PT2 修正終了

            } else {
                // それ以外の場合
                // マクロ警報条件情報取得処理
                getMacroKeihoId(conn, editAlarmInfoList, macroKeihoMap, macroKeihjMap);
            }

//            // マクロ警報ＩＤ情報取得処理
//            MacroKeihoIdGetDAO macroKeihoIdGetDAO = new MacroKeihoIdGetDAO(null);
//
//            Map macroKeihoMap = new HashMap();  // マクロ警報IDとマクロ条件警報IDとのマッピング情報
//            Map macroKeihjMap = new HashMap();  // マクロ警報条件警報の警報情報保存用
//
//            // 以下、警報数分だけ繰り返す
//            for (int i = 0; i < editAlarmInfoList.size(); i++) {
//
//                // 編集用警報情報を取得
//                AbstractEditAlarmInfoGroup editAlarmInfoGroup = editAlarmInfoList.get(i);
//                MsgKind msgKind = editAlarmInfoGroup.getAlarmInfoGroup().getMsgKind(); // 電文種別
//
//                // 発生復旧フラグがＮＵＬＬでない かつ 電文種別がSNMPTrapではない場合
//                if (editAlarmInfoGroup.getHanteiHeHuFlg() != NullValueConstants.INT_NULL
//                        && !msgKind.isSnmpTrap()) {
//
//                    // 警報情報を取得
//                    AbstractAlarmInfoGroup alarmInfoGroup = editAlarmInfoGroup.getAlarmInfoGroup();
//
//                    MacroFlg macroFlg = MacroFlg.NULL;
//
//                    // 警報情報（地気）の場合
//                    if (GetMsgInstance.isGroundAlarmInfo(msgKind)) {
//
//                        GroundAlarmInfoBO groundAlarmInfoBO = (GroundAlarmInfoBO)alarmInfoGroup;
//                        macroFlg = groundAlarmInfoBO.getMacroFlg();
//
//                    // 警報情報（計測）の場合
//                    } else if (GetMsgInstance.isMeasAlarmInfo(msgKind)) {
//
//                        MeasAlarmInfoBO measAlarmInfoBO = (MeasAlarmInfoBO)alarmInfoGroup;
//                        macroFlg = measAlarmInfoBO.getMacroFlg();
//
//                    }
//                    // マクロ警報フラグが対象の場合
//                    if (macroFlg.isTarget()) {
//
//                        // マクロ警報条件検索処理
//                        MacroKeihjBO macroKeihjSrchBO = new MacroKeihjBO();
//                        macroKeihjSrchBO.setKeihouCd(alarmInfoGroup.getKeihouCd().getValue());       // 警報内容ＣＤ
//                        macroKeihjSrchBO.setSotiId(alarmInfoGroup.getSotiId().getValue());           // 監視装置ＩＤ
//                        macroKeihjSrchBO.setKeihousbtCd(alarmInfoGroup.getKeihouSbtCd().getValue()); // 警報種別ＣＤ
//                        macroKeihjSrchBO.setSikikhKbn(toSikikhKbn(
//                                alarmInfoGroup.getKeihoSibtCd(), alarmInfoGroup.getKeihoSistCd())); // しきい値警報区分
//
//                        if (MHH.isDebug()) {
//                            MHH.debug("マクロ警報条件情報（検索）macroKeihjSrchBO " + macroKeihjSrchBO.toString());
//                        }
//                        // マクロ警報ＩＤ情報取得処理
//                        List lst = (List)macroKeihoIdGetDAO.select(conn, macroKeihjSrchBO);
//
//                        Iterator itr = lst.iterator();
//
//                        while (itr.hasNext()) {
//
//                            // 該当するマクロ対象警報のマクロ警報条件情報
//                            MacroKeihoIdBO macroKeihoIdBO = (MacroKeihoIdBO)itr.next();
//
//                            if (MHH.isDebug()) {
//                                MHH.debug("マクロ警報ＩＤ情報 macroKeihoIdBO " + macroKeihoIdBO.toString());
//                            }
//                            String macroKeihcId = macroKeihoIdBO.getMacroKeihcId();
//                            // マクロ警報ＩＤを一時保管する
//                            macroKeihoMap.put(macroKeihoIdBO.getMacroKeihoId(), macroKeihcId);
//                            // 該当するマクロ対象警報情報をマクロ警報条件ＩＤとマッピングする
//                            macroKeihjMap.put(macroKeihcId, editAlarmInfoGroup);
//                        }
//                    }
//                }
//            }
//
            // CWK2-0108 FC 修正終了

            // マクロ対象警報が存在しない場合は、処理を終了する
            if (macroKeihoMap.isEmpty()) {

                if (MHH.isDebug()) {
                    MHH.debug("マクロ対象警報が存在しないため、処理を終了します。");
                }
                return;
            }

            if (MHH.isDebug()) {
                MHH.debug("マクロ警報ＩＤ(保存情報) macroKeihoMap " + macroKeihoMap.toString());
                MHH.debug("マクロ警報条件警報(保存情報) macroKeihjMap " + macroKeihjMap.toString());
            }


            // マクロ警報生成に必要なすべてのマクロ警報条件情報を取得する
            MacroKeihoIdListBO macroKeihoIdListBO = new MacroKeihoIdListBO();
            macroKeihoIdListBO.setMacroKeihoIdSet(macroKeihoMap.keySet());

            if (MHH.isDebug()) {
                MHH.debug("マクロ警報ＩＤリスト macroKeihoIdListBO " + macroKeihoIdListBO.toString());
            }
            // マクロ警報条件情報取得処理
            MacroKeihjGetDAO macroKeihjGetDAO = new MacroKeihjGetDAO(null);
            List lstAllMacroKeihj = (List)macroKeihjGetDAO.select(conn, macroKeihoIdListBO);

            Iterator itrAllMacroKeihj = lstAllMacroKeihj.iterator();

            // 取得したマクロ警報条件情報を基にマクロ警報を生成する
            MacroKeihjBO tempMacroKeihjBO = null;
            String tempMacroKeihoId = null; // macroKeihoSet内のマクロ警報条件ＩＤ
            boolean makingFlg = false;     // マクロ警報条件が不成立の場合、false となる
            int macroKeihjNum = 0;          // マクロ警報の条件となる警報の件数

            while (itrAllMacroKeihj.hasNext()) {

                MacroKeihjBO macroKeihjBO = (MacroKeihjBO)itrAllMacroKeihj.next();

                if (MHH.isDebug()) {
                    MHH.debug("マクロ警報条件情報（検索結果） macroKeihjBO " + macroKeihjBO);
                    MHH.debug("マクロ警報条件情報（前回の検索結果） tempMacroKeihjBO " + tempMacroKeihjBO);
                }
                String macroKeihoId = macroKeihjBO.getMacroKeihoId();

                // マクロ警報ＩＤのブレーク条件
                if (tempMacroKeihoId == null || !macroKeihoId.equals(tempMacroKeihoId)) {

                    if (MHH.isDebug()) {
                        MHH.debug("▼▼▼ マクロ警報ＩＤがブレークしました。 ▼▼▼ "
                                + "makingFlg = " + makingFlg + ", macroKeihjNum = " + macroKeihjNum);
                    }
                    tempMacroKeihoId = macroKeihoId;

                    // マクロ警報電文生成
                    if (makingFlg) {

                        //マクロ警報電文生成(発生)
                        macroAlarmInfoMaking(
                                context, macroKeihjMap, macroKeihoMap,
                                tempMacroKeihjBO, macroKeihjNum, HeHuFlgConstants.GENERATING);

                    } else if (macroKeihjNum > 0) {

                        //マクロ警報電文生成(復旧)
                        macroAlarmInfoMaking(
                                context, macroKeihjMap,  macroKeihoMap,
                                tempMacroKeihjBO, macroKeihjNum, HeHuFlgConstants.RESTORATION);
                    }
                    makingFlg = true;
                    macroKeihjNum = 0;
                }

                // マクロ警報条件の成立、不成立の判定を行う
                if (makingFlg) {

                    if (macroKeihjMap.containsKey(macroKeihjBO.getMacroKeihcId())) {

                        // 電文に対しての発生・復旧チェックを行い判定する
                        makingFlg = heHuMSGCheck(macroKeihjMap, macroKeihjBO);
                    } else {

                        // 発生中警報に対しての発生・復旧チェックを行い判定する
                        makingFlg =  heHuDBCheck(conn, macroKeihjBO);
                    }

                }
                macroKeihjNum++;
                tempMacroKeihjBO = macroKeihjBO;

            }

            // マクロ警報電文生成
            if (makingFlg) {

                //マクロ警報電文生成(発生)
                macroAlarmInfoMaking(
                        context, macroKeihjMap, macroKeihoMap,
                        tempMacroKeihjBO, macroKeihjNum, HeHuFlgConstants.GENERATING);

            } else if (macroKeihjNum > 0) {

                //マクロ警報電文生成(復旧)
                macroAlarmInfoMaking(
                        context, macroKeihjMap,  macroKeihoMap,
                        tempMacroKeihjBO, macroKeihjNum, HeHuFlgConstants.RESTORATION);
            }

            if (MHH.isDebug()) {
                MHH.debug("マクロ警報生成機能終了時電文: " + editMsgAlarmInfoBO.toString());
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }


        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }

    /**
     * <p>[概 要] マクロ警報条件情報(初期情報取得)の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/05/16 CWK2-0108 FC 対応により追加。</p>
     * @param conn コネクション
     * @param editAlarmInfoList 編集用警報情報リスト
     * @param msgKind 電文種別
     * @param macroKeihjMap 編集用警報情報の格納情報
     * @param macroKeihoMap マクロ警報IDとマクロ警報条件IDのマッピング
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void getMacroKeihoIdInit(
            DBConnection conn,
            EditAlarmInfoList editAlarmInfoList,
            MsgKind msgKind,
            Map macroKeihoMap,
            Map macroKeihjMap
        )throws SQLException {

        // 警報電文から情報転送装置ＩＤを取得
        String xferId = null;
        if (!editAlarmInfoList.isEmpty()) {
            xferId = editAlarmInfoList.get(0).getAlarmInfoGroup().getXferId().getValue();
        }
        if (MHH.isDebug()) {
            MHH.debug("情報転送装置ＩＤ = [" + xferId + "]");
        }

        // マクロ警報ＩＤ情報取得処理
        MacroKeihjBO macroKeihjSrchBO = new MacroKeihjBO();
        macroKeihjSrchBO.setXferId(xferId);

        List lst = null;
        if (msgKind.isGroundInit()) {
            // 共通項目の電文種別が地気初期情報の場合
            MacroKeihoIdGetGroundInitDAO macroKeihoIdGetGroundInitDAO = new MacroKeihoIdGetGroundInitDAO(null);
            lst = (List)macroKeihoIdGetGroundInitDAO.select(conn, macroKeihjSrchBO);

        } else if (msgKind.isMeasInit()) {
            //共通項目の電文種別が時間しきい値逸脱初期情報の場合
            MacroKeihoIdGetInitDAO macroKeihoIdGetInitDAO = new MacroKeihoIdGetInitDAO(null);
            lst = (List)macroKeihoIdGetInitDAO.select(conn, macroKeihjSrchBO);

        }

        Iterator itr = lst.iterator();

        while (itr.hasNext()) {

            // 該当するマクロ対象警報のマクロ警報条件情報
            MacroKeihjBO macroKeihoIdBO = (MacroKeihjBO)itr.next();

            if (MHH.isDebug()) {
                MHH.debug("マクロ警報ＩＤ情報 macroKeihoIdBO " + macroKeihoIdBO.toString());
            }
            String macroKeihcId = macroKeihoIdBO.getMacroKeihcId();
            // マクロ警報ＩＤを一時保管する
            macroKeihoMap.put(macroKeihoIdBO.getMacroKeihoId(), macroKeihcId);

            for (int i = 0; i < editAlarmInfoList.size(); i++) {

                // 編集用警報情報を取得
                AbstractEditAlarmInfoGroup editAlarmInfoGroup = editAlarmInfoList.get(i);
                // 警報情報を取得
                AbstractAlarmInfoGroup alarmInfoGroup = editAlarmInfoGroup.getAlarmInfoGroup();

                if (editAlarmInfoGroup.getHanteiHeHuFlg() != NullValueConstants.INT_NULL
                        && macroKeihoIdBO.getSotiId().equals(alarmInfoGroup.getSotiId().getValue())
                        && macroKeihoIdBO.getKeihouCd() == alarmInfoGroup.getKeihouCd().getValue()
                        && macroKeihoIdBO.getKeihousbtCd() == alarmInfoGroup.getKeihouSbtCd().getValue()
                        && macroKeihoIdBO.getSikikhKbn() == toSikikhKbn(
                                alarmInfoGroup.getKeihoSibtCd(), alarmInfoGroup.getKeihoSistCd())) {

                    // 該当するマクロ対象警報情報をマクロ警報条件ＩＤとマッピングする
                    macroKeihjMap.put(macroKeihcId, editAlarmInfoGroup);
                    if (MHH.isDebug()) {
                        MHH.debug("macroKeihjMap:Key=[" + macroKeihcId + "]:[" + alarmInfoGroup.getSotiId() + "]");
                    }
                }
            }
        }
    }

    /**
     * <p>[概 要] マクロ警報条件情報の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/05/16 CWK2-0108 FC 対応により追加。</p>
     * @param conn コネクション
     * @param editAlarmInfoList 編集用警報情報リスト
     * @param macroKeihjMap 編集用警報情報の格納情報
     * @param macroKeihoMap マクロ警報IDとマクロ警報条件IDのマッピング
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void getMacroKeihoId(
            DBConnection conn,
            EditAlarmInfoList editAlarmInfoList,
            Map macroKeihoMap,
            Map macroKeihjMap
        ) throws SQLException {

        // マクロ警報ＩＤ情報取得処理
        MacroKeihoIdGetDAO macroKeihoIdGetDAO = new MacroKeihoIdGetDAO(null);

        // 以下、警報数分だけ繰り返す
        for (int i = 0; i < editAlarmInfoList.size(); i++) {

            // 編集用警報情報を取得
            AbstractEditAlarmInfoGroup editAlarmInfoGroup = editAlarmInfoList.get(i);
            MsgKind msgKind = editAlarmInfoGroup.getAlarmInfoGroup().getMsgKind(); // 電文種別

            // 発生復旧フラグがＮＵＬＬでない かつ 電文種別がSNMPTrapではない場合
            if (editAlarmInfoGroup.getHanteiHeHuFlg() != NullValueConstants.INT_NULL
                    && !msgKind.isSnmpTrap()) {

                // 警報情報を取得
                AbstractAlarmInfoGroup alarmInfoGroup = editAlarmInfoGroup.getAlarmInfoGroup();

                MacroFlg macroFlg = MacroFlg.NULL;

                // 警報情報（地気）の場合
                if (GetMsgInstance.isGroundAlarmInfo(msgKind)) {

                    GroundAlarmInfoBO groundAlarmInfoBO = (GroundAlarmInfoBO)alarmInfoGroup;
                    macroFlg = groundAlarmInfoBO.getMacroFlg();

                // 警報情報（計測）の場合
                } else if (GetMsgInstance.isMeasAlarmInfo(msgKind)) {

                    MeasAlarmInfoBO measAlarmInfoBO = (MeasAlarmInfoBO)alarmInfoGroup;
                    macroFlg = measAlarmInfoBO.getMacroFlg();

                }
                // マクロ警報フラグが対象の場合
                if (macroFlg.isTarget()) {

                    // マクロ警報条件検索処理
                    MacroKeihjBO macroKeihjSrchBO = new MacroKeihjBO();
                    macroKeihjSrchBO.setKeihouCd(alarmInfoGroup.getKeihouCd().getValue());       // 警報内容ＣＤ
                    macroKeihjSrchBO.setSotiId(alarmInfoGroup.getSotiId().getValue());           // 監視装置ＩＤ
                    macroKeihjSrchBO.setKeihousbtCd(alarmInfoGroup.getKeihouSbtCd().getValue()); // 警報種別ＣＤ
                    macroKeihjSrchBO.setSikikhKbn(toSikikhKbn(
                            alarmInfoGroup.getKeihoSibtCd(), alarmInfoGroup.getKeihoSistCd())); // しきい値警報区分

                    if (MHH.isDebug()) {
                        MHH.debug("マクロ警報条件情報（検索）macroKeihjSrchBO " + macroKeihjSrchBO.toString());
                    }
                    // マクロ警報ＩＤ情報取得処理
                    List lst = (List)macroKeihoIdGetDAO.select(conn, macroKeihjSrchBO);

                    Iterator itr = lst.iterator();

                    while (itr.hasNext()) {

                        // 該当するマクロ対象警報のマクロ警報条件情報
                        MacroKeihoIdBO macroKeihoIdBO = (MacroKeihoIdBO)itr.next();

                        if (MHH.isDebug()) {
                            MHH.debug("マクロ警報ＩＤ情報 macroKeihoIdBO " + macroKeihoIdBO.toString());
                        }
                        String macroKeihcId = macroKeihoIdBO.getMacroKeihcId();
                        // マクロ警報ＩＤを一時保管する
                        macroKeihoMap.put(macroKeihoIdBO.getMacroKeihoId(), macroKeihcId);
                        // 該当するマクロ対象警報情報をマクロ警報条件ＩＤとマッピングする
                        macroKeihjMap.put(macroKeihcId, editAlarmInfoGroup);
                    }
                }
            }
        }
    }

    /**
     * <p>[概 要] マクロ警報条件受信情報に必要な情報を格納し、マクロ警報情報生成処理クラスを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] (以下を参照)</p>
     * <ol type="1">
     * <li>マクロ警報の発生・復旧チェックを行います。</li>
     * <li>マクロ警報成立後、復旧警報の場合は、発生中の警報ＩＤをマクロ警報条件受信情報に格納します。</li>
     * <li>マクロ警報情報を生成するにあたって必要な情報を、受信電文より取得し、マクロ警報条件受信情報へ格納します。</li>
     * <li>マクロ警報情報生成処理クラスを実行します。</li>
     * </ol>
     * @param context   共有オブジェクト格納オブジェクト
     * @param macroKeihjMap 編集用警報情報の格納情報
     * @param macroKeihoMap マクロ警報IDとマクロ警報条件IDのマッピング
     * @param macroKeihjBO マクロ警報条件情報
     * @param macroKeihjNum マクロ警報条件警報の件数
     * @param heHuFlg 発生復旧フラグ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void macroAlarmInfoMaking(
            BusinessComponentContext context,
            Map macroKeihjMap,
            Map macroKeihoMap,
            MacroKeihjBO macroKeihjBO,
            int macroKeihjNum,
            int heHuFlg
        )throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // マクロ警報の発生復旧チェック
        DBConnection conn = (DBConnection)context.get(IBusinessComponent.DB_CONNECTION_KEY);

        boolean judge = false;

        if (MHH.isDebug()) {
            MHH.debug("マクロ警報条件情報 macroAlarmInfoMaking#macroKeihjBO " + macroKeihjBO);
        }
        // マクロ警報警報発生復旧判定処理
        MacroKeihoHeHuJudgeDAO heHuJudgeDAO = new MacroKeihoHeHuJudgeDAO(null);
        List lst = (List)heHuJudgeDAO.select(conn, macroKeihjBO);

        if (MHH.isDebug()) {
            if (lst.isEmpty()) {
                MHH.debug("発生中警報検索結果(マクロ) macroAlarmInfoMaking#keihoIdBO null ");
            } else {
                MHH.debug("発生中警報検索結果(マクロ) macroAlarmInfoMaking#keihoIdBO " + lst.get(0));
            }
        }
        switch (heHuFlg) {
            // マクロ警報の発生・復旧フラグ = "発生"
            case HeHuFlgConstants.GENERATING:
                judge = lst.isEmpty();
                break;
            // マクロ警報の発生・復旧フラグ = "復旧"
            case HeHuFlgConstants.RESTORATION:
                judge = !lst.isEmpty();
                break;
            default:
        }

        if (MHH.isDebug()) {
            MHH.debug("判定結果 macroAlarmInfoMaking#judge " + judge);
        }
        // 発生・復旧チェックで成立しなかったら処理をせず終了
        if (!judge) {
            return;
        }

        // マクロ警報条件受信情報
        MacroKeihjRecvBO macroKeihjRecvBO = new MacroKeihjRecvBO();

        // 復旧時の場合発生時の警報ＩＤを取得する
        if (heHuFlg == HeHuFlgConstants.RESTORATION) {
            KeihoIdBO keihoId = (KeihoIdBO)lst.get(0);
            macroKeihjRecvBO.setKeihoId(keihoId.getKeihoId());
        }

        // マクロ警報IDを取得
        String macroKehioId = macroKeihjBO.getMacroKeihoId();

        // マクロ警報条件ＩＤを取得（map のマッピングキー）
        String macroKeihcId = (String)macroKeihoMap.get(macroKehioId);

        // 保存してある、マクロ警報条件となる警報情報を取得する
        AbstractEditAlarmInfoGroup editAlarmInfo = (AbstractEditAlarmInfoGroup)macroKeihjMap.get(macroKeihcId);

        macroKeihjRecvBO.setMacroKeihoId(macroKehioId);                                    // マクロ警報ＩＤ
        // CWK2-0108 FC 修正開始
//        macroKeihjRecvBO.setKeihodtSbt(editAlarmInfo.getAlarmInfoGroup().getKeihodtSbt()); // 警報日時識別
//        macroKeihjRecvBO.setTourokuMdt(editAlarmInfo.getTourokuMdt());                     // 登録日時
        macroKeihjRecvBO.setHeHuFlg(heHuFlg);                                              // 発生復旧フラグ
        if (editAlarmInfo != null) {
            macroKeihjRecvBO.setKeihodtSbt(editAlarmInfo.getAlarmInfoGroup().getKeihodtSbt()); // 警報日時識別
            macroKeihjRecvBO.setTourokuMdt(editAlarmInfo.getTourokuMdt());                     // 登録日時

        } else {
            // 警報電文から警報日時識別、時間情報を取得
            // 編集用警報情報電文の取得
            EditMsgAlarmInfoBO editMsgAlarmInfoBO
                = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
            EditAlarmInfoList editAlarmInfoList = editMsgAlarmInfoBO.getEditAlarmInfoList();
            byte keihodtSbt = NullValueConstants.BYTE_NULL;
            Timestamp tourokuMdt = null;
            if (!editAlarmInfoList.isEmpty()) {
                keihodtSbt = editAlarmInfoList.get(0).getAlarmInfoGroup().getKeihodtSbt().getValue();
                tourokuMdt = editAlarmInfoList.get(0).getTourokuMdt();
            }
            macroKeihjRecvBO.setKeihodtSbt(new KeihodtSbt(keihodtSbt));
            macroKeihjRecvBO.setTourokuMdt(tourokuMdt);

        }
        // CWK2-0108 FC 修正終了

        // マクロ警報条件となる警報が1つの場合 かつ
        //     マクロ警報の監視装置ＩＤとマクロ警報条件となる監視装置ＩＤが同一の場合
        // CWK2-0264 SI4 修正開始
//        if (macroKeihjNum == 1
//                && editAlarmInfo.getAlarmInfoGroup().getSotiId().getValue().trim().equals(
//                        macroKeihjBO.getSotiId().trim())) {
        if (macroKeihjNum == 1
                && macroKeihjBO.getMacroSotiId().trim().equals(
                        macroKeihjBO.getSotiId().trim())
                && editAlarmInfo != null) {
            // CWK2-0264 SI4 修正終了

            // 計測値グループＩＤを設定
            macroKeihjRecvBO.setKeisokuGid(editAlarmInfo.getKeisokuGid());
            // CWK2-0043 SI4 削除開始
//            // 情報転送装置ＩＤを設定
//            macroKeihjRecvBO.setXferId(editAlarmInfo.getAlarmInfoGroup().getXferId());
//
//            MsgKind msgKind = editAlarmInfo.getAlarmInfoGroup().getMsgKind();
//
//            // センタ接続装置ＩＤを設定
//            if (GetMsgInstance.isGroundAlarmInfo(msgKind)) {
//
//                GroundAlarmInfoBO groundAlarmInfoBO = (GroundAlarmInfoBO)editAlarmInfo.getAlarmInfoGroup();
//                macroKeihjRecvBO.setCenterDivId(groundAlarmInfoBO.getCenterDivId());
//
//            } else if (GetMsgInstance.isMeasAlarmInfo(msgKind)) {
//
//                MeasAlarmInfoBO measAlarmInfoBO = (MeasAlarmInfoBO)editAlarmInfo.getAlarmInfoGroup();
//                macroKeihjRecvBO.setCenterDivId(measAlarmInfoBO.getCenterDivId());
//            }
            // CWK2-0043 SI4 削除終了
        }
        if (MHH.isDebug()) {
            MHH.debug("マクロ警報受信情報 macroAlarmInfoMaking#macroKeihjRecvBO " + macroKeihjRecvBO);
        }
        context.put(MacroAlarmInfoMakingBC.MACRO_KEIHJ_RECV_MSG_KEY, macroKeihjRecvBO);

        // マクロ警報情報生成処理
        IBusinessComponent bc = new MacroAlarmInfoMakingBC(context);
        bc.action();
    }

    /**
     * <p>[概 要] 受信した電文に対して発生・復旧チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] マクロ警報条件情報を基に受信した電文を検索し、検索結果とマクロ警報条件の発生・復旧フラグを比較し
     *            正しいか正しくないか判定します。<br>
     *            (以下を参照)
     * </p>
     * <ol type="1">
     * <li>マクロ警報条件の発生・復旧フラグ = "発生" かつ 電文・判定後発生・復旧フラグ = "発生"の場合 true を返します。</li>
     * <li>マクロ警報条件の発生・復旧フラグ = "発生" かつ 電文・判定後発生・復旧フラグ = "復旧"の場合 false を返します。</li>
     * <li>マクロ警報条件の発生・復旧フラグ = "復旧" かつ 電文・判定後発生・復旧フラグ = "発生"の場合 false を返します。</li>
     * <li>マクロ警報条件の発生・復旧フラグ = "復旧" かつ 電文・判定後発生・復旧フラグ = "復旧"の場合 true を返します。</li>
     * </ol>
     * @param macroKeihjMap 編集用警報情報
     * @param macroKeihjBO   マクロ警報条件情報
     * @return 正しいければ、 true、そうでなければ、 false
     */
    private boolean heHuMSGCheck(Map macroKeihjMap, MacroKeihjBO macroKeihjBO) {

        // マクロ警報条件ＩＤを取得（map のマッピングキー）
        String macroKeihcId = macroKeihjBO.getMacroKeihcId();

        AbstractEditAlarmInfoGroup editAlarmInfo = (AbstractEditAlarmInfoGroup)macroKeihjMap.get(macroKeihcId);
        boolean ret = macroKeihjBO.getHeHuFlg() == editAlarmInfo.getHanteiHeHuFlg();

        if (MHH.isDebug()) {
            MHH.debug("マクロ警報条件(電文)の成立、不成立の判定結果 heHuMSGCheck# " + ret);
        }
        return ret;
    }

    /**
     * <p>[概 要] 発生中警報に対して発生・復旧チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] マクロ警報条件情報を基に発生中警報を検索し、検索結果とマクロ警報条件の発生・復旧フラグを比較し
     *            正しいか正しくないか判定します。<br>
     *            (以下を参照)
     * </p>
     * <ol type="1">
     * <li>マクロ警報条件の発生・復旧フラグ = "発生" かつ 検索結果有りの場合 true を返します。</li>
     * <li>マクロ警報条件の発生・復旧フラグ = "発生" かつ 検索結果無しの場合 false を返します。</li>
     * <li>マクロ警報条件の発生・復旧フラグ = "復旧" かつ 検索結果有りの場合 false を返します。</li>
     * <li>マクロ警報条件の発生・復旧フラグ = "復旧" かつ 検索結果有りの場合 true を返します。</li>
     * </ol>
     * @param conn コネクション
     * @param macroKeihjBO   マクロ警報条件情報
     * @return 正しいければ、 true、そうでなければ、 false
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean heHuDBCheck(DBConnection conn, MacroKeihjBO macroKeihjBO) throws SQLException {

        boolean ret = false;

        // 発生中警報検索条件を設定
        KeihoGetCondBO keihoGetCondBO = new KeihoGetCondBO();

        keihoGetCondBO.setBillId(macroKeihjBO.getBillId());
        keihoGetCondBO.setSotiId(macroKeihjBO.getSotiId());
        keihoGetCondBO.setKeihouCd(macroKeihjBO.getKeihouCd());
        keihoGetCondBO.setKeihousbtCd(macroKeihjBO.getKeihousbtCd());
        // しきい値警報区分より警報識別ＣＤ、警報識別詳細ＣＤに変換
        int sikikhKbn = macroKeihjBO.getSikikhKbn();
        keihoGetCondBO.setKeihoSibtCd(toKeihoSibtCd(sikikhKbn));
        keihoGetCondBO.setKeihoSistCd(toKeihoSistCd(sikikhKbn));

        if (MHH.isDebug()) {
            MHH.debug("発生中警報検索条件 heHuDBCheck#keihoGetCondBO " + keihoGetCondBO);
        }
        // 発生中警報発生復旧判定処理
        KeihoHeHuJudgeDAO heHuJudgeDAO = new KeihoHeHuJudgeDAO(null);
        List lst = (List)heHuJudgeDAO.select(conn, keihoGetCondBO);

        if (MHH.isDebug()) {
            if (lst.isEmpty()) {
                MHH.debug("発生中警報検索結果 heHuDBCheck#keihoIdBO null ");
            } else {
                MHH.debug("発生中警報検索結果 heHuDBCheck#keihoIdBO " + lst.get(0));
            }
        }
        int heHuFlg = macroKeihjBO.getHeHuFlg();

        switch (heHuFlg) {
            // マクロ警報条件の発生・復旧フラグ = "発生"
            case HeHuFlgConstants.GENERATING:
                ret = !lst.isEmpty();
                break;
            // マクロ警報条件の発生・復旧フラグ = "復旧"
            case HeHuFlgConstants.RESTORATION:
                ret = lst.isEmpty();
            default:
        }
        if (MHH.isDebug()) {
            MHH.debug("マクロ警報条件(DB)の成立、不成立の判定結果 heHuDBCheck# " + ret);
        }
        return ret;
    }

    /**
     * <p>[概 要] 警報識別ＣＤ、警報識別詳細ＣＤから、しきい値警報区分に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *  @param keihoSibtCd 警報識別ＣＤ
     *  @param keihoSistCd 警報識別詳細ＣＤ
     *  @return しきい値警報区分
     */
    private int toSikikhKbn(KeihoSibtCd keihoSibtCd, KeihoSistCd keihoSistCd) {

        int ret = NullValueConstants.INT_NULL;

        if (keihoSibtCd.isGround()) {
            // 地気
            ret = SikikhKbnConstants.GROUND;

        } else if (keihoSibtCd.isTimeThrhld()) {

            if (keihoSistCd.isTimeThrhld1()) {
                // 時間しきい値１
                ret = SikikhKbnConstants.TIME_THRHID1;
            } else if (keihoSistCd.isTimeThrhld2()) {
                // 時間しきい値１
                ret = SikikhKbnConstants.TIME_THRHID2;
            }
        } else if (keihoSibtCd.isMeasThrhld()) {

            if (keihoSistCd.isMonitorMaxThrhld()) {
                // 監視上限しきい値
                ret = SikikhKbnConstants.MONITOR_MAX;

            } else if (keihoSistCd.isMonitorMinThrhld()) {
                // 監視下限しきい値
                ret = SikikhKbnConstants.MONITOR_MIN;

            } else if (keihoSistCd.isPreserveMaxThrhld()) {
                // 保全上限しきい値
                ret = SikikhKbnConstants.MAINTENANCE_MAX;

            } else if (keihoSistCd.isPreserveMinThrhld()) {
                // 保全下限しきい値
                ret = SikikhKbnConstants.MAINTENANCE_MIN;
            }
        }

        return ret;
    }

    /**
     * <p>[概 要] しきい値警報区分から、警報識別ＣＤに変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *  @param sikikhKbn しきい値警報区分
     *  @return 警報識別ＣＤ
     */
    private int toKeihoSibtCd(int sikikhKbn) {

        int ret = NullValueConstants.INT_NULL;

        // しきい値警報区分
        switch (sikikhKbn) {
            case SikikhKbnConstants.GROUND:
                // 地気
                ret = KeihoSibtCdConstants.CHANGE_GROUND;
                break;
            case SikikhKbnConstants.TIME_THRHID1:
            case SikikhKbnConstants.TIME_THRHID2:
                // 時間しきい値
                ret = KeihoSibtCdConstants.TIME_THRESHOLD;
                break;
            case SikikhKbnConstants.MONITOR_MAX:
            case SikikhKbnConstants.MONITOR_MIN:
            case SikikhKbnConstants.MAINTENANCE_MAX:
            case SikikhKbnConstants.MAINTENANCE_MIN:
                // 計測しきい値
                ret = KeihoSibtCdConstants.MEAS_THRESHOLD;
                break;
            default:
        }

        return ret;
    }

    /**
     * <p>[概 要] しきい値警報区分から、警報識別詳細ＣＤに変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *  @param sikikhKbn しきい値警報区分
     *  @return 警報識別詳細ＣＤ
     */
    private int toKeihoSistCd(int sikikhKbn) {

        int ret = NullValueConstants.INT_NULL;

        // しきい値警報区分
        switch (sikikhKbn) {
            case SikikhKbnConstants.GROUND:
                // 地気
                ret = KeihoSistCdConstants.NON_SETUP;
                break;
            case SikikhKbnConstants.TIME_THRHID1:
                // 時間しきい値１
                ret = KeihoSistCdConstants.TIME_THRHID1;
                break;
            case SikikhKbnConstants.TIME_THRHID2:
                // 時間しきい値２
                ret = KeihoSistCdConstants.TIME_THRHID2;
                break;
            case SikikhKbnConstants.MONITOR_MAX:
                // 監視上限しきい値
                ret = KeihoSistCdConstants.MONITOR_MAX;
                break;
            case SikikhKbnConstants.MONITOR_MIN:
                // 監視下限しきい値
                ret = KeihoSistCdConstants.MONITOR_MIN;
                break;
            case SikikhKbnConstants.MAINTENANCE_MAX:
                // 保全上限しきい値
                ret = KeihoSistCdConstants.MAINTENANCE_MAX;
                break;
            case SikikhKbnConstants.MAINTENANCE_MIN:
                // 保全下限しきい値
                ret = KeihoSistCdConstants.MAINTENANCE_MIN;
                break;
            default:
        }

        return ret;
    }

}

/*
 * $Log: MacroAlarmMakingBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
