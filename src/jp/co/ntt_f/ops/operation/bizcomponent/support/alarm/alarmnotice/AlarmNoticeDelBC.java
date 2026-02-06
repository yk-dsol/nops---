package jp.co.ntt_f.ops.operation.bizcomponent.support.alarm.alarmnotice;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComAlarmDelBC;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComAlarmDelBO;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.alarm.alarmnotice.AlarmNoticeDelBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] アラーム設定削除のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 李 昭連
 */
public class AlarmNoticeDelBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmNoticeDelBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
       = MessageHandlerUtil.getMessageHandlingHelper(AlarmNoticeDelBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム削除コンポーネント";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public AlarmNoticeDelBC(BusinessComponentContext componentContext) {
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
        AlarmNoticeDelBO req = (AlarmNoticeDelBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // BCオブジェクトを生成
        SComAlarmDelBC co  = null;

        //アラームＩＤ生成
        String almRid = null;

        // 結果電文を生成
        SComAlarmDelBO reqSComBO = new SComAlarmDelBO();

        // アラーム設定IDリスト取得
        List list = req.getAlmIdList();
        // 取得したアラームIDを格納リスト
        List almIdList = new ArrayList();

        //アラーム設定IDを取得してリストにセット
        if (req.getAlmIdList() != null) {
            for (int i = 0; i < list.size(); i++) {
                almRid = (String)list.get(i);
                almIdList.add(almRid);
            }
            //アラーム設定IDリスト格納
            reqSComBO.setAlmIdList(almIdList);
        }
        if (req.getAlmId() != NullValueConstants.LONG_NULL) {
            //アラーム設定ID格納
            reqSComBO.setAlmId(req.getAlmId());
        }
        // 東西ＯＰＣ別ＣＤ格納
        reqSComBO.setOpcSbtCd(req.getOpcSbtCd());
        //メッセージID格納
        reqSComBO.setMessageId(req.getMessageId());

        // 結果電文をコンポーネントコンテキストに格納
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, reqSComBO);
        //削除共通ビジネスコンポーネント呼ぶ
        co = new SComAlarmDelBC(context);
        co.action();

        // 結果電文をコンポーネントコンテキストに格納
        SComAlarmDelBO res = (SComAlarmDelBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);
        // 0件でもエラーとしない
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
 * $Log: AlarmNoticeDelBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
