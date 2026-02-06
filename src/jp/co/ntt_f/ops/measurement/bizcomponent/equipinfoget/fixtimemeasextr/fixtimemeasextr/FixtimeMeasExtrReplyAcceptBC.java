package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Timestamp;
// CWK2-0295SI4 追加開始
import java.util.ArrayList;
// CWK2-0295SI4 追加終了
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.constants.MaxYukoFlgConstants;
import jp.co.ntt_f.ops.common.constants.MinYukoFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.YokyuPosFlgConstants;
import jp.co.ntt_f.ops.common.util.db.SimpleSQLExecuterUtil;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr.FixtimeMeasExtrInfoCommonBO.FixtimeMeasExtrInfoCommonGroup;
import jp.co.ntt_f.ops.message.eis.common.items.MeasInterval;
import jp.co.ntt_f.ops.message.eis.node.FixtimeMeasExtrChgReqBO;
import jp.co.ntt_f.ops.message.eis.node.FixtimeMeasExtrInfoBO;
import jp.co.ntt_f.ops.message.eis.node.FixtimeMeasExtrStartReplyBO;
import jp.co.ntt_f.ops.message.eis.node.SnmpFixtimeMeasExtrInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.FixtimeMeasExtrChgReqGroup;
import jp.co.ntt_f.ops.message.eis.node.group.FixtimeMeasExtrChgReqGroupList;
import jp.co.ntt_f.ops.message.eis.node.group.FixtimeMeasExtrStartReplyGroup;
import jp.co.ntt_f.ops.message.eis.node.items.TeijiScheId;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定時計測採取応答受付処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/28 CWK2-0130 PT 対応。
 *            2005/12/26 CWK2-0325 PT 対応。
 *            2006/06/06 CWK2-0295 SI4 対応。
 *            2006/08/16 CWK2-0031 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/06/06 野崎 啓史 CWK2-0295 SI4 バグ修正
 * @author 2006/08/16 野崎 啓史 CWK2-0031 MA 故障対応
 */
