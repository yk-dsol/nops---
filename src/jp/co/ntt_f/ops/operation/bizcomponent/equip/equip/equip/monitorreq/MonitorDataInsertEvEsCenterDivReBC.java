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
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateReMdbMessageBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.DataSakbnCdConstants;
import jp.co.ntt_f.ops.common.constants.TushinCdConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＲＥのセンタ接続装置En更新イベント登録機能のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 */
public final class MonitorDataInsertEvEsCenterDivReBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataInsertEvEsCenterDivReBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataInsertEvEsCenterDivReBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＲＥのセンタ接続装置En更新イベント登録機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorDataInsertEvEsCenterDivReBC(BusinessComponentContext context) {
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

        MonitorDataCreateReMdbMessageBO req = (MonitorDataCreateReMdbMessageBO)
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

        // 通信異常データを取得します。
        ETushinBO selTushinCenter = new ETushinBO();
        ETushinSelectDAO eTushinSelDao = new ETushinSelectDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList aryTushin = (ArrayList)eTushinSelDao.select(conn, dbo);
        for (int i = 0; i < aryTushin.size(); i++) {
            ETushinBO selTushin = (ETushinBO)aryTushin.get(i);
            // センタ接続装置の通信異常データの場合、データを取得します。
            if (selTushin.getTushinCd() == TushinCdConstants.MURE_COMM_TRBL) {
                selTushinCenter.setKeihousbtCd(selTushin.getKeihousbtCd());
                selTushinCenter.setKeihoSibtCd(selTushin.getKeihoSibtCd());
                selTushinCenter.setKeihoSistCd(selTushin.getKeihoSistCd());
            }
        }

        // 更新後・更新前データを取得します。
        EsCenterDivSelectUpdDeleteReDAO esCenterDivSelInsDao =
                new EsCenterDivSelectUpdDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList selRow = (ArrayList)esCenterDivSelInsDao.select(conn, dbo);
        int count = 0;

