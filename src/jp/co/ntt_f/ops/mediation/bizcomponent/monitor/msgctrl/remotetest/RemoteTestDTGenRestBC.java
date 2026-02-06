package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.remotetest;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
// 故障管理ID:0000413 削除行
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.SknJisCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.node.DtDiAlarmNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.RemoteTestDTRestNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.group.DtDiAlarmNoticeGroup;
import jp.co.ntt_f.ops.message.eis.node.group.DtDiAlarmNoticeGroupList;
import jp.co.ntt_f.ops.message.eis.node.items.DTHukkyuMdt;
import jp.co.ntt_f.ops.message.eis.node.items.EnsknId;
import jp.co.ntt_f.ops.message.eis.node.items.HeHuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 遠隔試験ＤＴ発生復旧処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 遠隔試験ＤＴ発生復旧処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/18 CWK2-0095 SI4 対応。</p>
 * <p>[履 歴] 2006/06/26 CWK2-0248 PT2 対応。</p>
 * <p>[履 歴] 2006/09/19 CWK2-0105 FC2 対応。</p>
 * <p>[履 歴] 2006/11/20 CWK2-0021 S後 対応。</p>
 * <p>[履 歴] 2007/10/03 故障管理ID:0000413 対応。</p>
 * <p>[履 歴] 2010/05/06 故障管理ID:0000659 対応。</p>
 * <p>Copyright(c) 2005,2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 * @author 2006/04/18 藤本 薫 CWK2-0095 SI4 バグ修正
 * @author 2006/06/26 野崎 啓史 CWK2-0248 PT2 故障対応
 * @author 2006/09/19 野崎 啓史 CWK2-0105 FC2 故障対応
 * @author 2006/11/20 野崎 啓史 CWK2-0021 S後 故障対応
 * @author 2007/10/03 野崎 啓史 故障管理ID:0000413 故障対応
 * @author 2010/05/06 原口 雅則 故障管理ID:0000659 故障対応
 */
public final class RemoteTestDTGenRestBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemoteTestDTGenRestBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）
     */
    private static final String FUNCTION_NAME = "遠隔試験ＤＴ発生復旧処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "A1857";

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 不正電文受信のメッセージIDです。
     */
    // 故障管理ID:0000659 削除行
    //private static final String ERR_ABNORMAL_MSG_RECEIPT = "LZ00105";

    /**
     * 通信異常（接続異常）のメッセージＩＤです。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RemoteTestDTGenRestBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RemoteTestDTGenRestBC";

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PG_NAME);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RemoteTestDTGenRestBC() {

        this(null);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public RemoteTestDTGenRestBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 開始ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();

    }

    /**
     * <p>[概 要] 遠隔試験ＤＴ発生復旧処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 遠隔試験ＤＴ発生復旧処理に失敗した場合
     * @throws EscapeBusinessComponentException 遠隔試験ＤＴ発生復旧処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // DT・DI警報通知電文取得
        DtDiAlarmNoticeBO recvBO = (DtDiAlarmNoticeBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        try {

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            DtDiAlarmNoticeGroupList groupList = recvBO.getGroupList(); // 繰り返し部
            List doubleSotiIdList = new ArrayList();

            for (int i = 0, j; i < groupList.size(); i++) {

                String sotiId = ((DtDiAlarmNoticeGroup)groupList.get(i)).getSotiId().getValue();
                if (doubleSotiIdList.contains(sotiId)) {
                    // 処理済の監視装置IDの場合
                    // 次レコードへ
                    if (MHH.isDebug()) {
                        MHH.debug("重複監視装置ID：" + sotiId);
                    }
                    continue;
                }

                boolean isDtDi = false;
                for (j = 0; j < groupList.size(); j++) {
                    // 監視装置IDの重複をチェック
                    if (i != j
                     && sotiId.equals(((DtDiAlarmNoticeGroup)groupList.get(j)).getSotiId().getValue())) {
                        // 監視装置IDの重複(DT復旧/DI発生)がある場合
                        isDtDi = true;
                        doubleSotiIdList.add(sotiId);
                        break;
                    }
                }
                if (isDtDi) {
                    // DT復旧/DI発生の場合
                    // 遠隔試験管理更新
                    updRemoteTestManageIdSikenSindanchu(conn, recvBO, i, j, context);

                } else {
                    // 上記以外の場合
                    //遠隔試験管理更新
                    updRemoteTestManageId(conn, recvBO, i, context);
                }
            }

        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);

        }
    }


    /**
     * <p>[概 要] 遠隔試験管理更新を行います。</p>
     * <p>[詳 細] 試験情報CDが「試験・診断中」以外の更新処理です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBO DT・DI警報情報電文
     * @param index 添え字
     * @param context コンテキスト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws BusinessComponentException 応答受信タイマ依頼処理が失敗した場合
     * @throws EscapeBusinessComponentException 応答受信タイマ依頼処理が失敗した場合
     */
    private void updRemoteTestManageId(DBConnection conn, DtDiAlarmNoticeBO recvBO,
                    int index, BusinessComponentContext context)
                    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 監視装置IDの取得
        SotiId sotiId = ((DtDiAlarmNoticeGroup) recvBO.getGroupList().get(index))
                        .getSotiId();

        // 警報種別CDの取得
        KeihouSbtCd keihouSbtCd = ((DtDiAlarmNoticeGroup) recvBO.getGroupList()
                        .get(index)).getKeihouSbtCd();

        // 発生・復旧フラグの取得
        HeHuFlg heHuFlg = ((DtDiAlarmNoticeGroup) recvBO.getGroupList().get(index))
                        .getHeHuFlg();

        // 時計情報の取得
        ClockInfo clockInfo = ((DtDiAlarmNoticeGroup) recvBO.getGroupList().get(index))
                        .getClockInfo();

        // 遠隔試験管理TBL検索
        RemoteTestManageIdGetBO getBO = new RemoteTestManageIdGetBO();
        getBO.setSotiId(sotiId.getValue());
        getBO.setYoukyuSbt(YoukyuSbtConstants.REMOTE_TEST);

        RemoteTestManageIdGetDAO getDAO = new RemoteTestManageIdGetDAO(
                        recvBO.getUserId());

        List getList = (List) getDAO.select(conn, getBO);

        int testStat = 0;
        int testStatCd = 0;
        long ensknId = 0L;

        if (!getList.isEmpty()) {

            RemoteTestManageIdGetBO remoteBO = (RemoteTestManageIdGetBO)getList.get(0);
            if (MHH.isDebug()) {
                MHH.debug("遠隔試験管理情報：" + remoteBO);
            }

            // 遠隔試験管理TBLより試験状態CDの取得
            testStat = remoteBO.getSknjisCd();

            // 遠隔試験管理TBLより遠隔試験管理IDの取得
            ensknId = remoteBO.getEnsknId();

            //遠隔試験結果判定条件
            if ((keihouSbtCd.isDT() && heHuFlg.isGen() && (testStat == SknJisCdConstants.REQ_ON))) {
                // 条件１
                testStatCd = SknJisCdConstants.TEST_ON;
            } else if ((keihouSbtCd.isDT() && heHuFlg.isRest() && (testStat == SknJisCdConstants.TEST_ON))) {
                // 条件２
                testStatCd = SknJisCdConstants.END;
            } else if ((keihouSbtCd.isDI() && heHuFlg.isGen() && (testStat == SknJisCdConstants.TEST_ON))) {
                // 条件３
                testStatCd = SknJisCdConstants.TEST_CHECK_ON;
            } else if ((keihouSbtCd.isDT() && heHuFlg.isRest() && (testStat == SknJisCdConstants.TEST_CHECK_ON))) {
                // 条件５
                testStatCd = SknJisCdConstants.CHECK_ON;
            } else if ((keihouSbtCd.isDT() && heHuFlg.isRest() && (testStat == SknJisCdConstants.STOP_REQ_ON))) {
                // 条件６
                testStatCd = SknJisCdConstants.STOP;
            // CWK2-0021S後 追加開始
            } else if (keihouSbtCd.isDI() && heHuFlg.isGen()
                    && (testStat == SknJisCdConstants.REQ_ON
                            || testStat == SknJisCdConstants.END
                            || testStat == SknJisCdConstants.STOP_REQ_ON
                            || testStat == SknJisCdConstants.STOP
                            || testStat == SknJisCdConstants.TEST_ERROR)) {
                // DI発生且つ試験要求中、試験終了、試験中止要求中、試験中止、試験異常の場合はエラーログを出力せず終了する
                if (MHH.isDebug()) {
                    MHH.debug("正常終了（DI発生）");
                }
                return;
            // CWK2-0021S後 追加終了
            } else {
                // エラーログ出力
                writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId());
                // 故障管理ID:0000659 修正開始
                //throw new EscapeBusinessComponentException();
                if (MHH.isDebug()) {
                    MHH.debug("正常終了（その他/単独）");
                }
                return;
                // 故障管理ID:0000659 修正終了
            }

            // 遠隔試験管理更新
            updateRemSiken(conn, ensknId, testStatCd, keihouSbtCd.isDT(),
                            heHuFlg.isGen(), clockInfo);

            if (keihouSbtCd.isDT()) {
                // 応答受信タイムアウト通知、または遠隔試験DT復旧通知を送信
                sendNoticeBO(context, recvBO, clockInfo, remoteBO, heHuFlg.isGen(), testStatCd);
            }
        }
    }


    /**
     * <p>[概 要] 遠隔試験管理更新を行います。</p>
     * <p>[詳 細] 試験情報CDが「試験・診断中」以外の更新処理です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBO DT・DI警報情報電文
     * @param index 1件目の繰り返し部のインデックス
     * @param index2 2件目の繰り返し部のインデックス
     * @param context コンテキスト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws BusinessComponentException 応答受信タイマ依頼処理が失敗した場合
     * @throws EscapeBusinessComponentException 応答受信タイマ依頼処理が失敗した場合
     */
    private void updRemoteTestManageIdSikenSindanchu(DBConnection conn,
                    DtDiAlarmNoticeBO recvBO, int index, int index2, BusinessComponentContext context)
                    throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        // 監視装置IDの取得（１件目）
        SotiId sotiId1 = ((DtDiAlarmNoticeGroup) recvBO.getGroupList().get(index))
                        .getSotiId();

        // 警報種別CDの取得（１件目）
        KeihouSbtCd keihouSbtCd1 = ((DtDiAlarmNoticeGroup) recvBO.getGroupList().get(
                        index)).getKeihouSbtCd();

        // 発生・復旧フラグの取得（１件目）
        HeHuFlg heHuFlg1 = ((DtDiAlarmNoticeGroup) recvBO.getGroupList().get(index))
                        .getHeHuFlg();

        // 時計情報の取得（１件目）
        ClockInfo clockInfo1 = ((DtDiAlarmNoticeGroup) recvBO.getGroupList().get(index))
                        .getClockInfo();

        // 警報種別CDの取得（２件目）
        KeihouSbtCd keihouSbtCd2 = ((DtDiAlarmNoticeGroup) recvBO.getGroupList().get(
                        index2)).getKeihouSbtCd();

        // 発生・復旧フラグの取得（２件目）
        HeHuFlg heHuFlg2 = ((DtDiAlarmNoticeGroup) recvBO.getGroupList().get(index2))
                        .getHeHuFlg();

        int testStat1 = 0;
        long ensknId1 = 0L;
        int testStatCd = 0;

        // 遠隔試験管理TBL検索（１件目）
        RemoteTestManageIdGetBO getBO = new RemoteTestManageIdGetBO();
        getBO.setSotiId(sotiId1.getValue());
        getBO.setYoukyuSbt(YoukyuSbtConstants.REMOTE_TEST);

        RemoteTestManageIdGetDAO getDAO = new RemoteTestManageIdGetDAO(
                        recvBO.getUserId());

        List getList = (List) getDAO.select(conn, getBO);

        if (!getList.isEmpty()) {

            RemoteTestManageIdGetBO remoteBO = (RemoteTestManageIdGetBO)getList.get(0);
            if (MHH.isDebug()) {
                MHH.debug("遠隔試験管理情報：" + remoteBO);
            }

            // 遠隔試験管理TBLより試験状態CDの取得
            testStat1 = remoteBO.getSknjisCd();

            // 遠隔試験管理TBLより遠隔試験管理IDの取得
            ensknId1 = remoteBO.getEnsknId();

            //DT復旧＋DI発生の判定
            // CWK2-0021S後修正開始
            //if (((keihouSbtCd1.isDT() && keihouSbtCd2.isDI()) || (keihouSbtCd1.isDI() && keihouSbtCd2.isDT()))
            //                && ((heHuFlg1.isRest() && heHuFlg2.isGen()) || (heHuFlg1.isGen() || heHuFlg2.isRest()))
            if (((keihouSbtCd1.isDT() && heHuFlg1.isRest() && keihouSbtCd2.isDI() && heHuFlg2.isGen())
                    || (keihouSbtCd1.isDI() && heHuFlg1.isGen() && keihouSbtCd2.isDT() && heHuFlg2.isRest()))
            // CWK2-0021S後修正終了
                            && (testStat1 == SknJisCdConstants.TEST_ON)) {
                //　条件４
                testStatCd = SknJisCdConstants.CHECK_ON;

                // 遠隔試験管理更新
                updateRemSiken(conn, ensknId1, testStatCd, true, false, clockInfo1);

            // CWK2-0021S後 追加開始
            } else if (((keihouSbtCd1.isDT() && heHuFlg1.isRest() && keihouSbtCd2.isDI() && heHuFlg2.isGen())
                    || (keihouSbtCd1.isDI() && heHuFlg1.isGen() && keihouSbtCd2.isDT() && heHuFlg2.isRest()))
                    && (testStat1 == SknJisCdConstants.STOP_REQ_ON)) {
                // 条件７
                testStatCd = SknJisCdConstants.STOP;
                // 遠隔試験管理更新
                updateRemSiken(conn, ensknId1, testStatCd, true, false, clockInfo1);

            } else if (((keihouSbtCd1.isDT() && heHuFlg1.isRest() && keihouSbtCd2.isDI() && heHuFlg2.isGen())
                    || (keihouSbtCd1.isDI() && heHuFlg1.isGen() && keihouSbtCd2.isDT() && heHuFlg2.isRest()))
                    && (testStat1 == SknJisCdConstants.REQ_ON
                            || testStat1 == SknJisCdConstants.END
                            || testStat1 == SknJisCdConstants.STOP_REQ_ON
                            || testStat1 == SknJisCdConstants.STOP
                            || testStat1 == SknJisCdConstants.TEST_ERROR)) {
                // DT復旧/DI発生且つ試験要求中、試験終了、試験中止要求中、試験中止、試験異常の場合はエラーログを出力せず終了する
                if (MHH.isDebug()) {
                    MHH.debug("正常終了（DT復旧/DI発生）");
                }
                return;
            // CWK2-0021S後 追加終了
            // 故障管理ID:0000659 追加開始
            } else if (((keihouSbtCd1.isDT() && heHuFlg1.isGen() && keihouSbtCd2.isDI() && heHuFlg2.isGen())
                    || (keihouSbtCd1.isDI() && heHuFlg1.isGen() && keihouSbtCd2.isDT() && heHuFlg2.isGen()))
                    && (testStat1 == SknJisCdConstants.REQ_ON)) {

                if (MHH.isDebug()) {
                    MHH.debug("DT発生/DI発生/試験要求中");
                }

                // 条件８
                testStatCd = SknJisCdConstants.TEST_ON;
                // 遠隔試験管理更新
                updateRemSiken(conn, ensknId1, testStatCd, true, true, clockInfo1);

            } else if (((keihouSbtCd1.isDT() && heHuFlg1.isGen() && keihouSbtCd2.isDI() && heHuFlg2.isRest())
                    || (keihouSbtCd1.isDI() && heHuFlg1.isRest() && keihouSbtCd2.isDT() && heHuFlg2.isGen()))
                    && (testStat1 == SknJisCdConstants.REQ_ON)) {

                if (MHH.isDebug()) {
                    MHH.debug("DT発生/DI復旧/試験中");
                }

                // 条件９
                testStatCd = SknJisCdConstants.TEST_ON;
                // 遠隔試験管理更新
                updateRemSiken(conn, ensknId1, testStatCd, true, true, clockInfo1);

            } else if (((keihouSbtCd1.isDT() && heHuFlg1.isRest() && keihouSbtCd2.isDI() && heHuFlg2.isRest())
                    || (keihouSbtCd1.isDI() && heHuFlg1.isRest() && keihouSbtCd2.isDT() && heHuFlg2.isRest()))
                    && (testStat1 == SknJisCdConstants.TEST_ON)) {

                if (MHH.isDebug()) {
                    MHH.debug("DT復旧/DI復旧/試験中");
                }

                // 条件１０
                testStatCd = SknJisCdConstants.END;
                // 遠隔試験管理更新
                updateRemSiken(conn, ensknId1, testStatCd, true, false, clockInfo1);

            } else if (((keihouSbtCd1.isDT() && heHuFlg1.isRest() && keihouSbtCd2.isDI() && heHuFlg2.isRest())
                    || (keihouSbtCd1.isDI() && heHuFlg1.isRest() && keihouSbtCd2.isDT() && heHuFlg2.isRest()))
                    && (testStat1 == SknJisCdConstants.TEST_CHECK_ON)) {

                if (MHH.isDebug()) {
                    MHH.debug("DT復旧/DI復旧/試験・診断中");
                }

                // 条件１１
                testStatCd = SknJisCdConstants.CHECK_ON;
                // 遠隔試験管理更新
                updateRemSiken(conn, ensknId1, testStatCd, true, false, clockInfo1);

            } else if (((keihouSbtCd1.isDT() && heHuFlg1.isRest() && keihouSbtCd2.isDI() && heHuFlg2.isRest())
                    || (keihouSbtCd1.isDI() && heHuFlg1.isRest() && keihouSbtCd2.isDT() && heHuFlg2.isRest()))
                    && (testStat1 == SknJisCdConstants.STOP_REQ_ON)) {

                if (MHH.isDebug()) {
                    MHH.debug("DT復旧/DI復旧/試験中止要求中");
                }

                // 条件１２
                testStatCd = SknJisCdConstants.STOP;
                // 遠隔試験管理更新
                updateRemSiken(conn, ensknId1, testStatCd, true, false, clockInfo1);

            // 故障管理ID:0000659 追加終了
            } else {
                // 条件に合致しない場合
                // エラーログ出力
                writeErrorLogMsg(FUNCTION_NAME, recvBO.getUserId());
                // 故障管理ID:0000659 修正開始
                //throw new EscapeBusinessComponentException();
                if (MHH.isDebug()) {
                    MHH.debug("正常終了（その他/DT/DI）");
                }
                return;
                // 故障管理ID:0000659 修正終了
            }

            // 応答受信タイムアウト通知、または遠隔試験DT復旧通知を送信
            sendNoticeBO(context, recvBO, clockInfo1, remoteBO,
                        keihouSbtCd1.isDT() ? heHuFlg1.isGen() : heHuFlg2.isGen(), testStatCd);
        }
    }

    /**
     * <p>[概 要] 遠隔試験管理の更新です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param ensknId 遠隔試験管理ID
     * @param testStat 試験状態CD
     * @param dtflg DT・DIフラグ
     * @param hehuflg 発生・復旧フラグ
     * @param clockInfo 時計情報
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public void updateRemSiken(DBConnection conn, long ensknId, int testStat,
                    boolean dtflg, boolean hehuflg, ClockInfo clockInfo)
                    throws SQLException {

        UpdateClause update = new UpdateClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_UPD);

        // 遠隔試験管理の更新
        update.clear();
        where.clear();
        update.intColumn("A_SKNJIS_CD").setValue(testStat);
        if (dtflg) {
            if (hehuflg) {
                // DT発生日時の場合
                update.timestampColumn("A_DT_HASSEI_MDT").setValue(clockInfo.toDBValue());
            } else {
                // DT復旧日時の場合
                update.timestampColumn("A_DT_HUKKYU_MDT").setValue(clockInfo.toDBValue());
            }
        }
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);
        where.longColumn("A_ENSKN_ID").equal(ensknId);
        // CWK2-0248PT2 修正開始
        // SimpleSQLExecuter.update(conn, "E_REMSIKEN", update, where, hint, true);
        SimpleSQLExecuter.update(conn, "E_REMSIKEN", update, where, hint, false);
        // CWK2-0248PT2 修正終了
    }

    /**
     * <p>[概 要] 遠隔試験DT復旧通知電文を送信します。</p>
     * <p>[詳 細] DT復旧の場合は遠隔試験DT復旧通知電文を業務サーバに送信します。</p>
     * <p>[備 考] DT/DI警報通知電文の警報種別CDが「DT」の場合のみ呼び出されます。</p>
     * @param context コンテキスト
     * @param recvBO DT・DI警報情報電文
     * @param clockInfo 時計情報
     * @param remoteBO 遠隔試験管理情報
     * @param isDtGen DT発生の場合はtrue、DT復旧の場合はfalse
     * @param sknjisCd 試験状態CD(更新後)
     * @throws BusinessComponentException 応答受信タイマ依頼処理が失敗した場合
     * @throws EscapeBusinessComponentException 応答受信タイマ依頼処理が失敗した場合
     */
    private void sendNoticeBO(BusinessComponentContext context, DtDiAlarmNoticeBO recvBO, ClockInfo clockInfo,
                                RemoteTestManageIdGetBO remoteBO, boolean isDtGen, int sknjisCd)
                                throws BusinessComponentException, EscapeBusinessComponentException {

        if (isDtGen) {
            // DT発生の場合
            // CWK2-0095 SI4 削除開始
            // // 応答受信タイムアウト通知電文作成
            // ReplyRecvTimeoutNoticeBO timeoutBO = new ReplyRecvTimeoutNoticeBO();
            // timeoutBO.setUserId(recvBO.getUserId());
            // timeoutBO.setOpcSbtCd(recvBO.getOpcSbtCd().getValue());
            // timeoutBO.setOprtCd(ReplyRecvConstants.OPRT_CD_REMOTE_DT_REST);
            // timeoutBO.setXferId(remoteBO.getXferId());
            // timeoutBO.setSotiId(remoteBO.getSotiId());
            // timeoutBO.setShoriNo(remoteBO.getShoriNo());
            // timeoutBO.setEnsknId(remoteBO.getEnsknId());
            // timeoutBO.setTimerReqTime(new Timestamp(System.currentTimeMillis()));
            // timeoutBO.setPersonalUserId(recvBO.getPersonalUserId().getValue());
            // timeoutBO.setTimeoutBC(new RemoteTestReplyTimeoutBC());
            // context.put(ReplyRecvTimeoutNoticeBO.PARAM_KEY, timeoutBO);

            // // 応答受信タイマ依頼処理
            // IBusinessComponent bc = new ReplyRecvTimerReqBC(context);
            // bc.action();
            // CWK2-0095 SI4 削除終了

        } else {
            // DT復旧の場合
            if (sknjisCd == SknJisCdConstants.END) {
                // 試験状態CD(更新後)が「試験終了」の場合
                // 遠隔試験DT復旧通知電文作成
                RemoteTestDTRestNoticeBO sendBO = new RemoteTestDTRestNoticeBO();
                sendBO.setOpcSbtCd(recvBO.getOpcSbtCd());
                sendBO.setEisUserId(recvBO.getEisUserId());
                sendBO.setPersonalUserId(recvBO.getPersonalUserId());
                sendBO.setPersonalUserName(recvBO.getPersonalUserName());
                sendBO.setCompanyNm(recvBO.getCompanyNm());
                sendBO.setBusyoNm(recvBO.getBusyoNm());
                sendBO.setTermId(recvBO.getTermId());
                sendBO.setUserKbnCd(recvBO.getUserKbnCd());
                sendBO.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
                sendBO.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));
                sendBO.setEnsknId(new EnsknId(remoteBO.getEnsknId()));
                sendBO.setDtHukkyuMdt(new DTHukkyuMdt(clockInfo.toDBValue().getTime()));

                if (MHH.isDebug()) {
                    MHH.debug("遠隔試験DT復旧通知電文：" + sendBO);
                }

                try {
                    // 業務サーバへ電文を送信
                    sendToOperationServer(sendBO);
                } catch (ComwareEisConnectionException connEx) {
                    // 送信異常
                    // CWK2-0105FC2 修正行
                    //writeFatalErrorLog(recvBO.getUserId(), ERR_COMMUNICATION,
                    writeErrorLog(recvBO.getUserId(), ERR_COMMUNICATION,
                                       new String[] {"通信サーバ～業務サーバ"}, connEx);
                    throw new EscapeBusinessComponentException();
                }
            }
        }
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 終了ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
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
     * <p>[概 要] 不正電文受信のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     */
    public static void writeErrorLogMsg(String functionName, String userId) {

        // 故障管理ID:0000413 削除開始
        //ErrorLogHelper logHelper = new ErrorLogHelper();
        //logHelper.setExecutorName(functionName);
        //logHelper.setUserId(userId);
        //logHelper.setMessageId(ERR_ABNORMAL_MSG_RECEIPT);
        //logHelper.writeLog();
        // 故障管理ID:0000413 削除終了
    }
}

/*
 * $Log: RemoteTestDTGenRestBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