public final class FixtimeMeasExtrReplyAcceptBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasExtrReplyAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = FixtimeMeasExtrConstants.FUNCTION_NAME_REPLY;

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "FixtimeMeasExtrReplyAcceptBC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(FixtimeMeasExtrReplyAcceptBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasExtrReplyAcceptBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public FixtimeMeasExtrReplyAcceptBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 定時計測採取応答受付処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 電文取得
        IEisMessage msg = (IEisMessage)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        try {

            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 受信電文判定
            String messageId = msg.getMessageId();
            if (messageId.equals(FixtimeMeasExtrStartReplyBO.MESSAGE_ID.getValue())) {
                // 定時計測採取開始応答を受信
                executeStartReplyAccept(conn, (FixtimeMeasExtrStartReplyBO)msg);

            } else {

                // 共通項目格納オブジェクト
                FixtimeMeasExtrInfoCommonBO recvBO = null;
                if (messageId.equals(FixtimeMeasExtrInfoBO.MESSAGE_ID.getValue())) {
                    // 定時計測採取情報を受信
                    recvBO = new FixtimeMeasExtrInfoCommonBO((FixtimeMeasExtrInfoBO)msg);

                } else if (messageId.equals(SnmpFixtimeMeasExtrInfoBO.MESSAGE_ID.getValue())) {
                    // SNMP定時計測採取情報を受信
                    recvBO = new FixtimeMeasExtrInfoCommonBO((SnmpFixtimeMeasExtrInfoBO)msg);
                }

                // 定時計測採取処理
                executeExtrInfoAccept(conn, recvBO);
            }

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

    }

    /**
     * <p>[概 要] 定時計測採取開始応答処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBO 定時計測採取開始応答電文
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void executeStartReplyAccept(DBConnection conn, FixtimeMeasExtrStartReplyBO recvBO)
                                                                        throws SQLException {

        // 定時計測値更新条件設定
        FixtimeMeasValUpdBO updBO = new FixtimeMeasValUpdBO();
        updBO.setRecUpdateId(FixtimeMeasExtrUtil.getRecUpdateId(recvBO.getPersonalUserId().getValue()));
        updBO.setBillId(recvBO.getBillId().getValue());
        updBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        updBO.setYokyuPosFlg(YokyuPosFlgConstants.ADD);
        FixtimeMeasValUpdDAO updDAO = new FixtimeMeasValUpdDAO(recvBO.getUserId());

        boolean isTooManyRequests = false; // エラーコードに「要求数オーバー」が存在するかどうか

        // 情報転送装置ごとに処理
        for (int i = 0, max = recvBO.getGroupList().size(); i < max; i++) {

            FixtimeMeasExtrStartReplyGroup group = (FixtimeMeasExtrStartReplyGroup)
                                                        recvBO.getGroupList().get(i);

            if (!group.getErrCd().isNormal()) {
                // エラーコードが「正常」以外の場合

                // 情報転送装置ID
                updBO.setXferId(group.getXferId().getValue());

                // 計測値エラーコード設定
                int keisokuErrCd = NullValueConstants.INT_NULL;
                if (group.getErrCd().isTooManyRequests()) {
                    // エラーコードが「要求数オーバー」の場合
                    isTooManyRequests = true;
                    keisokuErrCd = KeisokuErrCdConstants.MEASUREMENT_BAD;

                } else if (group.getErrCd().isNoSuchRe()) {
                    // エラーコードが「該当REなし」の場合
                    keisokuErrCd = KeisokuErrCdConstants.NO_MEASUREMENT_TERMINAL;

                } else if (group.getErrCd().isOperationWasRegulated()) {
                    // エラーコードが「業務規制中」の場合
                    keisokuErrCd = KeisokuErrCdConstants.REGULATION_DURING;
                }

                updBO.setKeisokuErrCd(keisokuErrCd);

                // 定時計測値テーブル更新 ※排他検索は行わない
                updDAO.update(conn, updBO);
            }
        }

        if (isTooManyRequests) {
            // エラーコードに「要求数オーバー」が存在する場合

            // 定時計測スケジュールID情報取得
            FixtimeMeasScdulIdGetBO condBO = new FixtimeMeasScdulIdGetBO();
            condBO.setTeijiYoukyuId(recvBO.getTeijiYoukyuId().getValue());
            FixtimeMeasScdulIdGetDAO getDAO = new FixtimeMeasScdulIdGetDAO(recvBO.getUserId());
            Iterator it = getDAO.select(conn, condBO).iterator();

            if (it.hasNext()) {
                // 定時計測スケジュールID情報が取得された場合

                FixtimeMeasScdulIdGetBO result = (FixtimeMeasScdulIdGetBO)it.next();

                // 起動開始時間を計算
                Date startTime = FixtimeMeasExtrUtil.calcStartTime(conn, result.getScheStrtMdt().getTime());

                // タスク実行時間を取得
                Date execTime = FixtimeMeasExtrUtil.calcReScdulTaskExecTime
                                        (conn, startTime.getTime(), result.getScheExe());

                // 再定時計測開始要求作成
                TimerStartReqBO timerReqBO = new TimerStartReqBO();
                timerReqBO.setOpcSbtCd(recvBO.getOpcSbtCd().getValue());
                timerReqBO.setUserId(recvBO.getUserId());
                timerReqBO.setReqDiv(TimerStartReqBO.REQDIV_RECHG_REQ);   // 「リトライ変更要求」
                timerReqBO.setTeijiScheId(result.getTeijiScheId());
                timerReqBO.setStartTime(startTime);
                timerReqBO.setSendMessage(createFixtimeMeasExtrChgReqBO(recvBO, result));

                // タイマ管理機能へ再定時計測開始要求を登録
                // CWK2-0031MA 修正開始
                //String scheTaskId = FixtimeMeasExtrUtil.reSchedule
                //                     (conn, new FixtimeMeasExtrTimeoutBT(), timerReqBO, execTime);
                String scheTaskId = FixtimeMeasExtrUtil.reSchedule
                        (conn, new FixtimeMeasExtrTimeoutBT(), timerReqBO, execTime, result.getScheExe());
                // CWK2-0031MA 修正終了

                // タスクIDを定時計測スケジュールに設定
                FixtimeMeasScdulBO scdulBO = new FixtimeMeasScdulBO();
                scdulBO.setScheTaskId(scheTaskId);
                scdulBO.setUserId(FixtimeMeasExtrUtil.getRecUpdateId(recvBO.getUserId()));
                scdulBO.setTeijiScheId(result.getTeijiScheId());
                FixtimeMeasScdulUpdDAO scdulUpdDAO = new FixtimeMeasScdulUpdDAO(recvBO.getUserId());
                scdulUpdDAO.update(conn, scdulBO, true);
            }
        }
    }

    /**
     * <p>[概 要] 定時計測採取変更要求電文を作成して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param recvBO 定時計測採取開始応答電文
     * @param scdulBO 定時計測スケジュールID情報
     * @return 定時計測採取変更要求電文
     */
    private FixtimeMeasExtrChgReqBO[] createFixtimeMeasExtrChgReqBO(FixtimeMeasExtrStartReplyBO recvBO,
                                                                   FixtimeMeasScdulIdGetBO scdulBO) {

        // 定時計測採取変更要求電文
        FixtimeMeasExtrChgReqBO[] sendBO = new FixtimeMeasExtrChgReqBO[1];
        sendBO[0] = new FixtimeMeasExtrChgReqBO();

        // ヘッダ部
        // ※クライアントID、送信元IPアドレス、総電文長は、基盤側で設定
        sendBO[0].setOpcSbtCd(recvBO.getOpcSbtCd());
        sendBO[0].setEisUserId(recvBO.getEisUserId());
        sendBO[0].setPersonalUserId(recvBO.getPersonalUserId());
        sendBO[0].setPersonalUserName(recvBO.getPersonalUserName());
        sendBO[0].setCompanyNm(recvBO.getCompanyNm());
        sendBO[0].setBusyoNm(recvBO.getBusyoNm());
        sendBO[0].setTermId(recvBO.getTermId());
        sendBO[0].setUserKbnCd(recvBO.getUserKbnCd());
        sendBO[0].setSenderFunctionId(new SenderFunctionId(FixtimeMeasExtrConstants.FUNCTION_ID));
        sendBO[0].setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

        // 定時計測要求ID
        sendBO[0].setTeijiYoukyuId(recvBO.getTeijiYoukyuId());
        // 計測間隔
        sendBO[0].setMeasInterval(new MeasInterval((short)scdulBO.getScheExe()));
        // 定時計測スケジュールID
        sendBO[0].setTeijiScheId(new TeijiScheId(scdulBO.getTeijiScheId()));
        // センタ接続装置ID
        sendBO[0].setCenterDivId(recvBO.getCenterDivId());

        FixtimeMeasExtrChgReqGroupList groupList = new FixtimeMeasExtrChgReqGroupList();
        for (int i = 0; i < recvBO.getGroupList().size(); i++) {
            FixtimeMeasExtrStartReplyGroup repGroup = (FixtimeMeasExtrStartReplyGroup)recvBO.getGroupList().get(i);
            FixtimeMeasExtrChgReqGroup group = new FixtimeMeasExtrChgReqGroup();
            group.setXferId(repGroup.getXferId());
            group.setXferuaNo(repGroup.getXferuaNo());
            groupList.add(group);
        }

        // 繰り返し部
        sendBO[0].setGroupList(groupList);

        return sendBO;

    }

    /**
     * <p>[概 要] 定時計測採取処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param recvBO 定時計測採取情報電文
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void executeExtrInfoAccept(DBConnection conn, FixtimeMeasExtrInfoCommonBO recvBO) throws SQLException {

        // 時計情報(日時)
        Timestamp clockInfo = recvBO.getClockInfo();
        // レコード更新者
        String recUpdateId = FixtimeMeasExtrUtil.getRecUpdateId(recvBO.getPersonalUserId());

        // CWK2-0295SI4 修正開始
        // 対象となる定時計測端子をレコードロックする。
        FixtimeMeasTermLockBO parBO = new FixtimeMeasTermLockBO();
        List sotiIdList = new ArrayList();
        List termList = new ArrayList();

        if (recvBO.getTeijiYoukyuId() != NullValueConstants.LONG_NULL) {
            // 定時計測採取情報受信
            String sotiId;
            for (int i = 0; recvBO.getGroupList().length > i; i++) {
                sotiId = recvBO.getGroupList()[i].getSotiId();
                if (!sotiIdList.contains(sotiId)) {
                    sotiIdList.add(sotiId);
                }
            }
            parBO.setTeijiYoukyuId(recvBO.getTeijiYoukyuId());
            parBO.setSotiIdList(sotiIdList);
            FixtimeMeasTermLockDAO lockDao = new FixtimeMeasTermLockDAO(recvBO.getUserId());
            termList = (List)lockDao.select(conn, parBO);
        } else {
            // SNMP定時計測採取情報受信
            sotiIdList.add(recvBO.getGroupList()[0].getSotiId());
            parBO.setSotiIdList(sotiIdList);
            FixtimeMeasTermLockSNMPDAO lockDao = new FixtimeMeasTermLockSNMPDAO(recvBO.getUserId());
            termList = (List)lockDao.select(conn, parBO);
        }
        if (MHH.isDebug()) {
            StringBuffer sb = new StringBuffer();
            sb.append("ロック対象定時計測端子ID：");
            for (int i = 0; i < termList.size(); i++) {
                sb.append(((Long)termList.get(i)).toString()).append(", ");
            }
            MHH.debug(sb.append(termList.size()).append("件").toString());
        }
        // CWK2-0295SI4 修正終了

        // 計測内容ごとに処理
        for (int i = 0; i < recvBO.getGroupList().length; i++) {

            FixtimeMeasExtrInfoCommonGroup group = recvBO.getGroupList()[i];

            // 監視装置情報取得
            ReplyMonitorEquipGetBO equipBO = getMonitorEquipInfo
                                            (conn, recvBO.getUserId(), recvBO.getTeijiYoukyuId(), group);
            if (MHH.isDebug()) {
                MHH.debug("監視装置情報：" + equipBO);
            }

            if (equipBO == null) {
                // 監視装置情報を取得できなかった場合
                // 処理対象外の装置なので次レコードへ
                continue;
            }

            // 定時計測端子登録情報作成
            FixtimeMeasTermBO insBO = createFixtimeMeasTermBO(equipBO, group, recUpdateId);

            long teijiKeisokuTermId = NullValueConstants.LONG_NULL;

            // 定時計測端子更新前情報取得
            FixtimeMeasTermBO termBO = getFixtimeMeasTerm(conn, equipBO.getTeijiScheId(), group);
            if (MHH.isDebug()) {
                MHH.debug("定時計測端子更新前情報：" + termBO);
            }

            if (termBO != null) {
                // 定時計測端子更新前情報が存在する場合
                if (isChanged(termBO, equipBO, group)) {
                    // いずれかの項目に変更がある場合
                    if (MHH.isDebug()) {
                        MHH.debug("更新前情報との差異あり");
                    }
                    // 最大値・最小値引継ぎ判定
                    boolean isTransfer = isMaxMinTransfer(termBO, equipBO, group);
                    setInsFixtimeMeasTermBO(insBO, group, clockInfo, termBO, isTransfer);
                    teijiKeisokuTermId = insertFixtimeMeasTerm(conn, insBO);

                } else {
                    // いずれの項目にも変更がない場合
                    if (MHH.isDebug()) {
                        MHH.debug("更新前情報との差異なし");
                    }
                    // 定時計測端子更新
                    updateFixtimeMeasTerm(conn, group, termBO, clockInfo, recUpdateId);
                    teijiKeisokuTermId = termBO.getTeijiKeisokuTermId();
                }
            } else {
                // 定時計測端子更新前情報が存在しない場合
                // 定時計測端子登録
                setInsFixtimeMeasTermBO(insBO, clockInfo, group);
                teijiKeisokuTermId = insertFixtimeMeasTerm(conn, insBO);
            }

            // 定時計測値登録
            insertFixtimeMeasValue(conn, teijiKeisokuTermId, group, recvBO, recUpdateId);

            // 定時計測端子、定時計測値削除
            deleteFixtimeMeas(conn, equipBO.getTeijiScheId(), group, recvBO.getUserId());

        }

    }

    /**
     * <p>[概 要] 定時計測端子更新前情報と監視装置情報が異なる場合の定時計測端子登録情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param insBO 定時計測端子登録情報
     * @param group 定時計測採取情報の計測内容
     * @param clockInfo 時計情報
     * @param termBO 定時計測端子更新前情報
     * @param isTransfer 最大値・最小値を引き継ぐかどうか
     */
    private void setInsFixtimeMeasTermBO(FixtimeMeasTermBO insBO, FixtimeMeasExtrInfoCommonGroup group,
                                           Timestamp clockInfo, FixtimeMeasTermBO termBO, boolean isTransfer) {

        if (isTransfer) {
            // 引き継ぐ場合
            if (MHH.isDebug()) {
                MHH.debug("最大値・最小値を引き継ぐ");
            }
            BigDecimal keisoku = group.getKeisoku();
            if (group.getKeisokuErrCd() == KeisokuErrCdConstants.NORMAL) {
                // 計測値エラーコードが「正常」の場合
                if (isMin(keisoku, termBO.getMin())) {
                    // 計測値が更新前より小さい場合
                    insBO.setMin(keisoku);
                    insBO.setMinDt(clockInfo);
                } else {
                    insBO.setMin(termBO.getMin());
                    insBO.setMinDt(termBO.getMinDt());
                }
                if (isMax(keisoku, termBO.getMax())) {
                    // 計測値が更新前より大きい場合
                    insBO.setMax(keisoku);
                    insBO.setMaxDt(clockInfo);
                } else {
                    insBO.setMax(termBO.getMax());
                    insBO.setMaxDt(termBO.getMaxDt());
                }
                insBO.setMinYukoFlg(MinYukoFlgConstants.NORMAL);
                insBO.setMaxYukoFlg(MaxYukoFlgConstants.NORMAL);
                insBO.setKeisokuSum(getKeisokuSum(termBO.getKeisokuSum(), keisoku));
                insBO.setKeisokuKei(termBO.getKeisokuKei() + 1);

            } else {
                // 計測値エラーコードが「正常」以外の場合
                insBO.setMin(termBO.getMin());
                insBO.setMinDt(termBO.getMinDt());
                insBO.setMax(termBO.getMax());
                insBO.setMaxDt(termBO.getMaxDt());
                insBO.setMinYukoFlg(termBO.getMinYukoFlg());
                insBO.setMaxYukoFlg(termBO.getMaxYukoFlg());
                insBO.setKeisokuSum(termBO.getKeisokuSum());
                insBO.setKeisokuKei(termBO.getKeisokuKei());
            }

        } else {
            // 引き継がない場合
            if (MHH.isDebug()) {
                MHH.debug("最大値・最小値を引き継がない");
            }
            if (group.getKeisokuErrCd() == KeisokuErrCdConstants.NORMAL) {
                // 計測値エラーコードが「正常」の場合
                insBO.setMin(group.getKeisoku());
                insBO.setMinDt(clockInfo);
                insBO.setMax(group.getKeisoku());
                insBO.setMaxDt(clockInfo);
                insBO.setMinYukoFlg(MinYukoFlgConstants.NORMAL);
                insBO.setMaxYukoFlg(MaxYukoFlgConstants.NORMAL);
                insBO.setKeisokuSum(group.getKeisoku());
                insBO.setKeisokuKei(1);
            } else {
                insBO.setMinYukoFlg(MinYukoFlgConstants.FLAG_OFF);
                insBO.setMaxYukoFlg(MaxYukoFlgConstants.FLAG_OFF);
                insBO.setKeisokuKei(0);
            }
        }

    }

    /**
     * <p>[概 要] 定時計測端子更新前情報が存在しない場合の定時計測端子登録情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param insBO 定時計測端子登録情報
     * @param group 定時計測採取情報の計測内容
     * @param clockInfo 時計情報
     */
    private void setInsFixtimeMeasTermBO(FixtimeMeasTermBO insBO, Timestamp clockInfo,
                                           FixtimeMeasExtrInfoCommonGroup group) {

        if (group.getKeisokuErrCd() == KeisokuErrCdConstants.NORMAL) {
            // 計測値エラーコードが「正常」の場合
            insBO.setMin(group.getKeisoku());
            insBO.setMinDt(clockInfo);
            insBO.setMax(group.getKeisoku());
            insBO.setMaxDt(clockInfo);
            insBO.setMinYukoFlg(MinYukoFlgConstants.NORMAL);
            insBO.setMaxYukoFlg(MaxYukoFlgConstants.NORMAL);
            insBO.setKeisokuSum(group.getKeisoku());
            insBO.setKeisokuKei(1);
        } else {
            insBO.setMinYukoFlg(MinYukoFlgConstants.FLAG_OFF);
            insBO.setMaxYukoFlg(MaxYukoFlgConstants.FLAG_OFF);
            insBO.setKeisokuKei(0);
        }

    }

    /**
     * <p>[概 要] 計測値が更新前最小値より小さいかどうかを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keisoku 計測値
     * @param min 最小値
     * @return 計測値が最小値より小さい、または最小値がnullの場合はtrue、等しいまたは大きい場合はfalse
     */
    private boolean isMin(BigDecimal keisoku, BigDecimal min) {

        boolean isMin = false;

        if (min != null) {
            int ret = keisoku.compareTo(min);
            if (ret == -1) {
                isMin = true;
            }
        } else {
            isMin = true;
        }

        return isMin;
    }


    /**
     * <p>[概 要] 計測値が更新前最大値より大きいかどうかを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keisoku 計測値
     * @param max 最大値
     * @return 計測値が最大値より大きい、または最大値がnullの場合はtrue、等しいまたは小さい場合はfalse
     */
    private boolean isMax(BigDecimal keisoku, BigDecimal max) {

        boolean isMax = false;

        if (max != null) {
            int ret = keisoku.compareTo(max);
            if (ret == 1) {
                isMax = true;
            }
        } else {
            isMax = true;
        }

        return isMax;
    }

    /**
     * <p>[概 要] 監視装置情報を取得して返します。</p>
     * <p>[詳 細] 監視装置テーブル等の検索処理を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param userId ユーザID
     * @param teijiYoukyuId 定時計測要求ID
     * @param group 定時計測採取情報の計測内容
     * @return 監視装置情報。ただし監視装置情報を取得できなかった場合はnull
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private ReplyMonitorEquipGetBO getMonitorEquipInfo(DBConnection conn, String userId, long teijiYoukyuId,
                                                FixtimeMeasExtrInfoCommonGroup group) throws SQLException {

        ReplyMonitorEquipGetBO condBO = new ReplyMonitorEquipGetBO();
        if (teijiYoukyuId != NullValueConstants.LONG_NULL) {
            // 定時計測採取情報を受信している場合
            condBO.setTeijiYoukyuId(teijiYoukyuId);
        }
        condBO.setSotiId(group.getSotiId());
        condBO.setYokyuPosFlg(YokyuPosFlgConstants.ADD);
        condBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);

        ReplyMonitorEquipGetDAO getDAO = new ReplyMonitorEquipGetDAO(userId);
        Iterator it = getDAO.select(conn, condBO).iterator();
        if (!it.hasNext()) {
            // 取得できない場合
            return null;
        }

        ReplyMonitorEquipGetBO equipBO = (ReplyMonitorEquipGetBO)it.next();
        // 計測情報を設定
        equipBO.setMeasInfoBO(getMeasInfoBO(conn, userId, group, equipBO));

        // 結果は一件のみ
        return equipBO;

    }

    /**
     * <p>[概 要] 計測情報を取得して返します。</p>
     * <p>[詳 細] 計測テーブル、計測内容テーブル、計測単位テーブルの検索処理を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param userId ユーザID
     * @param group 定時計測採取情報の計測内容
     * @param equipBO 監視装置情報
     * @return 計測情報
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private MeasInfoGetBO getMeasInfoBO(DBConnection conn, String userId,
             FixtimeMeasExtrInfoCommonGroup group, ReplyMonitorEquipGetBO equipBO) throws SQLException {

        MeasInfoGetBO condBO = new MeasInfoGetBO();
        if (equipBO.getXferId() != null) {
            condBO.setXferId(equipBO.getXferId());
        }
        condBO.setSotiId(equipBO.getSotiId());
        condBO.setKeisokuCd(group.getKeisokuCd());
        condBO.setKeisokutaniCd(group.getKeisokutaniCd());

        MeasInfoGetDAO getDAO = new MeasInfoGetDAO(userId);
        Iterator it = getDAO.select(conn, condBO).iterator();

        // 結果は一件のみ
        return (MeasInfoGetBO)it.next();

    }

    /**
     * <p>[概 要] 定時計測端子更新前情報を取得して返します。</p>
     * <p>[詳 細] 定時計測端子テーブルより検索した情報からレコード更新日時が最新のものを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param teijiScheId 定時計測スケジュールID
     * @param group 定時計測採取情報の計測内容
     * @return 定時計測端子更新前情報。該当レコードが存在しない場合は、null
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private FixtimeMeasTermBO getFixtimeMeasTerm(DBConnection conn, long teijiScheId,
                                        FixtimeMeasExtrInfoCommonGroup group) throws SQLException {

        SelectClause selClause = new SelectClause();
        selClause.column("A_TEIJI_KEISOKU_TERM_ID");
        selClause.column("A_BILL_ID");
        selClause.column("A_BILL_RID");
        selClause.column("A_FLOOR_CD");
        selClause.column("A_FLOOR_NM");
        selClause.column("A_SOTI_ID");
        selClause.column("A_KSOUCHI_RID");
        selClause.column("A_SISNKAI_BK_RID");
        selClause.column("A_SISNKAI_SO_CD");
        selClause.column("A_SISNKAI_SO_RID");
        selClause.column("A_SISNJGHB_CD");
        selClause.column("A_SISNJGBU_CD");
        selClause.column("A_SISNJGSH_CD");
        selClause.column("A_KEISOKU_NO");
        selClause.column("A_KEISOKU_CD");
        selClause.column("A_KEISOKU_NM");
        selClause.column("A_KEISOKUTANSISBT_CD");
        selClause.column("A_KEISOKUTANI_CD");
        selClause.column("A_KEISOKUTANI_NM");
        selClause.column("A_KYOKUSEI");
        selClause.column("A_BAIRITU");
        selClause.column("A_HOSEI");
        selClause.column("A_TEIKAKU");
        selClause.column("A_MIN");
        selClause.column("A_MIN_DT");
        selClause.column("A_MIN_YUKO_FLG");
        selClause.column("A_MAX");
        selClause.column("A_MAX_DT");
        selClause.column("A_MAX_YUKO_FLG");
        selClause.column("A_KEISOKU_SUM");
        selClause.column("A_KEISOKU_KEI");

        WhereClause where = new WhereClause();
        where.longColumn("A_TEIJI_SCHE_ID").equal(teijiScheId);        // 定時計測スケジュールID
        where.stringColumn("A_SOTI_ID").equal(group.getSotiId());      // 監視装置ID
        where.intColumn("A_KEISOKU_CD").equal(group.getKeisokuCd());   // 計測内容CD

        OrderByClause order = new OrderByClause();
        order.column("A_REC_TIMESTAMP").desc();         // レコード更新日時の降順

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));

        Iterator it = SimpleSQLExecuter.select(conn, "E_TEIJI_TANSI", selClause, where, order, hint).iterator();
        FixtimeMeasTermBO termBO = null;
        // 最新の1件のみ取得
        if (it.hasNext()) {
            Map record = (HashMap)it.next();
            termBO = new FixtimeMeasTermBO();
            termBO.setTeijiKeisokuTermId
                    (((BigDecimal)record.get("A_TEIJI_KEISOKU_TERM_ID")).longValue());
            termBO.setBillId((String)record.get("A_BILL_ID"));
            termBO.setBillRid(((BigDecimal)record.get("A_BILL_RID")).longValue());
            termBO.setFloorCd(((BigDecimal)record.get("A_FLOOR_CD")).intValue());
            termBO.setFloorNm((String)record.get("A_FLOOR_NM"));
            termBO.setSotiId((String)record.get("A_SOTI_ID"));
            termBO.setKsouchiRid(((BigDecimal)record.get("A_KSOUCHI_RID")).longValue());
            termBO.setSisnkaiBkRid(((BigDecimal)record.get("A_SISNKAI_BK_RID")).longValue());
            termBO.setSisnkaiSoCd(((BigDecimal)record.get("A_SISNKAI_SO_CD")).intValue());
            termBO.setSisnkaiSoRid(((BigDecimal)record.get("A_SISNKAI_SO_RID")).longValue());
            termBO.setSisnjghbCd(((BigDecimal)record.get("A_SISNJGHB_CD")).intValue());
            termBO.setSisnjgbuCd(((BigDecimal)record.get("A_SISNJGBU_CD")).intValue());
            termBO.setSisnjgshCd(((BigDecimal)record.get("A_SISNJGSH_CD")).intValue());
            termBO.setKeisokuNo(SimpleSQLExecuterUtil.getIntNull(record.get("A_KEISOKU_NO")));
            termBO.setKeisokuCd(SimpleSQLExecuterUtil.getIntNull(record.get("A_KEISOKU_CD")));
            termBO.setKeisokuNm((String)record.get("A_KEISOKU_NM"));
            termBO.setKeisokutansisbtCd(SimpleSQLExecuterUtil.getIntNull(record.get("A_KEISOKUTANSISBT_CD")));
            termBO.setKeisokutaniCd(SimpleSQLExecuterUtil.getIntNull(record.get("A_KEISOKUTANI_CD")));
            termBO.setKeisokutaniNm((String)record.get("A_KEISOKUTANI_NM"));
            termBO.setKyokusei((String)record.get("A_KYOKUSEI"));
            termBO.setBairitu((BigDecimal)record.get("A_BAIRITU"));
            termBO.setHosei((BigDecimal)record.get("A_HOSEI"));
            termBO.setTeikaku((BigDecimal)record.get("A_TEIKAKU"));
            termBO.setMin((BigDecimal)record.get("A_MIN"));
            termBO.setMinDt((Timestamp)record.get("A_MIN_DT"));
            termBO.setMinYukoFlg(((BigDecimal)record.get("A_MIN_YUKO_FLG")).intValue());
            termBO.setMax((BigDecimal)record.get("A_MAX"));
            termBO.setMaxDt((Timestamp)record.get("A_MAX_DT"));
            termBO.setMaxYukoFlg(((BigDecimal)record.get("A_MAX_YUKO_FLG")).intValue());
            termBO.setKeisokuSum((BigDecimal)record.get("A_KEISOKU_SUM"));
            termBO.setKeisokuKei(SimpleSQLExecuterUtil.getIntNull(record.get("A_KEISOKU_KEI")));
        }

        return termBO;

    }

    /**
     * <p>[概 要] 定時計測端子更新前情報と監視装置情報・定時計測採取情報が異なっているかどうかを判定します。</p>
     * <p>[詳 細] 計測内容CD、計測端子種別CD、計測単位CD、極性は、定時計測採取情報の内容と比較します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param termBO 定時計測端子更新前情報
     * @param equipBO 監視装置情報
     * @param group 定時計測採取情報の計測内容
     * @return 異なっている項目がある場合はtrue、ない場合はfalse
     */
    private boolean isChanged(FixtimeMeasTermBO termBO, ReplyMonitorEquipGetBO equipBO,
                                FixtimeMeasExtrInfoCommonGroup group) {

        if (!compare(termBO.getBillId(), equipBO.getBillId())
          || termBO.getBillRid() != equipBO.getBillRid()
          || termBO.getFloorCd() != equipBO.getFloorCd()
          || !compare(termBO.getFloorNm(), equipBO.getFloorNm())
          || !compare(termBO.getSotiId(), equipBO.getSotiId())
          || termBO.getKsouchiRid() != equipBO.getKsouchiRid()
          || termBO.getSisnkaiBkRid() != equipBO.getSisnkaiRidBill()
          || termBO.getSisnkaiSoCd() != equipBO.getSisnkaiCd()
          || termBO.getSisnkaiSoRid() != equipBO.getSisnkaiRidSoti()
          || termBO.getSisnjghbCd() != equipBO.getSisnjghbCd()
          || termBO.getSisnjgbuCd() != equipBO.getSisnjgbuCd()
          || termBO.getSisnjgshCd() != equipBO.getSisnjgshCd()
          || termBO.getKeisokuNo() != equipBO.getMeasInfoBO().getKeisokuNo()
          || termBO.getKeisokuCd() != group.getKeisokuCd()
          || !compare(termBO.getKeisokuNm(), equipBO.getMeasInfoBO().getKeisokuNm())
          || termBO.getKeisokutansisbtCd() != group.getKeisokutansisbtCd()
          || termBO.getKeisokutaniCd() != group.getKeisokutaniCd()
          || !compare(termBO.getKeisokutaniNm(), equipBO.getMeasInfoBO().getKeisokutaniNm())
          || !compare(termBO.getKyokusei(), group.getKyokusei())
          || !compare(termBO.getBairitu(), equipBO.getMeasInfoBO().getBairitu())
          || !compare(termBO.getHosei(), equipBO.getMeasInfoBO().getHosei())
          || !compare(termBO.getTeikaku(), equipBO.getMeasInfoBO().getTeikaku())) {
            // 異なる項目がある場合
            return true;
        }

        return false;
    }

    /**
     * <p>[概 要] 最大値・最小値を引き継ぐかどうかを判定します。</p>
     * <p>[詳 細] 定時計測端子更新前情報と監視装置情報の下記項目を比較し、すべての
     *            項目が一致した場合は引き継ぐと判定します。計測端子種別CDと極性は、
     *            定時計測採取情報の内容と比較します</p>
     * <ul>
     * <li>ビルID</li>
     * <li>監視装置ID</li>
     * <li>資産管理会社CD(装置)</li>
     * <li>計測端子番号</li>
     * <li>計測内容CD</li>
     * <li>計測端子種別CD</li>
     * <li>計測単位CD</li>
     * <li>極性</li>
     * <li>倍率</li>
     * <li>補正値</li>
     * <li>定格容量値</li>
     * </ul>
     * <p>[備 考] 特にありません。</p>
     * @param termBO 定時計測端子更新前情報
     * @param equipBO 監視装置情報
     * @param group 定時計測採取情報の計測内容
     * @return 引き継ぐ場合はtrue、引き継がない場合はfalse
     */
    private boolean isMaxMinTransfer(FixtimeMeasTermBO termBO, ReplyMonitorEquipGetBO equipBO,
                                       FixtimeMeasExtrInfoCommonGroup group) {

        if (compare(termBO.getBillId(), equipBO.getBillId())
          && compare(termBO.getSotiId(), equipBO.getSotiId())
          && termBO.getSisnkaiSoCd() == equipBO.getSisnkaiCd()
          && termBO.getKeisokuNo() == equipBO.getMeasInfoBO().getKeisokuNo()
          && termBO.getKeisokuCd() == group.getKeisokuCd()
          && termBO.getKeisokutansisbtCd() == group.getKeisokutansisbtCd()
          && termBO.getKeisokutaniCd() == group.getKeisokutaniCd()
          && compare(termBO.getKyokusei(), group.getKyokusei())
          && compare(termBO.getBairitu(), equipBO.getMeasInfoBO().getBairitu())
          && compare(termBO.getHosei(), equipBO.getMeasInfoBO().getHosei())
          && compare(termBO.getTeikaku(), equipBO.getMeasInfoBO().getTeikaku())) {
            // 変更がない場合
            return true;
        }

        return false;
    }

    /**
     * <p>[概 要] オブジェクトを比較します。</p>
     * <p>[詳 細] 指定されたオブジェクトがnullの場合は、ともにnullであるかどうかを比較します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param o1 比較対象1
     * @param o2 比較対象2
     * @return 指定されたオブジェクトの内容が一致していればtrue、一致していなければfalse
     */
    private boolean compare(Object o1, Object o2) {

        if (o1 == null) {
            return (o2 == null);
        }
        return o1.equals(o2);
    }

    /**
     * <p>[概 要] 定時計測端子登録情報を作成します。</p>
     * <p>[詳 細] 定時計測端子ID、最小値、最小値日時、最小値状態CD、最大値、最大値日時、
     *            最大値状態CD、計測合計値、計測値取得回数合計以外の項目のみ設定します。</p>
     * <p>[備 考] 定時計測端子IDは登録時に設定します。</p>
     * @param equipBO 監視装置情報
     * @param group 定時計測採取情報の計測内容
     * @param recUpdateId レコード更新者
     * @return 定時計測端子登録情報
     */
    private FixtimeMeasTermBO createFixtimeMeasTermBO(ReplyMonitorEquipGetBO equipBO,
                                       FixtimeMeasExtrInfoCommonGroup group, String recUpdateId) {

        // 定時計測端子情報
        FixtimeMeasTermBO insBO = new FixtimeMeasTermBO();

        // 定時計測端子IDは登録時に設定
        insBO.setTeijiScheId(equipBO.getTeijiScheId());
        insBO.setBillId(equipBO.getBillId());
        insBO.setBillRid(equipBO.getBillRid());
        insBO.setFloorCd(equipBO.getFloorCd());
        insBO.setFloorNm(equipBO.getFloorNm());
        insBO.setSotiId(equipBO.getSotiId());
        insBO.setKsouchiRid(equipBO.getKsouchiRid());
        insBO.setSisnkaiBkRid(equipBO.getSisnkaiRidBill());
        insBO.setSisnkaiSoCd(equipBO.getSisnkaiCd());
        insBO.setSisnkaiSoRid(equipBO.getSisnkaiRidSoti());
        insBO.setSisnjghbCd(equipBO.getSisnjghbCd());
        insBO.setSisnjgbuCd(equipBO.getSisnjgbuCd());
        insBO.setSisnjgshCd(equipBO.getSisnjgshCd());
        insBO.setKeisokuNo(equipBO.getMeasInfoBO().getKeisokuNo());
        insBO.setKeisokuCd(group.getKeisokuCd());
        insBO.setKeisokuNm(equipBO.getMeasInfoBO().getKeisokuNm());
        insBO.setKeisokutansisbtCd(group.getKeisokutansisbtCd());
        insBO.setKeisokutaniCd(group.getKeisokutaniCd());
        insBO.setKeisokutaniNm(equipBO.getMeasInfoBO().getKeisokutaniNm());
        insBO.setKyokusei(group.getKyokusei());
        insBO.setBairitu(equipBO.getMeasInfoBO().getBairitu());
        insBO.setHosei(equipBO.getMeasInfoBO().getHosei());
        insBO.setTeikaku(equipBO.getMeasInfoBO().getTeikaku());
        insBO.setRecUpdateId(recUpdateId);

        return insBO;
    }

    /**
     * <p>[概 要] 定時計測端子テーブルに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param insBO 定時計測端子登録情報
     * @return 定時計測端子ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private long insertFixtimeMeasTerm(DBConnection conn, FixtimeMeasTermBO insBO) throws SQLException {

        // 定時計測端子IDをシーケンスから取得
        long teijiKeisokuTermId = FixtimeMeasExtrUtil.getTeijiKeisokuTermId(conn);
        insBO.setTeijiKeisokuTermId(teijiKeisokuTermId);

        FixtimeMeasTermInsDAO insDAO = new FixtimeMeasTermInsDAO(insBO.getRecUpdateId());
        insDAO.insert(conn, insBO);

        return teijiKeisokuTermId;

    }

    /**
     * <p>[概 要] 定時計測端子、定時計測値を削除します。</p>
     * <p>[詳 細] 定時計測端子テーブル、定時計測値テーブルからレコードを削除します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param teijiScheId 定時計測スケジュールID
     * @param group 定時計測採取情報の計測内容
     * @param userId ユーザID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void deleteFixtimeMeas(DBConnection conn, long teijiScheId, FixtimeMeasExtrInfoCommonGroup group,
                                     String userId) throws SQLException {

        // 削除対象の定時計測端子IDを取得
        FixtimeMeasTermBO condBO = new FixtimeMeasTermBO();
        condBO.setTeijiScheId(teijiScheId);
        condBO.setSotiId(group.getSotiId());
        FixtimeMeasTermIdGetDAO getDAO = new FixtimeMeasTermIdGetDAO(userId);
        List list = (List)getDAO.select(conn, condBO);

        if (!list.isEmpty()) {

            // 定時計測端子IDのリスト
            long[] teijiKeisokuTermId = new long[list.size()];
            for (int i = 0; i < list.size(); i++) {
                teijiKeisokuTermId[i] = ((FixtimeMeasTermBO)list.get(i)).getTeijiKeisokuTermId();
            }

            WhereClause where = new WhereClause();
            where.longColumn("A_TEIJI_KEISOKU_TERM_ID").in(teijiKeisokuTermId);
            HintClause hint = new HintClause();
            hint.setComment(DBUtil.createDelHintComment(PG_NAME));

            // 定時計測値
            SimpleSQLExecuter.delete(conn, "E_TEIJI_VAL", where, hint);

            // 定時計測端子
            SimpleSQLExecuter.delete(conn, "E_TEIJI_TANSI", where, hint);
        }
    }

    /**
     * <p>[概 要] 定時計測値テーブルに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param teijiKeisokuTermId 定時計測端子ID
     * @param group 定時計測採取情報の計測内容
     * @param recvBO 定時計測採取情報
     * @param recUpdateId レコード更新者
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void insertFixtimeMeasValue(DBConnection conn, long teijiKeisokuTermId,
                                          FixtimeMeasExtrInfoCommonGroup group,
                                          FixtimeMeasExtrInfoCommonBO recvBO, String recUpdateId)
                                          throws SQLException {

        InsertClause insClause = new InsertClause();

        // 定時計測値IDをシーケンスから取得
        long teijiKeisokuValId = OracleSequenceGenerator.nextLongValue(conn, "A_TEIJI_KEISOKU_VAL_ID_SEQ");
        insClause.longColumn("A_TEIJI_KEISOKU_VAL_ID").setValue(teijiKeisokuValId);
        insClause.longColumn("A_TEIJI_KEISOKU_TERM_ID").setValue(teijiKeisokuTermId);
        insClause.timestampColumn("A_TIME").setValue(recvBO.getClockInfo());
        if (group.getKeisoku() != null) {
            insClause.bigDecimalColumn("A_KEISOKU").setValue(group.getKeisoku());
        } else {
            // 計測値がnullの場合、0を設定
            insClause.bigDecimalColumn("A_KEISOKU").setValue(new BigDecimal(0));
        }

        // エラーコード判定
        String errCd = recvBO.getErrCd();
        if (errCd.equals(ErrorCdConstants.NORMAL)) {
            // 「異常なし」の場合
            insClause.intColumn("A_KEISOKU_ERR_CD").setValue(group.getKeisokuErrCd());

        } else if (errCd.equals(ErrorCdConstants.RE_COMM_ERROR)) {
            // 「該当RE通信異常」の場合
            insClause.intColumn("A_KEISOKU_ERR_CD").setValue(KeisokuErrCdConstants.COMMUNICATION_TROUBLE);

        } else if (errCd.equals(ErrorCdConstants.BIZ_RGLT)) {
            // 「業務規制中」の場合
            insClause.intColumn("A_KEISOKU_ERR_CD").setValue(KeisokuErrCdConstants.REGULATION_DURING);
        }

        insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insClause.stringColumn("A_REC_UPDATE_ID").setValue(recUpdateId);

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createInsHintComment(PG_NAME));

        SimpleSQLExecuter.insert(conn, "E_TEIJI_VAL", insClause, hint);

    }

    /**
     * <p>[概 要] 定時計測端子テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param group 定時計測採取情報の計測内容
     * @param termBO 定時計測端子更新前情報
     * @param clockInfo 時計情報
     * @param recUpdateId レコード更新者
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateFixtimeMeasTerm(DBConnection conn, FixtimeMeasExtrInfoCommonGroup group,
                                         FixtimeMeasTermBO termBO, Timestamp clockInfo, String recUpdateId)
                                         throws SQLException {

        UpdateClause updClause = new UpdateClause();

        BigDecimal keisoku = group.getKeisoku();
        if (group.getKeisokuErrCd() == KeisokuErrCdConstants.NORMAL) {
            // 計測値エラーコードが「正常」の場合
            if (isMin(keisoku, termBO.getMin())) {
                // 計測値が更新前より小さい場合
                updClause.bigDecimalColumn("A_MIN").setValue(keisoku);
                updClause.timestampColumn("A_MIN_DT").setValue(clockInfo);
            }
            if (isMax(keisoku, termBO.getMax())) {
                // 計測値が更新前より大きい場合
                updClause.bigDecimalColumn("A_MAX").setValue(keisoku);
                updClause.timestampColumn("A_MAX_DT").setValue(clockInfo);
            }
            updClause.intColumn("A_MIN_YUKO_FLG").setValue(MinYukoFlgConstants.NORMAL);
            updClause.intColumn("A_MAX_YUKO_FLG").setValue(MaxYukoFlgConstants.NORMAL);
            updClause.bigDecimalColumn("A_KEISOKU_SUM").setValue(getKeisokuSum(termBO.getKeisokuSum(), keisoku));
            updClause.intColumn("A_KEISOKU_KEI").setValue(termBO.getKeisokuKei() + 1);
        }

        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(recUpdateId);

        WhereClause where = new WhereClause();
        where.longColumn("A_TEIJI_KEISOKU_TERM_ID").equal(termBO.getTeijiKeisokuTermId());

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createUpdHintComment(PG_NAME));

        // CWK2-0295SI4 修正開始
        // SimpleSQLExecuter.update(conn, "E_TEIJI_TANSI", updClause, where, hint, true);
        SimpleSQLExecuter.update(conn, "E_TEIJI_TANSI", updClause, where, hint, false);
        // CWK2-0295SI4 修正終了

    }

    /**
     * <p>[概 要] 計測合計値を取得して返します。</p>
     * <p>[詳 細] 更新前計測合計値がnullでなければ、更新前計測合計値に計測値を足した値を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keisokuSum 更新前計測合計値
     * @param keisoku 計測値
     * @return 計測合計値
     */
    private BigDecimal getKeisokuSum(BigDecimal keisokuSum, BigDecimal keisoku) {

        if (keisokuSum != null) {
            return keisokuSum.add(keisoku);
        }

        return keisoku;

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
 * $Log: FixtimeMeasExtrReplyAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
