package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateBilMdbMessageBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.DataSakbnCdConstants;
import jp.co.ntt_f.ops.common.constants.MoktkiKbnCdConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ビルのビル階層En更新イベント登録機能のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 */
public final class MonitorDataInsertEvEsBillTreeBilBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataInsertEvEsBillTreeBilBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataInsertEvEsBillTreeBilBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビルのビル階層En更新イベント登録機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorDataInsertEvEsBillTreeBilBC(BusinessComponentContext context) {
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

            // 更新後・削除データより更新イベントテーブルに登録します。
            insUpdDeleteData(conn, dbo);

            // 追加データより更新イベントテーブルに登録します。
            insInsertData(conn, dbo);

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (SQLException e) {
            req.setProcessResult(ProcessResultConstants.ERROR);
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 更新後・削除データより更新イベントテーブルに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void insUpdDeleteData(DBConnection conn, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // 更新後・削除データを取得します。
        EsBillTreeSelectUpdDeleteBilDAO esBillTreeSelInsDao =
                new EsBillTreeSelectUpdDeleteBilDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList selRow = (ArrayList)esBillTreeSelInsDao.select(conn, dbo);
        int count = 0;

        for (int i = 0; i < selRow.size(); i++) {
            // 削除データを取得します。
            EsBillTreeBO selOld = ((MonitorDataSelectOldNewEsBillTreeBO)selRow.get(i)).getOldDataList();
            // 更新後データを取得します。
            EsBillTreeBO selNew = ((MonitorDataSelectOldNewEsBillTreeBO)selRow.get(i)).getNewDataList();

            // データ反映更新イベントテーブル登録を行います。
            if (selOld.getBilltreeId() != null && selNew.getBilltreeId() == null) {

                if (selOld.getMoktkiKbn() == MoktkiKbnCdConstants.ENGINE) {
                    // パターン１：削除データ：あり、更新後データ：なし、削除データの目的区分：2(エンジン)の場合

                    // パラメータを設定します。
                    EDataSaEventBO resBoOya = new EDataSaEventBO();
                    resBoOya.setDataSakbnCd(DataSakbnCdConstants.SET_ENGINE_BILLTREE); // データ反映区分ＣＤ(106:エンジン設置)
                    resBoOya.setBillId(selOld.getBillOyaId());              // ビルＩＤ(削除.親ビルＩＤ)
                    resBoOya.setXferId(null);                               // 情報転送装置ＩＤ(なし)
                    resBoOya.setSotiId(null);                               // 監視装置ＩＤ(なし)
                    resBoOya.setKeihouCd(NullValueConstants.INT_NULL);      // 警報内容ＣＤ(なし)
                    resBoOya.setKeihousbtCd(NullValueConstants.INT_NULL);   // 警報種別ＣＤ(なし)
                    resBoOya.setKeihoSibtCd(NullValueConstants.INT_NULL);   // 警報識別ＣＤ(なし)
                    resBoOya.setKeihoSistCd(NullValueConstants.INT_NULL);   // 警報識別詳細ＣＤ(なし)

                    // パラメータに共通項目を追加して、登録処理を行います。
                    count += insertEDataEvent(conn, resBoOya, dbo);

                    // パラメータを設定します。
                    EDataSaEventBO resBoKo = new EDataSaEventBO();
                    resBoKo.setDataSakbnCd(DataSakbnCdConstants.SET_ENGINE_BILLTREE); // データ反映区分ＣＤ(106:エンジン設置)
                    resBoKo.setBillId(selOld.getBillKoId());               // ビルＩＤ(削除.子ビルＩＤ)
                    resBoKo.setXferId(null);                               // 情報転送装置ＩＤ(なし)
                    resBoKo.setSotiId(null);                               // 監視装置ＩＤ(なし)
                    resBoKo.setKeihouCd(NullValueConstants.INT_NULL);      // 警報内容ＣＤ(なし)
                    resBoKo.setKeihousbtCd(NullValueConstants.INT_NULL);   // 警報種別ＣＤ(なし)
                    resBoKo.setKeihoSibtCd(NullValueConstants.INT_NULL);   // 警報識別ＣＤ(なし)
                    resBoKo.setKeihoSistCd(NullValueConstants.INT_NULL);   // 警報識別詳細ＣＤ(なし)

                    // パラメータに共通項目を追加して、登録処理を行います。
                    count += insertEDataEvent(conn, resBoKo, dbo);

                }

            } else if (selOld.getBilltreeId() != null && selNew.getBilltreeId() != null) {

                if (selNew.getMoktkiKbn() == MoktkiKbnCdConstants.ENGINE) {
                    // パターン２：削除データ：あり、更新後データ：あり、更新後データの目的区分：2(エンジン)の場合

                    // パラメータを設定します。
                    EDataSaEventBO resBoOya = new EDataSaEventBO();
                    resBoOya.setDataSakbnCd(DataSakbnCdConstants.SET_ENGINE_BILLTREE); // データ反映区分ＣＤ(106:エンジン設置)
                    resBoOya.setBillId(selNew.getBillOyaId());              // ビルＩＤ(更新後.親ビルＩＤ)
                    resBoOya.setXferId(null);                               // 情報転送装置ＩＤ(なし)
                    resBoOya.setSotiId(null);                               // 監視装置ＩＤ(なし)
                    resBoOya.setKeihouCd(NullValueConstants.INT_NULL);      // 警報内容ＣＤ(なし)
                    resBoOya.setKeihousbtCd(NullValueConstants.INT_NULL);   // 警報種別ＣＤ(なし)
                    resBoOya.setKeihoSibtCd(NullValueConstants.INT_NULL);   // 警報識別ＣＤ(なし)
                    resBoOya.setKeihoSistCd(NullValueConstants.INT_NULL);   // 警報識別詳細ＣＤ(なし)

                    // パラメータに共通項目を追加して、登録処理を行います。
                    count += insertEDataEvent(conn, resBoOya, dbo);

                    // パラメータを設定します。
                    EDataSaEventBO resBoKo = new EDataSaEventBO();
                    resBoKo.setDataSakbnCd(DataSakbnCdConstants.SET_ENGINE_BILLTREE); // データ反映区分ＣＤ(106:エンジン設置)
                    resBoKo.setBillId(selNew.getBillKoId());               // ビルＩＤ(更新後.子ビルＩＤ)
                    resBoKo.setXferId(null);                               // 情報転送装置ＩＤ(なし)
                    resBoKo.setSotiId(null);                               // 監視装置ＩＤ(なし)
                    resBoKo.setKeihouCd(NullValueConstants.INT_NULL);      // 警報内容ＣＤ(なし)
                    resBoKo.setKeihousbtCd(NullValueConstants.INT_NULL);   // 警報種別ＣＤ(なし)
                    resBoKo.setKeihoSibtCd(NullValueConstants.INT_NULL);   // 警報識別ＣＤ(なし)
                    resBoKo.setKeihoSistCd(NullValueConstants.INT_NULL);   // 警報識別詳細ＣＤ(なし)

                    // パラメータに共通項目を追加して、登録処理を行います。
                    count += insertEDataEvent(conn, resBoKo, dbo);

                } else if (selNew.getMoktkiKbn() == MoktkiKbnCdConstants.POWER_FAIL
                        && selOld.getMoktkiKbn() == MoktkiKbnCdConstants.ENGINE) {
                    // パターン３：削除データ：あり、更新後データ：あり、
                    //             更新後データの目的区分：1(停電)、削除データの目的区分：2(エンジン)の場合

                    // パラメータを設定します。
                    EDataSaEventBO resBoOya = new EDataSaEventBO();
                    resBoOya.setDataSakbnCd(DataSakbnCdConstants.SET_ENGINE_BILLTREE); // データ反映区分ＣＤ(106:エンジン設置)
                    resBoOya.setBillId(selOld.getBillOyaId());              // ビルＩＤ(削除.親ビルＩＤ)
                    resBoOya.setXferId(null);                               // 情報転送装置ＩＤ(なし)
                    resBoOya.setSotiId(null);                               // 監視装置ＩＤ(なし)
                    resBoOya.setKeihouCd(NullValueConstants.INT_NULL);      // 警報内容ＣＤ(なし)
                    resBoOya.setKeihousbtCd(NullValueConstants.INT_NULL);   // 警報種別ＣＤ(なし)
                    resBoOya.setKeihoSibtCd(NullValueConstants.INT_NULL);   // 警報識別ＣＤ(なし)
                    resBoOya.setKeihoSistCd(NullValueConstants.INT_NULL);   // 警報識別詳細ＣＤ(なし)

                    // パラメータに共通項目を追加して、登録処理を行います。
                    count += insertEDataEvent(conn, resBoOya, dbo);

                    // パラメータを設定します。
                    EDataSaEventBO resBoKo = new EDataSaEventBO();
                    resBoKo.setDataSakbnCd(DataSakbnCdConstants.SET_ENGINE_BILLTREE); // データ反映区分ＣＤ(106:エンジン設置)
                    resBoKo.setBillId(selOld.getBillKoId());               // ビルＩＤ(削除.子ビルＩＤ)
                    resBoKo.setXferId(null);                               // 情報転送装置ＩＤ(なし)
                    resBoKo.setSotiId(null);                               // 監視装置ＩＤ(なし)
                    resBoKo.setKeihouCd(NullValueConstants.INT_NULL);      // 警報内容ＣＤ(なし)
                    resBoKo.setKeihousbtCd(NullValueConstants.INT_NULL);   // 警報種別ＣＤ(なし)
                    resBoKo.setKeihoSibtCd(NullValueConstants.INT_NULL);   // 警報識別ＣＤ(なし)
                    resBoKo.setKeihoSistCd(NullValueConstants.INT_NULL);   // 警報識別詳細ＣＤ(なし)

                    // パラメータに共通項目を追加して、登録処理を行います。
                    count += insertEDataEvent(conn, resBoKo, dbo);

                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("@@@ビル階層En削除更新後データ登録 : (" + count + "件)");
        }
    }

    /**
     * <p>[概 要] 追加データより更新イベントテーブルに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void insInsertData(DBConnection conn, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // 追加データを取得します。
        EsBillTreeSelectInsertBilDAO esBillTreeSelInsDao =
                new EsBillTreeSelectInsertBilDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList selRow = (ArrayList)esBillTreeSelInsDao.select(conn, dbo);
        int count = 0;

        for (int i = 0; i < selRow.size(); i++) {
            // 追加データを取得します。
            EsBillTreeBO selIns = (EsBillTreeBO)selRow.get(i);

            // データ反映更新イベントテーブル登録を行います。
            if (selIns.getMoktkiKbn() == MoktkiKbnCdConstants.ENGINE) {
                // パターン１：追加データの目的区分：2(エンジン)の場合

                // パラメータを設定します。
                EDataSaEventBO resBoOya = new EDataSaEventBO();
                resBoOya.setDataSakbnCd(DataSakbnCdConstants.SET_ENGINE_BILLTREE); // データ反映区分ＣＤ(106:エンジン設置)
                resBoOya.setBillId(selIns.getBillOyaId());              // ビルＩＤ(追加.親ビルＩＤ)
                resBoOya.setXferId(null);                               // 情報転送装置ＩＤ(なし)
                resBoOya.setSotiId(null);                               // 監視装置ＩＤ(なし)
                resBoOya.setKeihouCd(NullValueConstants.INT_NULL);      // 警報内容ＣＤ(なし)
                resBoOya.setKeihousbtCd(NullValueConstants.INT_NULL);   // 警報種別ＣＤ(なし)
                resBoOya.setKeihoSibtCd(NullValueConstants.INT_NULL);   // 警報識別ＣＤ(なし)
                resBoOya.setKeihoSistCd(NullValueConstants.INT_NULL);   // 警報識別詳細ＣＤ(なし)

                // パラメータに共通項目を追加して、登録処理を行います。
                count += insertEDataEvent(conn, resBoOya, dbo);

                // パラメータを設定します。
                EDataSaEventBO resBoKo = new EDataSaEventBO();
                resBoKo.setDataSakbnCd(DataSakbnCdConstants.SET_ENGINE_BILLTREE); // データ反映区分ＣＤ(106:エンジン設置)
                resBoKo.setBillId(selIns.getBillKoId());               // ビルＩＤ(追加.子ビルＩＤ)
                resBoKo.setXferId(null);                               // 情報転送装置ＩＤ(なし)
                resBoKo.setSotiId(null);                               // 監視装置ＩＤ(なし)
                resBoKo.setKeihouCd(NullValueConstants.INT_NULL);      // 警報内容ＣＤ(なし)
                resBoKo.setKeihousbtCd(NullValueConstants.INT_NULL);   // 警報種別ＣＤ(なし)
                resBoKo.setKeihoSibtCd(NullValueConstants.INT_NULL);   // 警報識別ＣＤ(なし)
                resBoKo.setKeihoSistCd(NullValueConstants.INT_NULL);   // 警報識別詳細ＣＤ(なし)

                // パラメータに共通項目を追加して、登録処理を行います。
                count += insertEDataEvent(conn, resBoKo, dbo);
            }
       }

        if (MHH.isDebug()) {
            MHH.debug("@@@ビル階層En追加データ登録 : (" + count + "件)");
        }
    }

    /**
     * <p>[概 要] 共通の登録項目を設定し、更新イベントEn登録処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param bo 登録項目
     * @param dbo ビジネスオブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     * @return 登録行数
     */
    private int insertEDataEvent(DBConnection conn, EDataSaEventBO bo, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        bo.setDataSakuseiId(dbo.getDataSakuseiId());      // データ作成要求管理ＩＤ
        bo.setDataSaId(dbo.getDataSaId());                // データ作成要求ＩＤ
        bo.setKansiIraiId(dbo.getKansiIraiId());          // 監視依頼ＩＤ
        bo.setDataSasbtCd(dbo.getDataSasbtCd());          // データ作成識別ＣＤ
        bo.setDataSatblId(dbo.getDataSatblId());          // データ作成対象ＩＤ
        bo.setRecUpdateId(dbo.getUserId());               // レコード更新者

        // 登録処理を行います。
        EDataSaEventInsertDAO dataSaEvInsDao =
            new EDataSaEventInsertDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = dataSaEvInsDao.insert(conn, bo);
        return count;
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
 * $Log: MonitorDataInsertEvEsBillTreeBilBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
