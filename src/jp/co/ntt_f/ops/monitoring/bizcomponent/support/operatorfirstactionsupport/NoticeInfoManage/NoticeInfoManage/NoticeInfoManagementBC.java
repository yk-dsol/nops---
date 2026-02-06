package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoManage.NoticeInfoManage;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.EnsikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.HoudenFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
//STEP3-2仕様変更対応 追加開始(Mantis0000387)
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
//STEP3-2仕様変更対応 追加終了(Mantis0000387)
import jp.co.ntt_f.ops.message.cs.common.NoticeInfoPublishBO;
import jp.co.ntt_f.ops.message.cs.common.NoticeInfoPublishListBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.publishcomm.MsgSendReqPublishingBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoTimerManage.NoticeInfoTimerManage.NoticeInfoTimerEntryBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.NoticeInfoManageTokuiBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.ResultNoticeInfoSetupCondBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.TokuiInfoUmuInputBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.BillInfoGetBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.EquipinfoGetBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.NoticeInfoPublishGetInfoBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.SelectNoticeInfoBillInfoDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.NoticeInfoCommonBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.EditInfoAlarmBO;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.SendMessageKeyConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] アラーム管理機能ビジネスコンポーネントです。</p>
 * <p>[詳 細] 対応警報分析機能から渡された警報情報のアラームタイマの登録と即時配信を行う。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6 1.6.0, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/12/28 v3_2-35 新規
 *            2008/02/15 STEP3-2仕様変更対応 変更
 *            2008/03/27 CW32-0402SI バグ修正
 *            2008/04/03 CW32-0428SI バグ修正
 *            2008/04/08 CW32-0438SI バグ修正
 *            2008/06/09 CW32-0512SI バグ修正
 *            2012/08/08 CWII-1505SI バグ修正</p>
 * <p>Copyright(c) 2007,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/28 井堀 亮佑 初版
 * @author 2008/02/15 井堀 亮佑 STEP3-2仕様変更対応
 * @author 2008/03/27 井堀 亮佑 CW32-0402SI バグ改修
 * @author 2008/04/03 井堀 亮佑 CW32-0428SI バグ改修
 * @author 2008/04/08 井堀 亮佑 CW32-0438SI バグ改修
 * @author 2008/06/09 山田 直樹 CW32-0512SI バグ改修
 * @author 2012/08/08 水野 陽一 CWII-1505SI バグ改修
 */
