package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.initloadrequest;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.message.cs.datareflect.datareflect.datareflect.InitLoadReqBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
// 故障管理ID:0000550 追加行
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate.AddDelBillBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate.TermManageUpdateBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate.UpdateBillDetailBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate.UpdateBillInfoBO;
// CWK2-0102PT2 削除行
//import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.publishcomm.MsgSendReqPublishingBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.SendMessageKeyConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 初期ロード依頼処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/12 CWK2-0102PT2 対応。
 *            2006/11/17 CWK2-0019S後 対応。</p>
 *            2010/04/09 故障管理ID:0000550 対応。</p>
 * <p>Copyright(c) 2005, 2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 * @author 2006/09/12 鈴木 加奈 CWK2-0102PT2
 * @author 2006/09/17 鈴木 加奈 CWK2-0019S後
 * @author 2010/04/09 方 頴慧 故障管理ID:0000550 修正
 */

public class InitLoadRequestBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitLoadRequestBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(InitLoadRequestBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "初期ロード依頼処理";

    /**
     * 不正電文受信のメッセージIDです。
     */
    private static final String ERR_ABNORMAL_MSG_RECEIPT = "LZ00105";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public InitLoadRequestBC() {
        super();

    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public InitLoadRequestBC(BusinessComponentContext context) {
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

        IBusinessComponent bc;

        // 1. 初期ロード対象ビル情報、装置追加削除対象ビル情報を取得する。
        if (MHH.isDebug()) {
            MHH.debug("■1. ビルID格納電文、データ作成要求管理テーブル格納電文取得");
        }
        BillIdGetBO reqBo = (BillIdGetBO)context.get(BillIdGetBO.PARAM_KEY);
        DataSakuseiBO dataBo = (DataSakuseiBO)context.get(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);

        if (reqBo == null) {
            // 1.1 データが存在しない場合は当処理を終了する。
            if (MHH.isDebug()) {
                MHH.debug("■1.1 ビルID格納電文に該当データ無し");
            }
            return;
        }
        if (dataBo == null) {
            if (MHH.isDebug()) {
                MHH.debug("× データ作成要求管理テーブル格納電文が取得できないため、処理終了");
            }
            writeErrorLogMsg(FUNCTION_NAME, null);
            throw new EscapeBusinessComponentException();
        }

        if (MHH.isDebug()) {
            MHH.debug("□ビルID取得格納電文：" + reqBo.toString());
        }

        // 2. 端末管理更新機能呼び出しを行う。
        // 2.1 端末管理更新要求電文の編集を行う。
        if (MHH.isDebug()) {
            MHH.debug("■2.1 端末管理更新要求電文編集");
        }
        // 初期ロード対象ビル情報リスト
        List initLoadBillIdList = new ArrayList(reqBo.getInitLdbillId().values());
        // 装置追加削除対象ビル情報リスト
        List updateBillInfoList = new ArrayList();
        Map equipMap = reqBo.getEquipBillId();
        ArrayList lst = new ArrayList(equipMap.keySet());
        for (int i = 0; lst.size() > i; i++) {
            UpdateBillDetailBO detailBo = new UpdateBillDetailBO();
            detailBo.setUpdateBillId((String)lst.get(i));
            boolean[] flg = (boolean[])equipMap.get(lst.get(i));
            detailBo.setEquipAddFlg(flg[0]);
            detailBo.setEquipDelFlg(flg[1]);
            updateBillInfoList.add(detailBo);
        }
        // 故障管理ID:0000550 追加開始
        // ビル追加・削除のＢＯを取得
        AddDelBillBO addDelBillBo  = reqBo.getAddDelBillBO();
        // ビル追加・削除のビルＩＤ
        String addDelBillBiId = addDelBillBo.getBillId();
        // 故障管理ID:0000550 追加終了
        // CWK2-0019S後 追加開始
        List initLoadTermList = new ArrayList();
        if (MHH.isDebug()) {
            // 故障管理ID:0000550 変更開始
            // if (updateBillInfoList.isEmpty()) {
            if (updateBillInfoList.isEmpty() && addDelBillBiId == null) {
            // 故障管理ID:0000550 変更終了
                MHH.debug("■2.2 装置追加削除対象ビル情報リストが０件,"
                     + "かつ追加ビルＩＤ、削除ビルＩＤ両方設定されていないので、端末管理更新機能を呼び出しません。");
            }
        }
        // 故障管理ID:0000550 変更開始
        // if (!updateBillInfoList.isEmpty()) {
        if (!updateBillInfoList.isEmpty() || addDelBillBiId != null) {
        // 故障管理ID:0000550 変更終了
        // CWK2-0019S後 追加終了
            // 作成したリストを端末管理更新要求電文にセットする
            UpdateBillInfoBO bo = new UpdateBillInfoBO();
            bo.setInitLoadBillIdList(initLoadBillIdList);
            bo.setUpdateBillInfoList(updateBillInfoList);
            // 故障管理ID:0000550 追加開始
            bo.setAddDelBillBO(addDelBillBo);
            // 故障管理ID:0000550 追加終了
            if (MHH.isDebug()) {
                MHH.debug("□端末管理更新要求電文：" + bo.toString());
            }
            // 2.2 端末管理更新要求電文を格納する。
            if (MHH.isDebug()) {
                MHH.debug("■2.1 端末管理更新要求電文格納");
            }
            context.put(UpdateBillInfoBO.PARAM_KEY, bo);
            if (MHH.isDebug()) {
                MHH.debug("□格納済み端末管理更新要求電文：" + context.get(UpdateBillInfoBO.PARAM_KEY).toString());
            }
            // 2.3 端末管理更新機能呼び出しを行う。
            if (MHH.isDebug()) {
                MHH.debug("■2.2 端末管理更新機能呼び出し");
            }
            // 端末管理更新機能の呼び出しを実行します。
             bc = new TermManageUpdateBC(context);
             bc.action();

             // CWK2-0019S後 追加開始
             initLoadTermList = (List)context.get(TermManageUpdateBC.INIT_LOAD_TERM_LIST);
        }
        // CWK2-0019S後 追加終了

        // 3. 初期ロード依頼電文の送信を行う。
        // 3.1 初期ロード依頼電文の編集を行う。
        if (MHH.isDebug()) {
            MHH.debug("■3.1 初期ロード依頼電文編集");
        }
        InitLoadReqBO initLoadBo = new InitLoadReqBO();
        initLoadBo.setOpcSbtCd(dataBo.getOpcSbtCd());
        initLoadBo.setSenderFunctionId(FunctionConstants.DATA_REFLECT_ID);
        initLoadBo.setSenderFunctionName(FunctionConstants.DATA_REFLECT_NM);
        // CWK2-0019S後 修正行
        //initLoadBo.setInitLoadTermList((List)context.get(TermManageUpdateBC.INIT_LOAD_TERM_LIST));
        initLoadBo.setInitLoadTermList(initLoadTermList);
        initLoadBo.setInitLoadBillIdList(initLoadBillIdList);

        // 3.2 初期ロード依頼電文の送信を行う。
        if (MHH.isDebug()) {
            MHH.debug("■3.2 初期ロード依頼電文送信");
        }
        if (MHH.isDebug()) {
            MHH.debug("|" + FUNCTION_NAME + "|配信サーバ送信電文 >>>" + initLoadBo.toString());
        }
        context.put(SendMessageKeyConstants.PUBLISHING_SEND_MSG_KEY, initLoadBo);
        // CWK2-0102PT2 削除開始
        //// サーバ間通信機能（監視・対配信）・電文送信開始処理の実行します。
        //bc = new MsgSendReqPublishingBC(context);
        //bc.action();
        // CWK2-0102PT2 削除終了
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
     * <p>[概 要] 不正電文受信時のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     */
    private static void writeErrorLogMsg(String functionName, String userId) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_ABNORMAL_MSG_RECEIPT);
        logHelper.writeLog();
    }

}

/*
 * $Log: InitLoadRequestBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
