package jp.co.ntt_f.ops.base.services.healthcheck.bizcomponent;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;

/**
 * <p>[概 要] プライマリサーバ取得処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] プライマリサーバ取得処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class PrimaryServerGetBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PrimaryServerGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "プライマリサーバ取得処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PrimaryServerGetBC() {
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public PrimaryServerGetBC(BusinessComponentContext context) {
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
     * <p>[概 要] プライマリサーバ取得処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理の実行を中止する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {

        // ヘルスチェック対象となるプライマリサーバの情報を取得する
        PrimaryServerInfoBO primaryServerInfo = getPrimaryServerInfo(context);

        // プライマリサーバの情報を処理結果としてコンテキストに設定する
        context.put(PrimaryServerInfoBO.MAPPING_KEY, primaryServerInfo);

    }

    /**
     * <p>[概 要] ヘルスチェック対象となるプライマリサーバを取得します。</p>
     * <p>[詳 細] (以下を参照)</p>
     * <ol type="1">
     * <li>コンテキストからセカンダリサーバ情報を取得します。</li>
     * <li>セカンダリサーバ情報にて、サーバ管理テーブルを検索します。</li>
     * <li>サーバ管理テーブルから取得したプライマリサーバの情報を返します。</li>
     * </ol>
     * <p>[備 考] プライマリサーバの情報を取得できなかった場合は null を返します。</p>
     * @param context コンテキスト
     * @return プライマリサーバの情報を格納したビジネスオブジェクト
     * @throws BusinessComponentException データベースアクセスエラーが発生した場合
     */
    private PrimaryServerInfoBO getPrimaryServerInfo(BusinessComponentContext context)
        throws BusinessComponentException
    {

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        SecondaryServerInfoBO secondaryServerInfo
            = (SecondaryServerInfoBO)context.get(SecondaryServerInfoBO.MAPPING_KEY);

        ISelectDataAccessObject dao = new PrimaryServerGetDAO();

        List list = null;

        // サーバ管理テーブルを検索する
        try {
            list = (List)dao.select(conn, secondaryServerInfo);
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        PrimaryServerInfoBO primaryServerInfo = null;

        if (list.size() > 0) {
            // 検索結果は最大 1 件しか返らないのでイテレートは不要である
            primaryServerInfo = (PrimaryServerInfoBO)list.get(0);
        }

        return primaryServerInfo;

    }

}

/*
 * $Log: PrimaryServerGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
