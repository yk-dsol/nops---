package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

// CWK2-0151 SP 追加開始
import java.sql.Timestamp;
// CWK2-0151 SP 追加終了

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskPosFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.ReSikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.RelayFlgConstants;
import jp.co.ntt_f.ops.common.constants.SeigyogrpCdConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.AbstractGeneralEquipRemoteCtrlReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.BillEquipRelInfo;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlDialogMsgSetter;
// CWK2-0151 SP 追加開始
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlRsltGroup;
// CWK2-0151 SP 追加終了
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReplyScrInitInfoGetParamBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReqScrInitInfoGetParamBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.OpeStatInfoKomoku;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.SeigyoKomokuInfo;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
// v3_2-365 追加開始
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.common.SingularInfoUmGetBO;
import jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.common.SingularInfoUmGetUtil;
// v3_2-365 追加終了
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 一般設備遠隔制御設定画面初期情報取得処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/05/26 CWK2-0151 SP 対応。</p>
 * <p>[履 歴] 2006/08/08 CWK2-0087MA 対応。</p>
 * <p>[履 歴] 2007/12/10 v3_2-365 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/05/26 梅崎 聡 CWK2-0151 SP 故障対応
 * @author 2006/08/08 伊藤 正顕 CWK2-0087MA 故障対応
 * @author 2007/12/10 原口 雅則 v3_2-365 変更
 */