public class NoticeInfoManagementBC extends NoticeInfoCommonBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeInfoManagementBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム管理機能";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT1 = " INDEX(E_ALM_TAISYO_MGT E_ALM_TAISYO_MGT_N1) "
        + "<ks:NoticeInfoManagementBC.java:sel>";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT2 = "INDEX(E_ALM_TAISYO_MGT E_ALM_TAISYO_MGT_N1) "
        + "<ks:NoticeInfoManagementBC.java:sel>";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT3 =
        "INDEX(E_KIKIBILL E_KIKIBILL_N1) <ks:NoticeInfoManagementBC.java:sel>";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(NoticeInfoManagementBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public NoticeInfoManagementBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public NoticeInfoManagementBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 業務処理を実行します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws
                BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "：開始");
        }

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 対応側警報分析機能から起動される。
            EditInfoAlarmBO editBo = (EditInfoAlarmBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

            if (MHH.isDebug()) {
                MHH.debug("アラーム管理機能：" + editBo.toString());
            }

            // STEP3-2仕様変更対応 追加開始(Mantis0000387)
            // 警報に通信異常マスク中フラグがマスク状態は処理対象外とする。
            if (editBo.getTushincFlg() == TushinCFlgConstants.NORMAL) {
            // STEP3-2仕様変更対応 追加終了(Mantis0000387)

                // 発生電文の場合はアラーム登録、配信を行う。
                if (editBo.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
                    alarmGenerating(context, conn, editBo);
                // 復旧電文の場合は、アラーム対象警報管理Ｅｎより削除する。
                } else {
                    DeleteNoticeInfoTargetDAO delAlarmSetup =
                        new DeleteNoticeInfoTargetDAO(null);
                    delAlarmSetup.delete(conn, editBo);

                    if (MHH.isDebug()) {
                        MHH.debug("アラーム管理機能：削除=" + editBo.toString());
                    }
                }
            // STEP3-2仕様変更対応 追加開始(Mantis0000387)
            }
            // STEP3-2仕様変更対応 追加終了(Mantis0000387)
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "：正常終了");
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

    /**
     * <p>[概 要] 発生電文に対してアラーム登録を行い、即時配信の有無を判定し配信する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param conn DBConnection オブジェクト
     * @param editBo ビジネスオブジェクト
     * @throws SQLException データベースアクセスエラーの場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void alarmGenerating(BusinessComponentContext context,
            DBConnection conn, EditInfoAlarmBO editBo)
        throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("アラーム管理機能：発生アラーム対象判定");
        }
        // CW32-0438SI 修正開始
        // システム日時取得
        Timestamp ts = systemDateGet();
        if (MHH.isDebug()) {
            MHH.debug("アラーム管理機能：処理開始時間 " + ts.toString());
        }
        // CW32-0438SI 修正終了

        // SimpleSQLExecuterを使用し登録したアラーム対象警報管理ＥｎのタスクＩＤ取得。
        HintClause hint = new HintClause();
        hint.clear();
        hint.setComment(HINT3);

        SelectClause select = new SelectClause();
        select.clear();
        select.column("A_SISNKAI_CD");

        WhereClause where = new WhereClause();
        where.clear();
        where.stringColumn("A_BILL_ID").equal(editBo.getBillId());
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
        Iterator it = null;
        it = SimpleSQLExecuter.select(conn, "E_KIKIBILL", select, where, hint).iterator();

        int sisnkaiCd = NullValueConstants.INT_NULL;
        if (it.hasNext()) {
            HashMap data = (HashMap)it.next();
            sisnkaiCd = Integer.parseInt(String.valueOf(data.get("A_SISNKAI_CD")));
        }

        ResultNoticeInfoSetupCondBO insBO = new ResultNoticeInfoSetupCondBO();
        insBO.setSotiId(editBo.getSotiId());
        insBO.setBSisnkaiCd(sisnkaiCd);
        insBO.setSSisnkaiCd(editBo.getSisnkaiSoCd());
        insBO.setKeihousbtCd(editBo.getKeihousbtCd());
        insBO.setKeihouCd(editBo.getKeihouCd());
        insBO.setKeihoSibtCd(editBo.getKeihoSibtCd());
        insBO.setKeihoSistCd(editBo.getKeihoSistCd());
        insBO.setBillId(editBo.getBillId());
        insBO.setTaioubunruiCd(editBo.getTaioubunruiCd());

        // 警報識別ＣＤ
        int keihoSibtCd = editBo.getKeihoSibtCd();
        // 警報識別詳細ＣＤ
        int keihoSistCd = editBo.getKeihoSistCd();
        // 警報発生装置
        int noticeSoti = 0;
        // 警報識別ＣＤが「１：地気変化通知、２：計測しきい値警報、
        // ３：時間しきい値警報、４：マクロ警報」
        // 又は、警報識別ＣＤが「５：通信異常警報」且つ、
        // 警報識別詳細ＣＤが「１３：装置通信異常」又は
        // 「１４：ＳＮＭＰ装置通信異常」の場合
        if (isSotiAlarmInfo(keihoSibtCd, keihoSistCd)) {
            // 装置Ｅｎよりアラーム情報を取得
            noticeSoti = E_SOTI;
        // 警報識別ＣＤが「５：通信異常警報」且つ、
        // 警報識別詳細ＣＤが「９：ＲＥ通信異常」の場合
        } else if (isXferAlarmInfo(keihoSibtCd, keihoSistCd)) {
            // 情報転送装置Ｅｎよりアラーム情報を取得
            noticeSoti = E_XFER;
        // 警報識別ＣＤが「５：通信異常警報」且つ、
        // 警報識別詳細ＣＤが「１０：Ｓ／Ｌ‐Ｕ通信異常」、
        // 「１１：Ｍ／Ｌ‐Ｕ通信異常」、「１２：ＦＵ通信異常」の場合
        } else if (isUnitAlarmInfo(keihoSibtCd, keihoSistCd)) {
            // 情報転送装置ユニットＥｎよりアラーム情報を取得
            noticeSoti = E_XFERUNIT;
        // 警報識別ＣＤが「５：通信異常警報」且つ、
        // 警報識別詳細ＣＤが「７：基板異常、
        // ８：ＭＵＲＥ／ＩＭＲＥ通信異常」のいずれかの場合
        } else if (isCenterAlarmInfo(keihoSibtCd, keihoSistCd)) {
            // センタ接続装置Ｅｎよりアラーム情報を取得
            noticeSoti = E_CENTER_DIV;
        } else {
            if (MHH.isDebug()) {
                MHH.debug("アラーム管理処理対象外 警報識別ＣＤ" + keihoSibtCd);
                MHH.debug("アラーム管理処理対象外 警報識別詳細ＣＤ" + keihoSistCd);
            }
            return;
        }
        insBO.setProcKbnFlg(noticeSoti);
        SelectSotiGeneratingNoticeInfoDAO srchDAO = new SelectSotiGeneratingNoticeInfoDAO(null);
        ArrayList result = (ArrayList)srchDAO.select(conn, insBO);

        if (MHH.isDebug()) {
            MHH.debug("アラーム管理機能：取得アラーム情報=" + result.toString());
        }

        long tuchiTime = NullValueConstants.LONG_NULL;
        long tuchiIntv = NullValueConstants.LONG_NULL;
        int  tuchikaijo = NullValueConstants.INT_NULL;
        // 取得した件数分繰り返す。
        for (int i = 0; i < result.size(); i++) {
            GeneratingNoticeInfoGetResultBO srchBo = (GeneratingNoticeInfoGetResultBO)result.get(i);
            // 通知時間、繰り返し通知間隔、解除条件が前回処理した物と一致しないものを処理対象とする。
            if ((tuchiTime != srchBo.getAlmTuchitime())
                || (tuchiIntv !=  srchBo.getAlmTuchintv())
                || (tuchikaijo != srchBo.getAlmTuchikaijo())) {

                // 今回処理対象となった通知時間、繰り返し通知間隔、解除条件を次回判定用に退避
                tuchiTime = srchBo.getAlmTuchitime();
                tuchiIntv =  srchBo.getAlmTuchintv();
                tuchikaijo = srchBo.getAlmTuchikaijo();

                // 登録されているアラームが即時配信の場合
                if (tuchiTime == 0) {
                    // 停電、放電、遠隔監視マスクがかかっていない場合
                    if (editBo.getTidenmskcFlg() == TidenMskcFlgConstants.FLG_GENERAL
                        && editBo.getHoudenFlg() == HoudenFlgConstants.GENERAL
                        // STEP3-2仕様変更対応 変更開始(Mantis0000387)
                        // && editBo.getEnsikenFlg() == EnsikenFlgConstants.FLG_NON_TEST) {
                        && editBo.getEnsikenFlg() == EnsikenFlgConstants.FLG_NON_TEST
                        && editBo.getKeihoMskcFlg() ==  KeihoMskcFlgConstants.NOMAL) {
                        // STEP3-2仕様変更対応 変更終了(Mantis0000387)

                        // CW32-0438SI 変更開始
                        // アラーム対象警報管理Ｅｎに登録を行う。
                        // insAlarmTaisyo(conn, editBo, srchBo);
                        insAlarmTaisyo(conn, editBo, srchBo, ts);
                        // CW32-0438SI 変更終了

                        // CW32-0428SI 変更開始
                        // //即時アラーム配信処理を行う
                        // promptlyNoticeInfoSend(context, conn, editBo, srchBo);
                        // //アラームタイマ管理機能呼出処理を行う。
                        // noticeInfoTimerManageCall(context, conn, editBo, srchBo);

                        //BC内でCOMMITを行う為、アラームタイマ管理機能呼出処理を先に行う。
                        //アラームタイマ管理機能呼出処理を行う。
                        noticeInfoTimerManageCall(context, conn, editBo, srchBo);
                        // CW32-0438SI 変更開始
                        // 即時アラーム配信処理を行う
                        promptlyNoticeInfoSend(context, conn, editBo, srchBo, ts);
                        // CW32-0438SI 変更終了
                        // CW32-0428SI 変更終了
                    // 停電、放電、遠隔監視いずれかのマスクがかかっている場合
                    } else {
                        // 繰り返し時間が設定されているものを処理対象にする。
                        if (tuchiIntv != 0) {
                            // CW32-0438SI 変更開始
                            // // アラーム対象警報管理Ｅｎに登録を行う。
                            // insAlarmTaisyo(conn, editBo, srchBo);
                            insAlarmTaisyo(conn, editBo, srchBo, ts);
                            // CW32-0438SI 変更終了
                            //アラームタイマ管理機能呼出処理を行う。
                            noticeInfoTimerManageCall(context, conn, editBo, srchBo);
                        }
                    }
                // 登録されているアラームが即時配信でない場合
                } else {
                    // アラーム対象警報管理Ｅｎに登録を行う。
                    // CW32-0438SI 変更開始
                    // insAlarmTaisyo(conn, editBo, srchBo);
                    insAlarmTaisyo(conn, editBo, srchBo, ts);
                    // CW32-0438SI 変更終了
                    //アラームタイマ管理機能呼出処理を行う。
                    noticeInfoTimerManageCall(context, conn, editBo, srchBo);
                }
            }
        }
    }

    /**
     * <p>[概 要] アラームタイマ管理機能呼出処理を実施する</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param conn DBConnection オブジェクト
     * @param bo アラーム情報ビジネスオブジェクト
     * @param srchBo 発生アラーム取得結果情報ビジネスオブジェクト
     * @throws SQLException データベースアクセスエラーの場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void noticeInfoTimerManageCall(BusinessComponentContext context,
                DBConnection conn, EditInfoAlarmBO bo, GeneratingNoticeInfoGetResultBO srchBo)
            throws SQLException, BusinessComponentException  , EscapeBusinessComponentException {

        // 開始ログを出力する
        if (MHH.isDebug()) {
            MHH.debug("アラーム管理機能：アラームタイマ管理機能呼出");
            MHH.debug("アラームＩＤ＝" + srchBo.getAlarmId());
        }
        // SimpleSQLExecuterを使用し同一アラームタイマ存在チェック処理を行う
        HintClause hint = new HintClause();
        hint.clear();
        hint.setComment(HINT1);

        WhereClause where = new WhereClause();
        where.clear();
        where.longColumn("A_ALM_ID").equal(srchBo.getAlarmId());
        int count = SimpleSQLExecuter.selectCount(conn, "E_ALM_TIMER",  where, hint);

        if (MHH.isDebug()) {
            MHH.debug("アラーム管理：同一アラームタイマ存在チェック＝" + count);
        }
        if (count == 0) {
            // アラームタイマ管理機能に引き渡すデータを作成する。
            NoticeInfoGetBO setBo = new NoticeInfoGetBO();
            setBo.setNoticeInfoId(srchBo.getAlarmId());
            setBo.setKeihoId(bo.getKeihoId());
            setBo.setOpcSbtCd(bo.getOpcSbtCd());
            context.put(NoticeInfoGetBO.MAPPING_KEY, setBo);

            // アラームタイマ管理機能起動。
            IBusinessComponent bc = null;
            bc = new NoticeInfoTimerEntryBC(context);
            bc.action();
        }
        return;
    }

    /**
     * <p>[概 要] 即時アラーム配信処理を実施する</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2012/08/08 CWII-1505SIバグ修正。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param conn DBConnection オブジェクト
     * @param bo アラーム情報ビジネスオブジェクト
     * @param srchBo 発生アラーム取得結果情報ビジネスオブジェクト
     * @param ts 処理開始日時
     * @throws SQLException データベースアクセスエラーの場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    // CW32-0438SI 変更開始
    // private void promptlyNoticeInfoSend(BusinessComponentContext context,
    //         DBConnection conn, EditInfoAlarmBO bo, GeneratingNoticeInfoGetResultBO srchBo)
    private void promptlyNoticeInfoSend(BusinessComponentContext context,
            DBConnection conn, EditInfoAlarmBO bo, GeneratingNoticeInfoGetResultBO srchBo, Timestamp ts)
    // CW32-0438SI 変更開始
        throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("アラーム管理機能：即時アラーム配信処理");
        }
        // CW32-0438SI 削除開始
        // // システム日時取得
        // Timestamp ts = systemDateGet();
        // CW32-0438SI 削除終了

        // SimpleSQLExecuterを使用し登録したアラーム対象警報管理ＥｎのタスクＩＤ取得。
        HintClause hint = new HintClause();
        hint.clear();
        hint.setComment(HINT2);

        SelectClause select = new SelectClause();
        select.clear();
        select.column("A_ALM_TAISYO_ID");

        WhereClause where = new WhereClause();
        where.clear();
        where.longColumn("A_ALM_ID").equal(srchBo.getAlarmId());
        where.stringColumn("A_BILL_ID").equal(bo.getBillId());
        where.longColumn("A_KEIHO_ID").equal(bo.getKeihoId());
        Iterator it = null;
        it = SimpleSQLExecuter.select(conn, "E_ALM_TAISYO_MGT ", select, where, hint).iterator();

        long almTaisyoId = NullValueConstants.LONG_NULL;
        if (it.hasNext()) {
            HashMap data = (HashMap)it.next();
            // CWII-1505 SI 修正行
            // almTaisyoId = Integer.parseInt(String.valueOf(data.get("A_ALM_TAISYO_ID")));
            almTaisyoId = Long.parseLong(String.valueOf(data.get("A_ALM_TAISYO_ID")));
        }

        // 警報のビル情報を取得。
        ArrayList billResult = null;
        SelectNoticeInfoBillInfoDAO billDAO = new SelectNoticeInfoBillInfoDAO(null);
        billResult = (ArrayList)billDAO.select(conn, bo);
        if (billResult.isEmpty()) {
            if (MHH.isDebug()) {
                MHH.debug("アラーム管理機能：警報のビル情報なし");
            }
            return;
        }

        BillInfoGetBO billinfoBo = (BillInfoGetBO)billResult.get(0);

        // 装置情報取得処理を行う。
        EquipinfoGetBO sotiinfoBO = sotiInfoGet(conn, bo);
        if (sotiinfoBO == null) {
            if (MHH.isDebug()) {
                MHH.debug("アラーム管理機能：装置情報なし");
            }
            return;
        }

        TokuiInfoUmuInputBO tokuiInput = new TokuiInfoUmuInputBO();
        tokuiInput.setBillId(bo.getBillId());
        tokuiInput.setEigyoCd(bo.getEigyoCd());
        tokuiInput.setScCd(bo.getScCd());
        tokuiInput.setSotiId(bo.getSotiId());
        tokuiInput.setKeihouCd(bo.getKeihouCd());
        tokuiInput.setKeihousbtCd(bo.getKeihousbtCd());
        tokuiInput.setKeihoSistCd(bo.getKeihoSistCd());
        tokuiInput.setKeihoSibtCd(bo.getKeihoSibtCd());

        // 特異情報取得処理を行う。
        NoticeInfoManageTokuiBO tokuiinfoBo  = tokuiInfoGet(conn, tokuiInput);

        // 警報配信先ビルの取得。
        ArrayList haishinResult = null;
        SelectNoticeInfoPublishGetDAO haishinDAO = new SelectNoticeInfoPublishGetDAO(null);
        haishinResult = (ArrayList)haishinDAO.select(conn, bo);
        // CW32-0402SI 変更開始
        // if (haishinResult.isEmpty()) {
        //     if (MHH.isDebug()) {
        //         MHH.debug("アラーム管理機能：警報配信先ビル情報なし");
        //     }
        //     return;
        // }
        // NoticeInfoPublishGetInfoBO haishinBo = (NoticeInfoPublishGetInfoBO)haishinResult.get(0);
        NoticeInfoPublishGetInfoBO haishinBo = new NoticeInfoPublishGetInfoBO();
        if (haishinResult.isEmpty()) {
            // ピンポイント端末の場合はnullを設定
            haishinBo.setTermGid(NullValueConstants.LONG_NULL);
        } else {
            // 監視端末の場合はDAOの取得結果を設定
            haishinBo = (NoticeInfoPublishGetInfoBO)haishinResult.get(0);
        }
        if (MHH.isDebug()) {
            MHH.debug("アラーム管理機能：端末グループ情報【" + haishinBo.getTermGid() + "】");
        }
        // CW32-0402SI 変更終了

        // アラーム配信電文を作成
        NoticeInfoPublishBO obo = new NoticeInfoPublishBO();
        // アラーム配信電文警報情報を作成
        NoticeInfoPublishListBO grpBo = new NoticeInfoPublishListBO();

        obo.setMessageId(NoticeInfoPublishBO.MONITORING_MESSAGE_ID);       // 電文ＩＤを設定
        obo.setSenderFunctionId(FunctionConstants.NOTICEINFO_MANAGE_ID);   // 機能ＩＤを設定
        obo.setSenderFunctionName(FunctionConstants.NOTICEINFO_MANAGE_NM); // 機能名称を設定
        obo.setOpcSbtCd(bo.getOpcSbtCd());                                 // 東西ＯＣＰコードを設定

        // アラーム配信電文共通部を設定
        obo.setAlarmID(srchBo.getAlarmId());
        obo.setAlarmNM(srchBo.getAlarmNm());
        obo.setNoticeTime(ts);
        obo.setNoticeIntv(srchBo.getAlmTuchintv());
        obo.setTermTuchi(srchBo.getTermTuchi());
        obo.setContactSaki(srchBo.getRenrakuNm());
        obo.setNotifyContents(srchBo.getAlmNaiyo());
        obo.setTermGID(haishinBo.getTermGid());

        // アラーム配信電文警報部を設定
        grpBo.setTaisyoID(almTaisyoId);
        grpBo.setKeihoID(bo.getKeihoId());
        grpBo.setEigyoCD(bo.getEigyoCd());
        grpBo.setEigyoNM(billinfoBo.getEisyoNm());
        grpBo.setScCD(bo.getScCd());
        grpBo.setScNM(billinfoBo.getScNm());
        grpBo.setBillID(bo.getBillId());
        grpBo.setBillNM(billinfoBo.getBillNm());
        grpBo.setBillKNM(billinfoBo.getBillKnm());
        grpBo.setBillRank(billinfoBo.getBillRank());
        grpBo.setBillsisanNM(billinfoBo.getSisanNm());
        grpBo.setBillTokui(tokuiinfoBo.getBillTokui());
        grpBo.setFloorCD(bo.getFloorCd());
        grpBo.setFloorNM(bo.getFloorNm());
        grpBo.setKikiCD(sotiinfoBO.getKikiCd());
        grpBo.setSotiID(bo.getSotiId());
        grpBo.setSotinameCOM(sotiinfoBO.getSotinmKyoyu());
        grpBo.setSotiName(sotiinfoBO.getSotinmKobetu());
        grpBo.setGoKi(sotiinfoBO.getSotiGoki());
        grpBo.setSotisisanNM(sotiinfoBO.getSisannmSoti());
        grpBo.setSotiTokui(tokuiinfoBo.getSotiTokui());
        grpBo.setKeihousbtCD(bo.getKeihousbtCd());
        grpBo.setKeihousbtNM(bo.getKeihousbtNm());
        grpBo.setKeihouCD(bo.getKeihouCd());
        grpBo.setKeihouNM(bo.getKeihouNm());
        grpBo.setKeihoTokui(tokuiinfoBo.getKeihoTokui());
        grpBo.setNoticeTime(ts);
        obo.addNoticeInfoPublishList(grpBo);

        if (MHH.isDebug()) {
            MHH.debug("アラーム管理機能：送信電文=" + obo.toString());
        }
        // CW32-0428SI 追加開始
        // 配信サーバのアラーム簡易しきい値配信処理で
        // INSERTしたデータを参照する為、送信前にCOMMITを行う。
        conn.commit();
        // CW32-0428SI 追加終了

        // 配信サーバへ電文を送信
        sendToPublishingServer(obo);
    }

    /**
     * <p>[概 要] アラーム対象警報管理Ｅｎに登録を行う</p>
     * <p>[詳 細] 特にありません。
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo アラーム情報ビジネスオブジェクト
     * @param srchBo 発生アラーム取得結果情報ビジネスオブジェクト
     * @param ts 処理開始日時
     * @throws SQLException データベースアクセスエラーの場合
     */
    // CW32-0438SI 変更開始
    // public void insAlarmTaisyo(DBConnection conn,
    //         EditInfoAlarmBO bo, GeneratingNoticeInfoGetResultBO srchBo)
    public void insAlarmTaisyo(DBConnection conn,
            EditInfoAlarmBO bo, GeneratingNoticeInfoGetResultBO srchBo, Timestamp ts)
    // CW32-0438SI 変更終了
           throws SQLException {
        // アラーム対象警報管理Ｅｎに登録を行う。
        NoticeInfoTargetManageEntryBO insBo = new NoticeInfoTargetManageEntryBO();
        insBo.setAlarmId(srchBo.getAlarmId());
        insBo.setBillId(bo.getBillId());
        insBo.setKeihoId(bo.getKeihoId());
        //通知日時の加算（通知開始時間加算）
        // CW32-0428SI 変更開始
        // Timestamp almTuchitime = systemDateAdd(srchBo.getAlmTuchitime());
        Timestamp almTuchitime;
        // アラーム通知時間が０（即時）だった場合に１分を加算する。
        // それ以外の値の場合は取得した値を加算する。
        if (srchBo.getAlmTuchitime() == 0) {
            // CW32-0438SI 変更開始
            // almTuchitime = systemDateAdd(1);
            almTuchitime = systemDateAdd(1, ts);
            // CW32-0438SI 変更終了
        } else {
            // CW32-0438SI 変更開始
            // almTuchitime = systemDateAdd(srchBo.getAlmTuchitime());
            almTuchitime = systemDateAdd(srchBo.getAlmTuchitime(), ts);
            // CW32-0438SI 変更終了
        }
        // CW32-0428SI 変更終了
        insBo.setTuchiTime(almTuchitime);
        //登録日時の加算(１分加算固定）
        // CW32-0438SI 変更開始
        // Timestamp entTtime = systemDateAdd(1);
        // CW32-0512SI 変更行
        //Timestamp entTtime = systemDateAdd(1, ts);
        Timestamp entTtime = ts;
        // CW32-0438SI 変更終了
        insBo.setEntTime(entTtime);
        IInsertDataAccessObject insAlarm = new InsertNoticeInfoTargetEntryDAO(null);
        insAlarm.insert(conn, insBo);

        if (MHH.isDebug()) {
            MHH.debug("アラーム管理機能：アラーム対象警報管理Ｅｎ登録=" + insBo.toString());
        }
        return;
    }
}

/*
 * $Log: NoticeInfoManagementBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
