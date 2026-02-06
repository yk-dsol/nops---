package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.comreq.ComDataCreateMdbMessageBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 全国共通データ変更要求のデータを差分更新するビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 松田 哲郎
 */
public final class ComDataMergeBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComDataMergeBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ComDataMergeBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "全国共通データ変更要求データ差分更新機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ComDataMergeBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] ＷＫと設備監視の比較から削除分データを検索してリストにセットし、
     *            その後、差分更新処理を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("＿▲" + FUNCTION_NAME + " 開始▲＿");
        }

        ComDataCreateMdbMessageBO req = (ComDataCreateMdbMessageBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        DBConnection conn = null;
        try {
            conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 設備監視テーブルのデータを更新と追加します。
            updETable(conn, req);

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 設備監視テーブルのデータ更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param req ビジネスオブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void updETable(DBConnection conn, ComDataCreateMdbMessageBO req)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // ブロック支店履歴を更新します。
        ESitenUpdateDAO esitenUDao = new ESitenUpdateDAO();
        esitenUDao.update(conn, req);

        // 県域支店を更新します。
        EEigyoUpdateDAO eigyoUDao = new EEigyoUpdateDAO();
        eigyoUDao.update(conn, req);

        // サービスセンタを更新します。
        EScUpdateDAO scUDao = new EScUpdateDAO();
        scUDao.update(conn, req);

        // 資産管理会社を更新します。
        ESisnkaiUpdateDAO sisnkaiUDao = new ESisnkaiUpdateDAO();
        sisnkaiUDao.update(conn, req);

        // 資産管理事業本部を更新します。
        ESisnjghbUpadteDAO sisnjghbUDao = new ESisnjghbUpadteDAO();
        sisnjghbUDao.update(conn, req);

        // 資産管理事業部を更新します。
        ESisnjgbuUpdateDAO sisnjgbuUDao = new ESisnjgbuUpdateDAO();
        sisnjgbuUDao.update(conn, req);

        // 資産管理事業所を更新します。
        ESisnjgshUpdateDAO sisnjgshUDao = new ESisnjgshUpdateDAO();
        sisnjgshUDao.update(conn, req);

        // 制御設備グループを更新します。
        ESeigyogroupUpdateDAO seigyogroupUDao = new ESeigyogroupUpdateDAO();
        seigyogroupUDao.update(conn, req);

        // 制御項目を更新します。
        ESeigyokomokuUpdateDAO seigyokomokuUDao = new ESeigyokomokuUpdateDAO();
        seigyokomokuUDao.update(conn, req);

        // 試験設備グループを更新します。
        ESikengroupUpdateDAO sikengroupUDao = new ESikengroupUpdateDAO();
        sikengroupUDao.update(conn, req);

        // 試験項目を更新します。
        ESikenkomokuUpdateDAO sikenkomokuUDao = new ESikenkomokuUpdateDAO();
        sikenkomokuUDao.update(conn, req);

        // 診断設備グループを更新します。
        ESindangroupUpdateDAO sindangroupUDao = new ESindangroupUpdateDAO();
        sindangroupUDao.update(conn, req);

        // 診断計測を更新します。
        ESindanKeisokuUpdateDAO sindanKeisokuUDao = new ESindanKeisokuUpdateDAO();
        sindanKeisokuUDao.update(conn, req);

        // 診断内容を更新します。
        ESindanNaiyoUpdateDAO sindanNaiyoUDao = new ESindanNaiyoUpdateDAO();
        sindanNaiyoUDao.update(conn, req);

        // 供給先を更新します。
        EKyokyuUpdateDAO kyokyuUDao = new EKyokyuUpdateDAO();
        kyokyuUDao.update(conn, req);

        // 計測単位を更新します。
        EKeisokuTaniUpdateDAO keisokuTaniUDao = new EKeisokuTaniUpdateDAO();
        keisokuTaniUDao.update(conn, req);

        // 計測内容を更新します。
        EKeisokunaiyoUpdateDAO keisokunaiyoUDao = new EKeisokunaiyoUpdateDAO();
        keisokunaiyoUDao.update(conn, req);

        // 警報種別を更新します。
        EKeihousbtUpdateDAO keihousbtUDao = new EKeihousbtUpdateDAO();
        keihousbtUDao.update(conn, req);

        // 警報内容を更新します。
        EKeihouNaiyoUpdateDAO keihouNaiyoUDao = new EKeihouNaiyoUpdateDAO();
        keihouNaiyoUDao.update(conn, req);

        // 設置フロアを更新します。
        EStfoorUpdateDAO stfoorUDao = new EStfoorUpdateDAO();
        stfoorUDao.update(conn, req);

        // 装置区分を更新します。
        ESotikbnUpdateDAO sotikbnUDao = new ESotikbnUpdateDAO();
        sotikbnUDao.update(conn, req);

        // 装置群を更新します。
        ESotignUpdateDAO sotignUDao = new ESotignUpdateDAO();
        sotignUDao.update(conn, req);

        // 装置種別群を更新します。
        ESotisbtUpdateDAO sotisbUDao = new ESotisbtUpdateDAO();
        sotisbUDao.update(conn, req);

        // 装置分類を更新します。
        ESoticlassUpdateDAO soticlassUDao = new ESoticlassUpdateDAO();
        soticlassUDao.update(conn, req);

        // 対応分類を更新します。
        ETaioBunruiUpdateDAO taioBunruiUDao = new ETaioBunruiUpdateDAO();
        taioBunruiUDao.update(conn, req);

        // 地気端子種別を更新します。
        EChikiTanUpdateDAO chikiTanUDao = new EChikiTanUpdateDAO();
        chikiTanUDao.update(conn, req);

        // バージョン管理を更新します。
        EComnVerUpdateDAO comnVerUDao = new EComnVerUpdateDAO();
        comnVerUDao.update(conn, req);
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
 * $Log: ComDataMergeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
