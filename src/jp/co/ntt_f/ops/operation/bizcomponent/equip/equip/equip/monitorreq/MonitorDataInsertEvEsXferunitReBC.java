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
import jp.co.ntt_f.ops.common.constants.XferUnitSbtConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＲＥの情報転送装置ユニットEn更新イベント登録機能のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <P>[履 歴] 2006/08/04 CWK2-0048 MA 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 * @author 2006/08/04 津崎 真一 CWK2-0048 MA 故障対応
 */
public final class MonitorDataInsertEvEsXferunitReBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataInsertEvEsXferunitReBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataInsertEvEsXferunitReBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＲＥの情報転送装置ユニットEn更新イベント登録機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorDataInsertEvEsXferunitReBC(BusinessComponentContext context) {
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
        ETushinBO selTushinFu = new ETushinBO();
        ETushinBO selTushinSlu = new ETushinBO();
        ETushinBO selTushinMlu = new ETushinBO();
        ETushinSelectDAO eTushinSelDao = new ETushinSelectDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList aryTushin = (ArrayList)eTushinSelDao.select(conn, dbo);
        for (int i = 0; i < aryTushin.size(); i++) {
            ETushinBO selTushin = (ETushinBO)aryTushin.get(i);
            // ＦＵの通信異常データの場合、データを取得します。
            if (selTushin.getTushinCd() == TushinCdConstants.FU_COMM_TRBL) {
                selTushinFu.setKeihousbtCd(selTushin.getKeihousbtCd());
                selTushinFu.setKeihoSibtCd(selTushin.getKeihoSibtCd());
                selTushinFu.setKeihoSistCd(selTushin.getKeihoSistCd());
            }
            // Ｓ／Ｌ－Ｕの通信異常データの場合、データを取得します。
            if (selTushin.getTushinCd() == TushinCdConstants.SLU_COMM_TRBL) {
                selTushinSlu.setKeihousbtCd(selTushin.getKeihousbtCd());
                selTushinSlu.setKeihoSibtCd(selTushin.getKeihoSibtCd());
                selTushinSlu.setKeihoSistCd(selTushin.getKeihoSistCd());
            }
            // Ｍ／Ｌ－Ｕの通信異常データの場合、データを取得します。
            if (selTushin.getTushinCd() == TushinCdConstants.MLU_COMM_TRBL) {
                selTushinMlu.setKeihousbtCd(selTushin.getKeihousbtCd());
                selTushinMlu.setKeihoSibtCd(selTushin.getKeihoSibtCd());
                selTushinMlu.setKeihoSistCd(selTushin.getKeihoSistCd());
            }
        }

        // 更新後・更新前データを取得します。
        EsXferunitSelectUpdDeleteReDAO esXferunitSelInsDao =
                new EsXferunitSelectUpdDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList selRow = (ArrayList)esXferunitSelInsDao.select(conn, dbo);
        int count = 0;

