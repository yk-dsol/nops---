package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.kannithrhldwiz.update;

import java.sql.SQLException;
import java.text.DecimalFormat;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CW32-0411 SI追加開始
import jp.co.ntt_f.ops.common.constants.KanninStsCdConstants;
// CW32-0411 SI追加終了
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.kannithrhldwiz.KanniThrhldWizResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasDispStartReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasDispStartReqMsgGroup;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasManageIdGetReplyMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasManageIdGetReplyMsgGroup;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasManageIdGetReqBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasManageIdGetReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdispoutsdconnect.RegIntMeasStartReqBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 簡易しきい値定間隔計測開始要求BCです。</p>
 * <p>[詳 細] BC呼出し。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2008/01/15 v3_2-35 新規</p>
 * <p>[履 歴] 2008/04/04 CW32-0411SI 修正</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/15 平山 剛士 初版
 * @author 2008/04/04 平山 剛士 CW32-0411SI修正
 */

public class KanniThrhldWizRegIntMeasBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniThrhldWizRegIntMeasBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易しきい値定間隔計測開始要求BC";

    /**
     * SQLエラーメッセージIDです。
     */
    private static final String SQL_ERROR = "CZ00101";

    /**
     * 端末管理IDです。
     */
    private static final String TERMID = "300.300.300.300";

    /**
     * 管理しきい値管理IDフォーマット用です。
     */
    private static final String ZERO_FORMAT = "0000000000000000";

    /**
     * 画面IDです。
     */
    private static final String GAMEN_ID = "M020200";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(KanniThrhldWizUpdBC.class);

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "KanniThrhldWizRegIntMeasBC";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public KanniThrhldWizRegIntMeasBC(BusinessComponentContext context) {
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

        // クライアント要求電文の取得
        KanniThrhldWizReqBO req = (KanniThrhldWizReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        KanniThrhldWizResBO res = new KanniThrhldWizResBO(req);

        // CW32-0411 SI修正開始
        // 簡易しきい値ステータスCDの設定（初期値0を設定）
        res.getResultEnData().setKanninStsCd(KanninStsCdConstants.NORMAL);
        // CW32-0411 SI修正終了

        // 定間隔計測管理ID取得要求電文の取得
        RegIntMeasManageIdGetReqMsgBO reqBO = new RegIntMeasManageIdGetReqMsgBO(req);

        // 定間隔計測要求フラグに0を設定する
        int flg = KanniThrhldWizResBO.PROCRESULT_OK;

        try {
            //コネクションの取得をします。
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            /**
             * 定間隔管理ID取得処理
             */
            // 個人氏名（漢字）
            reqBO.setPersonalUserName(null);
            // 会社
            reqBO.setCompanyNm(null);
            // 部署
            reqBO.setBusyoNm(null);
            // 端末管理ID(固定値)
            reqBO.setTermId(TERMID);
            // ユーザー区分コード(固定値)
            reqBO.setUserKbnCd(11);
            // 処理結果
            reqBO.setProcessResult(null);
            // メッセージID
            reqBO.setDialogMessageId(null);
            // メッセージ
            reqBO.setDialogMessage(null);
            // セッションID
            reqBO.setSessionId(null);
            // 画面ID(簡易しきい値作成Wiz画面ID7桁+簡易しきい値管理ID下6桁)
            DecimalFormat format = new DecimalFormat(ZERO_FORMAT);
            String strKanniId = format.format(req.getKeyEnData().getKanniShikiiId());
            reqBO.setGamenId(GAMEN_ID + strKanniId.substring(strKanniId.length() - 6));
            // 保守Web識別フラグ
            reqBO.setHwebFlg(0);
            // ビルID(簡易しきい値登録要求電文のビルID)
            reqBO.setBillId(req.getKeyEnData().getBillId());
            // 遠隔制御要求管理ID
            reqBO.setRemoteCtrlReqManageId(NullValueConstants.LONG_NULL);
            // 表示画面数制限チェックフラグ
            reqBO.setDispLimChkFlg(0);

            // 設定情報をコンテキストに設定する
            context.put(RegIntMeasManageIdGetReqMsgBO.PARAM_KEY, reqBO);

            // 定間隔計測管理ID取得要求処理コンポーネント
            IBusinessComponent bc = new RegIntMeasManageIdGetReqBC(context);
            bc.action();

            // 定間隔計測管理ID取得応答電文
            RegIntMeasManageIdGetReplyMsgBO resBO = (RegIntMeasManageIdGetReplyMsgBO)
                                                context.get(RegIntMeasManageIdGetReplyMsgBO.PARAM_KEY);

            // ステータスが「正常」以外の場合
            if (resBO.getStatus() != RegIntMeasManageIdGetReplyMsgBO.PROCRESULT_NORMAL) {
                // 定間隔要求フラグを1に設定する
                flg = 1;
            }

            /**
             * 定間隔計測表示開始処理の呼出し
             */
            // 定間隔計測要求フラグが0の場合、定間隔計測表示開示要求を行う
            if (flg == 0) {

                // 対象情報転送装置数の取得
                int targetXferCnt = resBO.getGroupNum();

                // 定間隔計測開始要求電文の設定（ビルID以外の項目を要求BOよりセット）
                RegIntMeasDispStartReqMsgBO reqMsgBO = new RegIntMeasDispStartReqMsgBO(reqBO);
                // ビルID(簡易しきい値登録要求電文のビルID)
                reqMsgBO.setBillId(req.getKeyEnData().getBillId());
                // 画面ID
                reqBO.setGamenId(null);
                // 保守Web識別フラグ
                reqBO.setHwebFlg(NullValueConstants.INT_NULL);

                // 繰り返し部
                RegIntMeasDispStartReqMsgGroup[] groupList = new RegIntMeasDispStartReqMsgGroup[resBO.getGroupNum()];
                // 対象情報転送装置数分、ループ
                for (int cnt = 0; cnt < targetXferCnt; cnt++) {
                    RegIntMeasManageIdGetReplyMsgGroup group = resBO.getGroupList()[cnt];
                    groupList[cnt] = new RegIntMeasDispStartReqMsgGroup();
                    // 定間隔計測状態種別（ID払出処理結果）
                    groupList[cnt].setStatKind(group.getIdExpenProcResult());
                    // 定間隔計測管理ID
                    groupList[cnt].setTeikanKid(group.getTeikanKid());
                    // 情報転送装置ID
                    groupList[cnt].setXferId(group.getXferId());
                    // 監視装置ID
                    groupList[cnt].setSotiId(group.getSotiId());
                }
                reqMsgBO.setGroupList(groupList);
                // パラメーター格納
                context.put(RegIntMeasDispStartReqMsgBO.PARAM_KEY, reqMsgBO);

                // 定間隔計測開始を呼出す
                IBusinessComponent startReqBC = new RegIntMeasStartReqBC(context);
                startReqBC.action();

            // 定間隔計測フラグが1の場合
            } else if (flg == 1) {

                // 簡易しきい値ステータスコード変更(SimpleSQL)
                HintClause hintClause = new HintClause();
                UpdateClause upClause = new UpdateClause();
                WhereClause whereClause = new WhereClause();
                // ヒント句の設定
                hintClause.setAccessPath("INDEX(E_KANNI_THRHLD E_KANNI_THRHLD_P)");
                hintClause.setComment(DBUtil.createSelHintComment(PGNAME));

                // UPDATE句の設定
                // 定間隔計測管理ID取得で返却されたエラー内容
                upClause.intColumn("A_KANNIN_STS_CD").setValue(resBO.getErrorNaiyo());
                // 更新日時
                upClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                // 更新者
                upClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getUserId());
                // WHERE句の設定
                // 簡易しきい値管理ID
                whereClause.longColumn("A_KANNI_SHIKII_ID").equal(req.getKeyEnData().getKanniShikiiId());
                // 更新を開始
                SimpleSQLExecuter.update(conn, "E_KANNI_THRHLD", upClause, whereClause, hintClause, false);

                // CW32-0411 SI修正開始
                // 簡易しきい値ステータスCDの設定
                res.getResultEnData().setKanninStsCd(resBO.getErrorNaiyo());
                // CW32-0411 SI修正終了
            }



            // 結果正常
            res.setProcessResult(ProcessResultConstants.NORMAL);
            res.setProcResult(KanniThrhldWizResBO.PROCRESULT_OK);
        // SQLエラーの場合
        } catch (SQLException sqle) {
            // エラー電文
            res.setDialogMessageId(SQL_ERROR);
            res.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR));
            throw new EscapeBusinessComponentException();
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
        }
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + " ###### 処理開始 #####");
            MHH.debug("req:" + context.get(ICsMessage.REQUEST_MESSAGE_KEY));
        }
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("res:" + context.get(ICsMessage.RESPONSE_MESSAGE_KEY));
            MHH.debug(getFunctionName() + " ###### 処理終了 #####");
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
 * $Log: KanniThrhldWizRegIntMeasBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
