package jp.co.ntt_f.ops.operation.bizcomponent.support.alarm.alarmsetuplist;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.alarm.alarmsetuplist.AlarmSetupListBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] アラーム設定一覧のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 李 昭連
 */
public class AlarmSetupListBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmSetupListBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
       = MessageHandlerUtil.getMessageHandlingHelper(AlarmSetupListBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム設定一覧ビジネスコンポーネント";

    /**
     * 結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String RESULT_ZERO = "CZ00106";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public AlarmSetupListBC(BusinessComponentContext componentContext) {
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
        // リクエストBO
        AlarmSetupListBO req = (AlarmSetupListBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // レスポンスBO
        AlarmSetupListBO res =  res = new AlarmSetupListBO(req);
        //DAO
        AlarmSetupListDAO dao = new AlarmSetupListDAO();
        try {
            //検索を実行
            res.setResult((List)dao.select(conn, req));
        } catch (SQLException e) {
            throw new   BusinessComponentException(e.getMessage(), e);
        }

        if (res.getResult().size() > 0) {
            // 検索結果が存在すれば、正常
            res.setProcessResult(ProcessResultConstants.NORMAL);
            // コンテキストに登録
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);

        } else {
            // 検索結果が0件の場合はダイアログ非表示
            res.setProcessResult(ProcessResultConstants.NORMAL);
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
 * $Log: AlarmSetupListBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
