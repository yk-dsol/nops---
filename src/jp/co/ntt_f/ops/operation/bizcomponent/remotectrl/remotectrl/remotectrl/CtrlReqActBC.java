package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrl.remotectrl;

import java.sql.SQLException;
// CWK2-0083SP 削除開始
// import java.text.SimpleDateFormat;
// CWK2-0083SP 削除終了
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
// CWK2-0083SP 削除開始
// import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
// CWK2-0083SP 削除終了
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.IraiStsCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.eis.node.AirconTemptSetupValChgReplyMsgBO;
import jp.co.ntt_f.ops.message.eis.node.AirconTemptSetupValGetReplyMsgBO;
import jp.co.ntt_f.ops.message.eis.node.RelayCtrlReplyInfoMsgBO;
import jp.co.ntt_f.ops.message.eis.node.SerialCtrlReplyInfoMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 制御依頼実行処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 制御依頼実行処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/5/18 CWK2-0083 SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/5/18 野崎 啓史 CWK2-0083 SP 機能改善
 */
final class CtrlReqActBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CtrlReqActBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "制御依頼実行処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "CtrlReqActBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PG_NAME);

    /**
     * デフォルトのMACS温度取得処理(サーバ側)タイマ間隔です。
     */
    private static final int DEFAULT_ONDO_GET_INTERVAL = 10;

    /**
     * デフォルトの遠隔制御Enレコード検索タイマ間隔です。
     */
    private static final int DEFAULT_SEIGYO_REQ_SELECT_INTERVAL = 2;

    /**
     * 汎用コードマスタコード値"0"です。
     */
    private static final String CODEPROP_ZERO = "0";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(CtrlReqActBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public CtrlReqActBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        String userId = null;
        if (req != null) {
            userId = req.getUserId();
        } else {
            AbstractNodeMessage node = (AbstractNodeMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
            userId = node.getUserId();
        }
        RemoteCtrlLogUtil.writeStartLog(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 制御依頼実行処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 制御依頼実行処理に失敗した場合
     * @throws EscapeBusinessComponentException 制御依頼実行処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        long seigyoGid = NullValueConstants.LONG_NULL;
        String userId = null;
        String personalUserId = null;
        String errCd = null;
        int opcSbtCd = NullValueConstants.INT_NULL;

        // CWK2-0083SP 追加行
        // 制御依頼情報（完了）削除件数
        int finCnt = 0;

        try {

            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // FROM 通信サーバの特定処理
            CtrlReqActBO actBo = (CtrlReqActBO) context.get(CtrlReqActBO.PARAM_KEY);

            // CWK2-0083SP 削除開始
            // // MACS温度取得処理(サーバ側)タイマ間隔の取得と遠隔制御Enへのレコード検索間隔の取得
            // int ondoGetInterval = MultipurpCodeManager.getTimerProperty(conn,
            //         MultipurpCodeManager.MACS_ONDO_GET_INTERVAL,
            //         CODEPROP_ZERO,
            //         MultipurpCodeManager.CODE_PROP1,
            //         DEFAULT_ONDO_GET_INTERVAL);
            // // 遠隔制御Enレコード検索タイマ間隔の取得
            // int seigyoReqSelectInterval = MultipurpCodeManager.getTimerProperty(conn,
            //         MultipurpCodeManager.MACS_ONDO_GET_INTERVAL,
            //         CODEPROP_ZERO,
            //         MultipurpCodeManager.CODE_PROP2,
            //         DEFAULT_ONDO_GET_INTERVAL);
            // CWK2-0083SP 削除終了

            if (actBo != null) {
                seigyoGid = actBo.getSeigyoGid();
                userId = actBo.getUserId();
                personalUserId = actBo.getPersonalUserId();
                opcSbtCd = actBo.getOpcSbtCd();
                if (MHH.isDebug()) {
                    MHH.debug("◇受信電文◇actBo = " + actBo.toString());
                }

            } else {
                // FROM 通信サーバ(リレー制御機能･シリアル制御機能･空調温度設定機能)
                boolean abnormal = false;
                AbstractNodeMessage recvBo = (AbstractNodeMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
                personalUserId = recvBo.getPersonalUserId().getValue();
                userId = recvBo.getUserId();
                opcSbtCd = recvBo.getOpcSbtCd().getValue();
                userId = RemoteCtrlConstants.FUNCTION_ID;
                String eisMessageId = recvBo.getEisMessageId().getValue();

                if (eisMessageId.equals(RelayCtrlReplyInfoMsgBO.MESSAGE_ID.getValue())) {

                    RelayCtrlReplyInfoMsgBO bo = (RelayCtrlReplyInfoMsgBO) recvBo;
                    seigyoGid = bo.getSeigyoGid().getValue();
                    if (bo.getErrCd().getValue() >= 8000) {
                        errCd = bo.getErrCd().toString();
                    } else {
                        errCd = bo.getErrCd().toDBValue();
                    }
                    abnormal = bo.getProcResult().isAbnormal();

                } else if (eisMessageId.equals(SerialCtrlReplyInfoMsgBO.MESSAGE_ID.getValue())) {

                    SerialCtrlReplyInfoMsgBO bo = (SerialCtrlReplyInfoMsgBO) recvBo;
                    seigyoGid = bo.getSeigyoGid().getValue();
                    if (bo.getErrCd().getValue() >= 8000) {
                        errCd = bo.getErrCd().toString();
                    } else {
                        errCd = bo.getErrCd().toDBValue();
                    }
                    abnormal = bo.getProcResult().isAbnormal();

                } else if (eisMessageId.equals(AirconTemptSetupValGetReplyMsgBO.MESSAGE_ID.getValue())) {

                    AirconTemptSetupValGetReplyMsgBO bo = (AirconTemptSetupValGetReplyMsgBO) recvBo;
                    seigyoGid = bo.getSeigyoGid().getValue();
                    if (bo.getErrCd().getValue() >= 8000) {
                        errCd = bo.getErrCd().toString();
                    } else {
                        errCd = bo.getErrCd().toDBValue();
                    }
                    abnormal = bo.getProcResult().isAbnormal();

                } else if (eisMessageId.equals(AirconTemptSetupValChgReplyMsgBO.MESSAGE_ID.getValue())) {

                    AirconTemptSetupValChgReplyMsgBO bo = (AirconTemptSetupValChgReplyMsgBO) recvBo;
                    seigyoGid = bo.getSeigyoGid().getValue();
                    if (bo.getErrCd().getValue() >= 8000) {
                        errCd = bo.getErrCd().toString();
                    } else {
                        errCd = bo.getErrCd().toDBValue();
                    }
                    abnormal = bo.getProcResult().isAbnormal();

                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("想定外！ " + this.getClass().getName());
                    }
                }
                if (abnormal) {
                    // 制御依頼残情報の削除
                    CtrlReqRemainderInfoDeleteBO bo = new CtrlReqRemainderInfoDeleteBO();
                    CtrlReqRemainderInfoDeleteDAO dao = new CtrlReqRemainderInfoDeleteDAO(userId);
                    bo.setSeigyoGid(seigyoGid);
                    dao.delete(conn, bo);

                    // エラーログ出力
                    SelectClause select = new SelectClause();
                    WhereClause where = new WhereClause();
                    HintClause hint = new HintClause();
                    hint.setComment(HINT_SEL);
                    select.column("A_MESSAGE_NYU");
                    where.stringColumn("A_ERROR_CD").equal(errCd);
                    Collection ret = SimpleSQLExecuter.select(conn, "E_ERROR", select, where, hint);
                    String messageNyu = (String) ((HashMap) ret.iterator().next()).get("A_MESSAGE_NYU");
                    RemoteCtrlLogUtil.writeAbnormalLog(FUNCTION_NAME, userId, messageNyu);
                    return;
                }

                // 温度取得繰り返し処理(※削除対象情報を取得)
                CtrlReqDeleteTargetGetBO ctrlReqDeleteTargetGetBO = repeatTemptGet(conn, seigyoGid, userId);

                // CWK2-0083SP 削除開始
                // // 制御依頼情報の削除
                // CtrlReqInfoDeleteBO bo = new CtrlReqInfoDeleteBO();
                // CtrlReqInfoDeleteDAO dao = new CtrlReqInfoDeleteDAO(userId);
                // bo.setSeigyoGid(seigyoGid);
                // bo.setIraiStsCd(IraiStsCdConstants.FIN);
                // dao.delete(conn, bo);

                // // 制御依頼情報(不要)の削除
                // WhereClause where = new WhereClause();
                // HintClause hint = new HintClause();
                // hint.setComment(HINT_DEL);
                // where.stringColumn("A_SOTI_ID").equal(ctrlReqDeleteTargetGetBO.getSotiId());
                // where.longColumn("A_SEIGYO_GID").notEqual(seigyoGid);
                // SimpleSQLExecuter.delete(conn, "E_SEIGYO_REQ", where, hint);
                // CWK2-0083SP 削除終了

                // CWK2-0083SP 追加開始
                if (ctrlReqDeleteTargetGetBO.getOndId() != NullValueConstants.LONG_NULL
                        && ctrlReqDeleteTargetGetBO.getContlKbn() == ContlKbnCdConstants.TEMPT_GET) {
                    if (ctrlReqDeleteTargetGetBO.getEnkseId() != NullValueConstants.LONG_NULL) {

                        // 制御依頼日時
                        String seigyoMdt = SequenceSeigyoMdt.getSeigyoMdt(conn,
                                seigyoGid, ctrlReqDeleteTargetGetBO.getContlKbn(), null);

                        // 制御依頼情報登録
                        CtrlReqInfoEntryBO insBo = new CtrlReqInfoEntryBO();
                        CtrlReqInfoEntryDAO insDao = new CtrlReqInfoEntryDAO(userId);
                        insBo.setSeigyoGid(seigyoGid);
                        insBo.setSeigyoMdt(seigyoMdt);
                        insBo.setContlKbn(ctrlReqDeleteTargetGetBO.getContlKbn());
                        insBo.setEnkseId(ctrlReqDeleteTargetGetBO.getEnkseId());
                        insBo.setMacsSeigyosId(ctrlReqDeleteTargetGetBO.getMacsSeigyosId());
                        insBo.setYoukyukId(ctrlReqDeleteTargetGetBO.getYoukyukId());
                        insBo.setWebSikibetu(ctrlReqDeleteTargetGetBO.getWebSikibetu());
                        insBo.setSotiId(ctrlReqDeleteTargetGetBO.getSotiId());
                        insBo.setReUaNo(ctrlReqDeleteTargetGetBO.getReUaNo());
                        insBo.setSerialChNo(ctrlReqDeleteTargetGetBO.getSerialChNo());
                        insBo.setZoneNo(ctrlReqDeleteTargetGetBO.getZoneNo());
                        insBo.setUnitNo(ctrlReqDeleteTargetGetBO.getUnitNo());
                        insBo.setOndoSet(ctrlReqDeleteTargetGetBO.getOndoSet());
                        insBo.setShoriNo(ctrlReqDeleteTargetGetBO.getShoriNo());
                        insBo.setTextNo(ctrlReqDeleteTargetGetBO.getTextNo());
                        insBo.setUketuke(ctrlReqDeleteTargetGetBO.getUketuke());
                        insBo.setIraiStsCd(IraiStsCdConstants.CONNECTION);
                        insBo.setRecUpdateId(userId);
                        insDao.insert(conn, insBo);

                    } else {

                        if (MHH.isDebug()) {
                            MHH.debug("制御依頼情報（全て）削除");
                        }
                        // 制御依頼情報（全て）の削除を行う
                        WhereClause where = new WhereClause();
                        HintClause hint = new HintClause();
                        hint.setComment(HINT_DEL);
                        where.stringColumn("A_SOTI_ID").equal(ctrlReqDeleteTargetGetBO.getSotiId());
                        where.longColumn("A_SEIGYO_GID").equal(seigyoGid);
                        SimpleSQLExecuter.delete(conn, "E_SEIGYO_REQ", where, hint);
                    }
                }

                // 制御依頼情報（正常）の削除
                CtrlReqInfoDeleteBO delBo = new CtrlReqInfoDeleteBO();
                CtrlReqInfoDeleteDAO delDao = new CtrlReqInfoDeleteDAO(userId);
                delBo.setSeigyoGid(seigyoGid);
                delBo.setIraiStsCd(IraiStsCdConstants.FIN);
                finCnt = delDao.delete(conn, delBo);
                if (MHH.isDebug()) {
                    MHH.debug("制御依頼情報（完了）削除件数 : " + finCnt);
                }
                // CWK2-0083SP 追加終了
            }

            // 遠隔制御レコード検索結果
            Iterator it = null;
            // 遠隔制御処理レコード
            CtrlReqInfoNextInfoGetBO row = new CtrlReqInfoNextInfoGetBO();

            // CWK2-0083SP 削除開始
            // // 遠隔制御Enから次の遠隔制御レコードを取得します
            // //   制御依頼日時(A_SEIGYO_MDT)の日時分秒を見て、現在時刻より大きければ処理を待ちます
            // //   予期せぬ事象による無限ループを避けるためiの最大値を指定しています
            // for (int i = 0; i < (ondoGetInterval * 2) / seigyoReqSelectInterval; i++) {
            // CWK2-0083SP 削除終了

                // 制御依頼の次処理情報の取得
                CtrlReqInfoNextInfoGetBO bo = new CtrlReqInfoNextInfoGetBO();
                CtrlReqInfoNextInfoGetDAO dao = new CtrlReqInfoNextInfoGetDAO(userId);
                bo.setSeigyoGid(seigyoGid);
                bo.setIraiStsCd(IraiStsCdConstants.CONNECTION);
                it = dao.select(conn, bo).iterator();

                // 遠隔制御Enに制御依頼グループIDでの検索結果が0件の場合、処理を返します。
                if (!it.hasNext()) {
                    return;
                }

                // 1レコードのみ取得(1応答に対して複数送信はNG)
                row = (CtrlReqInfoNextInfoGetBO) it.next();

            // CWK2-0083SP 削除開始
            //     // 選択された制御依頼Enの制御依頼日時から年月日時分秒を取得します
            //     String seigyoDateTime = row.getSeigyoMdt().substring(0, 12);
            //     // 現在時刻を取得します
            //     SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyMMddHHmmss");
            //     String nowDateTime = simpleDateFormat.format(new java.util.Date());
            //     // 検索結果の制御依頼日時(A_SEIGYO_MDT)の年月日時分秒が現在時刻より大きい場合、
            //     //   遠隔制御Enレコード検索タイマ間隔待ちます
            //     if (nowDateTime.compareTo(seigyoDateTime) >= 0) {
            //         // 現在時刻 > 制御依頼日時 の場合、ループを抜けて次の処理を行います
            //         break;
            //     }

            //     try {
            //         if (MHH.isDebug()) {
            //             MHH.debug("MACS温度取得タイマによる待機[" + i + "]回目");
            //             MHH.debug("現在年月日時分秒：" + nowDateTime);
            //             MHH.debug("次回温度取得処理年月日時分秒：" + seigyoDateTime);
            //         }
            //         // スリープさせます(遠隔制御Enレコード検索タイマ間隔)
            //         Thread.sleep(seigyoReqSelectInterval * 1000);
            //     } catch (InterruptedException e) {
            //     }
            // }

            // RemoteCtrlSendCommonBO paramBo = new RemoteCtrlSendCommonBO();
            // paramBo.setSeigyoGid(row.getSeigyoGid());
            // paramBo.setEnkseId(row.getEnkseId());
            // paramBo.setContlKbn(row.getContlKbn());
            // paramBo.setPersonalUserId(personalUserId);
            // paramBo.setOpcSbtCd(opcSbtCd);

            // bcAction(conn, context, paramBo, row.getContlKbn());
            // CWK2-0083SP 削除終了

            // CWK2-0083SP 追加開始
            // タスク実行間隔取得
            int actInterval = 0;
            if (finCnt > 0) {
                // 制御依頼Enの完了削除件数があった場合
                // 汎用コードマスタから待ち合わせ間隔を取得する
                actInterval = MultipurpCodeManager.getTimerProperty(conn,
                        MultipurpCodeManager.MACS_ONDO_GET_INTERVAL,
                        CODEPROP_ZERO,
                        MultipurpCodeManager.CODE_PROP1,
                        DEFAULT_ONDO_GET_INTERVAL);
            } else {
                actInterval = 0;
            }

            if (MHH.isDebug()) {
                MHH.debug("タスク実行間隔 : " + actInterval);
            }

            // 登録するタスク情報を編集する
            CtrlWaitTimeoutBO timerBo = new CtrlWaitTimeoutBO();
            timerBo.setOpcSbtCd(opcSbtCd);
            timerBo.setSeigyoGid(seigyoGid);
            timerBo.setPersonalUserId(personalUserId);
            timerBo.setUserId(personalUserId);
            timerBo.setActInterval(actInterval);

            context.put(CtrlWaitTimeoutBO.PARAM_KEY, timerBo);
            // CWK2-0083SP 追加終了

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

    }

    // CWK2-0083SP 削除開始
    // /**
    //  * <p>[概 要] 各処理を呼び出します。</p>
    //  * <p>[詳 細] 特にありません。</p>
    //  * <p>[備 考] 特にありません。</p>
    //  * @param conn DBConnection オブジェクト
    //  * @param context 共有オブジェクト格納オブジェクト
    //  * @param bo ビジネスオブジェクト
    //  * @param contlKbn 制御区分CD
    //  * @throws BusinessComponentException 制御依頼実行処理に失敗した場合
    //  * @throws EscapeBusinessComponentException 制御依頼実行処理に失敗した場合
    //  */
    // private void bcAction(DBConnection conn, BusinessComponentContext context,
    //                 RemoteCtrlSendCommonBO bo, int contlKbn)
    //                 throws BusinessComponentException, EscapeBusinessComponentException {

    //     context.put(RemoteCtrlSendCommonBO.PARAM_KEY, bo);

    //     IBusinessComponent bc = null;
    //     switch (contlKbn) {
    //         case ContlKbnCdConstants.RELAY:
    //             bc = new GeneralEquipRemoteCtrlBC(context);
    //             break;
    //         case ContlKbnCdConstants.SERIAL:
    //             bc = new GeneralEquipRemoteCtrlBC(context);
    //             break;
    //         case ContlKbnCdConstants.SERIAL_MACS:
    //             bc = new AirconSerialCtrlBC(context);
    //             break;
    //         case ContlKbnCdConstants.TEMPT_GET:
    //             bc = new AirconTemptSetupValGetBC(context);
    //             break;
    //         case ContlKbnCdConstants.TEMPT_CHANGE:
    //             bc = new AirconTemptSetupValChgBC(context);
    //             break;
    //         default:
    //             if (MHH.isDebug()) {
    //                 MHH.debug("想定外！" + this.getClass().getName());
    //             }
    //             break;
    //     }
    //     bc.action();
    // }
    // CWK2-0083SP 削除終了

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        String userId = null;
        if (req != null) {
            userId = req.getUserId();
        } else {
            AbstractNodeMessage node = (AbstractNodeMessage) context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
            userId = node.getUserId();
        }
        RemoteCtrlLogUtil.writeEndLog(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 温度取得繰り返し処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param seigyoGid 制御依頼グループID
     * @param userId ユーザID
     * @return 削除対象情報
     * @throws EscapeBusinessComponentException 制御依頼実行処理に失敗した場合
     * @throws BusinessComponentException 制御依頼日時取得処理に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private CtrlReqDeleteTargetGetBO repeatTemptGet(DBConnection conn, long seigyoGid, String userId)
                    throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // 削除対象情報の取得
        CtrlReqDeleteTargetGetBO bo = new CtrlReqDeleteTargetGetBO();
        CtrlReqDeleteTargetGetDAO dao = new CtrlReqDeleteTargetGetDAO(userId);
        bo.setSeigyoGid(seigyoGid);
        bo.setIraiStsCd(IraiStsCdConstants.FIN);
        bo.setYoukyuSbt(YoukyuSbtConstants.REMOTE_CONTROL);

        Collection ret = dao.select(conn, bo);
        if (ret.size() == 0) {
            StringBuffer keys = new StringBuffer();
            keys.append("SRQ.A_SEIGYO_GID = " + seigyoGid);
            keys.append(", SRQ.A_IRAI_STS_CD = " + IraiStsCdConstants.FIN);
            keys.append(", REQ.A_YOUKYU_SBT(+) = " + YoukyuSbtConstants.REMOTE_CONTROL);
            RemoteCtrlLogUtil.writeNoDataLog(FUNCTION_NAME, userId, "E_SEIGYO_REQ SRQ, E_REQUEST REQ",
                            keys.toString());
            throw new EscapeBusinessComponentException();
        }

        // 「温度取得」の場合は1レコードのみ取得
        Iterator it = ret.iterator();
        CtrlReqDeleteTargetGetBO row = (CtrlReqDeleteTargetGetBO) it.next();
        // CWK2-0083SP 削除開始
        // if (row.getOndId() != NullValueConstants.LONG_NULL) {
        //     if (row.getContlKbn() == ContlKbnCdConstants.TEMPT_GET) {

        //         // 制御依頼日時
        //         String seigyoMdt = SequenceSeigyoMdt.getSeigyoMdt(conn, seigyoGid, row.getContlKbn());

        //         // 制御依頼情報登録
        //         CtrlReqInfoEntryBO insBo = new CtrlReqInfoEntryBO();
        //         CtrlReqInfoEntryDAO insDao = new CtrlReqInfoEntryDAO(userId);
        //         insBo.setSeigyoGid(seigyoGid);
        //         insBo.setSeigyoMdt(seigyoMdt);
        //         insBo.setContlKbn(row.getContlKbn());
        //         insBo.setEnkseId(row.getEnkseId());
        //         insBo.setMacsSeigyosId(row.getMacsSeigyosId());
        //         insBo.setYoukyukId(row.getYoukyukId());
        //         insBo.setWebSikibetu(row.getWebSikibetu());
        //         insBo.setSotiId(row.getSotiId());
        //         insBo.setReUaNo(row.getReUaNo());
        //         insBo.setSerialChNo(row.getSerialChNo());
        //         insBo.setZoneNo(row.getZoneNo());
        //         insBo.setUnitNo(row.getUnitNo());
        //         insBo.setOndoSet(row.getOndoSet());
        //         insBo.setShoriNo(row.getShoriNo());
        //         insBo.setTextNo(row.getTextNo());
        //         insBo.setUketuke(row.getUketuke());
        //         insBo.setIraiStsCd(IraiStsCdConstants.CONNECTION);
        //         insBo.setRecUpdateId(userId);
        //         insDao.insert(conn, insBo);
        //     }
        // }
        // CWK2-0083SP 削除終了

        return row;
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
 * $Log: CtrlReqActBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
