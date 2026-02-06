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
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＲＥの監視装置En更新イベント登録機能のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/08/04 CWK2-0048 MA 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 * @author 2006/08/04 津崎 真一 CWK2-0048 MA 故障対応
 */
public final class MonitorDataInsertEvEsSotiReBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataInsertEvEsSotiReBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataInsertEvEsSotiReBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＲＥの監視装置En更新イベント登録機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorDataInsertEvEsSotiReBC(BusinessComponentContext context) {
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

        // 更新後・更新前データを取得します。
        EsSotiSelectUpdDeleteReDAO esSotiSelInsDao =
                new EsSotiSelectUpdDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList selRow = (ArrayList)esSotiSelInsDao.select(conn, dbo);
        int count = 0;

        for (int i = 0; i < selRow.size(); i++) {
            // 削除データを取得します。
            EsSotiBO selOld = ((MonitorDataSelectOldNewEsSotiBO)selRow.get(i)).getOldDataList();
            // 更新後データを取得します。
            EsSotiBO selNew = ((MonitorDataSelectOldNewEsSotiBO)selRow.get(i)).getNewDataList();

            // データ反映更新イベントテーブル登録を行います。
            if (selOld.getKsouchiRid() != null && selNew.getKsouchiRid() == null) {
                // パターン１：更新前データ：あり、更新後データ：なしの場合

                // パラメータを設定します。
                EDataSaEventBO resBo1 = new EDataSaEventBO();
                resBo1.setDataSakbnCd(DataSakbnCdConstants.DEL_MONITOREQUIP);   // データ反映区分ＣＤ(205:監視装置の削除)
                resBo1.setBillId(selOld.getBillId());                 // ビルＩＤ(削除.ビルＩＤ)
                resBo1.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                resBo1.setSotiId(selOld.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
                resBo1.setKeihouCd(NullValueConstants.INT_NULL);      // 警報内容ＣＤ(なし)
                resBo1.setKeihousbtCd(NullValueConstants.INT_NULL);   // 警報種別ＣＤ(なし)
                resBo1.setKeihoSibtCd(NullValueConstants.INT_NULL);   // 警報識別ＣＤ(なし)
                resBo1.setKeihoSistCd(NullValueConstants.INT_NULL);   // 警報識別詳細ＣＤ(なし)

                // パラメータに共通項目を追加して、登録処理を行います。
                count += insertEDataEvent(conn, resBo1, dbo);

            } else if (selOld.getKsouchiRid() != null && selNew.getKsouchiRid() != null) {

                String oldXferunitId = "";
                String newXferunitId = "";
                String oldSitenCd = "";
                String newSitenCd = "";
                String oldEigyoCd = "";
                String newEigyoCd = "";
                String oldScCd = "";
                String newScCd = "";
// CWK2-0048 MA 追加開始
                String oldXferId = "";
                String newXferId = "";
// CWK2-0048 MA 追加終了
                if (selOld.getXferunitId() != null) {
                    oldXferunitId = selOld.getXferunitId();
                }
                if (selNew.getXferunitId() != null) {
                    newXferunitId = selNew.getXferunitId();
                }
                if (selOld.getSitenCd() != null) {
                    oldSitenCd = selOld.getSitenCd().toString();
                }
                if (selNew.getSitenCd() != null) {
                    newSitenCd = selNew.getSitenCd().toString();
                }
                if (selOld.getEigyoCd() != null) {
                    oldEigyoCd = selOld.getEigyoCd().toString();
                }
                if (selNew.getEigyoCd() != null) {
                    newEigyoCd = selNew.getEigyoCd().toString();
                }
                if (selOld.getScCd() != null) {
                    oldScCd = selOld.getScCd().toString();
                }
                if (selNew.getScCd() != null) {
                    newScCd = selNew.getScCd().toString();
                }
// CWK2-0048 MA 追加開始
                if (selOld.getXferId() != null) {
                    oldXferId = selOld.getXferId().toString();
                }
                if (selNew.getXferId() != null) {
                    newXferId = selNew.getXferId().toString();
                }
// CWK2-0048 MA 追加終了

                // パターン２：更新前・更新後データ：あり
// CWK2-0048 MA 追加開始
                // 情報転送装置ＩＤor情報転送装置ユニットＩＤ：変更ありの場合
                if (!(oldXferId.equals(newXferId))
                        || !(oldXferunitId.equals(newXferunitId))) {
                    // パラメータを設定します。
                    EDataSaEventBO resBo4 = new EDataSaEventBO();
                    resBo4.setDataSakbnCd(DataSakbnCdConstants.DEL_MONITOREQUIP);   // データ反映区分ＣＤ(205:監視装置の削除)
                    resBo4.setBillId(selOld.getBillId());                 // ビルＩＤ(削除.ビルＩＤ)
                    resBo4.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                    resBo4.setSotiId(selOld.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
                    resBo4.setKeihouCd(NullValueConstants.INT_NULL);      // 警報内容ＣＤ(なし)
                    resBo4.setKeihousbtCd(NullValueConstants.INT_NULL);   // 警報種別ＣＤ(なし)
                    resBo4.setKeihoSibtCd(NullValueConstants.INT_NULL);   // 警報識別ＣＤ(なし)
                    resBo4.setKeihoSistCd(NullValueConstants.INT_NULL);   // 警報識別詳細ＣＤ(なし)

                    // パラメータに共通項目を追加して、登録処理を行います。
                    count += insertEDataEvent(conn, resBo4, dbo);

                    // パラメータを設定します。
                    EDataSaEventBO resBo5 = new EDataSaEventBO();
                    resBo5.setDataSakbnCd(DataSakbnCdConstants.ADD_MONITOREQUIP);   // データ反映区分ＣＤ(207:監視装置の追加)
                    resBo5.setBillId(selNew.getBillId());                 // ビルＩＤ(変更後.ビルＩＤ)
                    resBo5.setXferId(selNew.getXferId());                 // 情報転送装置ＩＤ(変更後.情報転送装置ＩＤ)
                    resBo5.setSotiId(selNew.getSotiId());                 // 監視装置ＩＤ(変更後.監視装置ＩＤ)
                    resBo5.setKeihouCd(NullValueConstants.INT_NULL);      // 警報内容ＣＤ(なし)
                    resBo5.setKeihousbtCd(NullValueConstants.INT_NULL);   // 警報種別ＣＤ(なし)
                    resBo5.setKeihoSibtCd(NullValueConstants.INT_NULL);   // 警報識別ＣＤ(なし)
                    resBo5.setKeihoSistCd(NullValueConstants.INT_NULL);   // 警報識別詳細ＣＤ(なし)

                    // パラメータに共通項目を追加して、登録処理を行います。
                    count += insertEDataEvent(conn, resBo5, dbo);
                }
// CWK2-0048 MA 追加終了

// CWK2-0048 MA 修正開始
                //// 情報転送装置ユニットＩＤorブロック支店ＣＤor県域支店ＣＤorサービスセンタＣＤ：変更ありの場合
                //if (!(oldXferunitId.equals(newXferunitId))
                //        || !(oldSitenCd.equals(newSitenCd))
                //        || !(oldEigyoCd.equals(newEigyoCd))
                //        || !(oldScCd.equals(newScCd))) {
                // ブロック支店ＣＤor県域支店ＣＤorサービスセンタＣＤ：変更ありの場合
                if (!(oldSitenCd.equals(newSitenCd))
                        || !(oldEigyoCd.equals(newEigyoCd))
                        || !(oldScCd.equals(newScCd))) {
// CWK2-0048 MA 修正終了

                    // パラメータを設定します。
                    EDataSaEventBO resBo2 = new EDataSaEventBO();
                    resBo2.setDataSakbnCd(DataSakbnCdConstants.DEL_MONITOREQUIP);   // データ反映区分ＣＤ(205:監視装置の削除)
                    resBo2.setBillId(selOld.getBillId());                 // ビルＩＤ(削除.ビルＩＤ)
                    resBo2.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                    resBo2.setSotiId(selOld.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
                    resBo2.setKeihouCd(NullValueConstants.INT_NULL);      // 警報内容ＣＤ(なし)
                    resBo2.setKeihousbtCd(NullValueConstants.INT_NULL);   // 警報種別ＣＤ(なし)
                    resBo2.setKeihoSibtCd(NullValueConstants.INT_NULL);   // 警報識別ＣＤ(なし)
                    resBo2.setKeihoSistCd(NullValueConstants.INT_NULL);   // 警報識別詳細ＣＤ(なし)

                    // パラメータに共通項目を追加して、登録処理を行います。
                    count += insertEDataEvent(conn, resBo2, dbo);

                } else {
// CWK2-0048 MA 追加開始
                    // 情報転送装置ＩＤand情報転送装置ユニットＩＤandブロック支店ＣＤand県域支店ＣＤandサービスセンタＣＤ
                    // ：変更なしの場合
                    if ((oldXferId.equals(newXferId))
                            && (oldXferunitId.equals(newXferunitId))) {
// CWK2-0048 MA 追加終了

                        String oldFloorCd = "";
                        String newFloorCd = "";
                        String oldSotNm1 = "";
                        String newSotNm1 = "";
                        String oldSotNm2 = "";
                        String newSotNm2 = "";
                        String oldGoki = "";
                        String newGoki = "";
                        String oldSisnkaiCd = "";
                        String newSisnkaiCd = "";
                        String oldSisnjgshCd = "";
                        String newSisnjgshCd = "";
                        if (selOld.getFloorCd() != null) {
                            oldFloorCd = selOld.getFloorCd().toString();
                        }
                        if (selNew.getFloorCd() != null) {
                            newFloorCd = selNew.getFloorCd().toString();
                        }
                        if (selOld.getSotNm1() != null) {
                            oldSotNm1 = selOld.getSotNm1();
                        }
                        if (selNew.getSotNm1() != null) {
                            newSotNm1 = selNew.getSotNm1();
                        }
                        if (selOld.getSotNm2() != null) {
                            oldSotNm2 = selOld.getSotNm2();
                        }
                        if (selNew.getSotNm2() != null) {
                            newSotNm2 = selNew.getSotNm2();
                        }
                        if (selOld.getGoki() != null) {
                            oldGoki = selOld.getGoki().toString();
                        }
                        if (selNew.getGoki() != null) {
                            newGoki = selNew.getGoki().toString();
                        }
                        if (selOld.getSisnkaiCd() != null) {
                            oldSisnkaiCd = selOld.getSisnkaiCd().toString();
                        }
                        if (selNew.getSisnkaiCd() != null) {
                            newSisnkaiCd = selNew.getSisnkaiCd().toString();
                        }
                        if (selOld.getSisnjgshCd() != null) {
                            oldSisnjgshCd = selOld.getSisnjgshCd().toString();
                        }
                        if (selNew.getSisnjgshCd() != null) {
                            newSisnjgshCd = selNew.getSisnjgshCd().toString();
                        }

                        // パターン３：更新前・更新後データ：あり
                        // 情報転送装置ユニットＩＤorブロック支店ＣＤor県域支店ＣＤorサービスセンタＣＤ：変更なし
                        // 設置フロアＣＤor監視装置名称（共有）or監視装置名称（個別）or号器
                        //  or資産管理会社ＣＤor資産管理事業所ＣＤ：変更ありの場合
                        if (!(oldFloorCd.equals(newFloorCd))
                                || !(oldSotNm1.equals(newSotNm1))
                                || !(oldSotNm2.equals(newSotNm2))
                                || !(oldGoki.equals(newGoki))
                                || !(oldSisnkaiCd.equals(newSisnkaiCd))
                                || !(oldSisnjgshCd.equals(newSisnjgshCd))) {

                            // パラメータを設定します。
                            EDataSaEventBO resBo3 = new EDataSaEventBO();
                            resBo3.setDataSakbnCd(
                                    DataSakbnCdConstants.UPD_UDGENALARM_MONITOREQUIP); // データ反映区分ＣＤ(206:発生中警報更新)
                            resBo3.setBillId(selOld.getBillId());                 // ビルＩＤ(削除.ビルＩＤ)
                            resBo3.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                            resBo3.setSotiId(selOld.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
                            resBo3.setKeihouCd(NullValueConstants.INT_NULL);      // 警報内容ＣＤ(なし)
                            resBo3.setKeihousbtCd(NullValueConstants.INT_NULL);   // 警報種別ＣＤ(なし)
                            resBo3.setKeihoSibtCd(NullValueConstants.INT_NULL);   // 警報識別ＣＤ(なし)
                            resBo3.setKeihoSistCd(NullValueConstants.INT_NULL);   // 警報識別詳細ＣＤ(なし)

                            // パラメータに共通項目を追加して、登録処理を行います。
                            count += insertEDataEvent(conn, resBo3, dbo);
                        }
// CWK2-0048 MA 追加行
                    }
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("@@@監視装置En削除更新後データ登録 : (" + count + "件)");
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
        EsSotiSelectInsertReDAO esSotiSelInsDao =
                new EsSotiSelectInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList selRow = (ArrayList)esSotiSelInsDao.select(conn, dbo);
        int count = 0;

        for (int i = 0; i < selRow.size(); i++) {
            // 追加データを取得します。
            EsSotiBO selIns = (EsSotiBO)selRow.get(i);

            // パラメータを設定します。
            EDataSaEventBO resBo = new EDataSaEventBO();
            resBo.setDataSakbnCd(DataSakbnCdConstants.ADD_MONITOREQUIP);   // データ反映区分ＣＤ(207:監視装置の追加)
            resBo.setBillId(selIns.getBillId());                 // ビルＩＤ(追加.ビルＩＤ)
            resBo.setXferId(selIns.getXferId());                 // 情報転送装置ＩＤ(追加.情報転送装置ＩＤ)
            resBo.setSotiId(selIns.getSotiId());                 // 監視装置ＩＤ(追加.監視装置ＩＤ)
            resBo.setKeihouCd(NullValueConstants.INT_NULL);      // 警報内容ＣＤ(なし)
            resBo.setKeihousbtCd(NullValueConstants.INT_NULL);   // 警報種別ＣＤ(なし)
            resBo.setKeihoSibtCd(NullValueConstants.INT_NULL);   // 警報識別ＣＤ(なし)
            resBo.setKeihoSistCd(NullValueConstants.INT_NULL);   // 警報識別詳細ＣＤ(なし)

            // パラメータに共通項目を追加して、登録処理を行います。
            count += insertEDataEvent(conn, resBo, dbo);
        }

        if (MHH.isDebug()) {
            MHH.debug("@@@監視装置En追加データ登録 : (" + count + "件)");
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
 * $Log: MonitorDataInsertEvEsSotiReBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