        for (int i = 0; i < selRow.size(); i++) {
            // 削除データを取得します。
            EsCenterDivBO selOld = ((MonitorDataSelectOldNewEsCenterDivBO)selRow.get(i)).getOldDataList();
            // 更新後データを取得します。
            EsCenterDivBO selNew = ((MonitorDataSelectOldNewEsCenterDivBO)selRow.get(i)).getNewDataList();

            // データ反映更新イベントテーブル登録を行います。
            if (selOld.getCenterDivId() != null && selNew.getCenterDivId() == null) {
                // パターン１：更新前データ：あり、更新後データ：なしの場合

                // パラメータを設定します。
                EDataSaEventBO resBo1 = new EDataSaEventBO();
                resBo1.setDataSakbnCd(DataSakbnCdConstants.DEL_CENTERCONNECTEQUIP); // データ反映区分ＣＤ(218:センタ接続装置の削除)
                resBo1.setBillId(selOld.getBillId());                 // ビルＩＤ(更新前.ビルＩＤ)
                resBo1.setXferId(null);                               // 情報転送装置ＩＤ(なし)
                resBo1.setSotiId(selOld.getCenterDivId());            // 監視装置ＩＤ(更新前.センタ接続装置ＩＤ)
                resBo1.setKeihouCd(TushinCdConstants.MURE_COMM_TRBL); // 警報内容ＣＤ(1:センタ接続装置通信異常)
                resBo1.setKeihousbtCd(selTushinCenter.getKeihousbtCd());   // 警報種別ＣＤ
                resBo1.setKeihoSibtCd(selTushinCenter.getKeihoSibtCd());   // 警報識別ＣＤ
                resBo1.setKeihoSistCd(selTushinCenter.getKeihoSistCd());   // 警報識別詳細ＣＤ

                // パラメータに共通項目を追加して、登録処理を行います。
                count += insertEDataEvent(conn, resBo1, dbo);

            } else if (selOld.getCenterDivId() != null && selNew.getCenterDivId() != null) {

                String oldCenterDivKNm = "";
                String newCenterDivKNm = "";
                String oldTaioubunruiCd = "";
                String newTaioubunruiCd = "";
                if (selOld.getCenterDivKNm() != null) {
                    oldCenterDivKNm = selOld.getCenterDivKNm();
                }
                if (selNew.getCenterDivKNm() != null) {
                    newCenterDivKNm = selNew.getCenterDivKNm();
                }
                if (selOld.getTaioubunruiCd() != null) {
                    oldTaioubunruiCd = selOld.getTaioubunruiCd().toString();
                }
                if (selNew.getTaioubunruiCd() != null) {
                    newTaioubunruiCd = selNew.getTaioubunruiCd().toString();
                }

                // パターン２：更新前・更新後データ：あり
                // 設置フロアＣＤor監視装置名称（共有）or監視装置名称（個別）or号器
                //  or対応分類ＩＤor資産管理会社ＣＤor資産管理事業所ＣＤ：変更ありの場合
                if (!(selOld.getFloorCd().equals(selNew.getFloorCd()))
                        || !(selOld.getCenterDivCNm().equals(selNew.getCenterDivCNm()))
                        || !(oldCenterDivKNm.equals(newCenterDivKNm))
                        || !(selOld.getGoki().equals(selNew.getGoki()))
                        || !(oldTaioubunruiCd.equals(newTaioubunruiCd))
                        || !(selOld.getSisnkaiCd().equals(selNew.getSisnkaiCd()))
                        || !(selOld.getSisnjgshCd().equals(selNew.getSisnjgshCd()))) {

                    // パラメータを設定します。
                    EDataSaEventBO resBo2 = new EDataSaEventBO();
                    resBo2.setDataSakbnCd(
                            DataSakbnCdConstants.UPD_UDGENALARM_CENTERCONNECTEQUIP); // データ反映区分ＣＤ(213:発生中警報更新)
                    resBo2.setBillId(selOld.getBillId());                 // ビルＩＤ(更新前.ビルＩＤ)
                    resBo2.setXferId(null);                               // 情報転送装置ＩＤ(なし)
                    resBo2.setSotiId(selOld.getCenterDivId());            // 監視装置ＩＤ(更新前.センタ接続装置ＩＤ)
                    resBo2.setKeihouCd(TushinCdConstants.MURE_COMM_TRBL); // 警報内容ＣＤ(1:センタ接続装置通信異常)
                    resBo2.setKeihousbtCd(selTushinCenter.getKeihousbtCd());   // 警報種別ＣＤ
                    resBo2.setKeihoSibtCd(selTushinCenter.getKeihoSibtCd());   // 警報識別ＣＤ
                    resBo2.setKeihoSistCd(selTushinCenter.getKeihoSistCd());   // 警報識別詳細ＣＤ

                    // パラメータに共通項目を追加して、登録処理を行います。
                    count += insertEDataEvent(conn, resBo2, dbo);
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("@@@センタ接続装置En更新前更新後データ登録 : (" + count + "件)");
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
        EsCenterDivSelectInsertReDAO esCenterDivSelInsDao =
                new EsCenterDivSelectInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList selRow = (ArrayList)esCenterDivSelInsDao.select(conn, dbo);
        int count = 0;

        for (int i = 0; i < selRow.size(); i++) {
            // 追加データを取得します。
            EsCenterDivBO selIns = (EsCenterDivBO)selRow.get(i);

            // パラメータを設定します。
            EDataSaEventBO resBo = new EDataSaEventBO();
            resBo.setDataSakbnCd(DataSakbnCdConstants.ADD_CENTERCONNECTEQUIP); // データ反映区分ＣＤ(212:センタ接続装置の追加)
            resBo.setBillId(selIns.getBillId());                 // ビルＩＤ(追加.ビルＩＤ)
            resBo.setXferId(null);                               // 情報転送装置ＩＤ(なし)
            resBo.setSotiId(selIns.getCenterDivId());            // 監視装置ＩＤ(追加.センタ接続装置ＩＤ)
            resBo.setKeihouCd(NullValueConstants.INT_NULL);      // 警報内容ＣＤ(なし)
            resBo.setKeihousbtCd(NullValueConstants.INT_NULL);   // 警報種別ＣＤ(なし)
            resBo.setKeihoSibtCd(NullValueConstants.INT_NULL);   // 警報識別ＣＤ(なし)
            resBo.setKeihoSistCd(NullValueConstants.INT_NULL);   // 警報識別詳細ＣＤ(なし)

            // パラメータに共通項目を追加して、登録処理を行います。
            count += insertEDataEvent(conn, resBo, dbo);
        }

        if (MHH.isDebug()) {
            MHH.debug("@@@センタ接続装置En追加データ登録 : (" + count + "件)");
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
 * $Log: MonitorDataInsertEvEsCenterDivReBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
