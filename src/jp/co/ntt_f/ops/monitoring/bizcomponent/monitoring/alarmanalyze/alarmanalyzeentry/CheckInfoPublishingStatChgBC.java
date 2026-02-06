package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzeentry;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.MessageKindConstants;
import jp.co.ntt_f.ops.common.constants.ShindanStateFlgConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.message.eis.node.DiAlarmNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.group.DiAlarmNoticeGroup;
import jp.co.ntt_f.ops.message.eis.node.group.DiAlarmNoticeGroupList;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.publishcomm.MsgSendReqPublishingBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmpublishing.changemonitoralarm.ChangeMonitorAlarmBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.SendMessageKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.AlarmStatChgBO;
import jp.co.ntt_f.ops.monitoring.common.message.group.AlarmStatChgGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.AlarmStatChgList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

//v2_2-22追加開始
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzeentry.CheckInfoEquipSrchBO;
//v2_2-22追加終了

/**
 * <p>[概 要] 診断情報要求通知処理(診断情報(配信)電文作成)クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/08/25 CWK2-0144PT2 対応。</p>
 * <p>[履 歴] 2006/12/18 v2_2-22 変更
 *            2007/06/14 故障管理ID:0000370 対応</p>
 * <p>Copyright(c) 2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之 初版
 * @author 2006/12/18 田中 壮一 v2_2-22 変更
 * @author 2007/06/14 方 頴慧 故障管理ID:0000370 対応
 */
public final class CheckInfoPublishingStatChgBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoPublishingStatChgBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "診断情報要求通知処理(診断情報(配信)電文作成)";

    /**
     * 汎用コードマスタ：警報括り付け時間(分)のコード値です。
     */
    private static final String CODE_VALUE_ALARM_TIME = "0";

    /**
     * デフォルトの警報括り付け時間(分)です。
     */
    private static final int DEFAULT_ALARM_TIME = 10;

    /**
     * 60秒を示します。
     */
    private static final long SECOND = 60L;

    /**
     * ミリ秒を示します。
     */
    private static final long MILISECOND = 1000L;

    /**
     * 診断情報要求通知処理 処理間連携キーです。
     */
    public static final String FUNCTION_RELATED_KEY = "CHECKINFOPUBLISHINGSTATCHGBC.FUNCTION_RELATED_KEY";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(CheckInfoPublishingStatChgBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public CheckInfoPublishingStatChgBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 共有オブジェクト格納オブジェクトより処理間連携キーをクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public static void clearFunctionRelatedKey(BusinessComponentContext context) {
        context.put(FUNCTION_RELATED_KEY, null);
    }

    /**
     * <p>[概 要] 共有オブジェクト格納オブジェクトに処理間連携キーで電文が格納されているかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @return 共有オブジェクト格納オブジェクトに存在すれば true、存在しなければ false
     */
    public static boolean existFunctionRelatedKey(BusinessComponentContext context) {
        if (context.get(FUNCTION_RELATED_KEY) == null) {
            return false;
        }
        return true;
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

        if (existFunctionRelatedKey(context)) {

            // 診断情報要求通知処理で作成した電文を取得
            DiAlarmNoticeBO diAlarmNoticeBO = (DiAlarmNoticeBO) context.get(FUNCTION_RELATED_KEY);
            DiAlarmNoticeGroupList diAlarmNoticeGroupList = diAlarmNoticeBO.getGroupList();

            if (diAlarmNoticeGroupList != null) {

                if (diAlarmNoticeGroupList.size() > 0) {

                    storeAlarmBO(diAlarmNoticeBO);

                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }

    /**
     * <p>[概 要] 警報状態変化電文を作成します。</p>
     * <p>[詳 細] 採取中(診断情報採取状態フラグ)である旨の電文を作成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBo ＤＩ発生警報通知電文
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void storeAlarmBO(DiAlarmNoticeBO paramBo)
        throws BusinessComponentException, EscapeBusinessComponentException {

        BusinessComponentContext context = getBusinessComponentContext();

        try {
            ArrayList sotiList = new ArrayList();

            DiAlarmNoticeGroupList grpList = paramBo.getGroupList();
            for (int i = 0; i < grpList.size(); i++) {
                DiAlarmNoticeGroup grpBo =  (DiAlarmNoticeGroup) grpList.get(i);

                String sotiId = grpBo.getSotiId().getValue();
                int keihouSbtCd = grpBo.getKeihouSbtCd().getValue();
                Timestamp clockInfo = grpBo.getClockInfo().toDBValue();
                byte heHuFlg = grpBo.getHeHuFlg().getValue();

                boolean exist = false;
                // 警報種別CD=DI かつ 発生・復旧フラグ=発生
                if (keihouSbtCd == KeihouSbtCdConstants.DI) {
                    if (heHuFlg == HeHuFlgConstants.GENERATING) {

                        for (int j = 0; j < grpList.size(); j++) {
                            DiAlarmNoticeGroup tmpBo =  (DiAlarmNoticeGroup) grpList.get(j);

                            if (tmpBo.getSotiId().getValue().equals(sotiId)) {
                                if (tmpBo.getKeihouSbtCd().getValue() == KeihouSbtCdConstants.DT) {
                                    if (tmpBo.getHeHuFlg().getValue() == HeHuFlgConstants.RESTORATION) {
                                        // 電文内に同一監視装置ID、警報種別CD=DT、発生・復旧フラグ=復旧 が存在
                                        exist = true;
                                        continue;
                                    }
                                }
                            }
                        }

                        if (!exist) {
                            sotiList.add(new Object[]{sotiId, clockInfo});
                        }

                    }
                }
            }

            if (sotiList.size() == 0) {
                if (MHH.isDebug()) {
                    if (sotiList.size() == 0) {
                        MHH.debug("診断情報（配信）状態変化電文 : なし");
                    }
                }
                return;
            }

            //v2_2-22追加開始
            if (MHH.isDebug()) {
                MHH.debug("★★★------ v2_2-22 START ------------★★★");
            }

            // カラム位置
            final int colSoti = 0;
            final int colClockinfo = 1;

            //sotiListを元に親装置IDリストを生成する
            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 親装置ＩＤリスト
            ArrayList oyasotiList = new ArrayList();

            // 親に紐づく子装置ＩＤリスト
            ArrayList kosotiList = new ArrayList();

            // 親装置ＩＤ取得用ＤＡＯオブジェクト
            CheckInfoParentEquipGetDAO checkInfoParentEquipGetDAO = new CheckInfoParentEquipGetDAO();

            // 子装置ＩＤ取得用ＤＡＯオブジェクト
            CheckInfoChildEquipGetDAO checkInfoChildEquipGetDAO = new CheckInfoChildEquipGetDAO();

            // 電文の装置IDリスト分繰り返す。親装置IDリストを作成する
            for (int i = 0; i < sotiList.size(); i++) {

                // 検索条件格納用ＢＯ生成
                CheckInfoEquipSrchBO sotiIdBO = new CheckInfoEquipSrchBO();

                // リストから要素を取り出す
                Object[] row = (Object[]) sotiList.get(i);
                String sotiId = (String) row[colSoti];
                Timestamp clockInfo = (Timestamp) row[colClockinfo];

                //装置IDを検索条件ＢＯにセットする
                sotiIdBO.setSotiId(sotiId);

                //装置階層Enより子装置ＩＤが一致するデータを検索する(=親装置ID取得)
                List dbIdLst = (List)checkInfoParentEquipGetDAO.select(conn, sotiIdBO);

                if (MHH.isDebug()) {
                    MHH.debug("checkInfoParentEquipGetDAO結果=" + dbIdLst.toString());
                }

                //データ空か？
                if (dbIdLst.isEmpty()) {

                    // 検索条件の装置IDが親装置ID
                    // 重複する親装置IDは来ない

                    // 親装置リストへセットする
                    oyasotiList.add(new Object[]{sotiId, clockInfo});
                    
                } else {
                    
                    // DBから取得した装置IDが親ID
                    // dbIdLstから要素を取り出す
                    Object row2 = dbIdLst.get(0);
                    String sotiId2 = (String) row2;

                    // 親装置リストへセットする
                    oyasotiList.add(new Object[]{sotiId2, clockInfo});
                    
                }
            
            }
            
            
            // 親装置IDリスト分繰り返す。子装置IDリストを作成する
            for (int i = 0; i < oyasotiList.size(); i++) {
            
                // 検索条件格納用ＢＯ生成
                CheckInfoEquipSrchBO sotiIdBO = new CheckInfoEquipSrchBO();

                Object[] row = (Object[]) oyasotiList.get(i);
                String sotiId = (String) row[colSoti];
                Timestamp clockInfo = (Timestamp) row[colClockinfo];


                //装置IDを検索条件ＢＯにセットする
                sotiIdBO.setSotiId(sotiId);

                //親装置ＩＤの一致するデータを検索する(=子装置IDを一括取得)
                List dbIdLst = (List)checkInfoChildEquipGetDAO.select(conn, sotiIdBO);

                if (MHH.isDebug()) {
                    MHH.debug("checkInfoChildEquipGetDAO結果=" + dbIdLst.toString());
                }

                //データ空か？
                if (dbIdLst.isEmpty()) {
                    // 子装置なしの場合
                    // 何もしない
                    if (MHH.isDebug()) {
                        MHH.debug("子装置IDなし");
                    }

                } else {

                    // DBから取得した装置IDが子ID
                    // DBから取得したリスト分を繰り返しセットする
                    for (int j = 0; j < dbIdLst.size(); j++) {
                        // dbIdLstから要素を取り出す
                        Object row2 = dbIdLst.get(j);
                        String sotiId2 = (String) row2;

                        // 子装置IDリストへ追加する
                        kosotiList.add(new Object[]{sotiId2, clockInfo});
                    }

                }

            }

            // sotiListを設定し直す。
            // sotiListをクリア
            sotiList.clear();

            // すべての親装置IDをセットする。
            for (int i = 0; i < oyasotiList.size(); i++) {
                // リストから要素を取り出す
                Object[] row2 = (Object[]) oyasotiList.get(i);
                String sotiId2 = (String) row2[colSoti];
                Timestamp clockInfo2 = (Timestamp) row2[colClockinfo];

                if (MHH.isDebug()) {
                    MHH.debug("親装置ID[" + i + "]=[" + sotiId2 + "]");
                }
                // 装置IDリストへ追加する
                sotiList.add(new Object[]{sotiId2, clockInfo2});
            }

            // すべての子装置IDをセットする。
            for (int i = 0; i < kosotiList.size(); i++) {
                // リストから要素を取り出す
                Object[] row2 = (Object[]) kosotiList.get(i);
                String sotiId2 = (String) row2[colSoti];
                Timestamp clockInfo2 = (Timestamp) row2[colClockinfo];

                if (MHH.isDebug()) {
                    MHH.debug("子装置ID[" + i + "]=[" + sotiId2 + "]");
                }
                // 装置IDリストへ追加する
                sotiList.add(new Object[]{sotiId2, clockInfo2});
            }

            if (MHH.isDebug()) {
                MHH.debug("★★★------ v2_2-22 END ------------★★★");            
            }
            //v2_2-22追加終了

            // クリア
            clearStatChgMsgKey();

            // 警報状態変化電文の作成・格納
            createAlarmStatChgBO(paramBo, sotiList);

            if (!existStatChgMsgKey()) {
                return;
            }

            // 電文変換機能
            IBusinessComponent bc = new ChangeMonitorAlarmBC(context);
            bc.action();

            // クリア(電文変換機能呼出後)
            clearStatChgMsgKey();

            // 警報電文再格納/電文送信依頼(蓄積)
            moveAlarmBO();

            // クリア(電文送信依頼後)
            clearChangeAlarmListKey();

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 警報状態変化電文を作成・格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBo ＤＩ発生警報通知電文
     * @param paramList パラメータ用 ArrayList オブジェクト
     * @throws SQLException データベースエラーが発生した場合
     */
    private void createAlarmStatChgBO(DiAlarmNoticeBO paramBo, ArrayList paramList) throws SQLException {

        final int colSoti = 0;
        final int colClockinfo = 1;

        BusinessComponentContext context = getBusinessComponentContext();
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 警報状態変化電文を作成
        AlarmStatChgBO bo = new AlarmStatChgBO();
        AlarmStatChgList grpList = bo.getAlarmStatChgList();

        bo.setOpcSbtCd(paramBo.getOpcSbtCd().getValue());
        bo.setMessageKind(MessageKindConstants.STATUS_CHG);

        for (int i = 0; i < paramList.size(); i++) {

            Object[] row = (Object[]) paramList.get(i);
            String sotiId = (String) row[colSoti];
            Timestamp clockInfo = (Timestamp) row[colClockinfo];

            // 診断情報括りつけ対象時間取得
            long alarmTime = MultipurpCodeManager.getTimerProperty(conn, MultipurpCodeManager.CHECK_BOUND_TIME,
                            CODE_VALUE_ALARM_TIME, MultipurpCodeManager.CODE_PROP1, DEFAULT_ALARM_TIME);

            //診断情報括りつけ発生日時の取得
            Timestamp khatuDt = new Timestamp(clockInfo.getTime() - (alarmTime * SECOND * MILISECOND));
            // 診断情報採取中警報の検索
            CheckInfoDuringGetBO chkinfoBo = new CheckInfoDuringGetBO();
            chkinfoBo.setSotiId(sotiId);
            chkinfoBo.setKhatuDt(khatuDt);
            //故障管理ID:0000370 追加開始
            //警報発生日時を設定
            chkinfoBo.setOrgKhatuDt(clockInfo);
            //故障管理ID:0000370 追加終了
            CheckInfoDuringGetDAO chkInfoDao = new CheckInfoDuringGetDAO(null);
            Collection chkInfoRows = chkInfoDao.select(conn, chkinfoBo);

            Iterator iterator = chkInfoRows.iterator();
            while (iterator.hasNext()) {

                CheckInfoDuringGetBO chkInfoRow = (CheckInfoDuringGetBO) iterator.next();

                // 警報状態変化グループを作成
                AlarmStatChgGroup grpBo = new AlarmStatChgGroup();

                grpBo.setSitenCd(chkInfoRow.getSitenCd());
                grpBo.setEigyoCd(chkInfoRow.getEigyoCd());
                grpBo.setScCd(chkInfoRow.getScCd());
                grpBo.setBillId(chkInfoRow.getBillId());
                grpBo.setGenId(chkInfoRow.getKeihoId());
                grpBo.setHeHuFlg(HeHuFlgConstants.GENERATING);
                grpBo.setSotiId(chkInfoRow.getSotiId());
                grpBo.setSSisnkaiCd(chkInfoRow.getSisnkaiCd());
                grpBo.setSinsetuFlg(chkInfoRow.getSinsetuFlg());
                grpBo.setShindanG(null);
                grpBo.setKeihoSibtCd(chkInfoRow.getKeihoSibtCd());
                grpBo.setKeihoSistCd(chkInfoRow.getKeihoSistCd());
                grpBo.setKeihousbtCd(chkInfoRow.getKeihousbtCd());
                grpBo.setKeihouCd(chkInfoRow.getKeihouCd());
                grpBo.setTikitansisbtCd(chkInfoRow.getTikitansisbtCd());
                grpBo.setShindanStateFlg(ShindanStateFlgConstants.DURING);

                grpList.add(grpBo);
            }
        }
        context.put(MonitoringMsgKeyConstants.STAT_CHG_MSG_KEY, grpList.size() > 0 ? bo : null);

        if (MHH.isDebug()) {
            if (grpList.size() > 0) {
                MHH.debug("診断情報（配信）状態変化電文 : " + bo.toString());
            } else {
                MHH.debug("診断情報（配信）状態変化電文 : なし");
            }
        }
    }

    /**
     * <p>[概 要] 電文変換機能で格納された警報電文を対配信サーバ電文送信依頼処理用キーで再格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void moveAlarmBO() throws BusinessComponentException, EscapeBusinessComponentException {

        BusinessComponentContext context = getBusinessComponentContext();

        List list = (List) context.get(ChangeMonitorAlarmBC.CHANGE_ALARM_LIST_KEY);

        if (list == null || list.size() == 0) {
            return;
        }

        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            AlarmBO bo = (AlarmBO) iterator.next();

            bo.setSenderFunctionId(FunctionConstants.ALARM_ANALYZE_ENTRY_ID);
            bo.setSenderFunctionName(FunctionConstants.ALARM_ANALYZE_ENTRY_NM);

            // サーバ間通信機能（監視・対配信）に電文送信を依頼
            context.put(SendMessageKeyConstants.PUBLISHING_SEND_MSG_KEY, bo);
            IBusinessComponent bc = new MsgSendReqPublishingBC(context);
            bc.action();
        }
    }

    /**
     * <p>[概 要] 警報状態変化電文が共有オブジェクト格納オブジェクトに格納されているかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有オブジェクト格納オブジェクトに存在すれば true、存在しなければ false
     */
    private boolean existStatChgMsgKey() {

        BusinessComponentContext context = getBusinessComponentContext();
        if (context.get(MonitoringMsgKeyConstants.STAT_CHG_MSG_KEY) == null) {
            return false;
        }
        return true;
    }

    /**
     * <p>[概 要] 共有オブジェクト格納オブジェクトより電文変換機能をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void clearStatChgMsgKey() {
        BusinessComponentContext context = getBusinessComponentContext();
        context.put(MonitoringMsgKeyConstants.STAT_CHG_MSG_KEY, null);
    }

    /**
     * <p>[概 要] 共有オブジェクト格納オブジェクトより電文変換後電文をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void clearChangeAlarmListKey() {
        BusinessComponentContext context = getBusinessComponentContext();
        context.put(ChangeMonitorAlarmBC.CHANGE_ALARM_LIST_KEY, null);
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
 * $Log: CheckInfoPublishingStatChgBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
