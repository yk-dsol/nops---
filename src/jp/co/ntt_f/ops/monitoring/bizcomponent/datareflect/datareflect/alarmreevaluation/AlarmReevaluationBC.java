package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.alarmreevaluation;

import java.sql.SQLException;
// CWK2-0034MA 追加開始
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
// CWK2-0034MA 追加終了
import java.util.ArrayList;
// CWK2-0034MA 追加開始
import java.util.Calendar;
import java.util.Date;
// CWK2-0034MA 追加終了
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
// CWK2-0034MA 追加開始
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
// CWK2-0034MA 追加終了
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
// CWK2-0034MA 追加行
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.AutoTaioFlgConstants;
import jp.co.ntt_f.ops.common.constants.DataSakbnCdConstants;
import jp.co.ntt_f.ops.common.constants.EnsikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.HoudenFlgConstants;
//CW22-0168SI追加行
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KyoyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.MoktkiKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
//v2_2-18追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SetteisbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskPosFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenmatiFlgConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
import jp.co.ntt_f.ops.common.constants.YokusiSbtCdConstants;
// v3_1-43 追加開始
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
// v3_1-43 追加終了
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.common.KeihoKyoyuFlgUpdateBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.common.KeihoKyoyuFlgUpdateDAO;
//v2_2-18追加開始
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect.PowerfailManageSaiFukUpdDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect.PowerfailManageSrchJdgDAO;
//v2_2-18追加終了
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.initloadrequest.BillIdGetBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate.BillSelectDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate.ChikiSelectDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate.KeihoBillUpdateDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate.KeihoChikiUpdate1DAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate.KeihoChikiUpdate2DAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate.KeihoChikiUpdate3DAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate.KeihoChikiUpdate4DAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate.KeihoChikiUpdate5DAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate.KeihoChikiUpdate6DAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate.KeihoChikiUpdate7DAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate.KeihoChikiUpdate8DAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate.KeihoDeleteDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate.KeihoMUREUpdateDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate.KeihoREUpdateDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate.KeihoSIRUUpdateDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate.KeihoSotiUpdateDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate.KeihoUnitUpdateDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate.KeihorBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate.KeihorInsertBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate.KeihorSelectDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate.KeihorUpdateDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate.KeisokuSelectDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate.MacroKeihoSelectDAO;
// 故障管理ID:0000550 追加行
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate.AddDelBillBO;
// CWK2-0034MA 追加開始
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.timethrhld.TimeThrhldTimeoutBT;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitortimermanage.monitortimermanage.MonitorTimerSetupBC;
//v2_2-18追加開始
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.bilpowerfailmanage.bilpowerfailmanage.PowerfailManageInfoBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.bilpowerfailmanage.bilpowerfailmanage.PowerfailManageRestUpdDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.bilpowerfailmanage.bilpowerfailmanage.PowerfailManageSrchBO;
//v2_2-18追加終了
// CWK2-0034MA 追加終了
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
// CWK2-0034MA 追加開始
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.TimerSetupInfoBO;
// CWK2-0034MA 追加終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報再評価処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/13 CWK2-0007PT3,CWK2-0008PT3 対応
 *            2006/08/28 CWK2-0114PT2 対応
 *            2006/09/12 CWK2-0034MA  対応
 *            2007/01/29 v2_2-18 変更
 *            2007/03/14 CW22-0168SI バグ修正
 *            2007/06/19 故障管理ID:0000241 対応
 *            2008/01/19 v3_1-43 変更
 *            2010/04/09 故障管理ID:0000550 対応。</p>
 * <p>Copyright(c) 2005,2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梅崎 聡
 * @author 2006/06/26 広瀬 直之 CWK2-0057PT2
 * @author 2006/07/13 津崎 真一 CWK2-0007PT3,CWK2-0008PT3 故障対応
 * @author 2006/08/28 津崎 真一 CWK2-0114PT2 故障対応
 * @author 2006/09/12 津崎 真一 CWK2-0034MA 故障対応
 * @author 2007/01/29 増子 涼介 v2_2-18変更
 * @author 2007/03/14 増子 涼介 CW22-0168SI バグ修正
 * @author 2007/06/19 大久保 彰 故障管理ID:0000241 対応
 * @author 2008/01/19 井堀 亮佑 v3_1-43 変更</p>
 * @author 2010/04/09 方 頴慧 故障管理ID:0000550 修正
 */
public class AlarmReevaluationBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmReevaluationBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "警報再評価処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "AlarmReevaluationBC";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = FunctionConstants.DATA_REFLECT_ID;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(AlarmReevaluationBC.class);

    /**
     * DBコネクションです。
     */
    private DBConnection conn = null;

    /**
     * ビジネスコンポーネントコンテキストです。
     */
    private BusinessComponentContext bizContext = null;

    /**
     * 初期ロード対象ビル情報保持用マップです。
     */
    private Map initLdbilIdMap = new HashMap();

// CWK2-0114PT2 追加開始
    /**
     * 通信経路共有追加ビル情報保持用マップです。
     */
    private Map addBilIdMap = new HashMap();

    /**
     * 通信経路共有削除ビル情報保持用マップです。
     */
    private Map delBilIdMap = new HashMap();
// CWK2-0114PT2 追加終了

    /**
     * 装置追加・削除対象ビル情報保持用マップです。
     */
    private Map equipBilIdMap = new HashMap();

    // 故障管理ID:0000550 追加開始
    /**
     * ビル追加・削除対象ビル情報保持用ＢＯです。
     */
    private AddDelBillBO addDelBillBo = new AddDelBillBO();
    // 故障管理ID:0000550 追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmReevaluationBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AlarmReevaluationBC(BusinessComponentContext context) {
        super(context);
        bizContext = context;
    }

    /**
     * <p>[概 要] 警報再評価処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("＿▲" + FUNCTION_NAME + " 開始▲＿");
        }

        DataReflectUdpEventGetBO req = (DataReflectUdpEventGetBO) context.get(DataReflectUdpEventGetBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("★☆★☆★☆ データ反映更新イベントデータ = " + req);
        }

        // ユーザID
        String userId = req.getUserId();
        // 監視依頼ID
        long kansiIraiId = req.getKansiIraiId();
        // データ作成対象ID(電文)
        String msgDataSatblId = req.getDataSatblId();
        // データ作成対象ID(データ反映更新イベント)
        String dataSatblId = req.getDtRfDataSatblId();
        // データ反映区分CD
        int dataSakbnCd = req.getDataSakbnCd();
        // ビルID
        String bilId = req.getBillId();
        // 情報転送装置ID
        String xferId = req.getXferId();
        // 監視装置ID
        String sotiId = req.getSotiId();
        // 警報内容CD
        int keihouCd = req.getKeihouCd();
        // 警報種別CD
        int keihousbtCd = req.getKeihousbtCd();
        // 警報識別CD
        int keihoSibtCd = req.getKeihoSibtCd();
        // 警報識別詳細CD
        int keihoSistCd = req.getKeihoSistCd();

        BillIdGetBO billReq = (BillIdGetBO) context.get(BillIdGetBO.PARAM_KEY);

        // 初期ロード対象ビル情報
        initLdbilIdMap = billReq.getInitLdbillId();
        // 装置追加・削除対象ビル情報
        equipBilIdMap = billReq.getEquipBillId();

// CWK2-0114PT2 追加開始
        // 通信経路共有追加ビル情報
        addBilIdMap = billReq.getAddBillId();

        // 通信経路共有削除ビル情報
        delBilIdMap = billReq.getDelBillId();
// CWK2-0114PT2 追加終了
        // 故障管理ID:0000550 追加開始
        addDelBillBo = billReq.getAddDelBillBO();
        // 故障管理ID:0000550 追加終了

        try {
            if (conn == null) {
                conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            }

            if (dataSakbnCd == DataSakbnCdConstants.DEL_ALARM) {

                // 警報削除
                delAlarm(userId,
                         dataSakbnCd,
                         sotiId,
                         keihousbtCd,
                         keihouCd,
                         keihoSibtCd,
                         keihoSistCd,
                         msgDataSatblId);

            } else if (dataSakbnCd == DataSakbnCdConstants.DEL_TIMETHRHLDALARM) {

                // 時間しきい値警報削除
                delTimeThrhldAlarm(userId,
                                   dataSatblId,
                                   sotiId,
                                   keihousbtCd,
                                   keihouCd,
                                   keihoSibtCd,
                                   keihoSistCd);

            } else if (dataSakbnCd == DataSakbnCdConstants.UPD_UDGENALARM_CHIKI) {

                // 発生中警報更新(地気用)
                updUdgenAlarm2(userId, sotiId, keihouCd, keihousbtCd, keihoSibtCd, keihoSistCd);

            } else if (dataSakbnCd == DataSakbnCdConstants.ADD_ENGINE) {

                // エンジン追加
                addEngine(sotiId);

            } else if (dataSakbnCd == DataSakbnCdConstants.ADD_MONITOREQUIP) {

                // 監視装置の追加
                addDelMonitorEquipSIRU(userId, dataSakbnCd, sotiId, msgDataSatblId);

                addUdgenRelatedAlarm(userId, dataSakbnCd, dataSatblId, sotiId, xferId);

                addEquipAddDelBillInfo(bilId, 0);

                // 初期ロード対象ビル情報登録
                addInitLoadTargetBillInfo(req.getBillId());

            } else if (dataSakbnCd == DataSakbnCdConstants.DEL_MONITOREQUIP) {
                // v3_1-43 追加開始
                ArrayList billIdList = addDelEquipSiruAlarm(sotiId, DataSakbnCdConstants.DEL_MONITOREQUIP);
                // v3_1-43 追加終了

                // 監視装置の削除
                addDelMonitorEquipSIRU(userId, dataSakbnCd, sotiId, msgDataSatblId);

                addEquipAddDelBillInfo(bilId, 1);

                // 初期ロード対象ビル情報登録
                addInitLoadTargetBillInfo(req.getBillId());

                // v3_1-43 追加開始
                // 初期ロード対象ビル情報登録
                addInitLoadTargetSiruAlarm(billIdList);
                // v3_1-43 追加完了

            } else if (dataSakbnCd == DataSakbnCdConstants.UPD_UDGENALARM_MONITOREQUIP) {

                // 発生中警報更新(監視装置用)
                updUdgenAlarm1(4, userId, dataSatblId, sotiId, bilId);

            } else if (dataSakbnCd == DataSakbnCdConstants.ADD_INFOTRANSEQUIPUNIT) {

                // 情報転送装置ユニットの追加
                addUdgenRelatedAlarm(userId, dataSakbnCd, dataSatblId, sotiId, xferId);

                addEquipAddDelBillInfo(bilId, 0);

                // 初期ロード対象ビル情報登録
                addInitLoadTargetBillInfo(req.getBillId());

            } else if (dataSakbnCd == DataSakbnCdConstants.DEL_INFOTRANSEQUIPUNIT) {
                // v3_1-43 追加開始
                ArrayList billIdList = addDelEquipSiruAlarm(sotiId, DataSakbnCdConstants.DEL_INFOTRANSEQUIPUNIT);
                // v3_1-43 追加終了

                // (9) 情報転送装置ユニットの削除
                // 警報削除
                delAlarm(userId,
                         dataSakbnCd,
                         sotiId,
                         keihousbtCd,
                         keihouCd,
                         keihoSibtCd,
                         keihoSistCd,
                         msgDataSatblId);

                // 装置追加・削除対象ビル情報登録を処理します。
                addEquipAddDelBillInfo(bilId, 1);

                // 初期ロード対象ビル情報登録
                addInitLoadTargetBillInfo(req.getBillId());

                // v3_1-43 追加開始
                // 初期ロード対象ビル情報登録
                addInitLoadTargetSiruAlarm(billIdList);
                // v3_1-43 追加完了
            } else if (dataSakbnCd == DataSakbnCdConstants.UPD_UDGENALARM_INFOTRANSEQUIPUNIT) {

                // 発生中警報更新(情報転送装置ユニット用)
                updUdgenAlarm1(3, userId, dataSatblId, sotiId, bilId);

            } else if (dataSakbnCd == DataSakbnCdConstants.ADD_INFOTRANSEQUIP) {

                // 情報転送装置の追加
                addUdgenRelatedAlarm(userId, dataSakbnCd, dataSatblId, sotiId, xferId);

                addEquipAddDelBillInfo(bilId, 0);

                // 初期ロード対象ビル情報登録
                addInitLoadTargetBillInfo(req.getBillId());

            } else if (dataSakbnCd == DataSakbnCdConstants.DEL_INFOTRANSEQUIP) {

                // 情報転送装置の削除
                addDelMonitorEquipSIRU(userId, dataSakbnCd, sotiId, msgDataSatblId);

                addEquipAddDelBillInfo(bilId, 1);

                // 初期ロード対象ビル情報登録
                addInitLoadTargetBillInfo(req.getBillId());

            } else if (dataSakbnCd == DataSakbnCdConstants.UPD_UDGENALARM_INFOTRANSEQUIP) {

                // 発生中警報更新(情報転送装置用)
                updUdgenAlarm1(2, userId, dataSatblId, sotiId, bilId);

            } else if (dataSakbnCd == DataSakbnCdConstants.ADD_CENTERCONNECTEQUIP) {

                // センタ接続装置の追加
                addEquipAddDelBillInfo(bilId, 0);

                // 初期ロード対象ビル情報登録
                addInitLoadTargetBillInfo(req.getBillId());

            } else if (dataSakbnCd == DataSakbnCdConstants.DEL_CENTERCONNECTEQUIP) {

                // (15) センタ接続装置の削除
                addDelMonitorEquipSIRU(userId, dataSakbnCd, sotiId, msgDataSatblId);

                // 装置追加・削除対象ビル情報登録を処理します。
                addEquipAddDelBillInfo(bilId, 1);

                // 初期ロード対象ビル情報登録
                addInitLoadTargetBillInfo(req.getBillId());

            } else if (dataSakbnCd == DataSakbnCdConstants.UPD_UDGENALARM_CENTERCONNECTEQUIP) {

                // 発生中警報更新(センタ接続装置用)
                updUdgenAlarm1(1, userId, dataSatblId, sotiId, bilId);

            } else if (dataSakbnCd == DataSakbnCdConstants.DEL_BKUPRERECEPT) {

                // SIRU収容情報の削除
                // 処理なし

            } else if (dataSakbnCd == DataSakbnCdConstants.ADD_BKUPRERECEPT) {

                // SIRU収容情報の追加
                insSIRUReceptInfo(userId, sotiId, xferId);

            // 故障管理ID:0000550 変更開始
            //} else if (dataSakbnCd == DataSakbnCdConstants.ADD_BILL) {

            //    // ビルの追加
            //    // 処理なし
            } else if (dataSakbnCd == DataSakbnCdConstants.ADD_BILL) {
                // ビルの追加
                // ビルの追加・ビルＩＤを設定
                addDelBillBo.setAddBillId(bilId);
                // 初期ロード対象ビル情報登録
                addInitLoadTargetBillInfo(req.getBillId());

            } else if (dataSakbnCd == DataSakbnCdConstants.DEL_BILL) {

                // ビルの削除
                // ビルの削除・ビルＩＤを設定
                addDelBillBo.setDelBillId(bilId);
                // 初期ロード対象ビル情報登録
                addInitLoadTargetBillInfo(req.getBillId());
            // 故障管理ID:0000550 変更終了

            } else if (dataSakbnCd == DataSakbnCdConstants.UPD_UDGENALARM_BILL) {

                // 発生中警報更新(ビル用)
                updUdgenAlarm1(6, userId, dataSatblId, sotiId, bilId);

            } else if (dataSakbnCd == DataSakbnCdConstants.DEL_SIRU) {

                // SIRUの削除
                addDelMonitorEquipSIRU(userId, dataSakbnCd, sotiId, msgDataSatblId);

                addEquipAddDelBillInfo(bilId, 1);

                // 初期ロード対象ビル情報登録
                addInitLoadTargetBillInfo(req.getBillId());

            } else if (dataSakbnCd == DataSakbnCdConstants.UPD_UDGENALARM_SIRU) {

                // 発生中警報更新(SIRU用)
                updUdgenAlarm1(5, userId, dataSatblId, sotiId, bilId);

            } else if (dataSakbnCd == DataSakbnCdConstants.ADD_SIRU) {

                // SIRUの追加
                addDelMonitorEquipSIRU(userId, dataSakbnCd, sotiId, msgDataSatblId);

                addEquipAddDelBillInfo(bilId, 0);

                // 初期ロード対象ビル情報登録
                addInitLoadTargetBillInfo(req.getBillId());

// CWK2-0034MA 修正開始
            //} else if (dataSakbnCd == DataSakbnCdConstants.UPD_POWERFAILMASKFLAG) {
            //    // 停電マスクフラグ更新
            //    // 処理なし

            } else if (dataSakbnCd == DataSakbnCdConstants.ADD_TIMETHRHLDALARM) {
// CWK2-0034MA 修正終了
// CWK2-0034MA 追加開始
                // 時間しきい値逸脱警報追加
                addTimeThrhldAlarm(context,
                                   userId,
                                   xferId,
                                   sotiId,
                                   keihouCd,
                                   keihoSistCd);
// CWK2-0034MA 追加終了

            } else if (dataSakbnCd == DataSakbnCdConstants.SET_ENGINE_BILLTREE) {

                // ビル階層（エンジン）更新
                // 初期ロード対象ビル情報登録
                addInitLoadTargetBillInfo(req.getBillId());

            // 故障管理ID:0000241 変更開始
            //}
            } else if (dataSakbnCd == DataSakbnCdConstants.ADD_SNMPEQUIP) {

                if (MHH.isDebug()) {
                    MHH.debug("SNMP装置追加　端末管理更新ビル情報");
                }
            	//監視装置の追加
            	//端末管理更新のビルを追加します
                addEquipAddDelBillInfo(bilId, 0);

                if (MHH.isDebug()) {
                    MHH.debug("SNMP装置追加　初期ロード対象ビル情報");
                }
                // 初期ロード対象ビル情報登録
                addInitLoadTargetBillInfo(req.getBillId());

            } else if (dataSakbnCd == DataSakbnCdConstants.DEL_SNMPEQUIP) {

                if (MHH.isDebug()) {
                    MHH.debug("SNMP装置削除　端末管理更新ビル情報");
                }
            	//監視装置の削除
            	//端末管理更新のビルを削除します
                addEquipAddDelBillInfo(bilId, 1);

                if (MHH.isDebug()) {
                    MHH.debug("SNMP装置削除　初期ロード対象ビル情報");
                }
                // 初期ロード対象ビル情報登録
                addInitLoadTargetBillInfo(req.getBillId());

            }
            // 故障管理ID:0000241 変更終了

            // 初期ロード対象ビル情報
            billReq.setInitLdbillId(initLdbilIdMap);
            // 装置追加・削除対象ビル情報
            billReq.setEquipBillId(equipBilIdMap);

// CWK2-0114PT2 追加開始
            // 通信経路共有追加ビル情報
            billReq.setAddBillId(addBilIdMap);

            // 通信経路共有削除ビル情報
            billReq.setDelBillId(delBilIdMap);
// CWK2-0114PT2 追加終了
            // 故障管理ID:0000550 追加開始
            // ビル追加・削除対象ビル情報
            billReq.setAddDelBillBO(addDelBillBo);
            // 故障管理ID:0000550 追加終了

        } catch (SQLException e) {

            throw new BusinessComponentException(e.getMessage(), e);

        } finally {

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }
        }
    }

    /**
     * <p>[概 要] 警報削除の処理をします。</p>
     * <p>[詳 細] 発生中警報、警報履歴を検索し、通信異常管理削除等を処理します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     * @param dataSakbnCd データ反映区分CD
     * @param sotiId 監視装置ID
     * @param keihousbtCd 警報種別CD
     * @param keihouCd 警報内容CD
     * @param keihoSibtCd 警報識別CD
     * @param keihoSistCd 警報識別詳細CD
     * @param dataSatblId データ作成対象ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void delAlarm(String userId, int dataSakbnCd, String sotiId, int keihousbtCd, int keihouCd,
                    int keihoSibtCd, int keihoSistCd, String dataSatblId)
                    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 発生中警報、警報履歴（発生）の取得
        DataReflectEventBO dreBO = new DataReflectEventBO();
        // データ反映区分CD
        dreBO.setDataSakbnCd(dataSakbnCd);
        // 監視装置ID
        dreBO.setSotiId(sotiId);
        // 警報種別CD
        dreBO.setKeihousbtCd(keihousbtCd);
        // 警報内容CD
        dreBO.setKeihouCd(keihouCd);
        // 警報識別CD
        dreBO.setKeihoSibtCd(keihoSibtCd);
        // 警報識別詳細CD
        dreBO.setKeihoSistCd(keihoSistCd);
        // データ作成対象ID(電文)
        dreBO.setDataSatblId(dataSatblId);

        KeihorSelectDAO ksDAO = new KeihorSelectDAO(userId);
        Iterator it = ksDAO.select(conn, dreBO).iterator();

        if (it.hasNext()) {

            KeihorBO result = (KeihorBO)it.next();

            // 初期ロード対象ビル情報登録
            addInitLoadTargetBillInfo(result.getBillId());

            // 自動対応管理フラグの取得
            int autoTaioFlg = selAutoTaioFlg(userId, dreBO);
            result.setAutoTaioFlg(autoTaioFlg);

            // 発生中関連警報の削除
            delUdgenRelatedAlarm(userId,                        // ユーザID
                                 result.getKeihoKeihoId());     // 警報ID

            // 待ちタイマ中警報管理の削除
            delWaitingTimerDuringAlarmManage(result.getKeihoKeihoId(),      // 警報ID
                                             result.getTikitansisbtCd(),    // 地気端子種別CD
                                             result.getTidenmskFlg());      // 停電マスクフラグ

            // ビル状態管理の更新
            updBilStatManage(result.getKeihousbtCd(),     // 警報種別CD
                             result.getBillId());         // ビルID

            bizContext.put(KeihorBO.PARAM_KEY, result);
            // 警報履歴（復旧）の追加
            KeihorInsertBC kiBC = new KeihorInsertBC(bizContext);
            kiBC.action();

            // 警報履歴（発生）の更新
            // 発生中警報．通信異常マスク中フラグ = 通常の場合、警報履歴（発生）の更新を行なう
            if (result.getKeihoTushincFlg() == TushinCFlgConstants.NORMAL) {
                KeihorUpdateDAO kuDAO = new KeihorUpdateDAO(userId);
                kuDAO.update(conn, result);
            }

            // 発生中警報の削除
            KeihoDeleteDAO kdDAO = new KeihoDeleteDAO(userId);
            kdDAO.delete(conn, result);


            // 引数．警報種別 = 通信異常の場合、通信異常管理の削除を行なう
            if (keihousbtCd == KeihouSbtCdConstants.COMM_TROUBLE) {
                deleteTableCommTrblManage(result.getKeihoKeihoId());    // 警報ID

            //v2_2-18変更開始
            //警報種別が停電の場合、ビル停電管理Ｅｎの復旧情報を更新します。
            } else if (result.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE) {
                //ビル停電管理En検索条件格納BOを生成します。
                PowerfailManageInfoBO infoBO = new PowerfailManageInfoBO();

                if (MHH.isDebug()) {
                    MHH.debug("★☆★☆★☆ ビル停電管理Enの復旧情報更新を開始します = " + infoBO);
                }

                //検索パラメータを設定します。
                infoBO.setBillId(result.getBillId());   //ビルＩＤ
                infoBO.setSotiId(result.getSotiId());   //監視装置ＩＤ

                if (MHH.isDebug()) {
                    MHH.debug("★☆★☆★☆infoBOのパラメータの値の確認をします = " + infoBO);
                }

                try {
                    //初回復旧のある・なしを判定をします。
                    PowerfailManageSrchJdgDAO sjDao = new PowerfailManageSrchJdgDAO(userId);
                    Iterator ite = sjDao.select(conn, infoBO).iterator();

                    if (ite.hasNext()) {
                        PowerfailManageInfoBO infoBO2 = (PowerfailManageInfoBO)ite.next();

                        if (MHH.isDebug()) {
                            MHH.debug("★☆★☆★☆infoBO2のパラメータの値の確認をします = " + infoBO2);
                        }

                        //初回復旧がない場合の更新処理です。初回・最新とも復旧情報を設定します。
                        if (infoBO2.getSyoTKeihoFukId() == NullValueConstants.LONG_NULL) {

                            //更新パラメータを設定します。
                            infoBO2.setBillId(result.getBillId());   //ビルＩＤ
                            infoBO2.setSotiId(result.getSotiId());   //監視装置ＩＤ

                            infoBO2.setSyoTKeihoFukId(result.getFukkyuKeihoId());                //初回復旧警報ＩＤ←復旧・警報ＩＤ
                            infoBO2.setSaiTKeihoFukId(result.getFukkyuKeihoId());                //最新復旧警報ＩＤ←復旧・警報ＩＤ
                            //CW22-0168SI行追加
                            Timestamp keihoFukTime= new Timestamp(System.currentTimeMillis()); //システム日時
                            //infoBO2.setSaiTKeihoFukDt(new Timestamp(System.currentTimeMillis()));    //最新復旧日時←システム日時
                            infoBO2.setSaiTKeihoFukDt(keihoFukTime);    //最新復旧日時←システム日時
                            infoBO2.setSaiTKeihoFukDtSbt(KeihoDtSbtFlgConstants.INIT_INFO);     //最新復旧日時識別←初期情報（警報日時識別フラグ）
                            infoBO2.setRecUpdateId(FunctionConstants.DATA_REFLECT_ID);     //レコード更新者←レコード更新者

                            if (infoBO2.getSyoTKeihoHatKakuDt() != null) {
                                infoBO2.setSyoTKeihoFukKakuDt(new Timestamp(System.currentTimeMillis()));
                            }                                           //初回発生確認日時←システム日時
                            if (infoBO2.getSaiTKeihoHatKakuDt() != null) {
                                infoBO2.setSaiTKeihoFukKakuDt(new Timestamp(System.currentTimeMillis()));
                            }                                           //最新発生確認日時←システム日時

                            //CW22-0168SI追加開始
                            //累積経過秒
                            long ruiSec = infoBO2.getTotalSec();
                            ruiSec = ruiSec + (keihoFukTime.getTime() / 1000
                                    - infoBO2.getSaiTKeihoHatDt().getTime() / 1000);
                            //最大値の確認
                            if (99999999 <= ruiSec) {
                                ruiSec = 99999999;
                            //最小値の確認
                            } else if (0 > ruiSec) {
                                ruiSec = 0;
                            }
                            infoBO2.setTotalSec((int)ruiSec);

                            infoBO2.setTotalDtSbt(KeihoDtSbtFlgConstants.INIT_INFO);   //累積日時識別
                            if (MHH.isDebug()) {
                                MHH.debug("更新パラメータの値確認 = " + infoBO2.toString());
                            }
                            //CW22-0168SI追加終了

                            PowerfailManageRestUpdDAO restUpdDao = new PowerfailManageRestUpdDAO(userId);
                            restUpdDao.update(conn, infoBO2);

                        //初回復旧がある場合の更新処理です。最新のみ復旧情報を設定します。
                        } else {

                            //更新パラメータを設定します。
                            infoBO2.setBillId(result.getBillId());   //ビルＩＤ
                            infoBO2.setSotiId(result.getSotiId());   //監視装置ＩＤ

                            infoBO2.setSaiTKeihoFukId(result.getFukkyuKeihoId());                //最新復旧警報ＩＤ←復旧・警報ＩＤ
                            //CW22-0168SI行追加
                            Timestamp keihoFukTime = new Timestamp(System.currentTimeMillis()); //システム日時
                            //infoBO2.setSaiTKeihoFukDt(new Timestamp(System.currentTimeMillis()));    //最新復旧日時←システム日時
                            infoBO2.setSaiTKeihoFukDt(keihoFukTime);    //最新復旧日時←システム日時
                            infoBO2.setSaiTKeihoFukDtSbt(KeihoDtSbtFlgConstants.INIT_INFO);     //最新復旧日時識別←初期情報（警報日時識別フラグ）
                            infoBO2.setRecUpdateId(FunctionConstants.DATA_REFLECT_ID);     //レコード更新者←レコード更新者

                            if (infoBO2.getSaiTKeihoHatKakuDt() != null) {
                                infoBO2.setSaiTKeihoFukKakuDt(new Timestamp(System.currentTimeMillis()));
                            }                                           //最新発生確認日時←システム日時

                            //CW22-0168SI追加開始
                            //累積経過秒
                            long ruiSec = infoBO2.getTotalSec();
                            ruiSec = ruiSec + (keihoFukTime.getTime() / 1000
                                    - infoBO2.getSaiTKeihoHatDt().getTime() / 1000);
                            //最大値の確認
                            if (99999999 <= ruiSec) {
                                ruiSec = 99999999;
                            //最小値の確認
                            } else if (0 > ruiSec) {
                                ruiSec = 0;
                            }
                            infoBO2.setTotalSec((int)ruiSec);

                            infoBO2.setTotalDtSbt(KeihoDtSbtFlgConstants.INIT_INFO);   //累積日時識別
                            if (MHH.isDebug()) {
                                MHH.debug("更新パラメータの値確認 = " + infoBO2.toString());
                            }
                            //CW22-0168SI追加終了

                            PowerfailManageSaiFukUpdDAO fukUpdDao = new PowerfailManageSaiFukUpdDAO(userId);
                            fukUpdDao.update(conn, infoBO2);
                        }
                    }
                    if (MHH.isDebug()) {
                        MHH.debug("ビル停電管理Enの復旧情報更新を終了します ☆★☆★☆★");
                    }
                } catch (SQLException e) {
                    throw new BusinessComponentException(e.getMessage(), e);
                }
            }
        }
        //v2_2-18変更終了
    }

// CWK2-0034MA 追加開始
    /**
     * <p>[概 要] 時間しきい値逸脱警報追加を処理します。</p>
     * <p>[詳 細] 発生中警報、地気を検索し、時間しきい値警報タイマ管理登録等を処理します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     * @param xferId 情報転送装置ID
     * @param sotiId 監視装置ID
     * @param keihouCd 警報内容CD
     * @param keihoSistCd 警報識別詳細CD
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void addTimeThrhldAlarm(BusinessComponentContext context, String userId, String xferId, String sotiId,
            int keihouCd, int keihoSistCd)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 発生中警報、地気を検索
        UdgenAlarmChikiGetBO ucGetBO = new UdgenAlarmChikiGetBO();

        //情報転送装置ID
        ucGetBO.setXferId(xferId);
        // 監視装置ID
        ucGetBO.setSotiId(sotiId);
        // 警報内容CD
        ucGetBO.setKeihouCd(keihouCd);

        UdgenAlarmChikiGetDAO ksDAO = new UdgenAlarmChikiGetDAO(userId);
        Iterator it = ksDAO.select(conn, ucGetBO).iterator();

        // 該当がある場合
        if (it.hasNext()) {

            TimeThrhldAlarmAddBO resultBO = (TimeThrhldAlarmAddBO)it.next();

            try {
                // 設定値識別CD
                int setteiCd = 0;

                // タイムアウト日時
                SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");
                format.parse(format.format(resultBO.getKhaDt()));
                Calendar calendar = format.getCalendar();

                if (keihoSistCd == KeihoSistCdConstants.TIME_THRHID1) {
                    // 更新イベント・警報識別詳細CDが時間しきい値1の場合
                    calendar.add(Calendar.MINUTE, resultBO.getTm1Value());
                    setteiCd = SetteisbtCdConstants.SET_1;
                } else if (keihoSistCd == KeihoSistCdConstants.TIME_THRHID2) {
                    // 更新イベント・警報識別詳細CDが時間しきい値2の場合
                    calendar.add(Calendar.MINUTE, resultBO.getTm2Value());
                    setteiCd = SetteisbtCdConstants.SET_2;
                }

                Timestamp sikiTimout = new Timestamp(calendar.getTimeInMillis());

                if (new Date().getTime() > sikiTimout.getTime()) {
                    // 警報発生日時＋設定値が過去の時刻だった場合
                    return;
                }

                // 時間しきい値警報タイマ管理の登録
                intTimeThrhldAlarmTimerManage(userId, resultBO.getChikiId(), resultBO.getBillId(),
                        setteiCd, sikiTimout);

                // 次回設定実行日時の取得
                NextSikiTimeOutSelectDAO nextActSetupDAO = new NextSikiTimeOutSelectDAO(null);
                List nextActSetupLst = (List)nextActSetupDAO.select(conn, resultBO);

                // 時間しきい値警報タイマ管理に1行登録しているので存在しないことはありえない。
                TimerSetupInfoBO setupInfoBO = (TimerSetupInfoBO)nextActSetupLst.get(0);

                // 機能ID
                setupInfoBO.setFuncId(FunctionConstants.TIMER_THRHLD_MANAGE_ID);
                // ビルID
                setupInfoBO.setBillId(resultBO.getBillId());
                // 起動用コンポーネント
                setupInfoBO.setStartBC(new TimeThrhldTimeoutBT());
                // 東西OPC識別CD
                setupInfoBO.setOpcSbtCd(((AbstractNodeMessage)context.get
                        (IEisMessage.RECEIVED_MESSAGE_KEY)).getOpcSbtCd().getValue());

                context.put(MonitoringMsgKeyConstants.MONITOR_TIMER_SETUP_KEY, setupInfoBO);

                // 監視タイマ管理機能に時間しきい値管理機能のタイマ設定を依頼する。
                MonitorTimerSetupBC monitorTimerSetupBC = new MonitorTimerSetupBC(context);
                monitorTimerSetupBC.action();

            } catch (ParseException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }
        }
    }
// CWK2-0034MA 追加終了

    /**
     * <p>[概 要] 時間しきい値警報削除を処理します。</p>
     * <p>[詳 細] 発生中警報、警報履歴を検索し、時間しきい値警報タイマ管理削除等を処理します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     * @param dataSatblId データ作成対象ID
     * @param sotiId 監視装置ID
     * @param keihousbtCd 警報種別CD
     * @param keihouCd 警報内容CD
     * @param keihoSibtCd 警報識別CD
     * @param keihoSistCd 警報識別詳細CD
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void delTimeThrhldAlarm(String userId, String dataSatblId, String sotiId, int keihousbtCd,
                    int keihouCd, int keihoSibtCd, int keihoSistCd)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 発生中警報、警報履歴（発生）の取得
        DataReflectEventBO dreBO = new DataReflectEventBO();
        // 監視装置ID
        dreBO.setSotiId(sotiId);
        // 警報種別CD
        dreBO.setKeihousbtCd(keihousbtCd);
        // 警報内容CD
        dreBO.setKeihouCd(keihouCd);
        // 警報識別CD
        dreBO.setKeihoSibtCd(keihoSibtCd);
        // 警報識別詳細CD
        dreBO.setKeihoSistCd(keihoSistCd);

        KeihorSelectDAO ksDAO = new KeihorSelectDAO(userId);
        Iterator it = ksDAO.select(conn, dreBO).iterator();

        // 該当がある場合
        if (it.hasNext()) {

            KeihorBO result = (KeihorBO)it.next();

            // 初期ロード対象ビル情報登録
            addInitLoadTargetBillInfo(result.getBillId());

            // 自動対応管理フラグの取得
            int autoTaioFlg = selAutoTaioFlg(userId, dreBO);
            result.setAutoTaioFlg(autoTaioFlg);

            // 発生中関連警報の削除
            delUdgenRelatedAlarm(userId,                        // ユーザID
                                 result.getKeihoKeihoId());     // 警報ID

            // 待ちタイマ中警報管理の削除
            delWaitingTimerDuringAlarmManage(result.getKeihoKeihoId(),      // 警報ID
                                             result.getTikitansisbtCd(),    // 地気端子種別CD
                                             result.getTidenmskFlg());      // 停電マスクフラグ

            // ビル状態管理の更新
            updBilStatManage(result.getKeihousbtCd(),       // 警報種別CD
                             result.getBillId());           // ビルID

            bizContext.put(KeihorBO.PARAM_KEY, result);
            // 警報履歴（復旧）の追加
            KeihorInsertBC kiBC = new KeihorInsertBC(bizContext);
            kiBC.action();

            // 警報履歴（発生）の更新
            KeihorUpdateDAO kuDAO = new KeihorUpdateDAO(userId);
            kuDAO.update(conn, result);

            // 発生中警報の削除
            KeihoDeleteDAO kdDAO = new KeihoDeleteDAO(userId);
            kdDAO.delete(conn, result);

            //v2_2-18変更開始
            //警報種別が停電の場合、ビル停電管理Ｅｎの復旧情報を更新します。
            if (result.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE) {
                //ビル停電管理En検索条件格納BOを生成します。
                PowerfailManageInfoBO infoBO = new PowerfailManageInfoBO();

                if (MHH.isDebug()) {
                    MHH.debug("★☆★☆★☆ ビル停電管理Enの復旧情報更新を開始します = " + infoBO);
                }

                //検索パラメータを設定します。
                infoBO.setBillId(result.getBillId());   //ビルＩＤ
                infoBO.setSotiId(result.getSotiId());   //監視装置ＩＤ

                if (MHH.isDebug()) {
                    MHH.debug("★☆★☆★☆infoBOのパラメータの値の確認をします = " + infoBO);
                }

                try {
                    //初回復旧のある・なしを判定をします。
                    PowerfailManageSrchJdgDAO sjDao = new PowerfailManageSrchJdgDAO(userId);
                    Iterator ite = sjDao.select(conn, infoBO).iterator();

                    if (ite.hasNext()) {
                        PowerfailManageInfoBO infoBO2 = (PowerfailManageInfoBO)ite.next();

                        if (MHH.isDebug()) {
                            MHH.debug("★☆★☆★☆infoBO2のパラメータの値の確認をします = " + infoBO2);
                        }

                        //初回復旧がない場合の更新処理です。初回・最新とも復旧情報を設定します。
                        if (infoBO2.getSyoTKeihoFukId() == NullValueConstants.LONG_NULL) {

                            //更新パラメータを設定します。
                            infoBO2.setBillId(result.getBillId());   //ビルＩＤ
                            infoBO2.setSotiId(result.getSotiId());   //監視装置ＩＤ

                            infoBO2.setSyoTKeihoFukId(result.getFukkyuKeihoId());                //初回復旧警報ＩＤ←復旧・警報ＩＤ
                            infoBO2.setSaiTKeihoFukId(result.getFukkyuKeihoId());                //最新復旧警報ＩＤ←復旧・警報ＩＤ
                            //CW22-0168SI行追加
                            Timestamp keihoFukTime = new Timestamp(System.currentTimeMillis()); //システム日時
                            //infoBO2.setSaiTKeihoFukDt(new Timestamp(System.currentTimeMillis()));    //最新復旧日時←システム日時
                            infoBO2.setSaiTKeihoFukDt(keihoFukTime);    //最新復旧日時←システム日時
                            infoBO2.setSaiTKeihoFukDtSbt(KeihoDtSbtFlgConstants.INIT_INFO);     //最新復旧日時識別←初期情報（警報日時識別フラグ）
                            infoBO2.setRecUpdateId(FunctionConstants.DATA_REFLECT_ID);     //レコード更新者←レコード更新者

                            if (infoBO2.getSyoTKeihoHatKakuDt() != null) {
                                infoBO2.setSyoTKeihoFukKakuDt(new Timestamp(System.currentTimeMillis()));
                            }                                           //初回発生確認日時←システム日時
                            if (infoBO2.getSaiTKeihoHatKakuDt() != null) {
                                infoBO2.setSaiTKeihoFukKakuDt(new Timestamp(System.currentTimeMillis()));
                            }                                           //最新発生確認日時←システム日時

                            //CW22-0168SI追加開始
                            //累積経過秒
                            long ruiSec = infoBO2.getTotalSec();
                            ruiSec = ruiSec + (keihoFukTime.getTime() / 1000
                                    - infoBO2.getSaiTKeihoHatDt().getTime() / 1000);
                            //最大値の確認
                            if (99999999 <= ruiSec) {
                                ruiSec = 99999999;
                            //最小値の確認
                            } else if (0 > ruiSec) {
                                ruiSec = 0;
                            }
                            infoBO2.setTotalSec((int)ruiSec);

                            infoBO2.setTotalDtSbt(KeihoDtSbtFlgConstants.INIT_INFO);   //累積日時識別
                            if (MHH.isDebug()) {
                                MHH.debug("更新パラメータの値確認 = " + infoBO2.toString());
                            }
                            //CW22-0168SI追加終了

                            PowerfailManageRestUpdDAO restUpdDao = new PowerfailManageRestUpdDAO(userId);
                            restUpdDao.update(conn, infoBO2);

                        //初回復旧がある場合の更新処理です。最新のみ復旧情報を設定します。
                        } else {

                            //更新パラメータを設定します。
                            infoBO2.setBillId(result.getBillId());   //ビルＩＤ
                            infoBO2.setSotiId(result.getSotiId());   //監視装置ＩＤ

                            infoBO2.setSaiTKeihoFukId(result.getFukkyuKeihoId());                //最新復旧警報ＩＤ←復旧・警報ＩＤ
                            //CW22-0168SI行追加
                            Timestamp keihoFukTime = new Timestamp(System.currentTimeMillis()); //システム日時
                            //infoBO2.setSaiTKeihoFukDt(new Timestamp(System.currentTimeMillis()));    //最新復旧日時←システム日時
                            infoBO2.setSaiTKeihoFukDt(keihoFukTime);    //最新復旧日時←システム日時
                            infoBO2.setSaiTKeihoFukDtSbt(KeihoDtSbtFlgConstants.INIT_INFO);     //最新復旧日時識別←初期情報（警報日時識別フラグ）
                            infoBO2.setRecUpdateId(FunctionConstants.DATA_REFLECT_ID);     //レコード更新者←レコード更新者

                            if (infoBO2.getSaiTKeihoHatKakuDt() != null) {
                                infoBO2.setSaiTKeihoFukKakuDt(new Timestamp(System.currentTimeMillis()));
                            }                                           //最新発生確認日時←システム日時

                            //CW22-0168SI追加開始
                            //累積経過秒
                            long ruiSec = infoBO2.getTotalSec();
                            ruiSec = ruiSec + (keihoFukTime.getTime() / 1000
                                    - infoBO2.getSaiTKeihoHatDt().getTime() / 1000);
                            //最大値の確認
                            if (99999999 <= ruiSec) {
                                ruiSec = 99999999;
                            //最小値の確認
                            } else if (0 > ruiSec) {
                                ruiSec = 0;
                            }
                            infoBO2.setTotalSec((int)ruiSec);

                            infoBO2.setTotalDtSbt(KeihoDtSbtFlgConstants.INIT_INFO);   //累積日時識別
                            if (MHH.isDebug()) {
                                MHH.debug("更新パラメータの値確認 = " + infoBO2.toString());
                            }
                            //CW22-0168SI追加終了

                            PowerfailManageSaiFukUpdDAO fukUpdDao = new PowerfailManageSaiFukUpdDAO(userId);
                            fukUpdDao.update(conn, infoBO2);
                        }
                    }
                    if (MHH.isDebug()) {
                        MHH.debug("ビル停電管理Enの復旧情報更新を終了します ☆★☆★☆★");
                    }
                } catch (SQLException e) {
                    throw new BusinessComponentException(e.getMessage(), e);
                }
            }
        //v2_2-18変更終了

        //該当がない場合
        } else {
            // 時間しきい値警報タイマ管理削除
            delTimeThrhldAlarmTimerManage(userId, sotiId, keihouCd, keihoSistCd);
        }
    }

    /**
     * <p>[概 要] エンジン追加処理をします。</p>
     * <p>[詳 細] 情報転送装置を検索し、データ反映更新イベントデータ登録を処理します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param xferId 情報転送装置ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void addEngine(String xferId) throws SQLException {

        // 監視装置を検索
        String[] bilCd = selectTableInfoTransEquip(xferId);

        if (bilCd != null) {
            for (int i = 0; i < bilCd.length; i++) {
                // 初期ロード対象ビル情報登録
                addInitLoadTargetBillInfo(bilCd[i]);
            }
        }
    }

    /**
     * <p>[概 要] 監視装置・SIRUの追加・削除を処理します。</p>
     * <p>[詳 細] 発生中警報を検索し、警報削除を処理します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     * @param dataSakbnCd データ反映区分CD
     * @param sotiId 監視装置ID
     * @param dataSatblId データ作成対象ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void addDelMonitorEquipSIRU(String userId, int dataSakbnCd, String sotiId, String dataSatblId)
    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 発生中警報を検索
        List list = selectTableUdgenAlarm(sotiId);

        if (!list.isEmpty()) {
            for (int i = 0; i < list.size(); i++) {

                Object[] obj = (Object[])list.get(i);
                // 監視装置ID
                String selSotiId = obj[3].toString();
                // 警報種別CD
                int selKeihousbtCd = Integer.parseInt(obj[4].toString());
                // 警報内容CD
                int selKeihouCd = Integer.parseInt(obj[5].toString());
                // 警報識別CD
                int selKeihoSibtCd = Integer.parseInt(obj[7].toString());
                // 警報識別詳細CD
                int selKeihoSistCd = Integer.parseInt(obj[8].toString());

                // 警報削除
                delAlarm(userId,
                         dataSakbnCd,
                         selSotiId,
                         selKeihousbtCd,
                         selKeihouCd,
                         selKeihoSibtCd,
                         selKeihoSistCd,
                         dataSatblId);
            }
        }
    }

    /**
     * <p>[概 要] 発生中警報更新を処理します。</p>
     * <p>[詳 細] 発生中警報を更新し、データ反映イベントデータを登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param procDiv 処理区分
     * @param userId ユーザID
     * @param dataSatblId データ作成対象ID
     * @param sotiId 監視装置ID
     * @param bilId ビルID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updUdgenAlarm1(int procDiv, String userId, String dataSatblId, String sotiId, String bilId)
                    throws SQLException {

        int count = 0;

        // 発生中警報を更新
        DataReflectEventBO dreBO = new DataReflectEventBO();
        // データ作成対象ID
        dreBO.setDataSatblId(dataSatblId);
        // 監視装置ID
        dreBO.setSotiId(sotiId);

        if (procDiv == 1) {

            // 発生中警報の更新（MURE）
            KeihoMUREUpdateDAO kmuDAO = new KeihoMUREUpdateDAO(userId);

            count = kmuDAO.update(conn, dreBO, true);

        } else if (procDiv == 2) {

            // 発生中警報の更新（RE）
            KeihoREUpdateDAO kruDAO = new KeihoREUpdateDAO(userId);

            count = kruDAO.update(conn, dreBO, true);

        } else if (procDiv == 3) {

            // 発生中警報の更新（ユニット）
            KeihoUnitUpdateDAO kuuDAO = new KeihoUnitUpdateDAO(userId);

            count = kuuDAO.update(conn, dreBO, true);

        } else if (procDiv == 4) {

            // 発生中警報の更新（監視装置）
            KeihoSotiUpdateDAO ksuDAO = new KeihoSotiUpdateDAO(userId);

            count = ksuDAO.update(conn, dreBO, true);

        } else if (procDiv == 5) {

            // 発生中警報の更新（SIRU）
            KeihoSIRUUpdateDAO ksuDAO = new KeihoSIRUUpdateDAO(userId);

            count = ksuDAO.update(conn, dreBO, true);

        } else if (procDiv == 6) {

            // 発生中警報の更新（ビル）
            KeihoBillUpdateDAO kbuDAO = new KeihoBillUpdateDAO(userId);

            count = kbuDAO.update(conn, dreBO, true);
        }

        if (count > 0) {
            // 初期ロード対象ビル情報登録
            addInitLoadTargetBillInfo(bilId);
        }
    }

    /**
     * <p>[概 要] 発生中警報更新(地気)を処理します。</p>
     * <p>[詳 細] 発生中警報(地気)を更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     * @param sotiId 監視装置ID
     * @param keihouCd 警報内容CD
     * @param keihousbtCd 警報種別CD
     * @param keihoSibtCd 警報識別CD
     * @param keihoSistCd 警報識別詳細CD
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updUdgenAlarm2(String userId, String sotiId, int keihouCd, int keihousbtCd,
                    int keihoSibtCd, int keihoSistCd) throws SQLException {

        int count = 0;

        // 発生中警報の更新（地気）
        DataReflectEventBO dreBO = new DataReflectEventBO();
        // 監視装置ID
        dreBO.setSotiId(sotiId);
        // 警報種別CD
        dreBO.setKeihousbtCd(keihousbtCd);
        // 警報内容CD
        dreBO.setKeihouCd(keihouCd);
        // 警報識別CD
        dreBO.setKeihoSibtCd(keihoSibtCd);
        // 警報識別詳細CD
        dreBO.setKeihoSistCd(keihoSistCd);

        // データ反映更新イベント．警報識別CD == 地気変化警報
        if (keihoSibtCd == KeihoSibtCdConstants.CHANGE_GROUND) {

            KeihoChikiUpdate1DAO kcu1DAO = new KeihoChikiUpdate1DAO(userId);

            count = kcu1DAO.update(conn, dreBO, true);

        // データ反映更新イベント．警報識別CD == 時間しきい値警報
        // データ反映更新イベント．警報識別詳細CD == 時間しきい値１
        } else if (keihoSibtCd == KeihoSibtCdConstants.TIME_THRESHOLD
                && keihoSistCd == KeihoSistCdConstants.TIME_THRHID1) {

            KeihoChikiUpdate2DAO kcu2DAO = new KeihoChikiUpdate2DAO(userId);

            count = kcu2DAO.update(conn, dreBO, true);


        // データ反映更新イベント．警報識別CD == 時間しきい値警報
        // データ反映更新イベント．警報識別詳細CD == 時間しきい値２
        } else if (keihoSibtCd == KeihoSibtCdConstants.TIME_THRESHOLD
                && keihoSistCd == KeihoSistCdConstants.TIME_THRHID2) {

            KeihoChikiUpdate3DAO kcu3DAO = new KeihoChikiUpdate3DAO(userId);

            count = kcu3DAO.update(conn, dreBO, true);

        // データ反映更新イベント．警報識別CD == 計測しきい値警報
        // データ反映更新イベント．警報識別詳細CD == 計測しきい値上限
        } else if (keihoSibtCd == KeihoSibtCdConstants.MEAS_THRESHOLD
                && keihoSistCd == KeihoSistCdConstants.MONITOR_MAX) {

            KeihoChikiUpdate4DAO kcu4DAO = new KeihoChikiUpdate4DAO(userId);

            count = kcu4DAO.update(conn, dreBO, true);

        // データ反映更新イベント．警報識別CD == 計測しきい値警報
        // データ反映更新イベント．警報識別詳細CD == 計測しきい値下限
        } else if (keihoSibtCd == KeihoSibtCdConstants.MEAS_THRESHOLD
                && keihoSistCd == KeihoSistCdConstants.MONITOR_MIN) {

            KeihoChikiUpdate5DAO kcu5DAO = new KeihoChikiUpdate5DAO(userId);

            count = kcu5DAO.update(conn, dreBO, true);

        // データ反映更新イベント．警報識別CD == 計測しきい値警報
        // データ反映更新イベント．警報識別詳細CD == 計測しきい値上限（保全）
        } else if (keihoSibtCd == KeihoSibtCdConstants.MEAS_THRESHOLD
                && keihoSistCd == KeihoSistCdConstants.MAINTENANCE_MAX) {

            KeihoChikiUpdate6DAO kcu6DAO = new KeihoChikiUpdate6DAO(userId);

            count = kcu6DAO.update(conn, dreBO, true);

        // データ反映更新イベント．警報識別CD == 計測しきい値警報
        // データ反映更新イベント．警報識別詳細CD == 計測しきい値下限（保全）
        } else if (keihoSibtCd == KeihoSibtCdConstants.MEAS_THRESHOLD
                && keihoSistCd == KeihoSistCdConstants.MAINTENANCE_MIN) {

            KeihoChikiUpdate7DAO kcu7DAO = new KeihoChikiUpdate7DAO(userId);

            count = kcu7DAO.update(conn, dreBO, true);
// CWK2-0007PT3,CWK2-0008PT3 追加開始
        // データ反映更新イベント．警報識別CD = マクロ警報
        } else if (keihoSibtCd == KeihoSibtCdConstants.MACRO) {
            KeihoChikiUpdate8DAO kcu8DAO = new KeihoChikiUpdate8DAO(userId);

            count = kcu8DAO.update(conn, dreBO, true);
// CWK2-0007PT3,CWK2-0008PT3 追加終了
        }

        if (count > 0) {
            // ビルIDを検索
            BillSelectDAO bsDAO = new BillSelectDAO(userId);

            Iterator it = bsDAO.select(conn, dreBO).iterator();

            while (it.hasNext()) {
                String result = (String)it.next();

                // 初期ロード対象ビル情報登録
                addInitLoadTargetBillInfo(result);
            }
        }
    }

    /**
     * <p>[概 要] 初期ロード対象ビル情報登録を処理します。</p>
     * <p>[詳 細] ビルIDをデータ反映更新イベントデータに登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilId ビルID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void addInitLoadTargetBillInfo(String bilId) throws SQLException {

        // 初期ロード対象ビル情報
        initLdbilIdMap.put(bilId, bilId);
    }

// CWK2-0114PT2 追加開始
    /**
     * <p>[概 要] 通信経路共有追加対象ビル情報登録を処理します。</p>
     * <p>[詳 細] ビルIDをデータ反映更新イベントデータに登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilId ビルID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void addAddTargetBillInfo(String bilId) throws SQLException {

        // 通信経路共有追加対象ビル情報
        addBilIdMap.put(bilId, bilId);
    }

    /**
     * <p>[概 要] 通信経路共有削除対象ビル情報登録を処理します。</p>
     * <p>[詳 細] ビルIDをデータ反映更新イベントデータに登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilId ビルID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void addDelTargetBillInfo(String bilId) throws SQLException {

        // 通信経路共有削除対象ビル情報
        delBilIdMap.put(bilId, bilId);
    }
// CWK2-0114PT2 追加終了

    /**
     * <p>[概 要] 装置追加・削除対象ビル情報登録を処理します。</p>
     * <p>[詳 細] ビルIDをデータ反映更新イベントデータに登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilId ビルID
     * @param procKbn 処理区分
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void addEquipAddDelBillInfo(String bilId, int procKbn) throws SQLException {

        // データ反映更新イベントデータ登録
        boolean[] setFlg = {false, false};

        // 登録ビル情報を検索
        if (equipBilIdMap.containsKey(bilId)) {
            setFlg = (boolean[])equipBilIdMap.get(bilId);
        }

        if (procKbn == 0) {
            // 追加の場合
            setFlg[0] = true;

        } else {
            // 削除の場合
            setFlg[1] = true;
        }

        // 装置追加・削除対象ビル情報
        equipBilIdMap.put(bilId, setFlg);
    }

    /**
     * <p>[概 要] 時間しきい値警報タイマ管理削除を処理します。</p>
     * <p>[詳 細] 地気を検索し、時間しきい値警報タイマ管理を削除します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     * @param sotiId 監視装置ID
     * @param keihouCd 警報内容CD
     * @param keihoSistCd 警報識別詳細CD
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void delTimeThrhldAlarmTimerManage(String userId, String sotiId, int keihouCd,
                    int keihoSistCd) throws SQLException {

        // 地気を検索
        String[] chikiId = selectTableGround(sotiId, keihouCd);

        if (chikiId != null) {

            for (int i = 0; i < chikiId.length; i++) {

                // 時間しきい値警報タイマ管理を削除
                TimeThrhldAlarmTimerManageDeleteBO deleteBO = new TimeThrhldAlarmTimerManageDeleteBO();

                // 警報識別詳細CDを変換
                int setupDistingCd = 0;

                if (keihoSistCd == KeihoSistCdConstants.TIME_THRHID1) {
                    setupDistingCd = SetteisbtCdConstants.SET_1;
                } else if (keihoSistCd == KeihoSistCdConstants.TIME_THRHID2) {
                    setupDistingCd = SetteisbtCdConstants.SET_2;
                }

                // 地気ID
                deleteBO.setChikiId(chikiId[i]);
                // 設定値識別CD
                deleteBO.setSetteisbtCd(setupDistingCd);

                TimeThrhldAlarmTimerManageDeleteDAO deleteDAO = new TimeThrhldAlarmTimerManageDeleteDAO(userId);
                deleteDAO.delete(conn, deleteBO);
            }
        }
    }

// CWK2-0034MA 追加開始
    /**
     * <p>[概 要] 時間しきい値警報タイマ管理登録を処理します。</p>
     * <p>[詳 細] 時間しきい値警報タイマ管理を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     * @param chikiId 地気ID
     * @param billId ビルID
     * @param setteiCD 設定値識別CD
     * @param timeoutDt タイムアウト日時
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void intTimeThrhldAlarmTimerManage(String userId, String chikiId, String billId,
                    int setteiCD, Timestamp timeoutDt) throws SQLException {

        // 時間しきい値警報タイマ管理を削除
        TimeThrhldAlarmAddBO addBO = new TimeThrhldAlarmAddBO();

        // 時間しきい値警報タイマ管理ＩＤを採番します。
        addBO.setTimeSikiTimerId(
                OracleSequenceGenerator.nextLongValue(conn, "A_TIME_SIKI_TIMER_ID_SEQ"));
        // 地気ID
        addBO.setChikiId(chikiId);
        // ビルID
        addBO.setBillId(billId);
        // 設定値識別CD
        addBO.setSetteisbtCd(setteiCD);
        // タイムアウト日時
        addBO.setTimeOutDt(timeoutDt);

        TimeThrhldAlarmTimerManageInsertDAO insertDAO = new TimeThrhldAlarmTimerManageInsertDAO(userId);
        insertDAO.insert(conn, addBO);
    }
// CWK2-0034MA 追加終了

    /**
     * <p>[概 要] 発生中関連警報追加を処理します。</p>
     * <p>[詳 細] データ反映区分IDを判断し、発生中関連警報追加(詳細)を処理します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     * @param dataSakbnCd データ反映区分CD
     * @param dataSatblId データ作成対象ID
     * @param sotiId 監視装置ID
     * @param xferId 情報転送装置ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void addUdgenRelatedAlarm(String userId, int dataSakbnCd, String dataSatblId, String sotiId, String xferId)
                    throws SQLException {

        if (dataSakbnCd == DataSakbnCdConstants.ADD_INFOTRANSEQUIP) {

            // RE装置の追加
            insUdgenRelatedAlarmDetail(userId, 1, dataSatblId, sotiId, xferId);

            insUdgenRelatedAlarmDetail(userId, 9, dataSatblId, sotiId, xferId);

        } else if (dataSakbnCd == DataSakbnCdConstants.ADD_INFOTRANSEQUIPUNIT) {

            // ユニット装置の追加
            // MURE通信異常、基板異常の共有
            insUdgenRelatedAlarmDetail(userId, 2, dataSatblId, sotiId, xferId);

            // RE通信異常、業務規制の共有
            insUdgenRelatedAlarmDetail(userId, 3, dataSatblId, sotiId, xferId);

            // B系警報の共有
            insUdgenRelatedAlarmDetail(userId, 4, dataSatblId, sotiId, xferId);

        } else if (dataSakbnCd == DataSakbnCdConstants.ADD_MONITOREQUIP) {

            // 監視装置の追加
            // MURE通信異常、基板異常の共有
            insUdgenRelatedAlarmDetail(userId, 5, dataSatblId, sotiId, xferId);

            // RE通信異常、業務規制の共有
            insUdgenRelatedAlarmDetail(userId, 6, dataSatblId, sotiId, xferId);

            // ユニット通信異常の共有
            insUdgenRelatedAlarmDetail(userId, 7, dataSatblId, sotiId, xferId);

            // B系警報の共有
            insUdgenRelatedAlarmDetail(userId, 8, dataSatblId, sotiId, xferId);
        }
    }

    /**
     * <p>[概 要] 発生中関連警報追加(詳細)を処理します。</p>
     * <p>[詳 細] 発生中警告を検索し、発生中関連検索の検索・登録を行ない、ビルIDをデータ反映更新イベントデータに登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     * @param procDiv 処理区分
     * @param dataSatblId データ作成対象ID
     * @param sotiId 監視装置ID
     * @param xferId 情報転送装置ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void insUdgenRelatedAlarmDetail(String userId, int procDiv, String dataSatblId,
                    String sotiId, String xferId) throws SQLException {

        // 発生中警報を検索
        UdgenAlarmGetBO uaGetBO = new UdgenAlarmGetBO();
        // 処理区分
        uaGetBO.setProcDiv(procDiv);
        // データ作成対象ID
        uaGetBO.setDataSatblId(dataSatblId);
        // 監視装置ID
        uaGetBO.setSotiId(sotiId);
        // 情報転送装置ID
        uaGetBO.setXferId(xferId);

        UdgenAlarmGetDAO uaGetDAO = new UdgenAlarmGetDAO(userId);
        Iterator it = uaGetDAO.select(conn, uaGetBO).iterator();

        while (it.hasNext()) {

            UdgenAlarmGetBO result = (UdgenAlarmGetBO)it.next();

            // 監視装置.ビルコード != 発生中警報.ビルコード
            if (!result.getSotiBilId().equals(result.getBilId())) {

                // 発生中警報関連を検索
                int count = selectTableUdgenRelatedAlarm(result.getKeihoId(),
                                                         result.getSotiBilId());

                if (count == 0) {
                    // 発生中関連警報を追加
                    insertTableUdgenRelatedAlarm(result.getKeihoId(),
                                                 result.getSotiBilId(),
                                                 result.getSotiId(),
                                                 result.getKeihousbtCd(),
                                                 result.getTikitansisbtCd(),
                                                 result.getKeihoSibtCd(),
                                                 result.getKeihoSistCd(),
                                                 result.getMbFlg(),
                                                 result.getTidenmskFlg(),
                                                 result.getKeihoMskFlg());

                    // 初期ロード対象ビル情報登録
                    addInitLoadTargetBillInfo(result.getSotiBilId());

// CWK2-0114PT2 追加開始
                    if (procDiv != 4 || procDiv != 8 || procDiv != 9) {
                        // B系警報以外の場合通信経路共有追加ビル情報登録(装置・ビルID)
                        addAddTargetBillInfo(result.getSotiBilId());
                    }
// CWK2-0114PT2 追加終了

                    // CWK2-0057PT2 追加開始

                    // 共有フラグの更新(⇒共有警報)
                    KeihoKyoyuFlgUpdateBO updBo = new KeihoKyoyuFlgUpdateBO();
                    KeihoKyoyuFlgUpdateDAO updDao = new KeihoKyoyuFlgUpdateDAO(userId);

                    updBo.setKeihoId(result.getKeihoId());
                    updBo.setKyoyuFlg(KyoyuFlgConstants.EXIST);
                    int updCnt = updDao.update(conn, updBo, true);

                    if (updCnt > 0) {
                        // 初期ロード対象ビル情報登録(発生中警報のビルID)
                        addInitLoadTargetBillInfo(result.getBilId());
                    }

                    // CWK2-0057PT2 追加終了
                }
            }
        }
    }

    /**
     * <p>[概 要] 発生中関連警報削除を処理します。</p>
     * <p>[詳 細] 発生中関連警報を検索し、ビルIDをデータ反映更新イベントデータに登録後、発生中関連警報の削除を行ないます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     * @param keihoId 警報ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void delUdgenRelatedAlarm(String userId, long keihoId) throws SQLException {

        // 発生中関連警報を検索
        UdgenRelatedAlarmGetBO uraGetBO = new UdgenRelatedAlarmGetBO();
        // 警報ID
        uraGetBO.setKeihoId(keihoId);

        UdgenRelatedAlarmGetDAO uraGetDAO = new UdgenRelatedAlarmGetDAO(userId);
        Iterator it = uraGetDAO.select(conn, uraGetBO).iterator();

        while (it.hasNext()) {

            UdgenRelatedAlarmGetBO result = (UdgenRelatedAlarmGetBO)it.next();

            // 初期ロード対象ビル情報登録
            addInitLoadTargetBillInfo(result.getBilId());

// CWK2-0114PT2 追加開始
            // 通信経路共有削除ビル情報登録
            addDelTargetBillInfo(result.getBilId());
// CWK2-0114PT2 追加終了
        }

        // 発生中関連警報を削除
        UdgenRelatedAlarmDeleteBO uraDeleteBO = new UdgenRelatedAlarmDeleteBO();
        // 警報ID
        uraDeleteBO.setKeihoId(keihoId);

        UdgenRelatedAlarmDeleteDAO uraDeleteDAO = new UdgenRelatedAlarmDeleteDAO(userId);
        uraDeleteDAO.delete(conn, uraDeleteBO);
    }

    /**
     * <p>[概 要] 待ちタイマ中警報管理削除を処理します。</p>
     * <p>[詳 細] 地気端子種別CDから削除条件を設定して、待ちタイマ中警報管理を削除します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param genId 発生警報ID
     * @param tikitansisbtCd 地気端子種別CD
     * @param tidenmskFlg 停電マスクフラグ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void delWaitingTimerDuringAlarmManage(long genId, int tikitansisbtCd, int tidenmskFlg)
                    throws SQLException {

        // 地気端子種別CD == "蓄電池放電"の場合
        if (tikitansisbtCd == TikiTansiSbtCdConstants.BATTERY_DISCHARGE) {

            // 待ちタイマ中警報管理の削除
            deleteTableWaitingTimerDuringAlarmManage(genId, YokusiSbtCdConstants.HOUDEN_MATI);
        }

        // 停電マスクフラグ == "対象"の場合
        if (tidenmskFlg == TidenMskFlgConstants.FLG_TARGET) {

            // 待ちタイマ中警報管理の削除
            deleteTableWaitingTimerDuringAlarmManage(genId, YokusiSbtCdConstants.TIDEN_MATI);
        }
    }

    /**
     * <p>[概 要] ビル状態管理更新を処理します。</p>
     * <p>[詳 細] 警報種別が停電の場合、ビル状態管理を更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihousbtCd 警報種別CD
     * @param bilCd ビルID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updBilStatManage(int keihousbtCd, String bilCd) throws SQLException {

        // 警報種別 = 停電の場合
        if (keihousbtCd == KeihouSbtCdConstants.POWER_FAILURE) {

            // ビル状態管理の更新
            updateTableBilStatManage(bilCd);

            // 停電共有子ビルの取得
            String[] billKoId = selectTableBilHierarchy(bilCd);

            // 検索件数が0件でない場合
            if (billKoId != null) {

                for (int i = 0; i < billKoId.length; i++) {

                    // 子ビルの停電警報有無の確認
                    int count = selectTableCountUdgenAlarm(billKoId[i]);

                    if (count == 0) {
                        // ビル状態管理の更新
                        updateTableBilStatManage(billKoId[i]);
                    }
                }
            }
        }
    }

    /**
     * <p>[概 要] SIRU収容情報追加を処理します。</p>
     * <p>[詳 細] 該当SIRUの警報を検索し、発生中関連警報を追加します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     * @param sotiId 監視装置ID
     * @param xferId 情報転送装置ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void insSIRUReceptInfo(String userId, String sotiId, String xferId) throws SQLException {

        // 発生中警報を検索
        List list = selectTableUdgenAlarm(sotiId);

        if (!list.isEmpty()) {
            for (int i = 0; i < list.size(); i++) {

                Object[] obj = (Object[])list.get(i);

                // SIRU警報を検索
                SIRUAlarmGetBO saGetBO = new SIRUAlarmGetBO();
                // 情報転送装置ID
                saGetBO.setXferId(xferId);
                // ビルID(発生中警報)
                saGetBO.setKeihoBillId(obj[1].toString());

                SIRUAlarmGetDAO saGetDAO = new SIRUAlarmGetDAO(userId);
                Iterator it = saGetDAO.select(conn, saGetBO).iterator();

                while (it.hasNext()) {

                    SIRUAlarmGetBO result = (SIRUAlarmGetBO)it.next();

                    // 発生中警報関連を検索
                    int count = selectTableUdgenRelatedAlarm(Long.parseLong(obj[0].toString()),
                                                             result.getBillId());

                    if (count == 0) {

                        // 発生中関連警報を追加
                        insertTableUdgenRelatedAlarm(Long.parseLong(obj[0].toString()),
                                                     result.getBillId(),
                                                     obj[3].toString(),
                                                     Integer.parseInt(obj[4].toString()),
                                                     Integer.parseInt(obj[6].toString()),
                                                     Integer.parseInt(obj[7].toString()),
                                                     Integer.parseInt(obj[8].toString()),
                                                     Integer.parseInt(obj[9].toString()),
                                                     Integer.parseInt(obj[10].toString()),
                                                     Integer.parseInt(obj[11].toString()));

                        // 初期ロード対象ビル情報登録
                        addInitLoadTargetBillInfo(result.getBillId());
                    }
                }
            }
        }
    }

    /**
     * <p>[概 要] 自動対応管理フラグ取得を処理します。</p>
     * <p>[詳 細] 自動対応管理フラグを検索します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     * @param bo データ反映更新取得格納クラス
     * @return 自動対応管理フラグ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int selAutoTaioFlg(String userId, DataReflectEventBO bo) throws SQLException {

        int autoTaioFlg = AutoTaioFlgConstants.SUPPORT_OFF;

        // 警報識別CD = 地気変化通知
        if (bo.getKeihoSibtCd() == KeihoSibtCdConstants.CHANGE_GROUND) {

            ChikiSelectDAO csDAO = new ChikiSelectDAO(userId);
            Iterator it = csDAO.select(conn, bo).iterator();

            while (it.hasNext()) {
                String result = (String)it.next();
                autoTaioFlg = Integer.parseInt(result);
            }

        // 警報識別CD = 時間しきい値警報、
        // 警報識別詳細CD = 時間しきい値１
        } else if (bo.getKeihoSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD
                && bo.getKeihoSistCd() == KeihoSistCdConstants.TIME_THRHID1) {

            ChikiSelectDAO csDAO = new ChikiSelectDAO(userId);
            Iterator it = csDAO.select(conn, bo).iterator();

            while (it.hasNext()) {
                String result = (String)it.next();
                autoTaioFlg = Integer.parseInt(result);
            }

        // 警報識別CD = 時間しきい値警報、
        // 警報識別詳細CD = 時間しきい値２
        } else if (bo.getKeihoSibtCd() == KeihoSibtCdConstants.TIME_THRESHOLD
                && bo.getKeihoSistCd() == KeihoSistCdConstants.TIME_THRHID2) {

            ChikiSelectDAO csDAO = new ChikiSelectDAO(userId);
            Iterator it = csDAO.select(conn, bo).iterator();

            while (it.hasNext()) {
                String result = (String)it.next();
                autoTaioFlg = Integer.parseInt(result);
            }

        // 警報識別CD = 計測しきい値警報、
        // 警報識別詳細CD = 監視上限
        } else if (bo.getKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
                && bo.getKeihoSistCd() == KeihoSistCdConstants.MONITOR_MAX) {

            KeisokuSelectDAO ksDAO = new KeisokuSelectDAO(userId);
            Iterator it = ksDAO.select(conn, bo).iterator();

            while (it.hasNext()) {
                String result = (String)it.next();
                autoTaioFlg = Integer.parseInt(result);
            }

        // 警報識別CD = 計測しきい値警報、
        // 警報識別詳細CD = 監視下限
        } else if (bo.getKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
                && bo.getKeihoSistCd() == KeihoSistCdConstants.MONITOR_MIN) {

            KeisokuSelectDAO ksDAO = new KeisokuSelectDAO(userId);
            Iterator it = ksDAO.select(conn, bo).iterator();

            while (it.hasNext()) {
                String result = (String)it.next();
                autoTaioFlg = Integer.parseInt(result);
            }

        // 警報識別CD = 計測しきい値警報、
        // 警報識別詳細CD = 保全上限
        } else if (bo.getKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
                && bo.getKeihoSistCd() == KeihoSistCdConstants.MAINTENANCE_MAX) {

            KeisokuSelectDAO ksDAO = new KeisokuSelectDAO(userId);
            Iterator it = ksDAO.select(conn, bo).iterator();

            while (it.hasNext()) {
                String result = (String)it.next();
                autoTaioFlg = Integer.parseInt(result);
            }

        // 警報識別CD = 計測しきい値警報、
        // 警報識別詳細CD = 保全下限
        } else if (bo.getKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
                && bo.getKeihoSistCd() == KeihoSistCdConstants.MAINTENANCE_MIN) {

            KeisokuSelectDAO ksDAO = new KeisokuSelectDAO(userId);
            Iterator it = ksDAO.select(conn, bo).iterator();

            while (it.hasNext()) {
                String result = (String)it.next();
                autoTaioFlg = Integer.parseInt(result);
            }

        // 警報識別CD = マクロ警報
        } else if (bo.getKeihoSibtCd() == KeihoSibtCdConstants.MACRO) {

            MacroKeihoSelectDAO mksDAO = new MacroKeihoSelectDAO(userId);
            Iterator it = mksDAO.select(conn, bo).iterator();

            while (it.hasNext()) {
                String result = (String)it.next();
                autoTaioFlg = Integer.parseInt(result);
            }

        // 警報識別CD = 通信異常警報
        } else if (bo.getKeihoSibtCd() == KeihoSibtCdConstants.COMM_TROUBLE) {

            autoTaioFlg = AutoTaioFlgConstants.SUPPORT_OFF;
        }

        return autoTaioFlg;
    }

    /**
     * <p>[概 要] 監視装置を検索します。</p>
     * <p>[詳 細] 監視装置のビルIDを取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotiId 監視装置ID
     * @return ビルID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private String[] selectTableInfoTransEquip(String sotiId) throws SQLException {

        String[] bilId = null;

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        SelectClause select = new SelectClause();
        // ビルID
        select.column("A_BILL_ID");

        WhereClause where = new WhereClause();
        // 監視装置ID
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        // 現用フラグ
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);

        List list = (List)SimpleSQLExecuter.select(conn, "E_SOTI", select, where, hint);

        if (!list.isEmpty()) {
            // ビルIDのリスト
            bilId = new String[list.size()];

            for (int i = 0; i < list.size(); i++) {
                bilId[i] = ((HashMap)list.get(i)).get("A_BILL_ID").toString();
            }
        }

        return bilId;
    }

    /**
     * <p>[概 要] 発生中警報を検索します。</p>
     * <p>[詳 細] 発生中警報の警報ID、ビルID、情報転送装置ID、監視装置ID、警報種別CD、警報内容CD、
     *            警報識別CD、警報識別詳細CD、停電マスクフラグ、警報マスクフラグを取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotiId 監視装置ID
     * @return 検索結果リスト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private List selectTableUdgenAlarm(String sotiId) throws SQLException {

        List resList = new ArrayList();

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        SelectClause select = new SelectClause();
        // 警報ID
        select.column("A_KEIHO_ID");
        // ビルID
        select.column("A_BILL_ID");
        // 情報転送装置ID
        select.column("A_XFER_ID");
        // 監視装置ID
        select.column("A_SOTI_ID");
        // 警報種別CD
        select.column("A_KEIHOUSBT_CD");
        // 警報内容CD
        select.column("A_KEIHOU_CD");
        // 地気端子種別CD
        select.column("A_TIKITANSISBT_CD");
        // 警報識別CD
        select.column("A_KEIHO_SIBT_CD");
        // 警報識別詳細CD
        select.column("A_KEIHO_SIST_CD");
        // M系・簡易RE識別フラグ
        select.column("A_MB_FLG");
        // 停電マスクフラグ
        select.column("A_TIDENMSK_FLG");
        // 警報マスクフラグ
        select.column("A_KEIHO_MSK_FLG");

        WhereClause where = new WhereClause();
        // 監視装置ID
        where.stringColumn("A_SOTI_ID").equal(sotiId);

        List list = (List)SimpleSQLExecuter.select(conn, "E_KEIHO", select, where, hint);

        if (!list.isEmpty()) {

            for (int i = 0; i < list.size(); i++) {

                Object[] obj = new Object[12];

                int j = 0;
                // 警報ID
                obj[j++] = ((HashMap)list.get(i)).get("A_KEIHO_ID");
                // ビルID
                obj[j++] = ((HashMap)list.get(i)).get("A_BILL_ID");
                // 情報転送装置ID
                obj[j++] = ((HashMap)list.get(i)).get("A_XFER_ID");
                // 監視装置ID
                obj[j++] = ((HashMap)list.get(i)).get("A_SOTI_ID");
                // 警報種別CD
                obj[j++] = ((HashMap)list.get(i)).get("A_KEIHOUSBT_CD");
                // 警報内容CD
                obj[j++] = ((HashMap)list.get(i)).get("A_KEIHOU_CD");
                // 地気端子種別CD
                obj[j++] = ((HashMap)list.get(i)).get("A_TIKITANSISBT_CD");
                // 警報識別CD
                obj[j++] = ((HashMap)list.get(i)).get("A_KEIHO_SIBT_CD");
                // 警報識別詳細CD
                obj[j++] = ((HashMap)list.get(i)).get("A_KEIHO_SIST_CD");
                // M系・簡易RE識別フラグ
                obj[j++] = ((HashMap)list.get(i)).get("A_MB_FLG");
                // 停電マスクフラグ
                obj[j++] = ((HashMap)list.get(i)).get("A_TIDENMSK_FLG");
                // 警報マスクフラグ
                obj[j++] = ((HashMap)list.get(i)).get("A_KEIHO_MSK_FLG");

                resList.add(obj);
            }
        }

        return resList;
    }

    /**
     * <p>[概 要] 地気を検索します。</p>
     * <p>[詳 細] 地気の地気IDを取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotiId 監視装置ID
     * @param keihouCd 警報内容CD
     * @return 地気ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private String[] selectTableGround(String sotiId, int keihouCd) throws SQLException {

        String[] chikiId = null;

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        SelectClause select = new SelectClause();
        // 地気ID
        select.column("A_CHIKI_ID");

        WhereClause where = new WhereClause();
        // 監視装置ID
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        // 警報内容CD
        where.intColumn("A_KEIHOU_CD").equal(keihouCd);

        List list = (List)SimpleSQLExecuter.select(conn, "E_CHIKI", select, where, hint);

        if (!list.isEmpty()) {
            // 地気IDのリスト
            chikiId = new String[list.size()];

            for (int i = 0; i < list.size(); i++) {
                chikiId[i] = ((HashMap)list.get(i)).get("A_CHIKI_ID").toString();
            }
        }

        return chikiId;
    }

    /**
     * <p>[概 要] 通信異常管理を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoId 警報ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void deleteTableCommTrblManage(long keihoId) throws SQLException {

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createDelHintComment(PG_NAME));

        WhereClause where = new WhereClause();
        // 警報ID
        where.longColumn("A_KEIHO_ID").equal(keihoId);

        SimpleSQLExecuter.delete(conn, "E_TUSHIN_MNG", where, hint);
    }

    /**
     * <p>[概 要] 発生中関連警報を検索します。</p>
     * <p>[詳 細] 発生中関連警報の検索件数を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmId 警報ID
     * @param bilCd ビルID
     * @return 検索件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int selectTableUdgenRelatedAlarm(long alarmId, String bilCd) throws SQLException {

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        WhereClause where = new WhereClause();
        // 警報ID
        where.longColumn("A_KEIHO_ID").equal(alarmId);
        // ビルID
        where.stringColumn("A_BILL_ID").equal(bilCd);

        int count = SimpleSQLExecuter.selectCount(conn, "E_KEIHO_KANREN", where, hint);

        return count;
    }

    /**
     * <p>[概 要] 発生中関連警報を登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoId 警報ID
     * @param bilId ビルID
     * @param sotiId 監視装置ID
     * @param keihousbtCd 警報種別CD
     * @param tikitansisbtCd 地気端子種別CD
     * @param keihoSibtCd 警報識別CD
     * @param keihoSistCd 警報識別詳細CD
     * @param mbFlg M系・簡易RE識別フラグ
     * @param tidenmskFlg 停電マスクフラグ
     * @param keihoMskFlg 警報マスクフラグ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void insertTableUdgenRelatedAlarm(long keihoId, String bilId, String sotiId, int keihousbtCd,
                    int tikitansisbtCd, int keihoSibtCd, int keihoSistCd, int mbFlg, int tidenmskFlg,
                    int keihoMskFlg) throws SQLException {

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createInsHintComment(PG_NAME));

        InsertClause insert = new InsertClause();
        // 警報ID
        insert.longColumn("A_KEIHO_ID").setValue(keihoId);
        // ビルID
        insert.stringColumn("A_BILL_ID").setValue(bilId);
        // 監視装置ID
        insert.stringColumn("A_SOTI_ID").setValue(sotiId);
        // 警報種別CD
        insert.intColumn("A_KEIHOUSBT_CD").setValue(keihousbtCd);
        // 地気端子種別CD
        insert.intColumn("A_TIKITANSISBT_CD").setValue(tikitansisbtCd);
        // 警報識別CD
        insert.intColumn("A_KEIHO_SIBT_CD").setValue(keihoSibtCd);
        // 警報識別詳細CD
        insert.intColumn("A_KEIHO_SIST_CD").setValue(keihoSistCd);
        // M系・簡易RE識別フラグ
        insert.intColumn("A_MB_FLG").setValue(mbFlg);
        // 停電マスクフラグ
        insert.intColumn("A_TIDENMSK_FLG").setValue(tidenmskFlg);
        // 警報マスクフラグ
        insert.intColumn("A_KEIHO_MSK_FLG").setValue(keihoMskFlg);
        // レコード更新者
        insert.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);
        // レコード更新日時
        insert.timestampColumn("A_REC_TIMESTAMP").setSysdate();

        SimpleSQLExecuter.insert(conn, "E_KEIHO_KANREN", insert, hint);
    }

    /**
     * <p>[概 要] 待ちタイマ中警報管理を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param genId 発生警報ID
     * @param yokusisbtCd 待ち種別CD
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void deleteTableWaitingTimerDuringAlarmManage(long genId, int yokusisbtCd) throws SQLException {

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createDelHintComment(PG_NAME));

        WhereClause where = new WhereClause();
        // 発生警報ID
        where.longColumn("A_GEN_ID").equal(genId);
        // 待ち種別CD
        where.intColumn("A_YOKUSISBT_CD").equal(yokusisbtCd);

        SimpleSQLExecuter.delete(conn, "E_MATI_TIMER", where, hint);
    }

    /**
     * <p>[概 要] ビル階層を検索します。</p>
     * <p>[詳 細] ビル階層の子ビルIDを取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilId ビルID
     * @return 子ビルID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private String[] selectTableBilHierarchy(String bilId) throws SQLException {

        String[] billKoId = null;

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        SelectClause select = new SelectClause();
        // 子ビルID
        select.column("A_BILL_KO_ID");

        WhereClause where = new WhereClause();
        // 親ビルID
        where.stringColumn("A_BILL_OYA_ID").equal(bilId);
        // 目的区分
        where.intColumn("A_MOKTKI_KBN").equal(MoktkiKbnCdConstants.POWER_FAIL);

        List list = (List)SimpleSQLExecuter.select(conn, "E_BILL_TREE", select, where, hint);

        if (!list.isEmpty()) {
            // 子ビルIDのリスト
            billKoId = new String[list.size()];

            for (int i = 0; i < list.size(); i++) {
                billKoId[i] = ((HashMap)list.get(i)).get("A_BILL_KO_ID").toString();
            }
        }

        return billKoId;
    }

    /**
     * <p>[概 要] 発生中警報を検索します。</p>
     * <p>[詳 細] 発生中警報の検索件数を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilId ビルID
     * @return 検索件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int selectTableCountUdgenAlarm(String bilId) throws SQLException {

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        WhereClause where = new WhereClause();
        // ビルID
        where.stringColumn("A_BILL_ID").equal(bilId);
        // 警報種別CD
        where.intColumn("A_KEIHOUSBT_CD").equal(KeihouSbtCdConstants.POWER_FAILURE);

        int count = SimpleSQLExecuter.selectCount(conn, "E_KEIHO", where, hint);

        return count;
    }

    /**
     * <p>[概 要] ビル状態管理を更新します。</p>
     * <p>[詳 細] ビル状態管理の停電待ち判定フラグ、停電マスク状態フラグを更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilId ビルID
     * @return 更新件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int updateTableBilStatManage(String bilId) throws SQLException {

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createDelHintComment(PG_NAME));

        UpdateClause update = new UpdateClause();
        // 停電待ち判定フラグ
        update.intColumn("A_TIDENMACHI_FLG").setValue(TidenmatiFlgConstants.FLG_WAITING);
        // 停電マスク状態フラグ
        update.intColumn("A_TIDENMSK_POS_FLG").setValue(TidenMskPosFlgConstants.FLAG_OFF);
        // レコード更新日時
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        // レコード更新者
        update.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);

        WhereClause where = new WhereClause();
        // ビルID
        where.stringColumn("A_BILL_ID").equal(bilId);

        int count = SimpleSQLExecuter.update(conn, "E_BLPOS", update, where, hint, true);

        return count;
    }

    // v3_1-43 追加開始
    /**
     * <p>[概 要] 装置の削除に紐づくＳＩＲＵ警報検索</p>
     * <p>[詳 細] 削除された装置に関連するＳＩＲＵにて
     *            発生中の警報のビルＩＤを取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2008/01/19 v3_1-43 追加</p>
     * @param sotiId  装置ＩＤ
     * @param dataSakbnCd データ反映区分CD
     * @return billIdList ビルＩＤ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private ArrayList addDelEquipSiruAlarm(String sotiId, int dataSakbnCd)
                    throws SQLException {
        ArrayList billIdList = null;

        UdgenAlarmGetBO alarmGetBO = new UdgenAlarmGetBO();
        alarmGetBO.setSotiId(sotiId);
        AbstractSelectDAO siruAlarmDAO = null;

        // 削除された装置 == "監視装置"の場合
        if (dataSakbnCd == DataSakbnCdConstants.DEL_MONITOREQUIP) {
            // 削除された監視装置に紐づく情報転送装置が紐づいているＳＩＲＵに
            // 警報が発生しているかを検索しビルＩＤを取得する。
            siruAlarmDAO = new SelectEquipDelSiruAlarmDAO(null);
        // 削除された装置 == "情報転送装置ユニット"の場合
        } else if (dataSakbnCd == DataSakbnCdConstants.DEL_INFOTRANSEQUIPUNIT) {
            // 削除された情報転送装置ユニットに紐づく情報転送装置が
            // 紐づいているＳＩＲＵに警報が発生しているかを検索しビルＩＤを取得する。
            siruAlarmDAO = new SelectUnitDelSiruAlarmDAO(null);
        }
        billIdList = (ArrayList)siruAlarmDAO.select(conn, alarmGetBO);
        return billIdList;
    }

    /**
     * <p>[概 要] ビルリストを初期ロード対象ビルに登録します。</p>
     * <p>[詳 細] ビルＩＤを初期ロード対象ビルとして登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2008/01/19 v3_1-43 追加</p>
     * @param billIdList ビルＩＤ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void addInitLoadTargetSiruAlarm(ArrayList billIdList)
                    throws SQLException {
        for (int i = 0; i < billIdList.size(); i++) {
            UdgenAlarmGetBO billListBo = (UdgenAlarmGetBO)billIdList.get(i);
            // 初期ロード対象ビル情報登録
            addInitLoadTargetBillInfo(billListBo.getBilId());
        }
    }
    // v3_1-43 追加終了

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
 * $Log: AlarmReevaluationBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
