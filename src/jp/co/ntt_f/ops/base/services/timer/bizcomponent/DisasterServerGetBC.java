package jp.co.ntt_f.ops.base.services.timer.bizcomponent;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.services.timer.TimerService;
import jp.co.ntt_f.ops.base.util.db.DBConnection;

/**
 * <p>[概 要] 被災サーバ情報取得処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] 被災サーバ情報取得処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class DisasterServerGetBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DisasterServerGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * サーバ管理から取得した情報をコンテキストにマッピングするためのキーです。
     */
    public static final String MAPPING_KEY = "DisasterServerGetBC";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = TimerService.FUNCTION_NAME;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public DisasterServerGetBC(BusinessComponentContext context) {
        super(context);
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
     * <p>[概 要] 被災サーバ情報取得処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 処理結果として、定数 MAPPING_KEY をキー、サーバ管理テーブルから
     *            取得した情報を値とするペアをコンテキストに出力します。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中止する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        DisasterServerInfoBO bo = (DisasterServerInfoBO)context.get(DisasterServerInfoBO.MAPPING_KEY);

        DisasterServerGetDAO dao = new DisasterServerGetDAO(FUNCTION_NAME, null);

        try {
            List list = (List)dao.select(conn, bo);

            // サーバ管理テーブルの検索結果は常に 0 件か 1 件となるので、
            // コンテキストにはリストではなくオブジェクトを直接マッピングする
            Object result = (list.size() > 0) ? list.get(0) : null;
            context.put(MAPPING_KEY, result);
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

    }

}

/*
 * $Log: DisasterServerGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
