package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateBilMdbMessageBO;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ビルの差分比較のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/07/10 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 坂田 一弘
 * @author 2017/07/10 陳 ろ III-V1-5-1 変更。
 */
public final class MonitorDataMergeBilBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataMergeBilBC.java,v 1.3 2017/07/10 05:14:05 chin Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataMergeBilBC.class);

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル差分比較機能";

    /**
     * エラーメッセージに格納するパラメータの配列です。
     */
    Object[] messageParam;

    /**
     * 簡易ＲＥのエラーメッセージパラメータです。
     */
    private static final String KANIRE_PRM = "ＳＩＲＵ";

    /**
     * 資産管理情報の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String SISNKANRI_NON_ERROR = "LA00030";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorDataMergeBilBC(BusinessComponentContext context) {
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

        if (MHH.isDebug()) {
            MHH.debug("＿▲" + FUNCTION_NAME + " 開始▲＿");
        }

        MonitorDataCreateBilMdbMessageBO req = (MonitorDataCreateBilMdbMessageBO)
                        context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        DataSakuseiBO dbo = req.getDataSakuseiBO();
        DBConnection conn = null;
        try {
            conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // ビルテーブルを差分比較します
            insEsKikibill(conn, dbo);

            try {
                // 簡易ＲＥテーブルを差分比較します
                insEsKannire(conn, dbo);
            } catch (EscapeBusinessComponentException e) {
                req.setProcessResult(ProcessResultConstants.ERROR);
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(dbo.getUserId());
                logHelper.setMessageId(SISNKANRI_NON_ERROR);
                logHelper.setMessageValues(messageParam);
                logHelper.writeLog();

                dbo.setErrorNaiyo(MessageHandlerUtil.getMessage(SISNKANRI_NON_ERROR, messageParam));
                req.setDataSakuseiBO(dbo);
                throw e;
            }

            // 簡易ＲＥ収容情報テーブルを差分比較します
            insEsKanniSyuu(conn, dbo);

            // ビル階層テーブルを差分比較します
            insEsBillTree(conn, dbo);

            // ビル・フロア対応テーブルを差分比較します
            insEsBlfloorTaio(conn, dbo);

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (SQLException e) {
            req.setProcessResult(ProcessResultConstants.ERROR);
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] ビルテーブルを差分比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insEsKikibill(DBConnection conn, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // 追加分
        EsKikibillInsertBilDAO esKikiInsDao =
                new EsKikibillInsertBilDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = esKikiInsDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("@@@ビルに追加分OK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("***ビルに追加分なし");
            }
        }

        // 更新前
        EsKikibillUpdateBeforeBilDAO esKikiUpdBeforeDao =
                new EsKikibillUpdateBeforeBilDAO(getBusinessComponentContext(), dbo.getUserId());
        count = esKikiUpdBeforeDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("@@@ビルに更新前OK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("***ビルに更新前なし");
            }
        }

        // 更新後
        EsKikibillUpdateAfterBilDAO esKikiUpdAfterDao =
                new EsKikibillUpdateAfterBilDAO(getBusinessComponentContext(), dbo.getUserId());
        count = esKikiUpdAfterDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("@@@ビルに更新後OK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("***ビルに更新後なし");
            }
        }

        // 削除（履歴）分
        EsKikibillDeleteBilDAO esKikiDelDao =
                new EsKikibillDeleteBilDAO(getBusinessComponentContext(), dbo.getUserId());
        count = esKikiDelDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("@@@ビルに削除（履歴）分OK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("***ビルに削除（履歴）分なし");
            }
        }
    }

    /**
     * <p>[概 要] 簡易ＲＥテーブルを差分比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/07/10 III-V1-5-1 変更。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insEsKannire(DBConnection conn, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // 資産管理情報の有無をチェック
        EsKanireSisInfoCheckDAO sisInfoCheckDao
            = new EsKanireSisInfoCheckDAO(getBusinessComponentContext(), dbo.getUserId());
        List sisInfoList = (List)sisInfoCheckDao.select(conn, dbo);

        if (MHH.isDebug()) {
            MHH.debug("sisInfoListのサイズ：" + sisInfoList.size());
        }

        if (sisInfoList.size() > 0) {
            if (MHH.isDebug()) {
                MHH.debug("簡易ＲＥにて、資産管理会社の取得ができませんでした。");
            }
            for (int i = 0; i < sisInfoList.size(); i++) {
                if (MHH.isDebug()) {
                    MHH.debug("簡易ＲＥＩＤ" + ((EsKanireBO)sisInfoList.get(i)).getKanireId());
                }
            }

            EsKanireBO esKanireBO = (EsKanireBO)sisInfoList.get(0);
            messageParam = new Object[]{KANIRE_PRM, esKanireBO.getKanireId()};
            throw new EscapeBusinessComponentException();
        }

        // 追加分
        EsKannireInsertBilDAO esKannireInsDao =
                new EsKannireInsertBilDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = esKannireInsDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("@@@簡易ＲＥに追加分OK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("***簡易ＲＥに追加分なし");
            }
        }

        // III-V1-5-1 追加開始
        // BO内の東西OPC識別CDを一時保存
        int tempOpcSbtCd = dbo.getOpcSbtCd();
        int opcSbtCd = NullValueConstants.INT_NULL;
        // サーバ管理検索のため、自サーバの東西OPC識別CDを取得し、BOにセットする
        opcSbtCd = OperatingSiteStateManager.getSiteSbtCd(conn);
        dbo.setOpcSbtCd(opcSbtCd);
        // III-V1-5-1 追加終了
        // サーバー管理ＩＤの取得
        ServerManageIdSelectBilDAO manageIdSelectBilDAO =
                new ServerManageIdSelectBilDAO(dbo.getUserId());
        ArrayList list = (ArrayList)manageIdSelectBilDAO.select(conn, dbo);

        if (list.isEmpty()) {
            // サーバー管理ＩＤの取得
            EServerSelectBilDAO eServerSelectBilDAO =
                    new EServerSelectBilDAO(getBusinessComponentContext(), dbo.getUserId());
            list = (ArrayList)eServerSelectBilDAO.select(conn, dbo);
        }
        // III-V1-5-1 追加行
        // サーバ管理検索後、一時保存された東西OPC識別CDをセットし直す
        dbo.setOpcSbtCd(tempOpcSbtCd);

        if (!list.isEmpty()) {
            EServerBO eServerBO = (EServerBO)list.get(0);
            dbo.setServerManageId(eServerBO.getServerManageId());

            if (MHH.isDebug()) {
                MHH.debug("@@@簡易ＲＥ・サーバ管理情報取得OK : (サーバ管理ID：" + dbo.getServerManageId());
            }

            // 簡易ＲＥ・通信サーバ管理の追加
            EsBlineMedInsertBilDAO esBlineMedInsDao =
                    new EsBlineMedInsertBilDAO(getBusinessComponentContext(), dbo.getUserId());
            count = esBlineMedInsDao.insert(conn, dbo);
            if (count > 0) {
                if (MHH.isDebug()) {
                    MHH.debug("@@@簡易ＲＥ・通信サーバ管理の追加OK : (" + count + "件)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("***簡易ＲＥ・通信サーバ管理の追加なし");
                }
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("***簡易ＲＥ・サーバ管理情報なし");
                MHH.debug("***簡易ＲＥ・通信サーバ管理の追加なし");
            }
        }

        // 更新前
        EsKannireUpdateBeforeBilDAO esKannireUpdBeforeDao =
                new EsKannireUpdateBeforeBilDAO(getBusinessComponentContext(), dbo.getUserId());
        count = esKannireUpdBeforeDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("@@@簡易ＲＥに更新前OK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("***簡易ＲＥに更新前なし");
            }
        }

        // 更新後
        EsKannireUpdateAfterBilDAO esKannireUpdAfterDao =
                new EsKannireUpdateAfterBilDAO(getBusinessComponentContext(), dbo.getUserId());
        count = esKannireUpdAfterDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("@@@簡易ＲＥに更新後OK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("***簡易ＲＥに更新後なし");
            }
        }

        // 削除（履歴）分
        EsKannireDeleteBilDAO esKannireDelDao =
                new EsKannireDeleteBilDAO(getBusinessComponentContext(), dbo.getUserId());
        count = esKannireDelDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("@@@簡易ＲＥに削除（履歴）分OK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("***簡易ＲＥに削除（履歴）分なし");
            }
        }

        // 簡易ＲＥ・通信サーバ管理の削除
        EsBlineMedDeleteBilDAO esBlineMedInsDao =
                new EsBlineMedDeleteBilDAO(getBusinessComponentContext(), dbo.getUserId());
        count = esBlineMedInsDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("@@@簡易ＲＥ・通信サーバ管理の削除OK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("***簡易ＲＥ・通信サーバ管理の削除なし");
            }
        }
    }

    /**
     * <p>[概 要] 簡易ＲＥ収容情報テーブルを差分比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insEsKanniSyuu(DBConnection conn, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // 追加分
        EsKanniSyuuInsertBilDAO esKanniSyuuInsDao =
                new EsKanniSyuuInsertBilDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = esKanniSyuuInsDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("@@@簡易ＲＥ収容情報に追加分OK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("***簡易ＲＥ収容情報に追加分なし");
            }
        }

        // 更新の削除分
        EsKanniSyuuUpdateBeforeBilDAO esKanniSyuuUpdBeforeDao =
                new EsKanniSyuuUpdateBeforeBilDAO(getBusinessComponentContext(), dbo.getUserId());
        count = esKanniSyuuUpdBeforeDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("@@@簡易ＲＥ収容情報に更新の削除分OK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("***簡易ＲＥ収容情報に更新の削除分なし");
            }
        }

        // 更新後
        EsKanniSyuuUpdateAfterBilDAO esKanniSyuuUpdAfterDao =
                new EsKanniSyuuUpdateAfterBilDAO(getBusinessComponentContext(), dbo.getUserId());
        count = esKanniSyuuUpdAfterDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("@@@簡易ＲＥ収容情報に更新後OK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("***簡易ＲＥ収容情報に更新後なし");
            }
        }

        // 削除分
        EsKanniSyuuDeleteBilDAO esKanniSyuuDelDao =
                new EsKanniSyuuDeleteBilDAO(getBusinessComponentContext(), dbo.getUserId());
        count = esKanniSyuuDelDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("@@@簡易ＲＥ収容情報に削除分OK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("***簡易ＲＥ収容情報に削除分なし");
            }
        }
    }

    /**
     * <p>[概 要] ビル階層テーブルを差分比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insEsBillTree(DBConnection conn, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // 追加分
        EsBillTreeInsertBilDAO esBillTreeInsDao =
                new EsBillTreeInsertBilDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = esBillTreeInsDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("@@@ビル階層に追加分OK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("***ビル階層に追加分なし");
            }
        }

        // 更新の削除分
        EsBillTreeUpdateBeforeBilDAO esBillTreeUpdBeforeDao =
                new EsBillTreeUpdateBeforeBilDAO(getBusinessComponentContext(), dbo.getUserId());
        count = esBillTreeUpdBeforeDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("@@@ビル階層に更新の削除分OK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("***ビル階層に更新の削除分なし");
            }
        }

        // 更新後
        EsBillTreeUpdateAfterBilDAO esBillTreeUpdAfterDao =
                new EsBillTreeUpdateAfterBilDAO(getBusinessComponentContext(), dbo.getUserId());
        count = esBillTreeUpdAfterDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("@@@ビル階層に更新後OK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("***ビル階層に更新後なし");
            }
        }

        // 削除分
        EsBillTreeDeleteBilDAO esBillTreeDelDao =
                new EsBillTreeDeleteBilDAO(getBusinessComponentContext(), dbo.getUserId());
        count = esBillTreeDelDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("@@@ビル階層に削除分OK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("***ビル階層に削除分なし");
            }
        }
    }

    /**
     * <p>[概 要] ビル・フロア対応テーブルを差分比較します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insEsBlfloorTaio(DBConnection conn, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // 追加分
        EsBlfloorTaioInsertBilDAO esBlfloorTaioInsDao =
                new EsBlfloorTaioInsertBilDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = esBlfloorTaioInsDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("@@@ビル・フロア対応に追加分OK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("***ビル・フロア対応に追加分なし");
            }
        }

        // 削除分
        EsBlfloorTaioDeleteBilDAO esBlfloorTaioDelDao =
                new EsBlfloorTaioDeleteBilDAO(getBusinessComponentContext(), dbo.getUserId());
        count = esBlfloorTaioDelDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("@@@ビル・フロア対応に削除分OK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("***ビル・フロア対応に削除分なし");
            }
        }
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログ、サーバ実行ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(null);
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(null);
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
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
 * $Log: MonitorDataMergeBilBC.java,v $
 * Revision 1.3  2017/07/10 05:14:05  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