public final class ScrInitInfoGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ScrInitInfoGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "画面初期情報取得処理";

    /**
     * デフォルトの定間隔計測取得タイマ間隔です。
     */
    private static final int DEFAULT_REGINTMEASGET_TIMEINT = 15;

    /**
     * デフォルトの警報履歴取得タイマ間隔です。
     */
    private static final int DEFAULT_ALARMHISTORYGET_TIMEINT = 5;

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("ScrInitInfoGetBC");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(ScrInitInfoGetBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ScrInitInfoGetBC(BusinessComponentContext context) {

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

        // クライアント要求電文（共通ヘッダ）の取得
        AbstractCsMessage commonHeader = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // 画面初期情報取得要求パラメータの取得
        IReqScrInitInfoGetParamBO reqParam =
            (IReqScrInitInfoGetParamBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        String userId = commonHeader.getUserId(); // ユーザＩＤ
        String sotiId = reqParam.getSotiId(); // 監視装置ＩＤ
        int startKbn = reqParam.getStartKbn(); // 起動元区分

        // 画面初期情報取得応答パラメータの取得
        IReplyScrInitInfoGetParamBO replyParam =
            (IReplyScrInitInfoGetParamBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** " + FUNCTION_NAME + "(START) ***** [" + commonHeader.toString() + "]");
        }

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // ビル・設備関連情報の取得処理
            List billEquipRelInfoList = this.billEquipRelInfoGet(conn, userId, sotiId);
            int seigyoGrpCd = NullValueConstants.INT_NULL;
            int relayFlg = NullValueConstants.INT_NULL;
            if (billEquipRelInfoList.size() > 0) {
                replyParam.setBillEquipRelInfo((BillEquipRelInfo) billEquipRelInfoList.get(0));
                seigyoGrpCd = ((BillEquipRelInfo) billEquipRelInfoList.get(0)).getSeigyoGrpCd();
                relayFlg = ((BillEquipRelInfo) billEquipRelInfoList.get(0)).getRelayFlg();
            } else {
                //  該当データ無しの場合
                // エラー情報をクライアント応答電文へ格納
                if (startKbn == AbstractGeneralEquipRemoteCtrlReqMsgBO.STARTKBN_SCRINITDISP) {
                    // 起動元区分が"画面初期表示"の場合
                    GeneralEquipRemoteCtrlDialogMsgSetter.setDialogMessage(
                                    context,
                                    GeneralEquipRemoteCtrlDialogMsgSetter.BILLEQUIPRELINFO_NODATA_ERROR1,
                                    ProcessResultConstants.ERROR);
                } else {
                    // 起動元区分が"画面初期表示"以外の場合
                    GeneralEquipRemoteCtrlDialogMsgSetter.setDialogMessage(
                                    context,
                                    GeneralEquipRemoteCtrlDialogMsgSetter.BILLEQUIPRELINFO_NODATA_ERROR2,
                                    ProcessResultConstants.ERROR);
                }

                throw new EscapeBusinessComponentException();
            }

            // 警報関係情報の取得処理
            this.alarmRelInfoGet(conn, sotiId, replyParam);

            // v3_2-365 追加開始
            // 特異情報有無の取得処理
            this.setSingularInfoUm(conn, userId, reqParam, replyParam);
            // v3_2-365 追加終了

            if (startKbn == AbstractGeneralEquipRemoteCtrlReqMsgBO.STARTKBN_SCRINITDISP) {
                // 起動元区分が"画面初期表示"の場合

                // 遠隔制御項目リストの生成
                List seigyoKomokuInfoList = new ArrayList();

                if (seigyoGrpCd != NullValueConstants.INT_NULL && seigyoGrpCd != SeigyogrpCdConstants.SEIGYOGRP_NONE) {
                    // 制御項目情報の取得処理
                    this.ctrlItemInfoGet(context, conn, userId, sotiId, seigyoKomokuInfoList);
                }

                if (relayFlg == RelayFlgConstants.FLAG_ON) {
                    // リレー制御項目情報の取得処理
                    this.relayCtrlItemInfoGet(context, conn, userId, sotiId, seigyoKomokuInfoList);
                }

                // 遠隔制御項目情報の設定
                if (seigyoKomokuInfoList.size() > 0) {
                    // 遠隔制御項目情報データ有りの場合
                    replyParam.setSeigyoKomokuInfo(
                                    (SeigyoKomokuInfo[]) seigyoKomokuInfoList.toArray(new SeigyoKomokuInfo[0]));
                } else {
                    // 遠隔制御項目情報データ無しの場合
                    if ((seigyoGrpCd == NullValueConstants.INT_NULL
                                    || seigyoGrpCd == SeigyogrpCdConstants.SEIGYOGRP_NONE)
                                    && relayFlg == RelayFlgConstants.FLAG_OFF) {
                        // 制御設備グループCD未設定 and リレー制御有
                        GeneralEquipRemoteCtrlDialogMsgSetter.setDialogMessage(
                                        context,
                                        GeneralEquipRemoteCtrlDialogMsgSetter.BILLEQUIPRELINFO_NODATA_ERROR1,
                                        ProcessResultConstants.ERROR);
                    } else {
                        // 上記以外
                        GeneralEquipRemoteCtrlDialogMsgSetter.setDialogMessage(
                                        context,
                                        GeneralEquipRemoteCtrlDialogMsgSetter.ITEM_GET_ERROR,
                                        ProcessResultConstants.ERROR);
                    }
                    throw new EscapeBusinessComponentException();
                }

                // 定間隔計測取得タイマ間隔
                int regIntMeasGetTimeInt = MultipurpCodeManager.getTimerProperty(
                                conn,
                                MultipurpCodeManager.CONTROL_FUNC_GET_INTERVAL,
                                IReqScrInitInfoGetParamBO.REGINTMEASGET_REMOTECTRL_TIMERINT_CODEPROP,
                                MultipurpCodeManager.CODE_PROP1,
                                DEFAULT_REGINTMEASGET_TIMEINT);

                // 警報履歴取得タイマ間隔
                int alarmHistoryGetTimeInt = MultipurpCodeManager.getTimerProperty(
                                conn,
                                MultipurpCodeManager.CONTROL_FUNC_GET_INTERVAL,
                                IReqScrInitInfoGetParamBO.ALARM_HISTORY_TIMERINT_CODEPROP,
                                MultipurpCodeManager.CODE_PROP1,
                                DEFAULT_ALARMHISTORYGET_TIMEINT);

                replyParam.setRegIntMeasGetTimeInt(regIntMeasGetTimeInt);
                replyParam.setAlarmHistoryGetTimeInt(alarmHistoryGetTimeInt);

            } else if (startKbn == AbstractGeneralEquipRemoteCtrlReqMsgBO.STARTKBN_REGINTMEASGETSTATION
                            || startKbn == AbstractGeneralEquipRemoteCtrlReqMsgBO.STARTKBN_ACTBUTTONPUSH) {
                // 起動元区分が"定間隔計測取得常駐" または "実行ボタン押下" の場合

                // 要求管理ＩＤの取得
                long youkyukId = reqParam.getYoukyukId();

                // CWK2-0151 SP 追加開始
                // 前回取得日時の取得
                Timestamp beforeGetTime = reqParam.getBeforeGetTime();
                // CWK2-0151 SP 追加終了

                // 一般設備遠隔制御結果の取得処理
                // CWK2-0151 SP 修正開始
//              this.generalEquipRemoteCtrlResultGet(conn, userId, youkyukId, replyParam);
                this.generalEquipRemoteCtrlResultGet(conn, userId, youkyukId, beforeGetTime, replyParam);
                // CWK2-0151 SP 修正終了
            }

            // 運転状態情報項目の取得処理
            this.opeStatInfoKomokuGet(conn, userId, sotiId, replyParam);

            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, replyParam);

        } catch (SQLException e) {

            throw new BusinessComponentException(e.getMessage(), e);
        } finally {

            // ログ出力
            if (MHH.isDebug()) {
                AbstractCsMessage reply = (AbstractCsMessage) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                MHH.debug("***** " + FUNCTION_NAME + "(END) ***** [" + reply.toString() + "]");
            }
        }
    }


    /**
     * <p>[概 要] 警報関係情報の取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 監視装置ID
     * @param replyParam 応答パラメータ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void alarmRelInfoGet(DBConnection conn, String sotiId,
                    IReplyScrInitInfoGetParamBO replyParam) throws SQLException {

        // 各Clauseの生成
        WhereClause whereClause = new WhereClause();
        HintClause hintClauseSel = new HintClause();
        // ヒント句設定
        hintClauseSel.setComment(HINT_SEL);

        /* 入局中チェック */
        int reSikenFlg = ReSikenFlgConstants.FLAG_OFF;
        String billId = replyParam.getBillEquipRelInfo().getBillIdKikiBill();
        // 検索条件
        whereClause.stringColumn("A_BILL_ID").equal(billId);
        whereClause.intColumn("A_KEIHOUSBT_CD").equal(KeihouSbtCdConstants.RE_TESTING);
        // 処理実行
        int reSikenCount = SimpleSQLExecuter.selectCount(conn, "E_KEIHO", whereClause, hintClauseSel);
        if (reSikenCount > 0) {
            reSikenFlg = ReSikenFlgConstants.FLAG_ON;
        }
        replyParam.setBillDisp1(reSikenFlg);

        /* 警報マスク中チェック */
        int keihoMskcFlg = KeihoMskcFlgConstants.NOMAL;
        // 検索条件
        whereClause.clear();
        whereClause.stringColumn("A_BILL_ID").equal(billId);
        whereClause.intColumn("A_KEIHO_MASK_POS_FLG").equal(KeihoMskPosFlgConstants.FLG_MSK);
        // 処理実行
        int keihoMskcCount = SimpleSQLExecuter.selectCount(conn, "E_SOTI_POS_MNG", whereClause, hintClauseSel);
        if (keihoMskcCount > 0) {
            keihoMskcFlg = KeihoMskcFlgConstants.MASK;
        }
        replyParam.setBillDisp2(keihoMskcFlg);
    }


    /**
     * <p>[概 要] ビル・設備関連情報の取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param userId ユーザID
     * @param sotiId 監視装置ID
     * @return 取得結果リスト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private List billEquipRelInfoGet(DBConnection conn, String userId, String sotiId) throws SQLException {

        // ビル・設備関連情報の取得格納クラス生成
        BillEquipRelInfoGetBO bo = new BillEquipRelInfoGetBO();
        bo.setSotiId(sotiId);

        // ビル・設備関連情報取得処理の実行★DAO★
        BillEquipRelInfoGetDAO dao = new BillEquipRelInfoGetDAO(userId);
        List list = (List) dao.select(conn, bo);

        return list;
    }


    /**
     * <p>[概 要] 制御項目情報の取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param conn DBコネクション
     * @param userId ユーザID
     * @param sotiId 監視装置ID
     * @param seigyoKomokuInfoList 遠隔制御項目リスト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void ctrlItemInfoGet(BusinessComponentContext context, DBConnection conn, String userId,
                    String sotiId, List seigyoKomokuInfoList) throws SQLException, EscapeBusinessComponentException {

        // 制御項目情報の取得格納クラス生成
        CtrlItemInfoGetBO bo = new CtrlItemInfoGetBO();
        bo.setSotiId(sotiId);

        // 制御項目情報取得処理の実行
        CtrlItemInfoGetDAO dao = new CtrlItemInfoGetDAO(userId);
        List list = (List) dao.select(conn, bo);
        if (list.size() > 0) {
            // 遠隔制御項目情報の設定
            seigyoKomokuInfoList.addAll(list);
        }
    }


    /**
     * <p>[概 要] リレー制御項目情報の取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param conn DBコネクション
     * @param userId ユーザID
     * @param sotiId 監視装置ID
     * @param seigyoKomokuInfoList 遠隔制御項目リスト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void relayCtrlItemInfoGet(BusinessComponentContext context, DBConnection conn, String userId,
                    String sotiId, List seigyoKomokuInfoList) throws SQLException, EscapeBusinessComponentException {

        HintClause hintClauseSel = new HintClause();
        SelectClause selClause = new SelectClause();
        OrderByClause ordClause = new OrderByClause();
        WhereClause where = new WhereClause();

        // ヒント句の設定
        hintClauseSel.setComment(HINT_SEL);
        // 項目
        selClause.column("A_RELAY_NO");
        selClause.column("A_RELAY_NM");
        // 検索条件
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        // ソート順
        ordClause.column("A_RELAY_NO").asc();
        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_RELAY",
                selClause, where, ordClause, hintClauseSel).iterator();

        // リレー制御項目情報取得処理の実行
        while (it.hasNext()) {
            HashMap map = (HashMap) it.next();
            SeigyoKomokuInfo relayInfo = new SeigyoKomokuInfo();
            relayInfo.setContlKbn(ContlKbnCdConstants.RELAY);
            relayInfo.setSeigyoRelayNo(((BigDecimal)map.get("A_RELAY_NO")).intValue());
            relayInfo.setSeigyoKomokuNm((String)map.get("A_RELAY_NM"));
            seigyoKomokuInfoList.add(relayInfo);
        }
    }


    /**
     * <p>[概 要] 一般設備遠隔制御結果の取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param userId ユーザID
     * @param youkyukId 要求管理ID
     * @param beforeGetTime 前回取得日時
     * @param replyParam 応答パラメータ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void generalEquipRemoteCtrlResultGet(DBConnection conn, String userId,
                    // CWK2-0151 SP 修正開始
//                  long youkyukId, IReplyScrInitInfoGetParamBO replyParam) throws SQLException {
                    long youkyukId, Timestamp beforeGetTime,
                    IReplyScrInitInfoGetParamBO replyParam) throws SQLException {
                    // CWK2-0151 SP 修正終了

        // 一般設備遠隔制御結果の取得格納クラス生成
        GeneralEquipRemoteCtrlResultGetBO bo = new GeneralEquipRemoteCtrlResultGetBO();
        bo.setYoukyukId(youkyukId);

        // CWK2-0151 SP 追加開始
        // システム日付取得
        Timestamp sysdate = new Timestamp(System.currentTimeMillis());

        if (beforeGetTime == null) {
            // 前回取得日時が未設定の場合
            bo.setBeforeGetTime(sysdate);
        } else {
            // 前回取得日時が設定済の場合
            bo.setBeforeGetTime(beforeGetTime);
        }

        Timestamp maxTime = null;
        //CWK2-0087MA 削除開始
        //long maxIpanRemcontlId = NullValueConstants.LONG_NULL;
        //CWK2-0087MA 削除終了
        // CWK2-0151 SP 追加終了

        // 一般設備遠隔制御結果取得処理の実行
        GeneralEquipRemoteCtrlResultGetDAO dao = new GeneralEquipRemoteCtrlResultGetDAO(userId);

        List list = (List) dao.select(conn, bo);

        if (list.size() > 0) {
            // CWK2-0151 SP 修正開始
//          String errorCd = (String) list.get(2);
//          String seigyoFukaInfo = (String) list.get(4);
//          String messageNyu = (String) list.get(5);
//
//          // ログ出力
//          if (MHH.isDebug()) {
//              MHH.debug("エラーCD [" + errorCd + "]");
//              MHH.debug("制御不可情報 [" + seigyoFukaInfo + "]");
//              MHH.debug("メッセージ内容 [" + messageNyu + "]");
//          }
//
//          if (errorCd.equals(ErrorCdConstants.SERIAL_CONTROL_IMPOSSIBLE)) {
//              // 制御結果
//              replyParam.setCtrlRslt(errorCd);
//              // 制御エラー内容
//              String message = MessageHandlerUtil.getMessage(
//                              GeneralEquipRemoteCtrlDialogMsgSetter.REQEQUIP_UNCTRL_ERROR,
//                              new String[] {seigyoFukaInfo});
//              replyParam.setCtrlErrorNaiyo(message);
//
//          } else if (errorCd.equals(ErrorCdConstants.MURE_RES_NONE)) {
//              // 制御結果
//              replyParam.setCtrlRslt(errorCd);
//              // 制御エラー内容
//              String message = MessageHandlerUtil.getMessage(
//                              GeneralEquipRemoteCtrlDialogMsgSetter.SOTI_ABNORMAl_ERROR,
//                              new String[] {messageNyu});
//              replyParam.setCtrlErrorNaiyo(message);
//
//          } else if (!errorCd.equals(ErrorCdConstants.NORMAL)
//                          && !errorCd.equals(ErrorCdConstants.SERIAL_CONTROL_IMPOSSIBLE)) {
//              // 制御結果
//              replyParam.setCtrlRslt(errorCd);
//              // 制御エラー内容
//              String message = MessageHandlerUtil.getMessage(
//                              GeneralEquipRemoteCtrlDialogMsgSetter.REQEQUIP_ERROR,
//                              new String[] {messageNyu});
//              replyParam.setCtrlErrorNaiyo(message);
//          }

            List groupList = new ArrayList();

            for (int i = 0; i < list.size(); i++) {
                GeneralEquipRemoteCtrlResultGetBO result
                        = (GeneralEquipRemoteCtrlResultGetBO) list.get(i);

                GeneralEquipRemoteCtrlRsltGroup group = new GeneralEquipRemoteCtrlRsltGroup();

                long ipanRemcontlId = result.getIpanRemcontlId();
                String errorCd = result.getErrorCd();
                String seigyoFukaInfoNm = result.getSeigyofukainfoNm();
                String messageNyu = result.getMessageNyu();
                Timestamp time = result.getTime();

                // ログ出力
                if (MHH.isDebug()) {
                    MHH.debug("一般設備遠隔制御結果ID [" + i + "]：" + ipanRemcontlId);
                    MHH.debug("エラーCD [" + i + "]：" + errorCd);
                    MHH.debug("制御不可情報 [" + i + "]：" + seigyoFukaInfoNm);
                    MHH.debug("メッセージ内容 [" + i + "]：" + messageNyu);
                    MHH.debug("時間情報 [" + i + "]：" + time);
                }

                //CWK2-0087MA 削除開始
//                if (maxIpanRemcontlId == NullValueConstants.LONG_NULL) {
//                    maxIpanRemcontlId = ipanRemcontlId;
//                } else if (maxIpanRemcontlId < ipanRemcontlId) {
//                    maxIpanRemcontlId = ipanRemcontlId;
//                }
                //CWK2-0087MA 削除終了

                if (maxTime == null) {
                    maxTime = time;
                } else if (time.after(maxTime)) {
                    maxTime = time;
                }

                if (errorCd.equals(ErrorCdConstants.SERIAL_CONTROL_IMPOSSIBLE)) {
                    // 制御結果
                    group.setCtrlRslt(errorCd);
                    // 制御エラー内容
                    String message = MessageHandlerUtil.getMessage(
                                    GeneralEquipRemoteCtrlDialogMsgSetter.REQEQUIP_UNCTRL_ERROR,
                                    new String[] {seigyoFukaInfoNm});
                    group.setCtrlErrorNaiyo(message);
                    //CWK2-0087MA 追加開始
                    group.setTime(time);
                    //CWK2-0087MA 追加終了
                    groupList.add(group);

                } else if (errorCd.equals(ErrorCdConstants.MURE_RES_NONE)) {

                    //CWK2-0087MA 削除開始
                    //if (maxIpanRemcontlId == ipanRemcontlId) {
                    //CWK2-0087MA 削除終了
                        // 制御結果
                        group.setCtrlRslt(errorCd);
                        // 制御エラー内容
                        String message = MessageHandlerUtil.getMessage(
                                        GeneralEquipRemoteCtrlDialogMsgSetter.SOTI_ABNORMAl_ERROR,
                                        new String[] {messageNyu});
                        group.setCtrlErrorNaiyo(message);
                        //CWK2-0087MA 追加開始
                        group.setTime(time);
                        //CWK2-0087MA 追加終了
                        groupList.add(group);
                    //CWK2-0087MA 削除開始
                    //}
                    //CWK2-0087MA 削除終了

                } else if (!errorCd.equals(ErrorCdConstants.NORMAL)
                                && !errorCd.equals(ErrorCdConstants.SERIAL_CONTROL_IMPOSSIBLE)) {

                    //CWK2-0087MA 削除開始
                    //if (maxIpanRemcontlId == ipanRemcontlId) {
                    //CWK2-0087MA 削除終了
                        // 制御結果
                        group.setCtrlRslt(errorCd);
                        // 制御エラー内容
                        String message = MessageHandlerUtil.getMessage(
                                        GeneralEquipRemoteCtrlDialogMsgSetter.REQEQUIP_ERROR,
                                        new String[] {messageNyu});
                        group.setCtrlErrorNaiyo(message);
                        //CWK2-0087MA 追加開始
                        group.setTime(time);
                        //CWK2-0087MA 追加終了
                        groupList.add(group);
                    //CWK2-0087MA 削除開始
                    //}
                    //CWK2-0087MA 削除終了
                }
            }

            // 一般設備遠隔制御結果情報
            if (groupList.size() != 0) {
                replyParam.setGeneralEquipRemoteCtrlRsltGroup((GeneralEquipRemoteCtrlRsltGroup[])
                        groupList.toArray(new GeneralEquipRemoteCtrlRsltGroup[0]));
            }
            // CWK2-0151 SP 修正終了
        }

        // CWK2-0151 SP 追加開始
        // 前回取得日時
        if (maxTime == null) {
            // 検索結果なしの場合
            if (beforeGetTime == null) {
                // 前回取得日時が未設定の場合
                replyParam.setBeforeGetTime(sysdate);
            } else {
                // 前回取得日時が設定済の場合
                replyParam.setBeforeGetTime(beforeGetTime);
            }

        } else {
            // 検索結果ありの場合
            //CWK2-0087MA 修正開始
            //replyParam.setBeforeGetTime(maxTime);
            if (beforeGetTime != null && maxTime.compareTo(beforeGetTime) < 0) {
                replyParam.setBeforeGetTime(beforeGetTime);
            } else {
                replyParam.setBeforeGetTime(maxTime);
            }
            //CWK2-0087MA 修正終了
        }
        // CWK2-0151 SP 追加終了
    }


    /**
     * <p>[概 要] 運転状態情報項目の取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param userId ユーザID
     * @param sotiId 監視装置ID
     * @param replyParam 応答パラメータ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void opeStatInfoKomokuGet(DBConnection conn, String userId,
                    String sotiId, IReplyScrInitInfoGetParamBO replyParam) throws SQLException {

        // 運転状態情報項目の取得格納クラス生成
        OpeStatInfoKomokuGetBO bo = new OpeStatInfoKomokuGetBO();
        bo.setSotiId(sotiId);

        // 運転状態情報項目取得処理の実行
        OpeStatInfoKomokuGetDAO dao = new OpeStatInfoKomokuGetDAO(userId);
        List list = (List) dao.select(conn, bo);
        if (list.size() > 0) {
            replyParam.setOpeStatInfoKomoku((OpeStatInfoKomoku[]) list.toArray(new OpeStatInfoKomoku[0]));
        }
    }

    /**
     * <p>[概 要] 特異情報有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/12/10 v3_2-365 追加。</p>
     * @param conn ＤＢコネクション
     * @param userId ユーザID
     * @param reqParam 画面初期情報取得要求パラメータ
     * @param replyParam 画面初期情報取得応答パラメータ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void setSingularInfoUm(DBConnection conn, String userId,
            IReqScrInitInfoGetParamBO reqParam,
            IReplyScrInitInfoGetParamBO replyParam)
    throws SQLException {

        // パラメータ生成
        SingularInfoUmGetBO bo = new SingularInfoUmGetBO();
        bo.setUserId(userId);
        bo.setEigyoCd(replyParam.getBillEquipRelInfo().getEigyoCdKikiBill());
        bo.setScCd(replyParam.getBillEquipRelInfo().getScCdKikiBill());
        bo.setBillId(replyParam.getBillEquipRelInfo().getBillIdKikiBill());
        bo.setSotiId(reqParam.getSotiId());

        // ビル特異情報有無を取得する
        replyParam.getBillEquipRelInfo().setBillTokuiUmFlg(SingularInfoUmGetUtil.getBillSingularInfoUm(conn, bo));
        // 設備特異情報有無を取得する
        replyParam.getBillEquipRelInfo().setSotiTokuiUmFlg(SingularInfoUmGetUtil.getEquipSingularInfoUm(conn, bo));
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
 * $Log: ScrInitInfoGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
