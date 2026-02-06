package jp.co.ntt_f.ops.operation.bizcomponent.support.alarm.systemalarmsetuplist;

import java.sql.SQLException;
import java.util.ArrayList;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.alarm.systemalarmsetuplist.SystemAlarmSetupListBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;

/**
 * <p>[概 要] システムアラーム設定一覧のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 李 昭連
 */
public class SystemAlarmSetupListBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmSetupListBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 表示データが無い場合出力するダイアログのメッセージＩＤです。
     */
    private static final String RESULT_ZERO = "CZ00106";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "システムアラーム設定一覧BC";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public SystemAlarmSetupListBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext componentContext)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // DBコネクション
        DBConnection conn  = (DBConnection)componentContext.get(DB_CONNECTION_KEY);
        // リクエストオブジェクト
        SystemAlarmSetupListBO req = (SystemAlarmSetupListBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);

        //DAO
        SystemAlarmSetListDAO dao = new SystemAlarmSetListDAO();

        // レスポンスBO
        SystemAlarmSetupListBO res = null;

        // 検索結果保持リスト
        ArrayList list = null;

        try {
            //検索を実行
            list = (ArrayList)dao.select(conn, req);

            //レスポンスBO
            res = new SystemAlarmSetupListBO(req);

            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }

            if (res.getDialogMessageId() == null &&  res.getDialogMessage() == null) {
                // エラーメッセージが設定されていなければ、リモート側は正常終了
                res.setProcessResult(ProcessResultConstants.NORMAL);
                res.setResult(list);
                // コンテキストに登録
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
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
 * $Log: SystemAlarmSetupListBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
