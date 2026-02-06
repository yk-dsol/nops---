package jp.co.ntt_f.ops.operation.bizcomponent.support.alarm.systemalarmsetuplist;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComAlarmSetDelBC;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComAlarmSetDelBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.alarm.systemalarmsetuplist.SystemAlarmSetupListBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] システムアラーム設定一覧削除のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/17 CWK2-0030MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 李 昭連
 * @author 2005/08/17 藤本 勇人 CWK2-0030MA 対応
 */
public class SystemAlarmSetupListDelBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmSetupListDelBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
       = MessageHandlerUtil.getMessageHandlingHelper(SystemAlarmSetupListDelBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "システムアラーム設定一覧削除BC";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public SystemAlarmSetupListDelBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 要求電文の取得
        SystemAlarmSetupListBO req = (SystemAlarmSetupListBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // BCオブジェクトを生成
        SComAlarmSetDelBC co  = null;

        // CWK2-0030MA 削除開始
        // 取得したシステムアラームIDリストを格納するリスト生成
        //List scomSysAlmRidList = new ArrayList();
        // CWK2-0030MA 削除終了

        // 結果電文を生成
        SComAlarmSetDelBO reqSComBO = new SComAlarmSetDelBO();
        // システムアラームIDリスト取得
        List sysAlmRidlist = req.getSysAlmRidList();

        // CWK2-0030MA 修正開始
        //String sysAlmRid = null;
        //
        ////システムアラーム設定IDリスト
        //for (int i = 0; i < sysAlmRidlist.size(); i++) {
        //    sysAlmRid = (String)sysAlmRidlist.get(i);
        //    scomSysAlmRidList.add(sysAlmRid);
        //}
        //
        ////システムアラームIDリストをセット
        //reqSComBO.setSysAlmRidList(scomSysAlmRidList);
        reqSComBO.setSysAlmRidList(sysAlmRidlist);
        // CWK2-0030MA 修正終了
        // 東西ＯＰＣ別ＣＤをセット
        reqSComBO.setOpcSbtCd(req.getOpcSbtCd());
        //メッセージID格納
        reqSComBO.setMessageId(req.getMessageId());

        // 結果電文をコンポーネントコンテキストに格納
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, reqSComBO);
        co = new SComAlarmSetDelBC(context);
        co.action();

        // 結果電文をコンポーネントコンテキストに格納
        SComAlarmSetDelBO res = (SComAlarmSetDelBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        if (res.getDialogMessageId() == null && res.getDialogMessage() == null) {
            if (res.getResultCount() >= 0) {
                // 検索結果が存在すれば、正常
                req.setProcessResult(ProcessResultConstants.NORMAL);
                //削除結果格納
                req.setResultCount(res.getResultCount());

            } else {
                req.setProcessResult(ProcessResultConstants.ERROR);
                throw new EscapeBusinessComponentException();
            }
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, req);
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
 * $Log: SystemAlarmSetupListDelBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
