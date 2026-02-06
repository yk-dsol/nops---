package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrl;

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
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.AbstractGeneralEquipRemoteCtrlReqMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.EngStrgbatUntenTmInfo;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GenDuringAlarmInfo;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlDialogMsgSetter;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReplyRegIntMeasResultGetParamBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReplyRegIntMeasStartParamBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReqRegIntMeasResultGetParamBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.IReqScrInitInfoGetParamBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.RegIntMeasResultInfo;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.StrgbatNmInfo;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.common.util.db.SimpleSQLExecuterUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 定間隔計測結果取得処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/04/11 CWK2-0012SP 対応。
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/04/11 伊藤正顕 CWK2-0012 SP 故障改修
 */
public final class RegIntMeasResultGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasResultGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "定間隔計測結果取得処理";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("RegIntMeasResultGetBC");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(RegIntMeasResultGetBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RegIntMeasResultGetBC(BusinessComponentContext context) {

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
        // 定間隔計測結果取得要求パラメータの取得
        IReqRegIntMeasResultGetParamBO reqParam =
            (IReqRegIntMeasResultGetParamBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        String userId = commonHeader.getUserId(); // ユーザＩＤ
        String sotiId = reqParam.getSotiId(); // 監視装置ＩＤ

        // 画面初期情報取得要求パラメータの取得
        IReqScrInitInfoGetParamBO reqScrInitInfoGetParam =
            (IReqScrInitInfoGetParamBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // 起動元区分の取得
        int startKbn = reqScrInitInfoGetParam.getStartKbn();

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** " + FUNCTION_NAME + "(START) ***** [" + commonHeader.toString() + "]");
        }

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 定間隔計測開始応答パラメータより、計測端子フラグ、定間隔計測管理ＩＤ、要求制限有無フラグを取得
            long teikankId = NullValueConstants.LONG_NULL;
            int keisokuTansiFlg = IReplyRegIntMeasStartParamBO.KEISOKUTANSI_FLG_OFF;
            //CWK2-0012SP 行追加
            boolean requestLimitFlg = false;
            IReplyRegIntMeasStartParamBO replyRegIntMeasStartParam = null;

            if (startKbn == AbstractGeneralEquipRemoteCtrlReqMsgBO.STARTKBN_SCRINITDISP) {
                // 画面初期表示処理の場合
                // 応答電文より定間隔計測開始応答パラメータを取得
                replyRegIntMeasStartParam = (IReplyRegIntMeasStartParamBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                teikankId = replyRegIntMeasStartParam.getTeikankId();
                keisokuTansiFlg = replyRegIntMeasStartParam.getKeisokuTansiFlg();
                //CWK2-0012SP 行追加
                requestLimitFlg = replyRegIntMeasStartParam.getRequestLimitFlg();

            } else if (startKbn == AbstractGeneralEquipRemoteCtrlReqMsgBO.STARTKBN_REGINTMEASGETSTATION) {
                // 定間隔計測取得常駐処理の場合
                // クライアントからの要求電文として定間隔計測開始応答パラメータを取得
                replyRegIntMeasStartParam = (IReplyRegIntMeasStartParamBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
                keisokuTansiFlg = replyRegIntMeasStartParam.getKeisokuTansiFlg();
                //CWK2-0012SP 行追加
                requestLimitFlg = replyRegIntMeasStartParam.getRequestLimitFlg();
                if (keisokuTansiFlg == IReplyRegIntMeasStartParamBO.KEISOKUTANSI_FLG_ON) {
                    // 計測端子フラグONの場合
                    teikankId = replyRegIntMeasStartParam.getTeikankId();

                } else {
                    // 計測端子フラグOFFの場合
                    // 応答電文より定間隔計測開始応答パラメータを取得
                    replyRegIntMeasStartParam =
                        (IReplyRegIntMeasStartParamBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                    teikankId = replyRegIntMeasStartParam.getTeikankId();
                    keisokuTansiFlg = replyRegIntMeasStartParam.getKeisokuTansiFlg();
                    //CWK2-0012SP 行追加
                    requestLimitFlg = replyRegIntMeasStartParam.getRequestLimitFlg();
                }
            } else if (startKbn == AbstractGeneralEquipRemoteCtrlReqMsgBO.STARTKBN_ACTBUTTONPUSH) {
                // 実行ボタン押下処理の場合
                // クライアントからの要求電文として定間隔計測開始応答パラメータを取得
                replyRegIntMeasStartParam = (IReplyRegIntMeasStartParamBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
                teikankId = replyRegIntMeasStartParam.getTeikankId();
                keisokuTansiFlg = replyRegIntMeasStartParam.getKeisokuTansiFlg();
                //CWK2-0012SP 行追加
                requestLimitFlg = replyRegIntMeasStartParam.getRequestLimitFlg();
            }

            // 定間隔計測結果取得応答パラメータの取得
            IReplyRegIntMeasResultGetParamBO replyParam =
                (IReplyRegIntMeasResultGetParamBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

            boolean keisokuNormalFlg = false;
            //CWK2-0012SP 修正開始
//            if (keisokuTansiFlg == IReplyRegIntMeasStartParamBO.KEISOKUTANSI_FLG_ON) {
//                // 計測端子フラグONの場合
            if (!requestLimitFlg) {
                // 要求制限有無フラグOFF

                if (keisokuTansiFlg == IReplyRegIntMeasStartParamBO.KEISOKUTANSI_FLG_ON) {
                    // 計測端子フラグONの場合
                    // 定間隔計測結果の取得格納クラス生成
                    RegIntMeasResultGetBO regIntMeasResultGetBO = new RegIntMeasResultGetBO();
                    regIntMeasResultGetBO.setTeikanKId(teikankId);
                    regIntMeasResultGetBO.setSotiId(sotiId);

                    // 定間隔計測結果取得処理の実行★DAO★
                    RegIntMeasResultGetDAO regIntMeasResultGetDAO = new RegIntMeasResultGetDAO(userId);
                    List regIntMeasResultList = (List) regIntMeasResultGetDAO.select(conn, regIntMeasResultGetBO);
                    int recordCount = regIntMeasResultList.size();
                    if (recordCount > 0) {
                        for (int record = 0; record < regIntMeasResultList.size(); record++) {
                            // 定間隔計測結果取得情報
                            RegIntMeasResultInfo info = (RegIntMeasResultInfo) regIntMeasResultList.get(record);
                            int keisokuErrCd = info.getKeisokuErrCd();
                            // ログ出力
                            if (MHH.isDebug()) {
                                MHH.debug("計測値エラーCD(" + record + ") [" + keisokuErrCd + "]");
                            }

                            if (keisokuErrCd == KeisokuErrCdConstants.NORMAL
                                    || keisokuErrCd == KeisokuErrCdConstants.MEASUREMENT_BAD
                                    || keisokuErrCd == KeisokuErrCdConstants.MEASUREMENT_VALUE_TROUBLE
                                    || keisokuErrCd == KeisokuErrCdConstants.COMMUNICATION_TROUBLE) {
                                // 計測値エラーCDが(1)～(4)の場合
                                keisokuNormalFlg = true;
                            }
                        }
                        if (keisokuNormalFlg) {
                            // 計測結果にエラーCD(2)～(4)が1レコードでもある場合
                            replyParam.setRegIntMeasResultFlg(IReplyRegIntMeasResultGetParamBO.FLG_ON);
                        } else {
                            // 計測結果にエラーCD(2)～(4)が1レコードもない場合
                            replyParam.setRegIntMeasResultFlg(IReplyRegIntMeasResultGetParamBO.FLG_OFF);
                        }
                        replyParam.setRegIntMeasResultInfo(
                                    (RegIntMeasResultInfo[]) regIntMeasResultList.toArray(new RegIntMeasResultInfo[0]));

                        // コンポーネントコンテキストに定間隔計測結果取得応答パラメータをセット
                        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, replyParam);
                    } else {
                        // 該当データ無しの場合
                        // ログ出力
                        if (MHH.isDebug()) {
                            MHH.debug("定間隔計測結果取得結果 ⇒ 該当データ無し");
                        }
                        replyParam.setRegIntMeasResultFlg(IReplyRegIntMeasResultGetParamBO.FLG_OFF);
                        // エラー情報をクライアント応答電文へ格納
                        GeneralEquipRemoteCtrlDialogMsgSetter.setDialogMessage(context,
                                        GeneralEquipRemoteCtrlDialogMsgSetter.MEASURE_ERROR,
                                        ProcessResultConstants.NORMAL);
                    }
                }
            } else {
                // 要求制限有無フラグON
                replyParam.setRequestLimitFlg(requestLimitFlg);
                replyParam.setRequestLimitErrorNaiyo(
                        MessageHandlerUtil.getMessage(GeneralEquipRemoteCtrlDialogMsgSetter.REQUEST_LIMIT_ERROR));
            }
            //CWK2-0012SP 修正終了

            if (keisokuTansiFlg == IReplyRegIntMeasStartParamBO.KEISOKUTANSI_FLG_OFF || keisokuNormalFlg) {
                // 計測端子フラグOFF、又は 計測結果正常の場合

                // 発生中警報の取得格納クラス生成
                GenDuringAlarmGetBO genDuringAlarmGetBO = new GenDuringAlarmGetBO();
                genDuringAlarmGetBO.setSotiId(sotiId);

                // 発生中警報取得処理の実行★DAO★
                GenDuringAlarmGetDAO genDuringAlarmGetDAO = new GenDuringAlarmGetDAO(userId);
                List genDuringAlarmList = (List) genDuringAlarmGetDAO.select(conn,
                                genDuringAlarmGetBO);
                if (genDuringAlarmList.size() > 0) {
                    replyParam.setGenDuringAlarmFlg(IReplyRegIntMeasResultGetParamBO.FLG_ON);
                    replyParam.setGenDuringAlarmInfo(
                                    (GenDuringAlarmInfo[]) genDuringAlarmList.toArray(new GenDuringAlarmInfo[0]));

                    // コンポーネントコンテキストに定間隔計測結果取得応答パラメータをセット
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, replyParam);
                }

                // エンジン・蓄電池運転時間情報取得の取得格納クラス生成
                EngStrgbatUntenTmInfoGetBO engStrgbatUntenTmInfoGetBO = new EngStrgbatUntenTmInfoGetBO();
                engStrgbatUntenTmInfoGetBO.setSotiId(sotiId);

                // エンジン・蓄電池運転時間情報取得処理の実行★DAO★
                EngStrgbatUntenTmInfoGetDAO engStrgbatUntenTmInfoGetDAO = new EngStrgbatUntenTmInfoGetDAO(
                                userId);
                List engStrgbatUntenTmInfoList = (List) engStrgbatUntenTmInfoGetDAO.select(
                                conn, engStrgbatUntenTmInfoGetBO);
                if (engStrgbatUntenTmInfoList.size() > 0) {
                    replyParam.setEngStrgbatUntenTmInfo((EngStrgbatUntenTmInfo[])
                                    engStrgbatUntenTmInfoList.toArray(new EngStrgbatUntenTmInfo[0]));

                    // コンポーネントコンテキストに定間隔計測結果取得応答パラメータをセット
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, replyParam);
                }

                // 蓄電池名称情報の取得（Simple）
                Iterator battNmIt = this.getStrgbatNm(conn, sotiId);
                HashMap data = null;
                List strgbatNmInfoList = new ArrayList();
                while (battNmIt.hasNext()) {
                    StrgbatNmInfo rec = new StrgbatNmInfo();
                    data = (HashMap) battNmIt.next();
                    rec.setBattNm((String) data.get("A_BATT_NM"));
                    rec.setBattGoki(SimpleSQLExecuterUtil.getIntNull(data.get("A_BATT_GOKI")));
                    strgbatNmInfoList.add(rec);
                }
                if (strgbatNmInfoList.size() > 0) {
                    replyParam.setStrgbatNmInfo((StrgbatNmInfo[]) strgbatNmInfoList.toArray(new StrgbatNmInfo[0]));

                    // コンポーネントコンテキストに定間隔計測結果取得応答パラメータをセット
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, replyParam);
                }

                // コンポーネントコンテキストに定間隔計測結果取得応答パラメータをセット
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, replyParam);
            }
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
     * <p>[概 要] 蓄電池名称情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param sotiId 監視装置ＩＤ
     * @return 蓄電池名称情報
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private Iterator getStrgbatNm(DBConnection conn, String sotiId)
                    throws SQLException {

        // 各Clauseの生成
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        OrderByClause ordClause = new OrderByClause();
        HintClause hintClauseSel = new HintClause();
        // ヒント句設定
        hintClauseSel.setComment(HINT_SEL);
        // 項目
        selClause.column("A_BATT_NM");
        selClause.column("A_BATT_GOKI");
        // 検索条件
        where.stringColumn("A_SOTI_ID").equal(sotiId);
        // ソート順
        ordClause.column("A_BATT_NM").asc();
        ordClause.column("A_BATT_GOKI").asc();
        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_BATT_NM", selClause,
                        where, ordClause, hintClauseSel).iterator();
        return it;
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
 * $Log: RegIntMeasResultGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