        for (int i = 0; i < selRow.size(); i++) {
            // 削除データを取得します。
            EsXferunitBO selOld = ((MonitorDataSelectOldNewEsXferunitBO)selRow.get(i)).getOldDataList();
            // 更新後データを取得します。
            EsXferunitBO selNew = ((MonitorDataSelectOldNewEsXferunitBO)selRow.get(i)).getNewDataList();

            // データ反映更新イベントテーブル登録を行います。
            if (selOld.getXferunitId() != null && selNew.getXferunitId() == null) {
                // パターン１：更新前データ：あり、更新後データ：なしの場合

                // パラメータを設定します。
                EDataSaEventBO resBo1 = new EDataSaEventBO();
                resBo1.setDataSakbnCd(DataSakbnCdConstants.DEL_INFOTRANSEQUIPUNIT); // データ反映区分ＣＤ(219:情報転送装置ユニットの削除)
                resBo1.setBillId(selOld.getBillId());                 // ビルＩＤ(削除.ビルＩＤ)
                resBo1.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                resBo1.setSotiId(selOld.getXferunitId());             // 監視装置ＩＤ(削除.情報転送装置ユニットＩＤ)
                switch (selOld.getXferunitSbt()) {
                case XferUnitSbtConstants.SBT_FU : // 更新前.情報転送装置ユニット種別(1:ＦＵ)
                    resBo1.setKeihouCd(TushinCdConstants.FU_COMM_TRBL);         // 警報内容ＣＤ
                    resBo1.setKeihousbtCd(selTushinFu.getKeihousbtCd());        // 警報種別ＣＤ
                    resBo1.setKeihoSibtCd(selTushinFu.getKeihoSibtCd());        // 警報識別ＣＤ
                    resBo1.setKeihoSistCd(selTushinFu.getKeihoSistCd());        // 警報識別詳細ＣＤ
                    break;
                case XferUnitSbtConstants.SBT_SLU : // 更新前.情報転送装置ユニット種別(2:Ｓ／Ｌ－Ｕ)
                    resBo1.setKeihouCd(TushinCdConstants.SLU_COMM_TRBL);        // 警報内容ＣＤ
                    resBo1.setKeihousbtCd(selTushinSlu.getKeihousbtCd());       // 警報種別ＣＤ
                    resBo1.setKeihoSibtCd(selTushinSlu.getKeihoSibtCd());       // 警報識別ＣＤ
                    resBo1.setKeihoSistCd(selTushinSlu.getKeihoSistCd());       // 警報識別詳細ＣＤ
                    break;
                case XferUnitSbtConstants.SBT_MLU : // 更新前.情報転送装置ユニット種別(3:Ｍ／Ｌ－Ｕ)
                    resBo1.setKeihouCd(TushinCdConstants.MLU_COMM_TRBL);        // 警報内容ＣＤ
                    resBo1.setKeihousbtCd(selTushinMlu.getKeihousbtCd());       // 警報種別ＣＤ
                    resBo1.setKeihoSibtCd(selTushinMlu.getKeihoSibtCd());       // 警報識別ＣＤ
                    resBo1.setKeihoSistCd(selTushinMlu.getKeihoSistCd());       // 警報識別詳細ＣＤ
                    break;
                default :
                    break;
                }

                // パラメータに共通項目を追加して、登録処理を行います。
                count += insertEDataEvent(conn, resBo1, dbo);

            } else if (selOld.getXferunitId() != null && selNew.getXferunitId() != null) {

                // パターン２：更新前・更新後データ：あり
// CWK2-0048 MA 修正開始
                //// センタ接続装置ＩＤ：変更ありの場合
                //if (!(selOld.getCenterDivId().equals(selNew.getCenterDivId()))) {
                // センタ接続装置ＩＤor情報転送装置ＩＤ：変更ありの場合
                if (!(selOld.getCenterDivId().equals(selNew.getCenterDivId()))
                        || !(selOld.getXferId().equals(selNew.getXferId()))) {
// CWK2-0048 MA 修正終了

                    // パラメータを設定します。
                    EDataSaEventBO resBo2 = new EDataSaEventBO();
// CWK2-0048 MA 修正開始
                    //resBo2.setDataSakbnCd(DataSakbnCdConstants.DEL_ALARM);   // データ反映区分ＣＤ(201:警報削除)
                    resBo2.setDataSakbnCd(DataSakbnCdConstants.DEL_INFOTRANSEQUIPUNIT);   // データ反映区分ＣＤ(219:情報転送装置ユニット削除)
// CWK2-0048 MA 修正終了
                    resBo2.setBillId(selOld.getBillId());                 // ビルＩＤ(削除.ビルＩＤ)
                    resBo2.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                    resBo2.setSotiId(selOld.getXferunitId());             // 監視装置ＩＤ(削除.情報転送装置ユニットＩＤ)
                    switch (selOld.getXferunitSbt()) {
                    case XferUnitSbtConstants.SBT_FU : // 更新前.情報転送装置ユニット種別(1:ＦＵ)
                        resBo2.setKeihouCd(TushinCdConstants.FU_COMM_TRBL);         // 警報内容ＣＤ
                        resBo2.setKeihousbtCd(selTushinFu.getKeihousbtCd());        // 警報種別ＣＤ
                        resBo2.setKeihoSibtCd(selTushinFu.getKeihoSibtCd());        // 警報識別ＣＤ
                        resBo2.setKeihoSistCd(selTushinFu.getKeihoSistCd());        // 警報識別詳細ＣＤ
                        break;
                    case XferUnitSbtConstants.SBT_SLU : // 更新前.情報転送装置ユニット種別(2:Ｓ／Ｌ－Ｕ)
                        resBo2.setKeihouCd(TushinCdConstants.SLU_COMM_TRBL);        // 警報内容ＣＤ
                        resBo2.setKeihousbtCd(selTushinSlu.getKeihousbtCd());       // 警報種別ＣＤ
                        resBo2.setKeihoSibtCd(selTushinSlu.getKeihoSibtCd());       // 警報識別ＣＤ
                        resBo2.setKeihoSistCd(selTushinSlu.getKeihoSistCd());       // 警報識別詳細ＣＤ
                        break;
                    case XferUnitSbtConstants.SBT_MLU : // 更新前.情報転送装置ユニット種別(3:Ｍ／Ｌ－Ｕ)
                        resBo2.setKeihouCd(TushinCdConstants.MLU_COMM_TRBL);        // 警報内容ＣＤ
                        resBo2.setKeihousbtCd(selTushinMlu.getKeihousbtCd());       // 警報種別ＣＤ
                        resBo2.setKeihoSibtCd(selTushinMlu.getKeihoSibtCd());       // 警報識別ＣＤ
                        resBo2.setKeihoSistCd(selTushinMlu.getKeihoSistCd());       // 警報識別詳細ＣＤ
                        break;
                    default :
                        break;
                    }

                    // パラメータに共通項目を追加して、登録処理を行います。
                    count += insertEDataEvent(conn, resBo2, dbo);

// CWK2-0048 MA 追加開始
                    // パラメータを設定します。
                    EDataSaEventBO resBo4 = new EDataSaEventBO();
                    resBo4.setDataSakbnCd(
                            DataSakbnCdConstants.ADD_INFOTRANSEQUIPUNIT); // データ反映区分ＣＤ(208:情報転送装置ユニット追加)
                    resBo4.setBillId(selNew.getBillId());                 // ビルＩＤ(更新後.ビルＩＤ)
                    resBo4.setXferId(selNew.getXferId());                 // 情報転送装置ＩＤ(更新後.情報転送装置ＩＤ)
                    resBo4.setSotiId(selNew.getXferunitId());             // 監視装置ＩＤ(更新後.情報転送装置ユニットＩＤ)
                    resBo4.setKeihouCd(NullValueConstants.INT_NULL);      // 警報内容ＣＤ(なし)
                    resBo4.setKeihousbtCd(NullValueConstants.INT_NULL);   // 警報種別ＣＤ(なし)
                    resBo4.setKeihoSibtCd(NullValueConstants.INT_NULL);   // 警報識別ＣＤ(なし)
                    resBo4.setKeihoSistCd(NullValueConstants.INT_NULL);   // 警報識別詳細ＣＤ(なし)

                    // パラメータに共通項目を追加して、登録処理を行います。
                    count += insertEDataEvent(conn, resBo4, dbo);
// CWK2-0048 MA 追加終了
                } else {

                    String oldXferunitCnm = "";
                    String newXferunitCnm = "";
                    String oldXferunitKnm = "";
                    String newXferunitKnm = "";
                    if (selOld.getXferunitCnm() != null) {
                        oldXferunitCnm = selOld.getXferunitCnm();
                    }
                    if (selNew.getXferunitCnm() != null) {
                        newXferunitCnm = selNew.getXferunitCnm();
                    }
                    if (selOld.getXferunitKnm() != null) {
                        oldXferunitKnm = selOld.getXferunitKnm();
                    }
                    if (selNew.getXferunitKnm() != null) {
                        newXferunitKnm = selNew.getXferunitKnm();
                    }

                    // パターン３：更新前・更新後データ：あり
                    // センタ接続装置ＩＤ：変更ありの場合
                    // 設置フロアＣＤor監視装置名称（共有）or監視装置名称（個別）or号器
                    //  or対応分類ＩＤor資産管理会社ＣＤor資産管理事業所ＣＤ：変更ありの場合
                    if (selOld.getFloorCd() != selNew.getFloorCd()
                            || !(oldXferunitCnm.equals(newXferunitCnm))
                            || !(oldXferunitKnm.equals(newXferunitKnm))
                            || selOld.getGoki() != selNew.getGoki()
                            || selOld.getTaioubunruiCd() != selNew.getTaioubunruiCd()
                            || selOld.getSisnkaiCd() != selNew.getSisnkaiCd()
                            || selOld.getSisnjgshCd() != selNew.getSisnjgshCd()) {

                        // パラメータを設定します。
                        EDataSaEventBO resBo3 = new EDataSaEventBO();
                        resBo3.setDataSakbnCd(
                                DataSakbnCdConstants.UPD_UDGENALARM_INFOTRANSEQUIPUNIT); // データ反映区分ＣＤ(209:発生中警報更新)
                        resBo3.setBillId(selOld.getBillId());                 // ビルＩＤ(削除.ビルＩＤ)
                        resBo3.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                        resBo3.setSotiId(selOld.getXferunitId());             // 監視装置ＩＤ(削除.情報転送装置ユニットＩＤ)
                        resBo3.setKeihouCd(NullValueConstants.INT_NULL);      // 警報内容ＣＤ(なし)
                        resBo3.setKeihousbtCd(NullValueConstants.INT_NULL);   // 警報種別ＣＤ(なし)
                        resBo3.setKeihoSibtCd(NullValueConstants.INT_NULL);   // 警報識別ＣＤ(なし)
                        resBo3.setKeihoSistCd(NullValueConstants.INT_NULL);   // 警報識別詳細ＣＤ(なし)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo3, dbo);
                    }
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("@@@情報転送装置ユニットEn更新前更新後データ登録 : (" + count + "件)");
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
        EsXferunitSelectInsertReDAO esXferunitSelInsDao =
                new EsXferunitSelectInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList selRow = (ArrayList)esXferunitSelInsDao.select(conn, dbo);
        int count = 0;

        for (int i = 0; i < selRow.size(); i++) {
            // 追加データを取得します。
            EsXferunitBO selIns = (EsXferunitBO)selRow.get(i);

            // パラメータを設定します。
            EDataSaEventBO resBo = new EDataSaEventBO();
            resBo.setDataSakbnCd(DataSakbnCdConstants.ADD_INFOTRANSEQUIPUNIT); // データ反映区分ＣＤ(208:情報転送装置ユニットの追加)
            resBo.setBillId(selIns.getBillId());                 // ビルＩＤ(追加.ビルＩＤ)
            resBo.setXferId(selIns.getXferId());                 // 情報転送装置ＩＤ(追加.情報転送装置ＩＤ)
            resBo.setSotiId(selIns.getXferunitId());             // 監視装置ＩＤ(追加.情報転送装置ユニットＩＤ)
            resBo.setKeihouCd(NullValueConstants.INT_NULL);      // 警報内容ＣＤ(なし)
            resBo.setKeihousbtCd(NullValueConstants.INT_NULL);   // 警報種別ＣＤ(なし)
            resBo.setKeihoSibtCd(NullValueConstants.INT_NULL);   // 警報識別ＣＤ(なし)
            resBo.setKeihoSistCd(NullValueConstants.INT_NULL);   // 警報識別詳細ＣＤ(なし)

            // パラメータに共通項目を追加して、登録処理を行います。
            count += insertEDataEvent(conn, resBo, dbo);
        }

        if (MHH.isDebug()) {
            MHH.debug("@@@情報転送装置ユニットEn追加データ登録 : (" + count + "件)");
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
 * $Log: MonitorDataInsertEvEsXferunitReBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
