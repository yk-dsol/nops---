package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmpublishing.changemonitoralarm;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GykFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
// v3_1-43 追加行
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.message.cs.common.AlarmDetailBO;
import jp.co.ntt_f.ops.message.cs.common.CommonAlarmDetailBO;
import jp.co.ntt_f.ops.message.cs.common.StatChgBO;
import jp.co.ntt_f.ops.message.eis.node.items.SinsetuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiCd;
import jp.co.ntt_f.ops.message.eis.node.items.UnitSu;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.AlarmStatChgBO;
import jp.co.ntt_f.ops.monitoring.common.message.ComAlarmNoticeBO;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
//v3_2-365 追加開始
import jp.co.ntt_f.ops.common.constants.MessageKindConstants;
import jp.co.ntt_f.ops.common.constants.TokuiFlgConstants;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.SelectBillTokuiInfoGetDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.SelectKeihoTokuiInfoGetDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.SelectNoticeInfoTokuiInfoGetDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.TokuiInfoUmuInputBO;
//v3_2-365 追加終了

/**
 * <p>[概 要] 監視SV警報変換機能クラスです。</p>
 * <p>[詳 細] 監視SVにて、警報を装置単位からビル単位に返還する為のクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/02/17 CWK2-0089 SI3 対応。
 *            2006/08/16 CWK2-0144PT2 対応。
 *            2008/01/21 v3_2-365 変更
 *            2008/02/14 v3_1-43 変更</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 笹本 雅也
 * @author 2006/2/20 伴 宏瑛 CWK2-0089 SI3 バグ修正
 * @author 2006/08/16 広瀬 直之 CWK2-0144PT2 対応
 * @author 2008/01/21 李 哲換 v3_2-365 変更
 * @author 2008/02/14 阿部 雄太 v3_1-43 変更
 * @see AbstractMonitoringBusinessComponent
 */
public final class ChangeMonitorAlarmBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ChangeMonitorAlarmBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視SV警報変換処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ChangeMonitorAlarmBC.class);

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD
        = DBUtil.createUpdHintComment("ChangeMonitorAlarmBC");

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL
        = DBUtil.createSelHintComment("ChangeMonitorAlarmBC");

    /**
     * 更新情報を設定したリストを受け渡すためのキーです。
     */
    public static final String CHANGE_ALARM_LIST_KEY = "CHANGE_ALARM_LIST_KEY";

    /**
     * 監視SV警報変換用マップです。
     */
    private Map billMap = new HashMap();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public ChangeMonitorAlarmBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 監視SV警報変換用マップに対してビルIDを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billid ビルID
     */
    public void addBillId(String billid) {
        billMap.put(billid, new LinkedList());
    }

    /**
     * <p>[概 要] 監視SV警報変換マップにビルIDの追加及び送信処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context  共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    public void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        // ビル単位用警報スタックリスト
        LinkedList billlist = new LinkedList();

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 検索情報格納リスト
        List result = new ArrayList();

        // 装置ID差異検出用変数
        String oldSotiId = new String();
        String newSotiId = new String();

        // 警報識別CD差異検出用変数
        int oldkeihocd = 0;
        int newkeihocd = 0;

        // 電文種別
        int msgsbt = 0;

        // 東西OPC識別CD
        int ewopccd = 0;

        //警報履歴En更新処理初期化
        UpdateClause updClause = new UpdateClause();
        HintClause hintClause = new HintClause();
        WhereClause where = new WhereClause();

// CWK2-0089 SI3 追加行
        try {

        // 電文種別＝警報  処理
        if (context.get(MonitoringMsgKeyConstants.STAT_CHG_MSG_KEY) == null
                        && context.get(MonitoringMsgKeyConstants.COM_ALARM_NOTICE_KEY) == null) {


            // 変換警報詳細検索に必要な値をセットします。
            AlarmDetailBO param = new AlarmDetailBO();
            //この部分は監視SVチームの使用EIS電文を使用します。
            AbstractEditAlarmInfoGroup groundInfo = null;
            //この部分は監視SVチームの使用EIS電文-警報BOを使用します。
            EditMsgAlarmInfoBO recvMsg = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
            msgsbt = 1;
            ewopccd = recvMsg.getOpcSbtCd();

            if (MHH.isDebug()) {
                MHH.debug("電文変換[警報]受信電文: " + recvMsg);
            }

            for (int i = 0; i < recvMsg.getEditAlarmInfoList().size(); i++) {
                groundInfo = recvMsg.getEditAlarmInfoList().get(i);

                // 判定後発生・復旧フラグがなしの場合は処理しません。
                if (groundInfo.getHanteiHeHuFlg() == NullValueConstants.INT_NULL) {
                    continue;
                }

                // リストに格納されていたオブジェクトから装置IDを取り出します。
                newSotiId = groundInfo.getAlarmInfoGroup().getSotiId().getValue();
                // リストに格納されていたオブジェクトから警報識別CDを取り出します。
                newkeihocd = groundInfo.getAlarmInfoGroup().getKeihoSibtCd().getValue();
                // 装置ID が変わった場合、又は警報識別が通信異常の場合、警報共通詳細データをセットしなおします。
                if ((oldSotiId != newSotiId) || (newkeihocd != oldkeihocd)
                        || (newkeihocd == KeihoSibtCdConstants.COMM_TROUBLE)) {
                    param.setKeihoSibtCd(groundInfo.getAlarmInfoGroup().getKeihoSibtCd().getValue());
                    param.setKeihoSistCd(groundInfo.getAlarmInfoGroup().getKeihoSistCd().getValue());
                    param.setSotiId(newSotiId);
                    param.setMbFlg(groundInfo.getAlarmInfoGroup().getMbFlg().getValue());
                    param.setKeihousbtCd(groundInfo.getAlarmInfoGroup().getKeihouSbtCd().getValue());

// CWK2-0089 SI3 削除行
//                  try {
                        SelectSotiDAO alarmDetail = new SelectSotiDAO();
                        result = (ArrayList)alarmDetail.select(conn, param);
// CWK2-0089 SI3 削除開始
//                  } catch (SQLException e) {
//                      throw new BusinessComponentException(e.getMessage(), e);
//                  }
// CWK2-0089 SI3 削除終了
                    oldSotiId = newSotiId;
                    oldkeihocd = newkeihocd;
                }

                // 警報変換処理
                AlarmDetailBO resultAlarm = (AlarmDetailBO)result.get(0);
                AlarmDetailBO koAlarmDetail = new AlarmDetailBO();

                // 発生警報ID、復旧警報IDの設定
                if (groundInfo.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING) {
                    // 発生フラグが立っていた場合警報IDを発生警報IDにセットします。
                    koAlarmDetail.setGenId(groundInfo.getKeihoId());
                } else if (groundInfo.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                    // 復旧フラグが立っていた場合、警報IDを復旧警報IDに、発生中IDを発生警報IDにセットします。
                    koAlarmDetail.setGenId(groundInfo.getHAKeihoId());
                    koAlarmDetail.setRecvId(groundInfo.getKeihoId());
                }

                // 警報発生・復旧日時の設定
                koAlarmDetail.setKhafuDt(groundInfo.getTourokuMdt());
                // 発生復旧フラグの設定
                koAlarmDetail.setHeHuFlg(groundInfo.getHanteiHeHuFlg());
                // M系、簡易RE識別フラグの設定
                koAlarmDetail.setMbFlg(groundInfo.getAlarmInfoGroup().getMbFlg().getValue());
                // 配信対象区分の設定
                koAlarmDetail.setMikakuFlg(groundInfo.getMikakuFlg());
                // 監視装置名称(個別)の設定
                koAlarmDetail.setSotNm1(resultAlarm.getSotNm1());
                // 監視装置名称(共有)の設定
                koAlarmDetail.setSotNm2(resultAlarm.getSotNm2());
                // 監視装置IDの設定
                koAlarmDetail.setSotiId(groundInfo.getAlarmInfoGroup().getSotiId().getValue());
                // 設備資産管理会社CD(装置)の設定
                koAlarmDetail.setSSisnkaiCd(groundInfo.getAlarmInfoGroup().getSisnkaiSoCd().getValue());
                // 設備資産管理会社名称(装置)の設定
                koAlarmDetail.setSSisnkaiNm(resultAlarm.getSSisnkaiNm());
                // 設備資産管理事業所CD(装置)の設定
                koAlarmDetail.setSisnjgshCd(groundInfo.getAlarmInfoGroup().getSisnjgshCd().getValue());
                // 設備資産管理事業所名称(装置)の設定
                koAlarmDetail.setSisnjgshNm(resultAlarm.getSisnjgshNm());
                // 機器品名ＣＤ
                koAlarmDetail.setKikiCd(resultAlarm.getKikiCd());
                // RE試験中フラグの設定
                koAlarmDetail.setResikenFlg(groundInfo.getReSikenFlg());
                // 設置フロアCDの設定
                koAlarmDetail.setFloorCd(groundInfo.getAlarmInfoGroup().getFloorCd().getValue());
                // 設置フロア名称の設定
                koAlarmDetail.setFloorNm(groundInfo.getAlarmInfoGroup().getFloorNm().getValue());
                // 設備I/F種別
                koAlarmDetail.setSotiIfCd(resultAlarm.getSotiIfCd());
                // 号機
                koAlarmDetail.setGoki(resultAlarm.getGoki());

                // ユニット数設定判定
                UnitSu unitSu = groundInfo.getAlarmInfoGroup().getUnitSu();
                if (!unitSu.isNull()) {
                    koAlarmDetail.setUnitSu(unitSu.getValue());
                }

                // 警報日時識別の設定
                koAlarmDetail.setKeihodtSbt(groundInfo.getAlarmInfoGroup().getKeihodtSbt().getValue());
                // 警報識別CDの設定
                koAlarmDetail.setKeihoSibtCd(groundInfo.getAlarmInfoGroup().getKeihoSibtCd().getValue());
                // 警報識別詳細CDの設定
                koAlarmDetail.setKeihoSistCd(groundInfo.getAlarmInfoGroup().getKeihoSistCd().getValue());
                // 警報種別CDの設定
                koAlarmDetail.setKeihousbtCd(groundInfo.getAlarmInfoGroup().getKeihouSbtCd().getValue());
                // 警報種別名称の設定
                koAlarmDetail.setKeihousbtNm(groundInfo.getAlarmInfoGroup().getKeihouSbtNm().getValue());
                // 共有フラグの設定
                koAlarmDetail.setKyoyuFlg(groundInfo.getKyoyuFlg());
                // 警報内容CDの設定
                koAlarmDetail.setKeihouCd(groundInfo.getAlarmInfoGroup().getKeihouCd().getValue());
                // 警報内容名称の設定
                koAlarmDetail.setKeihouNm(groundInfo.getEditKeihouNm());

                // 対応分類CDの設定
                TaioubunruiCd taioubunruiCd = groundInfo.getAlarmInfoGroup().getTaioubunruiCd();
                if (!taioubunruiCd.isNull()) {
                    koAlarmDetail.setTaioubunruiCd(taioubunruiCd.getValue());
                }

                // 対応分類名称の設定
                koAlarmDetail.setTaioubunruiNm(groundInfo.getAlarmInfoGroup().getTaioubunruiNm().getValue());
                // 対応中フラグの設定
                koAlarmDetail.setTaiocyuFlg(groundInfo.getTaiocyuFlg());
                // 装置試験中フラグの設定
                koAlarmDetail.setSikenFlg(groundInfo.getSikenFlg());

                // 新設中試験モードフラグの設定
                SinsetuFlg sinsetuFlg = groundInfo.getAlarmInfoGroup().getSinsetuFlg();
                if (!sinsetuFlg.isNull()) {
                    koAlarmDetail.setSinsetuFlg(sinsetuFlg.getValue());
                }

                // 警報マスク中フラグの設定
                koAlarmDetail.setKeihoMskcFlg(groundInfo.getKeihoMskcFlg());
                // 停電マスク中フラグの設定
                koAlarmDetail.setTidenmskcFlg(groundInfo.getTidenMskcFlg());
                // 放電マスク中フラグの設定
                koAlarmDetail.setHoudenFlg(groundInfo.getHoudenFlg());
                // 遠隔試験中フラグの設定
                koAlarmDetail.setEnsikenFlg(groundInfo.getEnSikenFlg());
                // 通信異常マスク中フラグの設定
                koAlarmDetail.setTushincFlg(groundInfo.getTushincFlg());
                // Ｂ系マスク中フラグの設定
                koAlarmDetail.setBkeiFlg(groundInfo.getBkeiFlg());
                // 業拡用組織フラグの設定
                koAlarmDetail.setGykFlg(resultAlarm.getGykFlg());
                // 地気端子種別CDの設定
                koAlarmDetail.setTikitansisbtCd(groundInfo.getAlarmInfoGroup().getTikitansiSbtCd().getValue());
                // 警報計測値グループIDの設定
                koAlarmDetail.setKeisokuGid(groundInfo.getKeisokuGid());
                // M系異常中フラグの設定
                koAlarmDetail.setMTroublecFlg(groundInfo.getMTroublecFlg());

                if (koAlarmDetail.getGykFlg() == GykFlgConstants.FLAG_ON) {
                    // 処理警報の「業拡用組織フラグ」が立っている時、警報IDを用いて警報履歴Enの対応データで配信対象区分を更新します。
                    updClause.clear();
                    where.clear();
                    hintClause.setComment(HINT_UPD);

                    updClause.intColumn("A_MIKAKU_FLG").setValue(MikakuFlgConstants.CONFIRMED);
                    where.longColumn("A_KEIHO_ID").equal(groundInfo.getKeihoId());

// CWK2-0089 SI3 削除行
//                  try {
                        //UPDATE
                        SimpleSQLExecuter.update(conn, "E_KEIHOR", updClause, where, hintClause, true);
// CWK2-0089 SI3 削除開始
//                  } catch (SQLException e) {
//                      throw new BusinessComponentException(e.getMessage(), e);
//                  }
// CWK2-0089 SI3 削除終了
                }

                // v3_2-365 追加開始

                //特異情報検索の入力情報ビジネスオブジェクトを作成する
                TokuiInfoUmuInputBO tokuiInfoUmuInputBO = new TokuiInfoUmuInputBO();
                //装置ＩＤ
                tokuiInfoUmuInputBO.setSotiId(koAlarmDetail.getSotiId());
                //警報識別ＣＤ
                tokuiInfoUmuInputBO.setKeihoSibtCd(koAlarmDetail.getKeihoSibtCd());
                //警報識別詳細ＣＤ
                tokuiInfoUmuInputBO.setKeihoSistCd(koAlarmDetail.getKeihoSistCd());
                //警報種別ＣＤ
                tokuiInfoUmuInputBO.setKeihousbtCd(koAlarmDetail.getKeihousbtCd());
                //警報内容ＣＤ
                tokuiInfoUmuInputBO.setKeihouCd(koAlarmDetail.getKeihouCd());

                //特異情報（装置）有無フラグを設定する
                //特異情報（装置）有無取得する
                SelectNoticeInfoTokuiInfoGetDAO sotiDAO = new SelectNoticeInfoTokuiInfoGetDAO(null);

                ArrayList sotiResult = (ArrayList)sotiDAO.select(conn, tokuiInfoUmuInputBO);

                // 特異情報（装置）の検索結果が1以上の場合、１を設定し、それ以外は０を設定する。
                if (((Integer)sotiResult.get(0)).intValue() > 0) {
                    //特異情報有り
                    koAlarmDetail.setSotiTokuInfoFlg(TokuiFlgConstants.FLG_ON);
                } else {
                    //特異情報無し
                    koAlarmDetail.setSotiTokuInfoFlg(TokuiFlgConstants.FLG_OFF);
                }

                //特異情報（警報）有無フラグを設定する
                //特異情報（警報）有無取得する
                SelectKeihoTokuiInfoGetDAO keihoDAO = new SelectKeihoTokuiInfoGetDAO(null);

                ArrayList keihoResult = (ArrayList)keihoDAO.select(conn, tokuiInfoUmuInputBO);

                // 特異情報（警報）の検索結果が1以上の場合、１を設定し、それ以外は０を設定する。
                if (((Integer)keihoResult.get(0)).intValue() > 0) {
                    //特異情報有り
                    koAlarmDetail.setKeihoTokuInfoFlg(TokuiFlgConstants.FLG_ON);
                } else {
                    //特異情報無し
                    koAlarmDetail.setKeihoTokuInfoFlg(TokuiFlgConstants.FLG_OFF);
                }
                // v3_2-365 追加終了
                // 処理済警報（装置単位）をビルマップに格納していきます。
                if (billMap.containsKey(groundInfo.getAlarmInfoGroup().getBillId().getValue())) {
                    // 警報を格納します。
                    billlist = (LinkedList)billMap.get(groundInfo.getAlarmInfoGroup().getBillId().getValue());
                    billlist.addLast(koAlarmDetail); // 配信警報を追加します。
                } else {
                    // ビルIDマップ項目を新規追加
                    addBillId(groundInfo.getAlarmInfoGroup().getBillId().getValue());
                    // 警報を格納します。
                    billlist = (LinkedList)billMap.get(groundInfo.getAlarmInfoGroup().getBillId().getValue());
                    billlist.addLast(koAlarmDetail); // 配信警報を追加します。
                }

            }
        // 電文種別＝状態変化  処理
        } else if (context.get(MonitoringMsgKeyConstants.STAT_CHG_MSG_KEY) != null) {
            //この部分は監視SVチームの使用EIS電文-状態・マスクBOを使用します。
            AlarmStatChgBO recvMsg = (AlarmStatChgBO)context.get(MonitoringMsgKeyConstants.STAT_CHG_MSG_KEY);
            msgsbt = recvMsg.getMessageKind();
            ewopccd = recvMsg.getOpcSbtCd();
            // 変換警報詳細検索に必要な値をセットします。
            StatChgBO param = new StatChgBO();

            if (MHH.isDebug()) {
                MHH.debug("電文変換[状態]受信電文: " + recvMsg);
            }

            for (int i = 0; i < recvMsg.getAlarmStatChgList().size(); i++) {
                // リストに格納されていたオブジェクトから装置IDを取り出します。
                newSotiId = recvMsg.getAlarmStatChgList().get(i).getSotiId();
                // リストに格納されていたオブジェクトから警報識別CDを取り出します。
                newkeihocd = recvMsg.getAlarmStatChgList().get(i).getKeihoSibtCd();
                // v3_1-43 削除開始
//                if ((oldSotiId != newSotiId) || (newkeihocd != oldkeihocd)
//                        || (newkeihocd == KeihoSibtCdConstants.COMM_TROUBLE)) {
//                    param.setSotiId(newSotiId);
//                    param.setKeihoSistCd(recvMsg.getAlarmStatChgList().get(i).getKeihoSistCd());
//                    param.setKeihoSibtCd(recvMsg.getAlarmStatChgList().get(i).getKeihoSibtCd());
// CWK2-0089 SI3 削除行
//                  try {
//                    SelectStateDetailDAO alarmDetail = new SelectStateDetailDAO();
//                    result = (ArrayList)alarmDetail.select(conn, param);
// CWK2-0089 SI3 削除開始
//                  } catch (SQLException e) {
//                      throw new BusinessComponentException(e.getMessage(), e);
//                  }
// CWK2-0089 SI3 削除終了
//                    oldSotiId = newSotiId;
//                }
                // v3_1-43 削除終了
                // v3_1-43 追加開始
                if (recvMsg.getAlarmStatChgList().get(i).getMbFlg() == MbFlgConstants.M) {
                    if (!(oldSotiId.equals(newSotiId)) || (newkeihocd != oldkeihocd)
                            || (newkeihocd == KeihoSibtCdConstants.COMM_TROUBLE)) {
                        param.setSotiId(newSotiId);
                        param.setKeihoSistCd(recvMsg.getAlarmStatChgList().get(i).getKeihoSistCd());
                        param.setKeihoSibtCd(recvMsg.getAlarmStatChgList().get(i).getKeihoSibtCd());
                        SelectStateDetailDAO alarmDetail = new SelectStateDetailDAO();
                        result = (ArrayList)alarmDetail.select(conn, param);
                        oldSotiId = newSotiId;
                        }
                } else {
                    if (!(oldSotiId.equals(newSotiId)) || (newkeihocd != oldkeihocd)) {
                        param.setSotiId(newSotiId);
                        BkupSelectStateDetailDAO alarmDetail = new BkupSelectStateDetailDAO();
                        result = (ArrayList)alarmDetail.select(conn, param);
                        oldSotiId = newSotiId;
                    }
                }
                // v3_1-43 追加終了
                // 警報変換処理
                StatChgBO resultStatChg = (StatChgBO)result.get(0);
                StatChgBO koStatChg = new StatChgBO();

                // 発生警報IDの設定
                koStatChg.setGenId(recvMsg.getAlarmStatChgList().get(i).getGenId());
                // 復旧警報IDの設定
                koStatChg.setRecvId(recvMsg.getAlarmStatChgList().get(i).getRecvId());
                // 発生復旧フラグの設定
                koStatChg.setHeHuFlg(recvMsg.getAlarmStatChgList().get(i).getHeHuFlg());
                // 監視装置IDの設定
                koStatChg.setSotiId(recvMsg.getAlarmStatChgList().get(i).getSotiId());
                // 設備資産管理会社CD(装置)の設定
                koStatChg.setSSisnkaiCd(recvMsg.getAlarmStatChgList().get(i).getSSisnkaiCd());
                // RE試験中フラグの設定
                koStatChg.setResikenFlg(recvMsg.getAlarmStatChgList().get(i).getResikenFlg());
                // 装置試験中フラグの設定
                koStatChg.setSikenFlg(recvMsg.getAlarmStatChgList().get(i).getSikenFlg());
                // 新設中試験モードフラグの設定
                koStatChg.setSinsetuFlg(recvMsg.getAlarmStatChgList().get(i).getSinsetuFlg());
                // 警報マスク中フラグの設定
                koStatChg.setKeihoMskcFlg(recvMsg.getAlarmStatChgList().get(i).getKeihoMskcFlg());
                // 警報マスク設定フラグの設定
                koStatChg.setKeihoMskSetupFlg(recvMsg.getAlarmStatChgList().get(i).getKeihoMskSetupFlg());
                // 停電マスク中フラグの設定
                koStatChg.setTidenmskcFlg(recvMsg.getAlarmStatChgList().get(i).getTidenmskcFlg());
                // 放電マスク中フラグの設定
                koStatChg.setHoudenFlg(recvMsg.getAlarmStatChgList().get(i).getHoudenFlg());
                // 遠隔試験中フラグの設定
                koStatChg.setEnsikenFlg(recvMsg.getAlarmStatChgList().get(i).getEnsikenFlg());
                // M系異常中フラグの設定
                koStatChg.setMTroublecFlg(recvMsg.getAlarmStatChgList().get(i).getMTroublecFlg());
                // 通信異常マスク中フラグの設定
                koStatChg.setTushincFlg(recvMsg.getAlarmStatChgList().get(i).getTushincFlg());
                // 業務用組織フラグの設定
                koStatChg.setGykFlg(resultStatChg.getGykFlg());
                // 診断グループフラグの設定
                koStatChg.setShindanG(recvMsg.getAlarmStatChgList().get(i).getShindanG());
                // 抑止解除種別CDの設定
                koStatChg.setYokukaiSbtCd(recvMsg.getAlarmStatChgList().get(i).getYokukaiSbtCd());
                // 確認決定日時の設定
                koStatChg.setYokukaiMDt(recvMsg.getAlarmStatChgList().get(i).getYokukaiMdt());
                // 警報識別CDの設定
                koStatChg.setKeihoSibtCd(recvMsg.getAlarmStatChgList().get(i).getKeihoSibtCd());
                // 警報識別詳細CDの設定
                koStatChg.setKeihoSistCd(recvMsg.getAlarmStatChgList().get(i).getKeihoSistCd());
                // 警報種別CDの設定
                koStatChg.setKeihousbtCd(recvMsg.getAlarmStatChgList().get(i).getKeihousbtCd());
                // 警報内容CDの設定
                koStatChg.setKeihouCd(recvMsg.getAlarmStatChgList().get(i).getKeihouCd());
                // 地気端子種別CDの設定
                koStatChg.setTikitansisbtCd(recvMsg.getAlarmStatChgList().get(i).getTikitansisbtCd());
                // CWK2-0144PT2 追加開始
                // 診断情報採取状態フラグの設定
                koStatChg.setShindanStateFlg(recvMsg.getAlarmStatChgList().get(i).getShindanStateFlg());
                // CWK2-0144PT2 追加終了

                // 処理済警報（装置単位）をビルマップに格納していきます。
                if (billMap.containsKey(recvMsg.getAlarmStatChgList().get(i).getBillId())) {
                    // 警報を格納します。
                    billlist = (LinkedList)billMap.get(recvMsg.getAlarmStatChgList().get(i).getBillId());
                    // 配信警報を追加します。
                    billlist.addLast(koStatChg);
                } else {
                    // ビルIDマップ項目を新規追加
                    addBillId(recvMsg.getAlarmStatChgList().get(i).getBillId());
                    // 警報を格納します。
                    billlist = (LinkedList)billMap.get(recvMsg.getAlarmStatChgList().get(i).getBillId());
                    // 配信警報を追加します。
                    billlist.addLast(koStatChg);
                }
            }
        // 電文種別＝共有警報  処理
        } else if (context.get(MonitoringMsgKeyConstants.COM_ALARM_NOTICE_KEY) != null) {
            //この部分は監視SVチームの使用EIS電文-状態・マスクBOを使用します。
            ComAlarmNoticeBO recvMsg = (ComAlarmNoticeBO)context.get(MonitoringMsgKeyConstants.COM_ALARM_NOTICE_KEY);
            msgsbt = recvMsg.getMessageKind();
            ewopccd = recvMsg.getOpcSbtCd();

            if (MHH.isDebug()) {
                MHH.debug("電文変換[共有警報]受信電文: " + recvMsg);
            }

            for (int i = 0; i < recvMsg.getComAlarmNoticeList().size(); i++) {
                // リストに格納されていたオブジェクトから装置IDを取り出します。
                newSotiId = recvMsg.getComAlarmNoticeList().get(i).getSotiId();
                // リストに格納されていたオブジェクトから警報識別CDを取り出します。
                newkeihocd = recvMsg.getComAlarmNoticeList().get(i).getKeihoSibtCd();

                // 警報変換処理
                CommonAlarmDetailBO koStatChg = new CommonAlarmDetailBO();

                // 発生中警報ID
                koStatChg.setKeihoId(recvMsg.getComAlarmNoticeList().get(i).getGenId());
                // 発生・復旧フラグ
                koStatChg.setHeHuFlg(recvMsg.getComAlarmNoticeList().get(i).getHeHuFlg());
                // 監視装置ＩＤ
                koStatChg.setSotiId(recvMsg.getComAlarmNoticeList().get(i).getSotiId());
                // 監視設備資産管理会社ＣＤ
                koStatChg.setSSisnkaiCd(recvMsg.getComAlarmNoticeList().get(i).getSSisnkaiCd());
                // 警報種別ＣＤ
                koStatChg.setKeihousbtCd(recvMsg.getComAlarmNoticeList().get(i).getKeihousbtCd());
                // 地気端子種別ＣＤ
                koStatChg.setTikitansisbtCd(recvMsg.getComAlarmNoticeList().get(i).getTikitansisbtCd());
                // Ｍ系・簡易ＲＥ種別フラグ
                koStatChg.setMbFlg(recvMsg.getComAlarmNoticeList().get(i).getMbFlg());
                // 停電マスクフラグ
                koStatChg.setTidenmskFlg(recvMsg.getComAlarmNoticeList().get(i).getTidenmskFlg());
                // 警報マスクフラグ
                koStatChg.setKeihoMskFlg(recvMsg.getComAlarmNoticeList().get(i).getKeihoMskFlg());
                // 警報識別ＣＤ
                koStatChg.setKeihoSibtCd(recvMsg.getComAlarmNoticeList().get(i).getKeihoSibtCd());
                // 警報識別詳細ＣＤ
                koStatChg.setKeihoSistCd(recvMsg.getComAlarmNoticeList().get(i).getKeihoSistCd());

                // 業拡フラグ
                int gykFlg = getGykFlg(conn, recvMsg.getComAlarmNoticeList().get(i).getSSisnkaiCd());
                if (!(gykFlg == NullValueConstants.INT_NULL)) {
                    koStatChg.setGykFlg(gykFlg);
                }

                // 新設中試験モードフラグ
                int sinsetuFlg = getSinsetuFlg(conn, newSotiId);
                if (!(sinsetuFlg == NullValueConstants.INT_NULL)) {
                    koStatChg.setSinsetuFlg(sinsetuFlg);

                } else {
                    koStatChg.setSinsetuFlg(SinsetuFlgConstants.FLAG_OFF);
                }

                // 処理済警報（装置単位）をビルマップに格納していきます。
                if (billMap.containsKey(recvMsg.getComAlarmNoticeList().get(i).getBillId())) {
                    // 警報を格納します。
                    billlist = (LinkedList)billMap.get(recvMsg.getComAlarmNoticeList().get(i).getBillId());
                    // 配信警報を追加します。
                    billlist.addLast(koStatChg);
                } else {
                    // ビルIDマップ項目を新規追加
                    addBillId(recvMsg.getComAlarmNoticeList().get(i).getBillId());
                    // 警報を格納します。
                    billlist = (LinkedList)billMap.get(recvMsg.getComAlarmNoticeList().get(i).getBillId());
                    // 配信警報を追加します。
                    billlist.addLast(koStatChg);
                }
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("あり得ません。");
            }
        }


        // 監視SVに渡す警報リスト
        List sendtoMonitorServ = new ArrayList();

        // ビルマップよりIteratorを取得
        Iterator iterBill = billMap.keySet().iterator();

        while (iterBill.hasNext()) {
            // 電文共通項目検索初期処理
            AlarmBO comparam = new AlarmBO();
            List comresult = new ArrayList();

            // 警報電文共通項目検索に必要な値をセットします。
            String billId = (String)iterBill.next();
            comparam.setBillRk(MultipurpCodeManager.BILL_RANK);
            comparam.setBillId(billId);

            // 共通電文項目情報を検索
// CWK2-0089 SI3 削除行
//          try {
                SelectBillDetailDAO comDetail = new SelectBillDetailDAO();
                comresult = (ArrayList)comDetail.select(conn, comparam);
// CWK2-0089 SI3 削除開始
//          } catch (SQLException e) {
//              throw new BusinessComponentException(e.getMessage(), e);
//          }
// CWK2-0089 SI3 削除終了
            AlarmBO comAlarm = (AlarmBO)comresult.get(0);

            billlist = (LinkedList)billMap.get(billId);
            ArrayList alarmDetaillist = new ArrayList();

            for (int j = 0; j < billlist.size(); j++) {
                // 警報リストよりdetail部だけ取得していきます。
                if (context.get(MonitoringMsgKeyConstants.STAT_CHG_MSG_KEY) == null
                                && context.get(MonitoringMsgKeyConstants.COM_ALARM_NOTICE_KEY) == null) {

                    AlarmDetailBO alarmDetail = (AlarmDetailBO)billlist.get(j);
                    alarmDetaillist.add(alarmDetail);

                } else if (context.get(MonitoringMsgKeyConstants.STAT_CHG_MSG_KEY) != null) {

                    StatChgBO alarmDetail = (StatChgBO)billlist.get(j);
                    alarmDetaillist.add(alarmDetail);

                } else if (context.get(MonitoringMsgKeyConstants.COM_ALARM_NOTICE_KEY) != null) {

                    CommonAlarmDetailBO alarmDetail = (CommonAlarmDetailBO)billlist.get(j);
                    alarmDetaillist.add(alarmDetail);

                }
            }
            comAlarm.setOpcSbtCd(ewopccd);
            comAlarm.setMessageKind(msgsbt);
            comAlarm.setDetailList(alarmDetaillist);
            // v3_2-365 追加開始
            // 電文のタイプが「非同期警報電文」の場合のみ、特異情報（ビル）フラグを設定する
            if (comAlarm.getMessageKind() == MessageKindConstants.ALARM) {
                //特異情報検索の入力情報ビジネスオブジェクトを作成する
                TokuiInfoUmuInputBO tokuiInfoUmuInputBO = new TokuiInfoUmuInputBO();
                //県域支店ＣＤ
                tokuiInfoUmuInputBO.setEigyoCd(comAlarm.getEigyoCd());
                //サービスセンタＣＤ
                tokuiInfoUmuInputBO.setScCd(comAlarm.getScCd());
                //ビルＩＤ
                tokuiInfoUmuInputBO.setBillId(comAlarm.getBillId());

                //特異情報（ビル）有無フラグを設定する
                //特異情報（ビル）有無取得する
                SelectBillTokuiInfoGetDAO billDAO = new SelectBillTokuiInfoGetDAO(null);

                ArrayList billResult = (ArrayList)billDAO.select(conn, tokuiInfoUmuInputBO);

                // 特異情報（ビル）の検索結果が1以上の場合、１を設定し、それ以外は０を設定する。
                if (((Integer)billResult.get(0)).intValue() > 0) {
                    //特異情報有り
                    comAlarm.setBilTokuInfoFlg(TokuiFlgConstants.FLG_ON);
                } else {
                    //特異情報無し
                    comAlarm.setBilTokuInfoFlg(TokuiFlgConstants.FLG_OFF);
                }

            }
            // v3_2-365 追加終了
            sendtoMonitorServ.add(comAlarm);

            if (MHH.isDebug()) {
                MHH.debug("電文変換後電文: " + comAlarm);
            }
        }
        context.put(CHANGE_ALARM_LIST_KEY, sendtoMonitorServ);

// CWK2-0089 SI3 追加開始
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
// CWK2-0089 SI3 追加終了

     }

    /**
     * <p>[概 要] 業拡フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param sisnkaiCd 資産管理会社CD
     * @return 業拡フラグ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private int getGykFlg(DBConnection conn, int sisnkaiCd)
            throws BusinessComponentException {

        HintClause hintClause = new HintClause();
        hintClause.setComment(HINT_SEL);

        SelectClause selClause = new SelectClause();
        selClause.column("A_GYK_FLG");

        WhereClause where = new WhereClause();
        where.intColumn("A_SISNKAI_CD").equal(sisnkaiCd);
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);

        try {
            Iterator it = SimpleSQLExecuter.select(
                    conn, "E_SISNKAI", selClause, where, hintClause).iterator();

            if (it.hasNext()) {
                Map map = (HashMap)it.next();
                return ((BigDecimal)map.get("A_GYK_FLG")).intValue();

            } else {
                return NullValueConstants.INT_NULL;
            }

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
    }

    /**
     * <p>[概 要] 新設中試験モードフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param sotiId 監視装置ID
     * @return 新設中試験モードフラグ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private int getSinsetuFlg(DBConnection conn, String sotiId)
            throws BusinessComponentException {

        HintClause hintClause = new HintClause();
        hintClause.setComment(HINT_SEL);

        SelectClause selClause = new SelectClause();
        selClause.column("A_SINSETU_FLG");

        WhereClause where = new WhereClause();
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);

        try {
            Iterator it = SimpleSQLExecuter.select(
                    conn, "E_SOTI", selClause, where, hintClause).iterator();

            if (it.hasNext()) {
                Map map = (HashMap)it.next();
                return ((BigDecimal)map.get("A_SINSETU_FLG")).intValue();

            } else {
                return NullValueConstants.INT_NULL;
            }

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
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
 * $Log: ChangeMonitorAlarmBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */