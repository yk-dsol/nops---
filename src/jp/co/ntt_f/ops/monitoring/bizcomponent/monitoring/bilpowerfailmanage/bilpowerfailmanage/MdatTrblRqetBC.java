package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.bilpowerfailmanage.bilpowerfailmanage;

import java.sql.SQLException;
import java.util.ArrayList;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
import jp.co.ntt_f.ops.common.constants.MainDuringTrblFlagConstants;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSistCd;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
//CW22-0342SI 追加 開始
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.equipstat.UpperEquipCommTrblGetDAO;
//CW22-0342SI 追加 終了
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] M系異常判定処理を実行します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/1/11 v2_2-18 新規
 * <p>[履 歴] 2007/3/29 CW22-0240SI　修正
 * <p>[履 歴] 2007/4/25 CW22-0342SI　修正
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/1/11　大久保彰  初版
 * @author 2007/3/29　大久保彰  CW22-0240SI　修正
 * @author 2007/4/25　大久保彰  CW22-0342SI　修正
 */
final class MdatTrblRqetBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MdatTrblRqetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MdatTrblRqetBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報電文M系異常判定処理";

    /**
     * M系異常リストをコンテキストへ設定する際に指定するキーです。
     */
    public static final String SYSTEM_ABNORMALITY_KEY = "SYSTEM_ABNORMALITY_KEY";

    /**
     * 固定定数0 です。
     */
    public static final int ZERO = 0;

    /**
     * 固定定数1 です。
     */
    public static final int ONE = 1;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MdatTrblRqetBC(BusinessComponentContext context) {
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

        // 呼び元に返却する状態変化対象リストです。
        ArrayList abnormalityList = new ArrayList();

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始");
        }

        // コンテキストから警報情報電文のリストを取り出します。
        EditMsgAlarmInfoBO msg
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
        EditAlarmInfoList alarmList = msg.getEditAlarmInfoList();

        if (MHH.isDebug()) {
            MHH.debug("取得電文：" + alarmList);
        }


        // 電文中の警報ごとに、処理対象をチェックしていきます。
        //  -> 通信異常警報は、同一電文中に同じ装置で複数の警報は存在しないという前提です。
        for (int i = 0; i < alarmList.size(); i++) {

            // 判定に使用する項目を取得します。
            AbstractEditAlarmInfoGroup edit = alarmList.get(i);

            //必要項目取得
            int hehu = edit.getHanteiHeHuFlg();                              // 判定後発生・復旧フラグ
            MsgKind msgKind = edit.getAlarmInfoGroup().getMsgKind();         // 電文種別
            KeihoSistCd sist = edit.getAlarmInfoGroup().getKeihoSistCd();    // 警報識別詳細CD
            String sotiId = edit.getAlarmInfoGroup().getSotiId().getValue(); // 監視装置ID
            String billId = edit.getAlarmInfoGroup().getBillId().getValue(); // ビルID
            KeihouSbtCd sbt =
                edit.getAlarmInfoGroup().getCommonAlarmInfo().getKeihouSbtCd(); // 警報種別CD

            if (MHH.isDebug()) {
                MHH.debug("取得電文・発生復旧フラグ：" + hehu);
                MHH.debug("取得電文・電文種別      ：" + msgKind);
                MHH.debug("取得電文・警報識別詳細  ：" + sist);
                MHH.debug("取得電文・監視装置      ：" + sotiId);
                MHH.debug("取得電文・ビル          ：" + billId);
                MHH.debug("取得電文・警報種別      ：" + sbt);
            }

            // 判定後発生・復旧フラグが"発生"、"復旧"以外の場合は処理しません。
            if (hehu != HeHuFlgConstants.GENERATING
                    && hehu != HeHuFlgConstants.RESTORATION) {
                if (MHH.isDebug()) {
                    MHH.debug("取得電文：発生・復旧以外のものです");
                }
                continue;
            }

            // 該当する電文種別の検索処理を実行し、状態変化通知を生成します。
            // (1) MURE通信異常の場合
            if (msgKind.isMureComm()) {

                ArrayList mureList = new ArrayList();

                //MURE通信異常発生・復旧判断処理を行う
                mureList =
                    checkMUREAlarmInfo(billId, sotiId, hehu, edit, context);

                //リストに内容を追加
                for (int cnt = 0; cnt < mureList.size(); cnt++) {
                    abnormalityList.add(mureList.get(cnt));
                }

                // (2) RE通信異常の場合
            } else if (msgKind.isREComm()) {

                ArrayList reList = new ArrayList();

                //RE通信異常発生・復旧判断処理を行う
                reList =
                    checkREAlarmInfo(billId, sotiId, hehu, edit, context);

                //リストに内容を追加
                for (int cnt = 0; cnt < reList.size(); cnt++) {
                    abnormalityList.add(reList.get(cnt));
                }

            // (3) 業務規制の場合
            } else if (msgKind.isRegulation()) {

                ArrayList regList = new ArrayList();

                //業務規制時のRE通信異常発生・復旧判断処理を行う
                regList =
                    checkREAlarmInfo(billId, sotiId, hehu, edit, context);

                //リストに内容を追加
                for (int cnt = 0; cnt < regList.size(); cnt++) {
                    abnormalityList.add(regList.get(cnt));
                }

            // (4) ユニット通信異常の場合
            } else if (msgKind.isUnitComm()) {

                ArrayList unitList = new ArrayList();

                //UNIT通信異常発生・復旧判断処理を行う
                unitList =
                    checkUNITAlarmInfo(billId, sotiId, hehu, edit, context);

                //リストに内容を追加
                for (int cnt = 0; cnt < unitList.size(); cnt++) {
                    abnormalityList.add(unitList.get(cnt));
                }

            // (5) 装置通信異常の場合
            } else if (msgKind.isGroundInit() || msgKind.isGroundChg()) {
                if (sist.isEquipCommTrbll() || sist.isMluCommTrbl()) {

                    ArrayList equipList = new ArrayList();

                    //装置通信異常発生・復旧判断処理を行う
                    equipList =
                        checkEquipAlarmInfo(billId, sotiId, hehu, edit, context);

                    //リストに内容を追加
                    for (int cnt = 0; cnt < equipList.size(); cnt++) {
                        abnormalityList.add(equipList.get(cnt));
                    }

                }

            // (6) SNMP装置通信異常の場合
            } else if (msgKind.isSnmpGroundChg()) {
                if (sist.isSnmpCommTrbl()) {

                    ArrayList snmpList = new ArrayList();

                    //SNMP装置通信異常発生・復旧判断処理を行う
                    snmpList =
                        checkEquipAlarmInfo(billId, sotiId, hehu, edit, context);

                    //リストに内容を追加
                    for (int cnt = 0; cnt < snmpList.size(); cnt++) {
                        abnormalityList.add(snmpList.get(cnt));
                    }

                }

            // (7) 時間しきい値の場合
            // (時間しきい値は発生のみです。復旧はありません)
            } else if (msgKind.isTimeThrhld()) {
                //CW22-0240SI　変更開始
                //if (sbt.equals(KeihouSbtCd.POWERFAIL)) {
                if (sbt.isPowerfail()) {
                //CW22-0240SI　変更終了

                    ArrayList timeList = new ArrayList();

                    if (hehu == HeHuFlgConstants.GENERATING) {
                        //時間しきい値発生判断処理を行う
                        timeList =
                            checkTimerAlarmInfo(billId, sotiId, hehu, edit, context);
                    }

                    //リストに内容を追加
                    for (int cnt = 0; cnt < timeList.size(); cnt++) {
                        abnormalityList.add(timeList.get(cnt));
                    }

                }

            }
            // どれにも該当しない警報: 処理対象外です。

            if (MHH.isDebug()) {
                MHH.debug("親返却リスト：" + abnormalityList);
            }


        } // 警報ループ おわり

        //M系異常Listをcontextに追加
        context.put(SYSTEM_ABNORMALITY_KEY, abnormalityList);

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了");
        }
    }

    /**
     * <p>[概 要] 発生中の状態変化対象警報を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dao 検索処理を実行するDAOオブジェクト
     * @param edit 処理対象の警報情報
     * @param context 共有オブジェクト格納オブジェクト
     * @return 検索結果(状態変化グループのリスト)
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private ArrayList checkGetAlarmInfo(
            AbstractSelectDAO dao,
            AbstractEditAlarmInfoGroup edit,
            BusinessComponentContext context)
        throws BusinessComponentException {

        // 検索結果を格納します。
        ArrayList stateChangeList = null;

        // 検索処理を実行します。
        DBConnection conn = (DBConnection)context.get(IBusinessComponent.DB_CONNECTION_KEY);
        try {
            stateChangeList = (ArrayList)dao.select(conn, edit);
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (MHH.isDebug()) {
            MHH.debug("DAO実行結果：" + stateChangeList);
        }

        return stateChangeList;
    }

    /**
     * <p>[概 要] MUREの発生・復旧判定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billID 対象ビルID
     * @param sotiID 対象装置ID
     * @param hehu 発生・復旧フラグ
     * @param edit 処理対象の警報情報
     * @param context 共有オブジェクト格納オブジェクト
     * @return 検索結果(状態変化グループのリスト)
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private ArrayList checkMUREAlarmInfo(
            String billID,
            String sotiID,
            int hehu,
            AbstractEditAlarmInfoGroup edit,
            BusinessComponentContext context)
        throws BusinessComponentException {


        if (MHH.isDebug()) {
            MHH.debug("処理対象警報: MURE通信通信変化電文");
        }

        // ブロック支店CD
        int sitenCd = edit.getAlarmInfoGroup().getSitenCd().getValue();
        // 県域支店CD
        int eigyoCd = edit.getAlarmInfoGroup().getEigyoCd().getValue();
        // サービスセンタCD
        int scCd = edit.getAlarmInfoGroup().getScCd().getValue();

        //SQLの結果リスト宣言
        //MURE直下にUNIT有の結果リスト
        ArrayList getMURELowUNIT = new ArrayList();
        //MURE直下にUNIT無の結果リスト
        ArrayList getMURELowREList = new ArrayList();
        //異常発生時のUNIT有無結合結果リスト
        ArrayList mureCommunicateList = new ArrayList();
        //結果返却リスト
        ArrayList mureAbnormalityList = new ArrayList();

        //MURE配下の停電装置検索処理
        // 検索処理を実行するDAOオブジェクトです。
        AbstractSelectDAO dao = null;
        /* MURE配下にUNIT有の為のSQLを実行 */
        dao = new UnitCommunicateMUREInfoGenDAO();
        //SQL実行
        getMURELowUNIT = checkGetAlarmInfo(dao, edit, context);
        if (getMURELowUNIT.isEmpty()) {
            if (MHH.isDebug()) {
                MHH.debug("MURE配下UNITの発生状態変化対象警報はありません。");
            }
        } else {
            //リストに内容を追加
            for (int cnt = 0; cnt < getMURELowUNIT.size(); cnt++) {
                mureCommunicateList.add(getMURELowUNIT.get(cnt));
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("UNIT有取得結果：" + getMURELowUNIT);
        }

        /* MURE配下にUNIT無の為のSQLを実行 */
        dao = new MURECommunicateInfoGenDAO();
        //SQL実行
        getMURELowREList = checkGetAlarmInfo(dao, edit, context);
        if (getMURELowREList.isEmpty()) {
            if (MHH.isDebug()) {
                MHH.debug("MURE配下REの発生状態変化対象警報はありません。");
            }
        } else {
            //リストに内容を追加
            for (int cnt = 0; cnt < getMURELowREList.size(); cnt++) {
                mureCommunicateList.add(getMURELowREList.get(cnt));
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("UNIT無取得結果：" + getMURELowREList);
            MHH.debug("取得マージ結果：" + mureCommunicateList);
        }

        if (!mureCommunicateList.isEmpty()) {
            //**  発生・復旧フラグ＝『復旧』時の処理  **//
            if (hehu == HeHuFlgConstants.RESTORATION) {

                //復旧判定処理
                mureAbnormalityList =
                    checkhehuResInfo(billID, sotiID,
                            sitenCd, eigyoCd, scCd, mureCommunicateList, context);

            //**  発生・復旧フラグ＝『発生』の時のみの処理  **//
            } else {
                //親返却リスト作成（発生）
                for (int cnt = 0; cnt < mureCommunicateList.size(); cnt++) {
                    AlarmCommunicateInfoBO flgEdit = new AlarmCommunicateInfoBO();
                    AlarmCommunicateInfoBO mkListGroup =
                        (AlarmCommunicateInfoBO)mureCommunicateList.get(cnt);

                    //ブロック支店CD
                    flgEdit.setSitenCd(sitenCd);
                    //県域支店CD
                    flgEdit.setEigyoCd(eigyoCd);
                    //サービスセンタCD
                    flgEdit.setScCd(scCd);
                    //ビルID
                    flgEdit.setBillId(mkListGroup.getBillId());
                    //装置ID
                    flgEdit.setSotiId(mkListGroup.getSotiId());
                    //M系FLG
                    flgEdit.setHeHuFlg(MainDuringTrblFlagConstants.TROUBLE);
                    mureAbnormalityList.add(flgEdit);
                }
            }
        }

        return mureAbnormalityList;

    }

    /**
     * <p>[概 要] REの発生・復旧判定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billID 対象ビルID
     * @param sotiID 対象装置ID
     * @param hehu 発生・復旧フラグ
     * @param edit 処理対象の警報情報
     * @param context 共有オブジェクト格納オブジェクト
     * @return 検索結果(状態変化グループのリスト)
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private ArrayList checkREAlarmInfo(
            String billID,
            String sotiID,
            int hehu,
            AbstractEditAlarmInfoGroup edit,
            BusinessComponentContext context)
        throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("処理対象警報: RE通信変化電文");
        }

        // ブロック支店CD
        int sitenCd = edit.getAlarmInfoGroup().getSitenCd().getValue();
        // 県域支店CD
        int eigyoCd = edit.getAlarmInfoGroup().getEigyoCd().getValue();
        // サービスセンタCD
        int scCd = edit.getAlarmInfoGroup().getScCd().getValue();

        //SQLの結果リスト宣言
        //MURE直下にUNIT有の結果リスト
        ArrayList getRELowUNIT = new ArrayList();
        //MURE直下にUNIT無の結果リスト
        ArrayList getRELowPEList = new ArrayList();
        //異常発生時のUNIT有無結合結果リスト
        ArrayList reCommunicateList = new ArrayList();
        //結果返却リスト
        ArrayList reAbnormalityList = new ArrayList();

        //RE配下の停電装置検索処理
        // 検索処理を実行するDAOオブジェクトです。
        AbstractSelectDAO dao = null;
        /* RE配下にUNIT有の為のSQLを実行 */
        dao = new UnitCommunicateREInfoGenDAO();
        //SQL実行
        getRELowUNIT = checkGetAlarmInfo(dao, edit, context);
        if (getRELowUNIT.isEmpty()) {
            if (MHH.isDebug()) {
                MHH.debug("RE配下UNITの発生状態変化対象警報はありません。");
            }
        } else {
            //リストに内容を追加
            for (int cnt = 0; cnt < getRELowUNIT.size(); cnt++) {
                reCommunicateList.add(getRELowUNIT.get(cnt));
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("UNIT有取得結果：" + getRELowUNIT);
        }

        /* RE配下にUNIT無の為のSQLを実行 */
        dao = new RECommunicateInfoGenDAO();
        //SQL実行
        getRELowPEList = checkGetAlarmInfo(dao, edit, context);
        if (getRELowPEList.isEmpty()) {
            if (MHH.isDebug()) {
                MHH.debug("RE配下装置の発生状態変化対象警報はありません。");
            }
        } else {
            //リストに内容を追加
            for (int cnt = 0; cnt < getRELowPEList.size(); cnt++) {
                reCommunicateList.add(getRELowPEList.get(cnt));
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("UNIT無取得結果：" + getRELowPEList);
            MHH.debug("取得マージ結果：" + reCommunicateList);
        }

        if (!reCommunicateList.isEmpty()) {
            //**  発生・復旧フラグ＝『復旧』時の処理  **//
            if (hehu == HeHuFlgConstants.RESTORATION) {

                //復旧判定処理
                reAbnormalityList =
                    checkhehuResInfo(billID, sotiID,
                            sitenCd, eigyoCd, scCd, reCommunicateList, context);

            //**  発生・復旧フラグ＝『発生』の時のみの処理  **//
            } else {
                for (int cnt = 0; cnt < reCommunicateList.size(); cnt++) {
                    AlarmCommunicateInfoBO flgEdit = new AlarmCommunicateInfoBO();
                    AlarmCommunicateInfoBO mkListGroup =
                        (AlarmCommunicateInfoBO)reCommunicateList.get(cnt);

                    //ブロック支店CD
                    flgEdit.setSitenCd(sitenCd);
                    //県域支店CD
                    flgEdit.setEigyoCd(eigyoCd);
                    //サービスセンタCD
                    flgEdit.setScCd(scCd);
                    //ビルID
                    flgEdit.setBillId(mkListGroup.getBillId());
                    //装置ID
                    flgEdit.setSotiId(mkListGroup.getSotiId());
                    //M系FLG
                    flgEdit.setHeHuFlg(MainDuringTrblFlagConstants.TROUBLE);
                    reAbnormalityList.add(flgEdit);
                }
            }
        }

        return reAbnormalityList;

    }

    /**
     * <p>[概 要] UNIT通信異常の発生・復旧判定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billID 対象ビルID
     * @param sotiID 対象装置ID
     * @param hehu 発生・復旧フラグ
     * @param edit 処理対象の警報情報
     * @param context 共有オブジェクト格納オブジェクト
     * @return 検索結果(状態変化グループのリスト)
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private ArrayList checkUNITAlarmInfo(
            String billID,
            String sotiID,
            int hehu,
            AbstractEditAlarmInfoGroup edit,
            BusinessComponentContext context)
        throws BusinessComponentException {


        if (MHH.isDebug()) {
            MHH.debug("処理対象警報: UNIT通信通信変化電文");
        }

        // ブロック支店CD
        int sitenCd = edit.getAlarmInfoGroup().getSitenCd().getValue();
        // 県域支店CD
        int eigyoCd = edit.getAlarmInfoGroup().getEigyoCd().getValue();
        // サービスセンタCD
        int scCd = edit.getAlarmInfoGroup().getScCd().getValue();

        //SQLの結果リスト宣言
        //異常発生時の結果リスト
        ArrayList unitCommunicateList = new ArrayList();
        //結果返却リスト
        ArrayList unitAbnormalityList = new ArrayList();

        //SQL実行
        // 検索処理を実行するDAOオブジェクトです。
        AbstractSelectDAO dao = null;
        dao = new UnitCommunicateInfoGenDAO();
        unitCommunicateList = checkGetAlarmInfo(dao, edit, context);

        if (unitCommunicateList.isEmpty()) {
            if (MHH.isDebug()) {
                MHH.debug("UNITの発生状態変化対象警報はありません。");
                return unitAbnormalityList;
            }
        }

        //**  発生・復旧フラグ＝『復旧』時の処理  **//
        if (hehu == HeHuFlgConstants.RESTORATION) {

            //復旧判定処理
            unitAbnormalityList =
                checkhehuResInfo(billID, sotiID,
                        sitenCd, eigyoCd, scCd, unitCommunicateList, context);

        //**  発生・復旧フラグ＝『発生』の時のみの処理  **//
        } else {
            for (int cnt = 0; cnt < unitCommunicateList.size(); cnt++) {
                AlarmCommunicateInfoBO flgEdit = new AlarmCommunicateInfoBO();
                AlarmCommunicateInfoBO mkListGroup =
                    (AlarmCommunicateInfoBO)unitCommunicateList.get(cnt);

                //ブロック支店CD
                flgEdit.setSitenCd(sitenCd);
                //県域支店CD
                flgEdit.setEigyoCd(eigyoCd);
                //サービスセンタCD
                flgEdit.setScCd(scCd);
                //ビルID
                flgEdit.setBillId(mkListGroup.getBillId());
                //装置ID
                flgEdit.setSotiId(mkListGroup.getSotiId());
                //M系FLG
                flgEdit.setHeHuFlg(MainDuringTrblFlagConstants.TROUBLE);
                unitAbnormalityList.add(flgEdit);
            }
        }

        return unitAbnormalityList;

    }

    /**
     * <p>[概 要] 装置通信異常の発生・復旧判定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billID 対象ビルID
     * @param sotiID 対象装置ID
     * @param hehu 発生・復旧フラグ
     * @param edit 処理対象の警報情報
     * @param context 共有オブジェクト格納オブジェクト
     * @return 検索結果(状態変化グループのリスト)
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private ArrayList checkEquipAlarmInfo(
            String billID,
            String sotiID,
            int hehu,
            AbstractEditAlarmInfoGroup edit,
            BusinessComponentContext context)
        throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("処理対象警報: 装置通信通信変化電文");
        }

        // ブロック支店CD
        int sitenCd = edit.getAlarmInfoGroup().getSitenCd().getValue();
        // 県域支店CD
        int eigyoCd = edit.getAlarmInfoGroup().getEigyoCd().getValue();
        // サービスセンタCD
        int scCd = edit.getAlarmInfoGroup().getScCd().getValue();

        //SQLの結果リスト宣言
        //異常発生時の結果リスト
        ArrayList equipCommunicateList = new ArrayList();
        //結果返却リスト
        ArrayList equipAbnormalityList = new ArrayList();

        //SQL実行
        // 検索処理を実行するDAOオブジェクトです。
        AbstractSelectDAO dao = null;
        dao = new EquipCommunicateInfoGenDAO();
        equipCommunicateList = checkGetAlarmInfo(dao, edit, context);
        if (equipCommunicateList.isEmpty()) {
            if (MHH.isDebug()) {
                MHH.debug("装置の発生状態変化対象警報はありません。");
            }
            return equipCommunicateList;
        }

        //**  発生・復旧フラグ＝『復旧』時の処理  **//
        if (hehu == HeHuFlgConstants.RESTORATION) {

            //復旧判定処理
            equipAbnormalityList =
                checkhehuResInfo(billID, sotiID,
                        sitenCd, eigyoCd, scCd, equipCommunicateList, context);

        //**  発生・復旧フラグ＝『発生』の時のみの処理  **//
        } else {
            for (int cnt = 0; cnt < equipCommunicateList.size(); cnt++) {
                AlarmCommunicateInfoBO flgEdit = new AlarmCommunicateInfoBO();
                AlarmCommunicateInfoBO mkListGroup =
                    (AlarmCommunicateInfoBO)equipCommunicateList.get(cnt);

                //ブロック支店CD
                flgEdit.setSitenCd(sitenCd);
                //県域支店CD
                flgEdit.setEigyoCd(eigyoCd);
                //サービスセンタCD
                flgEdit.setScCd(scCd);
                //ビルID
                flgEdit.setBillId(mkListGroup.getBillId());
                //装置ID
                flgEdit.setSotiId(mkListGroup.getSotiId());
                //M系FLG
                flgEdit.setHeHuFlg(MainDuringTrblFlagConstants.TROUBLE);
                equipAbnormalityList.add(flgEdit);
            }
        }
        return equipAbnormalityList;

    }

    /**
     * <p>[概 要] 時間しきい値の発生判定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billID 対象ビルID
     * @param sotiID 対象装置ID
     * @param hehu 発生・復旧フラグ
     * @param edit 処理対象の警報情報
     * @param context 共有オブジェクト格納オブジェクト
     * @return 検索結果(状態変化グループのリスト)
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private ArrayList checkTimerAlarmInfo(
            String billID,
            String sotiID,
            int hehu,
            AbstractEditAlarmInfoGroup edit,
            BusinessComponentContext context)
        throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("処理対象警報: 時間しきい値通信変化電文");
        }

        // ブロック支店CD
        int sitenCd = edit.getAlarmInfoGroup().getSitenCd().getValue();
        // 県域支店CD
        int eigyoCd = edit.getAlarmInfoGroup().getEigyoCd().getValue();
        // サービスセンタCD
        int scCd = edit.getAlarmInfoGroup().getScCd().getValue();

        //SQLの結果リスト宣言
        //異常発生時の結果リスト
        ArrayList timerCommunicateList = new ArrayList();
        //結果返却リスト
        ArrayList timerAbnormalityList = new ArrayList();

        //SQL実行
        // 検索処理を実行するDAOオブジェクトです。
        AbstractSelectDAO dao = null;
        //CW22-0342SI 変更 開始
        //dao = new TimerCommunicateInfoGenDAO();
        dao = new UpperEquipCommTrblGetDAO();
        //CW22-0342SI 変更 終了
        timerCommunicateList = checkGetAlarmInfo(dao, edit, context);

        //CW22-0342SI 変更 開始
        //if (timerCommunicateList.isEmpty()) {
        if (((Integer)timerCommunicateList.get(0)).intValue() <= 0) {
        //CW22-0342SI 変更 終了
            if (MHH.isDebug()) {
                MHH.debug("発生状態変化対象警報はありません。");
            }
        } else {
            //CW22-0342SI 削除 開始
            //for (int cnt = 0; cnt < timerCommunicateList.size(); cnt++) {
            //CW22-0342SI 削除 終了
                AlarmCommunicateInfoBO flgEdit = new AlarmCommunicateInfoBO();
                //CW22-0342SI 削除 開始
                //AlarmCommunicateInfoBO mkListGroup =
                //    (AlarmCommunicateInfoBO)timerCommunicateList.get(cnt);
                //CW22-0342SI 削除 終了

                //ブロック支店CD
                flgEdit.setSitenCd(sitenCd);
                //県域支店CD
                flgEdit.setEigyoCd(eigyoCd);
                //サービスセンタCD
                flgEdit.setScCd(scCd);
                //CW22-0342SI 変更 開始
                //ビルID
                //flgEdit.setBillId(mkListGroup.getBillId());
                //装置ID
                //flgEdit.setSotiId(mkListGroup.getSotiId());
                //ビルID
                flgEdit.setBillId(billID);
                //装置ID
                flgEdit.setSotiId(sotiID);
                //CW22-0342SI 変更 終了
                //M系FLG
                flgEdit.setHeHuFlg(MainDuringTrblFlagConstants.TROUBLE);
                timerAbnormalityList.add(flgEdit);
            //CW22-0342SI 削除 開始
            //}
            //CW22-0342SI 削除 終了
        }
        return timerAbnormalityList;

    }

    /**
     * <p>[概 要] 共通の復旧判定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billID 対象ビルID
     * @param sotiID 対象装置ID
     * @param sitenCd ブロック支店CD
     * @param eigyoCd 県域支店CD
     * @param scCd サービスセンタCD
     * @param resList 共通処理結果リスト
     * @param context 共有オブジェクト格納オブジェクト
     * @return 検索結果(状態変化グループのリスト)
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private ArrayList checkhehuResInfo(
            String billID,
            String sotiID,
            int sitenCd,
            int eigyoCd,
            int scCd,
            ArrayList resList,
            BusinessComponentContext context)
        throws BusinessComponentException {

        //返却LIST
        ArrayList resBillReturnList = new ArrayList();

        // 検索処理を実行するDAOオブジェクトです。
        AbstractSelectDAO dao = null;

        //全停電装置検索処理
        for (int resCnt = 0; resCnt < resList.size(); resCnt++) {

            //DAO結果LIST
            ArrayList resBillList = new ArrayList();

            //現在対象ビル内にてM系異常が起きていないかを判断する
            //対象装置IDを上記処理のリストから取得
            String hehuSotiId
             = ((AlarmCommunicateInfoBO)resList.get(resCnt)).getSotiId();

            if (MHH.isDebug()) {
                MHH.debug("リスト取得装置ID：" + hehuSotiId);
            }

            /* 上記処理にて作成された結果分をビル停電Enから取得する */
            //MURE通信復旧確認(ビル停電管理En)処理
            DBConnection conn = (DBConnection)context.get(IBusinessComponent.DB_CONNECTION_KEY);
            AlarmCommunicateInfoBO alarmCommunicate = new AlarmCommunicateInfoBO();
            dao = new CommunicateResDAO();

            // キーセット
            alarmCommunicate.setSotiId(hehuSotiId);
            try {
                resBillList = (ArrayList)dao.select(conn, alarmCommunicate);
            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }

            //リストに内容を追加
            if (resBillList.size() == ZERO) {
                AlarmCommunicateInfoBO flgEdit = new AlarmCommunicateInfoBO();
                AlarmCommunicateInfoBO mkListGroup =
                    (AlarmCommunicateInfoBO)resList.get(resCnt);

                //ブロック支店CD
                flgEdit.setSitenCd(sitenCd);
                //県域支店CD
                flgEdit.setEigyoCd(eigyoCd);
                //サービスセンタCD
                flgEdit.setScCd(scCd);
                //ビルID
                flgEdit.setBillId(mkListGroup.getBillId());
                //装置ID
                flgEdit.setSotiId(mkListGroup.getSotiId());
                //M系FLG
                flgEdit.setHeHuFlg(MainDuringTrblFlagConstants.NORMAL);
                resBillReturnList.add(flgEdit);
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("復旧情報取得結果リスト：" + resBillReturnList);
        }

        return resBillReturnList;

    }

}

/*
 * $Log: MdatTrblRqetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.1  2007/02/24 08:01:47  a-ookubo
 * UT　Complete(停電)
 *
 */
