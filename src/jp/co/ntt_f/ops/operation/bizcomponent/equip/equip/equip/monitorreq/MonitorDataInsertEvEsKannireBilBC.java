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
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ビルの簡易ＲＥEn更新イベント登録機能のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 */
public final class MonitorDataInsertEvEsKannireBilBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataInsertEvEsKannireBilBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataInsertEvEsKannireBilBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビルの簡易ＲＥEn更新イベント登録機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorDataInsertEvEsKannireBilBC(BusinessComponentContext context) {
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

            // 更新後・更新前データより更新イベントテーブルに登録します。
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
     * <p>[概 要] 更新後・更新前データより更新イベントテーブルに登録します。</p>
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

        // 更新後・更新前データを取得します。
        EsKannireSelectUpdDeleteBilDAO esKannireSelInsDao =
                new EsKannireSelectUpdDeleteBilDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList selRow = (ArrayList)esKannireSelInsDao.select(conn, dbo);
        int count = 0;

        for (int i = 0; i < selRow.size(); i++) {
            // 更新前データを取得します。
            EsKannireBO selOld = ((MonitorDataSelectOldNewEsKannireBO)selRow.get(i)).getOldDataList();
            // 更新後データを取得します。
            EsKannireBO selNew = ((MonitorDataSelectOldNewEsKannireBO)selRow.get(i)).getNewDataList();

            // データ反映更新イベントテーブル登録を行います。
            if (selOld.getKannireId() != null && selNew.getKannireId() == null) {
                // パターン１：更新前データ：あり、更新後データ：なしの場合

                // パラメータを設定します。
                EDataSaEventBO resBo = new EDataSaEventBO();
                resBo.setDataSakbnCd(DataSakbnCdConstants.DEL_SIRU); // データ反映区分ＣＤ(103:SIRUの削除)
                resBo.setBillId(selOld.getBillId());                 // ビルＩＤ(更新前.ビルＩＤ)
                resBo.setXferId(null);                               // 情報転送装置ＩＤ(なし)
                resBo.setSotiId(selOld.getKannireId());              // 監視装置ＩＤ(更新前.簡易ＲＥＩＤ)
                resBo.setKeihouCd(NullValueConstants.INT_NULL);      // 警報内容ＣＤ(なし)
                resBo.setKeihousbtCd(NullValueConstants.INT_NULL);   // 警報種別ＣＤ(なし)
                resBo.setKeihoSibtCd(NullValueConstants.INT_NULL);   // 警報識別ＣＤ(なし)
                resBo.setKeihoSistCd(NullValueConstants.INT_NULL);   // 警報識別詳細ＣＤ(なし)

                // パラメータに共通項目を追加して、登録処理を行います。
                count += insertEDataEvent(conn, resBo, dbo);

            } else if (selOld.getKannireId() != null && selNew.getKannireId() != null) {

                // パターン２：設置フロアＣＤor簡易ＲＥ名称（共有）or簡易ＲＥ名称（個別）
                //             or号器or資産管理会社ＣＤor資産管理事業所ＣＤ：変更ありの場合
                if (selOld.getFloorCd() != selNew.getFloorCd()
                        || !selOld.getKannireCnm().equals(selNew.getKannireCnm())
                        || (selOld.getKannireKnm() == null && selNew.getKannireKnm() != null)
                        || (selOld.getKannireKnm() != null && !selOld.getKannireKnm().equals(selNew.getKannireKnm()))
                        || selOld.getGoki() != selNew.getGoki()
                        || selOld.getSisnkaiCd() != selNew.getSisnkaiCd()
                        || selOld.getSisnjgshCd() != selNew.getSisnjgshCd()) {

                    // パラメータを設定します。
                    EDataSaEventBO resBo = new EDataSaEventBO();
                    resBo.setDataSakbnCd(DataSakbnCdConstants.UPD_UDGENALARM_SIRU); // データ反映区分ＣＤ(104:発生中警報更新)
                    resBo.setBillId(selOld.getBillId());                 // ビルＩＤ(更新前.ビルＩＤ)
                    resBo.setXferId(null);                               // 情報転送装置ＩＤ(なし)
                    resBo.setSotiId(selOld.getKannireId());              // 監視装置ＩＤ(更新前.簡易ＲＥＩＤ)
                    resBo.setKeihouCd(NullValueConstants.INT_NULL);      // 警報内容ＣＤ(なし)
                    resBo.setKeihousbtCd(NullValueConstants.INT_NULL);   // 警報種別ＣＤ(なし)
                    resBo.setKeihoSibtCd(NullValueConstants.INT_NULL);   // 警報識別ＣＤ(なし)
                    resBo.setKeihoSistCd(NullValueConstants.INT_NULL);   // 警報識別詳細ＣＤ(なし)

                    // パラメータに共通項目を追加して、登録処理を行います。
                    count += insertEDataEvent(conn, resBo, dbo);

                }
            }

        }

        if (MHH.isDebug()) {
            MHH.debug("@@@簡易ＲＥEn更新前更新後データ登録 : (" + count + "件)");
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
        EsKannireSelectInsertBilDAO esKannireSelInsDao =
                new EsKannireSelectInsertBilDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList selRow = (ArrayList)esKannireSelInsDao.select(conn, dbo);
        int count = 0;

        for (int i = 0; i < selRow.size(); i++) {
            // 追加データを取得します。
            EsKannireBO selIns = (EsKannireBO)selRow.get(i);

            // パラメータを設定します。
            EDataSaEventBO resBo = new EDataSaEventBO();
            resBo.setDataSakbnCd(DataSakbnCdConstants.ADD_SIRU); // データ反映区分ＣＤ(105:SIRUの追加)
            resBo.setBillId(selIns.getBillId());                 // ビルＩＤ(追加.ビルＩＤ)
            resBo.setXferId(null);                               // 情報転送装置ＩＤ(なし)
            resBo.setSotiId(selIns.getKannireId());              // 監視装置ＩＤ(追加.簡易ＲＥＩＤ)
            resBo.setKeihouCd(NullValueConstants.INT_NULL);      // 警報内容ＣＤ(なし)
            resBo.setKeihousbtCd(NullValueConstants.INT_NULL);   // 警報種別ＣＤ(なし)
            resBo.setKeihoSibtCd(NullValueConstants.INT_NULL);   // 警報識別ＣＤ(なし)
            resBo.setKeihoSistCd(NullValueConstants.INT_NULL);   // 警報識別詳細ＣＤ(なし)

            // パラメータに共通項目を追加して、登録処理を行います。
            count += insertEDataEvent(conn, resBo, dbo);

       }

        if (MHH.isDebug()) {
            MHH.debug("@@@簡易ＲＥEn追加データ登録 : (" + count + "件)");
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
 * $Log: MonitorDataInsertEvEsKannireBilBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
