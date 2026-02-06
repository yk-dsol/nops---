package jp.co.ntt_f.ops.operation.bizcomponent.support.alarm.alarmsetuplist;

import java.sql.SQLException;
// CWK2-0030 MA 削除行
//import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComAlarmDelBC;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComAlarmDelBO;
//CWK2-0030 MA 削除行
//import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.alarm.alarmsetuplist.AlarmAllDeleteReqBO;
import jp.co.ntt_f.ops.message.cs.support.alarm.alarmsetuplist.AlarmAllDeleteResBO;
import jp.co.ntt_f.ops.message.cs.support.alarm.alarmsetuplist.AlarmSetupListBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] アラーム設定削除のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/01/24 CWK2-0008 SI3 対応。
 *            2006/08/14 CWK2-0030 MA  対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 李 昭連 初版
 * @author 2006/01/24 内海 淳   CWK2-0008 SI3 対応
 * @author 2006/08/14 山口 優   CWK2-0030 MA  対応
 */
public final class AlarmSetupListDelBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmSetupListDelBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AlarmSetupListDelBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム設定削除ビジネスコンポーネント";

    /**
     * ヒント句です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment("AlarmSetupListDelBC");

    /**
     * アクセスパス句(アラームEn)です。
     */
    private static final String ACCESSPATH_ALM = "INDEX(E_ALM E_ALM_N3)";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AlarmSetupListDelBC(BusinessComponentContext context) {

        super(context);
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
        AbstractCsMessage csMessage = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        if (csMessage instanceof AlarmSetupListBO) {
            // 「アラーム設定一覧画面」起動の場合
            this.conditionDelete(context);

        } else if (csMessage instanceof AlarmAllDeleteReqBO) {
            // 「アラーム全削除処理(InitFin)」起動の場合
            this.allDelete(context);
        }
    }

    /**
     * <p>[概 要] 条件付き削除処理です。</p>
     * <p>[詳 細] WHERE 句に条件を指定して削除処理を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    private void conditionDelete(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        AlarmSetupListBO csMessage = (AlarmSetupListBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // BCオブジェクトを生成
        SComAlarmDelBC co  = null;

        // CWK2-0030 MA 削除開始
//        //アラームＩＤ生成
//        String almRid = null;
        // CWK2-0030 MA 削除終了

        // 結果電文を生成
        SComAlarmDelBO reqSComBO = new SComAlarmDelBO();

        // CWK2-0030 MA 修正開始
//        // アラーム設定IDリスト取得
//        List list = csMessage.getAlmIdList();
//        // 取得したアラームIDを格納リスト
//        List almIdList = new ArrayList();
//
//        // アラーム設定IDを取得してリストにセット
//        if (csMessage.getAlmIdList() != null) {
//            for (int i = 0; i < list.size(); i++) {
//                almRid = (String)list.get(i);
//                almIdList.add(almRid);
//            }
//            // アラーム設定IDリスト格納
//            reqSComBO.setAlmIdList(almIdList);
//        }
//        if (csMessage.getAlmId() != NullValueConstants.LONG_NULL) {
//            // アラーム設定ID格納
//            reqSComBO.setAlmId(csMessage.getAlmId());
//        }
        // アラーム設定削除情報リスト取得
        List list = csMessage.getAlarmDelInfoList();
        // アラーム設定削除情報リスト格納
        reqSComBO.setAlarmDelInfoList(list);
        // CWK2-0030 MA 修正終了
        // 東西ＯＰＣ別ＣＤ格納
        reqSComBO.setOpcSbtCd(csMessage.getOpcSbtCd());
        // メッセージID格納
        reqSComBO.setMessageId(csMessage.getMessageId());

        // 結果電文をコンポーネントコンテキストに格納
        context.put(ICsMessage.REQUEST_MESSAGE_KEY, reqSComBO);
        // 削除共通ビジネスコンポーネント呼ぶ
        co = new SComAlarmDelBC(context);
        co.action();

        // 結果電文をコンポーネントコンテキストに格納
        SComAlarmDelBO resSComBO = (SComAlarmDelBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // 削除結果格納
        csMessage.setResultCount(resSComBO.getResultCount());
        // CWK2-0030 MA 追加行
        csMessage.setResultDelList(resSComBO.getResultDelList());
        // 正常終了
        csMessage.setProcessResult(ProcessResultConstants.NORMAL);
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, csMessage);
    }

    /**
     * <p>[概 要] 全削除処理です。</p>
     * <p>[詳 細] 端末IDのみを条件として削除処理を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     */
    private void allDelete(BusinessComponentContext context) throws BusinessComponentException {

        try {

            AlarmAllDeleteReqBO reqBO = (AlarmAllDeleteReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 各Clauseの生成
            WhereClause whereClause = new WhereClause();
            HintClause hintClauseDel = new HintClause();

            // 端末IDの条件を作成
            String termId = reqBO.getTermId();
            if (termId != null && termId.length() > 0) {
                whereClause.stringColumn("A_TERM_ID").equal(termId);
            }

            // ヒント句設定
            hintClauseDel.setComment(HINT_DEL);
            hintClauseDel.setAccessPath(ACCESSPATH_ALM);

            // 処理実行
            SimpleSQLExecuter.delete(conn, "E_ALM", whereClause, hintClauseDel);

            // 結果電文をコンポーネントコンテキストに格納
            AlarmAllDeleteResBO resBO = new AlarmAllDeleteResBO(reqBO);
            // 正常終了
            resBO.setProcessResult(ProcessResultConstants.NORMAL);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBO);

        } catch (SQLException e) {

            throw new BusinessComponentException(e.getMessage(), e);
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
 * $Log: AlarmSetupListDelBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
