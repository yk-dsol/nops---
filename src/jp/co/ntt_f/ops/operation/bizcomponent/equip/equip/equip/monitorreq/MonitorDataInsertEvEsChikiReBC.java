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
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CTaisyoFlgConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.DataSakbnCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TushinCdConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＲＥの地気En更新イベント登録機能のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/05 CWK2-0139 SI4 対応。
 *            2006/05/24 CWK2-0109 FC 対応。
 *            2006/08/01 CWK2-0007 MA 対応。
 *            2006/08/16 CWK2-0107 MA 対応。
 *            2006/09/12 CWK2-0034 MA 対応。
 *            2007/04/23 0000279 対応。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 前田 淳子
 * @author 2006/04/05 鈴木 加奈 CWK2-0139 SI4 故障対応
 * @author 2006/05/24 西田 淳 CWK2-0109 FC 対応
 * @author 2006/08/01 津崎 真一 CWK2-0007 MA 対応
 * @author 2006/08/16 津崎 真一 CWK2-0107 MA 対応
 * @author 2006/09/12 津崎 真一 CWK2-0034 MA 対応
 * @author 2007/04/23 上間 祐芳 0000279 対応
 */
public final class MonitorDataInsertEvEsChikiReBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataInsertEvEsChikiReBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataInsertEvEsChikiReBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＲＥの地気En更新イベント登録機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorDataInsertEvEsChikiReBC(BusinessComponentContext context) {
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

        MonitorDataCreateReMdbMessageBO req =
            (MonitorDataCreateReMdbMessageBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        DataSakuseiBO dbo = req.getDataSakuseiBO();

        DBConnection conn = null;
        try {
            conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 更新後・削除データより更新イベントテーブルに登録します。
            insUpdDeleteData(conn, dbo);

            // CWK2-0139 SI4 修正開始
            // 更新前・更新後データより更新イベントテーブルに登録します。
            insUpdateBeforeAfterData(conn, dbo);
            // CWK2-0139 SI4 修正終了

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
     * <p>[概 要] 更新前・更新後データより更新イベントテーブルに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/04/05 CWK2-0139 SI4修正により追加。
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void insUpdateBeforeAfterData(DBConnection conn, DataSakuseiBO dbo)
        throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // 通信異常データを取得します。
        ETushinBO selTushinCenter = new ETushinBO();
        ETushinSelectDAO eTushinSelDao = new ETushinSelectDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList aryTushin = (ArrayList)eTushinSelDao.select(conn, dbo);
        for (int i = 0; i < aryTushin.size(); i++) {
            ETushinBO selTushin = (ETushinBO)aryTushin.get(i);
            // 設備通信異常データの場合、データを取得します。
            if (selTushin.getTushinCd() == TushinCdConstants.SI_COMM_TRBL) {
                selTushinCenter.setKeihoSibtCd(selTushin.getKeihoSibtCd());
                selTushinCenter.setKeihoSistCd(selTushin.getKeihoSistCd());
            }
        }

        // 更新前・更新後データを取得します。
        EsChikiSelectUpdBeforeAfterReDAO esChikiSelInsDao =
                new EsChikiSelectUpdBeforeAfterReDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList selRow = (ArrayList)esChikiSelInsDao.select(conn, dbo);
        int count = 0;

        for (int i = 0; i < selRow.size(); i++) {
            // 更新前データを取得します。
            EsChikiBO befBo = ((MonitorDataSelectOldNewEsChikiBO)selRow.get(i)).getOldDataList();
            // 更新後データを取得します。
            EsChikiBO aftBo = ((MonitorDataSelectOldNewEsChikiBO)selRow.get(i)).getNewDataList();
            /*
             * 更新前データあり
             * 更新後データありの場合
             */
            if (befBo.getChikiId() != null && aftBo.getChikiId() != null) {

                String oldChikiTermNo = Integer.toString(befBo.getChikiTermNo());
                String newChikiTermNo = Integer.toString(aftBo.getChikiTermNo());
                /*
                 * 情報転送装置ＩＤ
                 * 監視装置ＩＤ
                 * 地気端子番号
                 * 警報内容ＣＤ
                 * 警報種別ＣＤ
                 * 地気端子識別ＣＤ
                 * いずれかが変更されている場合
                 */
                if (!befBo.getXferId().equals(aftBo.getXferId())
                        || !befBo.getSotiId().equals(aftBo.getSotiId())
                        || !oldChikiTermNo.equals(newChikiTermNo)
                        || befBo.getKeihouCd() != aftBo.getKeihouCd()
                        || befBo.getKeihousbtCd() != aftBo.getKeihousbtCd()
                        || befBo.getTikitansisbtCd() != aftBo.getTikitansisbtCd()) {

                    // パラメータを設定します。
                    EDataSaEventBO resBo4 = new EDataSaEventBO();
                    resBo4.setDataSakbnCd(DataSakbnCdConstants.DEL_ALARM);  // データ反映区分ＣＤ(201:警報削除)
                    resBo4.setBillId(null);                                 // ビルＩＤ(なし)
                    resBo4.setXferId(befBo.getXferId());                    // 情報転送装置ＩＤ(更新前.情報転送装置ＩＤ)
                    resBo4.setSotiId(befBo.getSotiId());                    // 監視装置ＩＤ(更新前.監視装置ＩＤ)
                    resBo4.setKeihouCd(befBo.getKeihouCd());                // 警報内容ＣＤ(更新前.警報内容ＣＤ)
                    resBo4.setKeihousbtCd(befBo.getKeihousbtCd());          // 警報種別ＣＤ(更新前.警報種別ＣＤ)
// CWK2-0107MA 削除行
                    //resBo4.setKeihoSibtCd(KeihoSibtCdConstants.CHANGE_GROUND);   // 警報識別ＣＤ(1:地気変化通知)
                    if (resBo4.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE) {
                        // 警報種別ＣＤが3:通信異常の場合
// CWK2-0107MA 削除行
                        //resBo4.setKeihoSistCd(selTushinCenter.getKeihoSistCd()); // 警報識別詳細ＣＤ(設備通信異常.設備通信異常.警報識別ＣＤ)
// CWK2-0107MA 追加開始
                        // 地気端子種別が7:RE-U異常の場合
                        if (befBo.getTikitansisbtCd() == TikiTansiSbtCdConstants.REU_ERROR) {
                            resBo4.setKeihoSibtCd(KeihoSibtCdConstants.CHANGE_GROUND);   // 警報識別ＣＤ(1:地気変化通知)
                            resBo4.setKeihoSistCd(KeihoSistCdConstants.MLU_COMM_ERROR); // 警報識別詳細ＣＤ(11:M/L-U通信異常)
                        } else {
                            // 地気端子種別が7:RE-U異常以外の場合
                            // 0000279 追加開始
//                            resBo4.setKeihoSibtCd(selTushinCenter.getKeihoSibtCd());   // 警報識別ＣＤ(設備通信異常.設備通信異常.警報識別ＣＤ)
                            resBo4.setKeihoSibtCd(KeihoSibtCdConstants.CHANGE_GROUND);   // 警報識別ＣＤ(1:地気変化通知)
                            // 0000279 追加終了
                            resBo4.setKeihoSistCd(selTushinCenter.getKeihoSistCd()); // 警報識別詳細ＣＤ(設備通信異常.設備通信異常.警報識別詳細ＣＤ)
                        }
// CWK2-0107MA 追加終了
                    } else {
                        // 警報種別ＣＤが3:通信異常以外の場合
// CWK2-0107MA 追加行
                        resBo4.setKeihoSibtCd(KeihoSibtCdConstants.CHANGE_GROUND);   // 警報識別ＣＤ(1:地気変化通知)
                        resBo4.setKeihoSistCd(KeihoSistCdConstants.NON_SETUP); // 警報識別詳細ＣＤ(0:未設定)
                    }

                    // パラメータに共通項目を追加して、登録処理を行います。
                    count += insertEDataEvent(conn, resBo4, dbo);

                    // 更新前：地気端子種別ＣＤ：0(一般)or1(蓄電池放電)or2(蓄電池充電)or6(劣化判定試験)or7(ＲＥ・Ｕ異常)、
                    // 更新後：地気端子種別ＣＤ：4(エンジン運転)の場合
// CWK2-0109 修正開始
//                    if ((befBo.getTikitansisbtCd() == TikiTansiSbtCdConstants.GENERAL
//                            || befBo.getTikitansisbtCd() == TikiTansiSbtCdConstants.REKKA_TEST
//                            || befBo.getTikitansisbtCd() == TikiTansiSbtCdConstants.REU_ERROR)
//                            && (aftBo.getTikitansisbtCd() == TikiTansiSbtCdConstants.BATTERY_DISCHARGE
//                                    || aftBo.getTikitansisbtCd() == TikiTansiSbtCdConstants.BATTERY_CHARGE
//                                    || aftBo.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_OPERATION
//                                    || aftBo.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_TROUBLE)) {
                    if ((befBo.getTikitansisbtCd() == TikiTansiSbtCdConstants.GENERAL
                            || befBo.getTikitansisbtCd() == TikiTansiSbtCdConstants.REKKA_TEST
                            || befBo.getTikitansisbtCd() == TikiTansiSbtCdConstants.REU_ERROR)
                            && (aftBo.getTikitansisbtCd() == TikiTansiSbtCdConstants.BATTERY_DISCHARGE
                                    || aftBo.getTikitansisbtCd() == TikiTansiSbtCdConstants.BATTERY_CHARGE
                                    || aftBo.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_OPERATION)) {
// CWK2-0109 修正終了

                        // パラメータを設定します。
                        EDataSaEventBO resBo5 = new EDataSaEventBO();
                        resBo5.setDataSakbnCd(DataSakbnCdConstants.ADD_ENGINE); // データ反映区分ＣＤ(204:エンジン追加)
                        resBo5.setBillId(null);                                 // ビルＩＤ(なし)
                        resBo5.setXferId(aftBo.getXferId());                    // 情報転送装置ＩＤ(更新後.情報転送装置ＩＤ)
                        resBo5.setSotiId(aftBo.getSotiId());                    // 監視装置ＩＤ(更新後.監視装置ＩＤ)
                        resBo5.setKeihouCd(NullValueConstants.INT_NULL);        // 警報内容ＣＤ(なし)
                        resBo5.setKeihousbtCd(NullValueConstants.INT_NULL);     // 警報種別ＣＤ(なし)
                        resBo5.setKeihoSibtCd(NullValueConstants.INT_NULL);     // 警報識別ＣＤ(なし)
                        resBo5.setKeihoSistCd(NullValueConstants.INT_NULL);     // 警報識別詳細ＣＤ(なし)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo5, dbo);
                    }

// CWK2-0109 削除開始
//                    // 更新前：地気端子種別ＣＤ：4(エンジン運転)or5(エンジン故障)、
//                    // 更新後：地気端子種別ＣＤ：0(一般)or1(蓄電池放電)or2(蓄電池充電)or6(劣化判定試験)or7(ＲＥ・Ｕ異常)の場合
//                    if ((befBo.getTikitansisbtCd() == TikiTansiSbtCdConstants.BATTERY_DISCHARGE
//                            || befBo.getTikitansisbtCd() == TikiTansiSbtCdConstants.BATTERY_CHARGE
//                            || befBo.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_OPERATION
//                            || befBo.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_TROUBLE)
//                            && (aftBo.getTikitansisbtCd() == TikiTansiSbtCdConstants.GENERAL
//                                    || aftBo.getTikitansisbtCd() == TikiTansiSbtCdConstants.REKKA_TEST
//                                    || aftBo.getTikitansisbtCd() == TikiTansiSbtCdConstants.REU_ERROR)) {
//
//                        // パラメータを設定します。
//                        EDataSaEventBO resBo5 = new EDataSaEventBO();
//                        resBo5.setDataSakbnCd(DataSakbnCdConstants.ADD_ENGINE); // データ反映区分ＣＤ(204:エンジン追加)
//                        resBo5.setBillId(null);                                 // ビルＩＤ(なし)
//                        resBo5.setXferId(befBo.getXferId());                    // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
//                        resBo5.setSotiId(befBo.getSotiId());                    // 監視装置ＩＤ(削除.監視装置ＩＤ)
//                        resBo5.setKeihouCd(NullValueConstants.INT_NULL);        // 警報内容ＣＤ(なし)
//                        resBo5.setKeihousbtCd(NullValueConstants.INT_NULL);     // 警報種別ＣＤ(なし)
//                        resBo5.setKeihoSibtCd(NullValueConstants.INT_NULL);     // 警報識別ＣＤ(なし)
//                        resBo5.setKeihoSistCd(NullValueConstants.INT_NULL);     // 警報識別詳細ＣＤ(なし)
//
//                        // パラメータに共通項目を追加して、登録処理を行います。
//                        count += insertEDataEvent(conn, resBo5, dbo);
//                    }
// CWK2-0109 削除終了
// CWK2-0109 追加開始
                    /*
                     * 更新前：地気端子種別CD = 1:蓄電池放電 OR 地気端子種別CD = 2:蓄電池充電
                     * 更新後：地気端子種別CD != 1:蓄電池放電 AND 地気端子種別CD != 2:蓄電池充電
                     */
                    if ((befBo.getTikitansisbtCd() == TikiTansiSbtCdConstants.BATTERY_DISCHARGE
                            || befBo.getTikitansisbtCd() == TikiTansiSbtCdConstants.BATTERY_CHARGE)
                            && (aftBo.getTikitansisbtCd() != TikiTansiSbtCdConstants.BATTERY_DISCHARGE
                                    && aftBo.getTikitansisbtCd() != TikiTansiSbtCdConstants.BATTERY_CHARGE)) {
                        // パラメータを設定します。
                        EDataSaEventBO resBo5 = new EDataSaEventBO();
                        resBo5.setDataSakbnCd(DataSakbnCdConstants.ADD_ENGINE); // データ反映区分ＣＤ(204:エンジン追加)
                        resBo5.setBillId(null);                                 // ビルＩＤ(なし)
                        resBo5.setXferId(aftBo.getXferId());                    // 情報転送装置ＩＤ(更新後.情報転送装置ＩＤ)
                        resBo5.setSotiId(aftBo.getSotiId());                    // 監視装置ＩＤ(更新後.監視装置ＩＤ)
                        resBo5.setKeihouCd(NullValueConstants.INT_NULL);        // 警報内容ＣＤ(なし)
                        resBo5.setKeihousbtCd(NullValueConstants.INT_NULL);     // 警報種別ＣＤ(なし)
                        resBo5.setKeihoSibtCd(NullValueConstants.INT_NULL);     // 警報識別ＣＤ(なし)
                        resBo5.setKeihoSistCd(NullValueConstants.INT_NULL);     // 警報識別詳細ＣＤ(なし)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo5, dbo);
                    }

                    /*
                     * 更新前：地気端子種別CD = 4:エンジン運転
                     * 更新後：地気端子種別CD != 4:エンジン運転 AND 地気端子種別CD != 5:エンジン故障
                     */
                    if (befBo.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_OPERATION
                            && aftBo.getTikitansisbtCd() != TikiTansiSbtCdConstants.ENGINE_OPERATION
                            && aftBo.getTikitansisbtCd() != TikiTansiSbtCdConstants.ENGINE_TROUBLE) {
                        // パラメータを設定します。
                        EDataSaEventBO resBo5 = new EDataSaEventBO();
                        resBo5.setDataSakbnCd(DataSakbnCdConstants.ADD_ENGINE); // データ反映区分ＣＤ(204:エンジン追加)
                        resBo5.setBillId(null);                                 // ビルＩＤ(なし)
                        resBo5.setXferId(aftBo.getXferId());                    // 情報転送装置ＩＤ(更新後.情報転送装置ＩＤ)
                        resBo5.setSotiId(aftBo.getSotiId());                    // 監視装置ＩＤ(更新後.監視装置ＩＤ)
                        resBo5.setKeihouCd(NullValueConstants.INT_NULL);        // 警報内容ＣＤ(なし)
                        resBo5.setKeihousbtCd(NullValueConstants.INT_NULL);     // 警報種別ＣＤ(なし)
                        resBo5.setKeihoSibtCd(NullValueConstants.INT_NULL);     // 警報識別ＣＤ(なし)
                        resBo5.setKeihoSistCd(NullValueConstants.INT_NULL);     // 警報識別詳細ＣＤ(なし)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo5, dbo);
                    }

                    /*
                     * 更新前：地気端子種別CD = 5:エンジン故障
                     * 更新後：地気端子種別CD != 5:エンジン故障
                     */
                    if (befBo.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_TROUBLE
                            && aftBo.getTikitansisbtCd() != TikiTansiSbtCdConstants.ENGINE_TROUBLE) {
                        // パラメータを設定します。
                        EDataSaEventBO resBo5 = new EDataSaEventBO();
                        resBo5.setDataSakbnCd(DataSakbnCdConstants.ADD_ENGINE); // データ反映区分ＣＤ(204:エンジン追加)
                        resBo5.setBillId(null);                                 // ビルＩＤ(なし)
                        resBo5.setXferId(aftBo.getXferId());                    // 情報転送装置ＩＤ(更新後.情報転送装置ＩＤ)
                        resBo5.setSotiId(aftBo.getSotiId());                    // 監視装置ＩＤ(更新後.監視装置ＩＤ)
                        resBo5.setKeihouCd(NullValueConstants.INT_NULL);        // 警報内容ＣＤ(なし)
                        resBo5.setKeihousbtCd(NullValueConstants.INT_NULL);     // 警報種別ＣＤ(なし)
                        resBo5.setKeihoSibtCd(NullValueConstants.INT_NULL);     // 警報識別ＣＤ(なし)
                        resBo5.setKeihoSistCd(NullValueConstants.INT_NULL);     // 警報識別詳細ＣＤ(なし)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo5, dbo);
                    }
// CWK2-0109 追加終了

                    // 時間しきい値１対象フラグ：対象の場合
                    if (befBo.getTm1Flg() == CTaisyoFlgConstants.FLAG_ON) {

                        // パラメータを設定します。
                        EDataSaEventBO resBo5 = new EDataSaEventBO();
                        resBo5.setDataSakbnCd(DataSakbnCdConstants.DEL_TIMETHRHLDALARM);    // データ反映区分ＣＤ(202:時間しきい値警報削除)
                        resBo5.setBillId(null);                                     // ビルＩＤ(なし)
                        resBo5.setXferId(befBo.getXferId());                        // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                        resBo5.setSotiId(befBo.getSotiId());                        // 監視装置ＩＤ(削除.監視装置ＩＤ)
                        resBo5.setKeihouCd(befBo.getKeihouCd());                    // 警報内容ＣＤ(削除.警報内容ＣＤ)
                        resBo5.setKeihousbtCd(befBo.getTm1KhsbtCd());               // 警報種別ＣＤ(削除.時間しきい値１警報種別ＣＤ)
                        resBo5.setKeihoSibtCd(KeihoSibtCdConstants.TIME_THRESHOLD); // 警報識別ＣＤ(3:時間しきい値警報)
                        resBo5.setKeihoSistCd(KeihoSistCdConstants.TIME_THRHID1);   // 警報識別詳細ＣＤ(5:時間しきい値１)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo5, dbo);
                    }

                    // 時間しきい値２対象フラグ：対象の場合
                    if (befBo.getTm2Flg() == CTaisyoFlgConstants.FLAG_ON) {

                        // パラメータを設定します。
                        EDataSaEventBO resBo6 = new EDataSaEventBO();
                        resBo6.setDataSakbnCd(DataSakbnCdConstants.DEL_TIMETHRHLDALARM);    // データ反映区分ＣＤ(202:時間しきい値警報削除)
                        resBo6.setBillId(null);                                     // ビルＩＤ(なし)
                        resBo6.setXferId(befBo.getXferId());                        // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                        resBo6.setSotiId(befBo.getSotiId());                        // 監視装置ＩＤ(削除.監視装置ＩＤ)
                        resBo6.setKeihouCd(befBo.getKeihouCd());                    // 警報内容ＣＤ(削除.警報内容ＣＤ)
                        resBo6.setKeihousbtCd(befBo.getTm2KhsbtCd());               // 警報種別ＣＤ(削除.時間しきい値２警報種別ＣＤ)
                        resBo6.setKeihoSibtCd(KeihoSibtCdConstants.TIME_THRESHOLD); // 警報識別ＣＤ(3:時間しきい値警報)
                        resBo6.setKeihoSistCd(KeihoSistCdConstants.TIME_THRHID2);   // 警報識別詳細ＣＤ

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo6, dbo);
                    }
                } else {
                    /*
                     * 情報転送装置ＩＤ
                     * 監視装置ＩＤ
                     * 地気端子番号
                     * 警報内容ＣＤ
                     * 警報種別ＣＤ
                     * 地気端子識別ＣＤ
                     * いずれも変更されていない場合
                     */
                    // 対応分類ＣＤor停電マスクフラグor警報マスクフラグ：変更ありの場合
                    String oldTaioubunruiCd = Integer.toString(befBo.getTaioubunruiCd());
                    String newTaioubunruiCd = Integer.toString(aftBo.getTaioubunruiCd());
                    if (!oldTaioubunruiCd.equals(newTaioubunruiCd)
                            || befBo.getTidenmskFlg() != aftBo.getTidenmskFlg()
                            || befBo.getKeihoMskFlg() != aftBo.getKeihoMskFlg()) {

                        EDataSaEventBO resBo7 = new EDataSaEventBO();

                        // パラメータを設定します。
                        resBo7.setDataSakbnCd(DataSakbnCdConstants.UPD_UDGENALARM_CHIKI);   // データ反映区分ＣＤ(203)
                        resBo7.setBillId(null);                                         // ビルＩＤ(なし)
                        resBo7.setXferId(befBo.getXferId());                            // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                        resBo7.setSotiId(befBo.getSotiId());                            // 監視装置ＩＤ(削除.監視装置ＩＤ)
                        resBo7.setKeihouCd(befBo.getKeihouCd());                        // 警報内容ＣＤ(削除.警報内容ＣＤ)
                        resBo7.setKeihousbtCd(befBo.getKeihousbtCd());                  // 警報種別ＣＤ(削除.警報種別ＣＤ)
                        resBo7.setKeihoSibtCd(KeihoSibtCdConstants.CHANGE_GROUND);      // 警報識別ＣＤ(1:地気変化通知)
                        if (resBo7.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE) {
                            // 警報種別ＣＤが3:通信異常の場合
                            resBo7.setKeihoSistCd(selTushinCenter.getKeihoSistCd());    // 警報識別詳細ＣＤ(設備通信異常.設備通信異常.警報識別ＣＤ)
                        } else {
                            // 警報種別ＣＤが3:通信異常以外の場合
                            resBo7.setKeihoSistCd(KeihoSistCdConstants.NON_SETUP);      // 警報識別詳細ＣＤ(0:未設定)
                        }

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo7, dbo);
                    }

                    // 更新前・更新後.時間しきい値１対象フラグ：対象
                    // 時間しきい値１対応分類ＣＤor時間しきい値１停電マスクフラグor時間しきい値１警報マスクフラグ：変更あり
                    String oldTm1ThbriCd = Integer.toString(befBo.getTm1ThbriCd());
                    String newTm1ThbriCd = Integer.toString(aftBo.getTm1ThbriCd());
                    String oldTm1TmaskFlg = Integer.toString(befBo.getTm1TmaskFlg());
                    String newTm1TmaskFlg = Integer.toString(aftBo.getTm1TmaskFlg());
                    String oldTm1MaskFlg = Integer.toString(befBo.getTm1MaskFlg());
                    String newTm1MaskFlg = Integer.toString(aftBo.getTm1MaskFlg());
                    if (befBo.getTm1Flg() == CTaisyoFlgConstants.FLAG_ON
                            && aftBo.getTm1Flg() == CTaisyoFlgConstants.FLAG_ON
                            && (!oldTm1ThbriCd.equals(newTm1ThbriCd)
                            || !oldTm1TmaskFlg.equals(newTm1TmaskFlg)
                            || !oldTm1MaskFlg.equals(newTm1MaskFlg))) {

                        EDataSaEventBO resBo8 = new EDataSaEventBO();

                        // パラメータを設定します。
                        resBo8.setDataSakbnCd(DataSakbnCdConstants.UPD_UDGENALARM_CHIKI);   // データ反映区分ＣＤ(203)
                        resBo8.setBillId(null);                                     // ビルＩＤ(なし)
                        resBo8.setXferId(befBo.getXferId());                        // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                        resBo8.setSotiId(befBo.getSotiId());                        // 監視装置ＩＤ(削除.監視装置ＩＤ)
                        resBo8.setKeihouCd(befBo.getKeihouCd());                    // 警報内容ＣＤ(削除.警報内容ＣＤ)
                        resBo8.setKeihousbtCd(befBo.getTm1KhsbtCd());               // 警報種別ＣＤ(削除.時間しきい値１警報種別ＣＤ)
                        resBo8.setKeihoSibtCd(KeihoSibtCdConstants.TIME_THRESHOLD); // 警報識別ＣＤ(3:時間しきい値警報)
                        resBo8.setKeihoSistCd(KeihoSistCdConstants.TIME_THRHID1);   // 警報識別詳細ＣＤ(5:時間しきい値１)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo8, dbo);
                    }

                    // 更新前・更新後.時間しきい値２対象フラグ：対象
                    // 時間しきい値２対応分類ＣＤor時間しきい値２停電マスクフラグor時間しきい値２警報マスクフラグ：変更あり
                    String oldTm2ThbriCd = Integer.toString(befBo.getTm2ThbriCd());
                    String newTm2ThbriCd = Integer.toString(aftBo.getTm2ThbriCd());
                    String oldTm2TmaskFlg = Integer.toString(befBo.getTm2TmaskFlg());
                    String newTm2TmaskFlg = Integer.toString(aftBo.getTm2TmaskFlg());
                    String oldTm2MaskFlg = Integer.toString(befBo.getTm2MaskFlg());
                    String newTm2MaskFlg = Integer.toString(aftBo.getTm2MaskFlg());
                    if (befBo.getTm2Flg() == CTaisyoFlgConstants.FLAG_ON
                            && aftBo.getTm2Flg() == CTaisyoFlgConstants.FLAG_ON
                            && (!oldTm2ThbriCd.equals(newTm2ThbriCd)
                                    || !oldTm2TmaskFlg.equals(newTm2TmaskFlg)
                                    || !oldTm2MaskFlg.equals(newTm2MaskFlg))) {

                        EDataSaEventBO resBo9 = new EDataSaEventBO();

                        // パラメータを設定します。
                        resBo9.setDataSakbnCd(DataSakbnCdConstants.UPD_UDGENALARM_CHIKI);   // データ反映区分ＣＤ(203)
                        resBo9.setBillId(null);                                     // ビルＩＤ(なし)
                        resBo9.setXferId(befBo.getXferId());                       // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                        resBo9.setSotiId(befBo.getSotiId());                       // 監視装置ＩＤ(削除.監視装置ＩＤ)
                        resBo9.setKeihouCd(befBo.getKeihouCd());                   // 警報内容ＣＤ(削除.警報内容ＣＤ)
                        resBo9.setKeihousbtCd(befBo.getTm2KhsbtCd());              // 警報種別ＣＤ(削除.時間しきい値２警報種別ＣＤ)
                        resBo9.setKeihoSibtCd(KeihoSibtCdConstants.TIME_THRESHOLD); // 警報識別ＣＤ(3:時間しきい値警報)
                        resBo9.setKeihoSistCd(KeihoSistCdConstants.TIME_THRHID2);   // 警報識別詳細ＣＤ(6:時間しきい値２)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo9, dbo);
                    }

                    // 更新前データ時間しきい値１対象フラグ：対象、更新後データ時間しきい値１対象フラグ：対象外の場合
                    if (befBo.getTm1Flg() == CTaisyoFlgConstants.FLAG_ON
                            && aftBo.getTm1Flg() == CTaisyoFlgConstants.FLAG_OFF) {

                        // パラメータを設定します。
                        EDataSaEventBO resBo10 = new EDataSaEventBO();
                        resBo10.setDataSakbnCd(DataSakbnCdConstants.DEL_TIMETHRHLDALARM); // データ反映区分ＣＤ(202:時間しきい値警報削除)
                        resBo10.setBillId(null);                                // ビルＩＤ(なし)
                        resBo10.setXferId(befBo.getXferId());                   // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                        resBo10.setSotiId(befBo.getSotiId());                   // 監視装置ＩＤ(削除.監視装置ＩＤ)
                        resBo10.setKeihouCd(befBo.getKeihouCd());               // 警報内容ＣＤ(削除.警報内容ＣＤ)
                        resBo10.setKeihousbtCd(befBo.getTm1KhsbtCd());          // 警報種別ＣＤ(削除.時間しきい値１警報種別ＣＤ)
                        resBo10.setKeihoSibtCd(KeihoSibtCdConstants.TIME_THRESHOLD);    // 警報識別ＣＤ(3:時間しきい値警報)
                        resBo10.setKeihoSistCd(KeihoSistCdConstants.TIME_THRHID1);      // 警報識別詳細ＣＤ(5:時間しきい値１)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo10, dbo);
                    }

                    // 更新前データ時間しきい値２対象フラグ：対象、更新後データ時間しきい値２対象フラグ：対象外の場合
                    if (befBo.getTm2Flg() == CTaisyoFlgConstants.FLAG_ON
                            && aftBo.getTm2Flg() == CTaisyoFlgConstants.FLAG_OFF) {

                        // パラメータを設定します。
                        EDataSaEventBO resBo11 = new EDataSaEventBO();
                        resBo11.setDataSakbnCd(DataSakbnCdConstants.DEL_TIMETHRHLDALARM); // データ反映区分ＣＤ(202:時間しきい値警報削除)
                        resBo11.setBillId(null);                                // ビルＩＤ(なし)
                        resBo11.setXferId(befBo.getXferId());                   // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                        resBo11.setSotiId(befBo.getSotiId());                   // 監視装置ＩＤ(削除.監視装置ＩＤ)
                        resBo11.setKeihouCd(befBo.getKeihouCd());               // 警報内容ＣＤ(削除.警報内容ＣＤ)
                        resBo11.setKeihousbtCd(befBo.getTm2KhsbtCd());          // 警報種別ＣＤ(削除.時間しきい値２警報種別ＣＤ)
                        resBo11.setKeihoSibtCd(KeihoSibtCdConstants.TIME_THRESHOLD);    // 警報識別ＣＤ(3:時間しきい値警報)
                        resBo11.setKeihoSistCd(KeihoSistCdConstants.TIME_THRHID2);      // 警報識別詳細ＣＤ(6:時間しきい値２)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo11, dbo);
                    }
// CWK2-0007 MA 追加開始
// CWK2-0034 MA 修正開始
                    //// 時間しきい値１警報種別CDが変更されている場合
                    //if (befBo.getTm1KhsbtCd() != aftBo.getTm1KhsbtCd()) {

                    // 更新前、更新後データの時間しきい値1対象フラグ：対象
                    // かつ時間しきい値１警報種別CDが変更されている場合
                    if (befBo.getTm1Flg() == CTaisyoFlgConstants.FLAG_ON
                            && aftBo.getTm1Flg() == CTaisyoFlgConstants.FLAG_ON
                            && befBo.getTm1KhsbtCd() != aftBo.getTm1KhsbtCd()) {
// CWK2-0034 MA 修正終了
                        // パラメータを設定します。
                        EDataSaEventBO resBo12 = new EDataSaEventBO();
                        resBo12.setDataSakbnCd(DataSakbnCdConstants.DEL_TIMETHRHLDALARM); // データ反映区分ＣＤ(202:時間しきい値警報削除)
                        resBo12.setBillId(null);                                // ビルＩＤ(なし)
                        resBo12.setXferId(befBo.getXferId());                   // 情報転送装置ＩＤ(更新前.情報転送装置ＩＤ)
                        resBo12.setSotiId(befBo.getSotiId());                   // 監視装置ＩＤ(更新前.監視装置ＩＤ)
                        resBo12.setKeihouCd(befBo.getKeihouCd());               // 警報内容ＣＤ(更新前.警報内容ＣＤ)
                        resBo12.setKeihousbtCd(befBo.getTm1KhsbtCd());          // 警報種別ＣＤ(更新前.時間しきい値１警報種別ＣＤ)
                        resBo12.setKeihoSibtCd(KeihoSibtCdConstants.TIME_THRESHOLD);    // 警報識別ＣＤ(3:時間しきい値警報)
                        resBo12.setKeihoSistCd(KeihoSistCdConstants.TIME_THRHID1);      // 警報識別詳細ＣＤ(5:時間しきい値１)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo12, dbo);

// CWK2-0034 MA 追加開始
                        // パラメータを設定します。
                        EDataSaEventBO resBo14 = new EDataSaEventBO();
                        resBo14.setDataSakbnCd(DataSakbnCdConstants.ADD_TIMETHRHLDALARM); // データ反映区分ＣＤ(217:時間しきい値逸脱警報追加)
                        resBo14.setBillId(null);                                // ビルＩＤ(なし)
                        resBo14.setXferId(aftBo.getXferId());                   // 情報転送装置ＩＤ(更新後.情報転送装置ＩＤ)
                        resBo14.setSotiId(aftBo.getSotiId());                   // 監視装置ＩＤ(更新後.監視装置ＩＤ)
                        resBo14.setKeihouCd(aftBo.getKeihouCd());               // 警報内容ＣＤ(更新後.警報内容ＣＤ)
                        resBo14.setKeihousbtCd(aftBo.getTm1KhsbtCd());          // 警報種別ＣＤ(更新後.時間しきい値１警報種別ＣＤ)
                        resBo14.setKeihoSibtCd(KeihoSibtCdConstants.TIME_THRESHOLD);    // 警報識別ＣＤ(3:時間しきい値警報)
                        resBo14.setKeihoSistCd(KeihoSistCdConstants.TIME_THRHID1);      // 警報識別詳細ＣＤ(5:時間しきい値１)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo14, dbo);
// CWK2-0034 MA 追加終了
                    }

// CWK2-0034 MA 修正開始
                    //// 時間しきい値２警報種別CDが変更されている場合
                    //if (befBo.getTm2KhsbtCd() != aftBo.getTm2KhsbtCd()) {

                    // 更新前、更新後データの時間しきい値2対象フラグ：対象
                    // 時間しきい値２警報種別CDが変更されている場合
                    if (befBo.getTm2Flg() == CTaisyoFlgConstants.FLAG_ON
                            && aftBo.getTm2Flg() == CTaisyoFlgConstants.FLAG_ON
                            && befBo.getTm2KhsbtCd() != aftBo.getTm2KhsbtCd()) {
// CWK2-0034 MA 修正終了
                        // パラメータを設定します。
                        EDataSaEventBO resBo13 = new EDataSaEventBO();
                        resBo13.setDataSakbnCd(DataSakbnCdConstants.DEL_TIMETHRHLDALARM); // データ反映区分ＣＤ(202:時間しきい値警報削除)
                        resBo13.setBillId(null);                                     // ビルＩＤ(なし)
                        resBo13.setXferId(befBo.getXferId());                       // 情報転送装置ＩＤ(更新前.情報転送装置ＩＤ)
                        resBo13.setSotiId(befBo.getSotiId());                       // 監視装置ＩＤ(更新前.監視装置ＩＤ)
                        resBo13.setKeihouCd(befBo.getKeihouCd());                   // 警報内容ＣＤ(更新前.警報内容ＣＤ)
                        resBo13.setKeihousbtCd(befBo.getTm2KhsbtCd());              // 警報種別ＣＤ(更新前.時間しきい値２警報種別ＣＤ)
                        resBo13.setKeihoSibtCd(KeihoSibtCdConstants.TIME_THRESHOLD); // 警報識別ＣＤ(3:時間しきい値警報)
                        resBo13.setKeihoSistCd(KeihoSistCdConstants.TIME_THRHID2);   // 警報識別詳細ＣＤ(6:時間しきい値２)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo13, dbo);

// CWK2-0034 MA 追加開始
                        // パラメータを設定します。
                        EDataSaEventBO resBo15 = new EDataSaEventBO();
                        resBo15.setDataSakbnCd(DataSakbnCdConstants.ADD_TIMETHRHLDALARM); // データ反映区分ＣＤ(217:時間しきい値逸脱警報追加)
                        resBo15.setBillId(null);                                // ビルＩＤ(なし)
                        resBo15.setXferId(aftBo.getXferId());                   // 情報転送装置ＩＤ(更新後.情報転送装置ＩＤ)
                        resBo15.setSotiId(aftBo.getSotiId());                   // 監視装置ＩＤ(更新後.監視装置ＩＤ)
                        resBo15.setKeihouCd(aftBo.getKeihouCd());               // 警報内容ＣＤ(更新後.警報内容ＣＤ)
                        resBo15.setKeihousbtCd(aftBo.getTm2KhsbtCd());          // 警報種別ＣＤ(更新後.時間しきい値２警報種別ＣＤ)
                        resBo15.setKeihoSibtCd(KeihoSibtCdConstants.TIME_THRESHOLD);    // 警報識別ＣＤ(3:時間しきい値警報)
                        resBo15.setKeihoSistCd(KeihoSistCdConstants.TIME_THRHID2);      // 警報識別詳細ＣＤ(6:時間しきい値２)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo15, dbo);
// CWK2-0034 MA 追加終了
                    }
// CWK2-0007 MA 追加終了

// CWK2-0034 MA 追加開始
                    // 更新前データの時間しきい値1対象フラグ：対象外
                    // かつ更新後データの時間しきい値1対象フラグ：対象の場合
                    if (befBo.getTm1Flg() == CTaisyoFlgConstants.FLAG_OFF
                            && aftBo.getTm1Flg() == CTaisyoFlgConstants.FLAG_ON) {
                        // パラメータを設定します。
                        EDataSaEventBO resBo16 = new EDataSaEventBO();
                        resBo16.setDataSakbnCd(DataSakbnCdConstants.ADD_TIMETHRHLDALARM); // データ反映区分ＣＤ(217:時間しきい値逸脱警報追加)
                        resBo16.setBillId(null);                                // ビルＩＤ(なし)
                        resBo16.setXferId(aftBo.getXferId());                   // 情報転送装置ＩＤ(更新後.情報転送装置ＩＤ)
                        resBo16.setSotiId(aftBo.getSotiId());                   // 監視装置ＩＤ(更新後.監視装置ＩＤ)
                        resBo16.setKeihouCd(aftBo.getKeihouCd());               // 警報内容ＣＤ(更新後.警報内容ＣＤ)
                        resBo16.setKeihousbtCd(aftBo.getTm1KhsbtCd());          // 警報種別ＣＤ(更新後.時間しきい値１警報種別ＣＤ)
                        resBo16.setKeihoSibtCd(KeihoSibtCdConstants.TIME_THRESHOLD);    // 警報識別ＣＤ(3:時間しきい値警報)
                        resBo16.setKeihoSistCd(KeihoSistCdConstants.TIME_THRHID1);      // 警報識別詳細ＣＤ(5:時間しきい値１)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo16, dbo);
                    }

                    // 更新前データの時間しきい値2対象フラグ：対象外
                    // かつ更新後データの時間しきい値2対象フラグ：対象の場合
                    if (befBo.getTm2Flg() == CTaisyoFlgConstants.FLAG_OFF
                            && aftBo.getTm2Flg() == CTaisyoFlgConstants.FLAG_ON) {
                        // パラメータを設定します。
                        EDataSaEventBO resBo17 = new EDataSaEventBO();
                        resBo17.setDataSakbnCd(DataSakbnCdConstants.ADD_TIMETHRHLDALARM); // データ反映区分ＣＤ(217:時間しきい値逸脱警報追加)
                        resBo17.setBillId(null);                                // ビルＩＤ(なし)
                        resBo17.setXferId(aftBo.getXferId());                   // 情報転送装置ＩＤ(更新後.情報転送装置ＩＤ)
                        resBo17.setSotiId(aftBo.getSotiId());                   // 監視装置ＩＤ(更新後.監視装置ＩＤ)
                        resBo17.setKeihouCd(aftBo.getKeihouCd());               // 警報内容ＣＤ(更新後.警報内容ＣＤ)
                        resBo17.setKeihousbtCd(aftBo.getTm2KhsbtCd());          // 警報種別ＣＤ(更新後.時間しきい値２警報種別ＣＤ)
                        resBo17.setKeihoSibtCd(KeihoSibtCdConstants.TIME_THRESHOLD);    // 警報識別ＣＤ(3:時間しきい値警報)
                        resBo17.setKeihoSistCd(KeihoSistCdConstants.TIME_THRHID2);      // 警報識別詳細ＣＤ(6:時間しきい値２)

                        // パラメータに共通項目を追加して、登録処理を行います。
                        count += insertEDataEvent(conn, resBo17, dbo);
                    }
// CWK2-0034 MA 追加終了
                }
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("@@@地気En更新前更新後データ登録 : (" + count + "件)");
        }
    }

    /**
     * <p>[概 要] 更新後・削除データより更新イベントテーブルに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/04/05 CWK2-0139 SI4 対応。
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
            // 設備通信異常データの場合、データを取得します。
            if (selTushin.getTushinCd() == TushinCdConstants.SI_COMM_TRBL) {
                selTushinCenter.setKeihoSibtCd(selTushin.getKeihoSibtCd());
                selTushinCenter.setKeihoSistCd(selTushin.getKeihoSistCd());
            }
        }

        // 更新後・削除データを取得します。
        EsChikiSelectUpdDeleteReDAO esChikiSelInsDao =
                new EsChikiSelectUpdDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList selRow = (ArrayList)esChikiSelInsDao.select(conn, dbo);
        int count = 0;

        for (int i = 0; i < selRow.size(); i++) {
            // 削除データを取得します。
            EsChikiBO selOld = ((MonitorDataSelectOldNewEsChikiBO)selRow.get(i)).getOldDataList();
            // 更新後データを取得します。
            EsChikiBO selNew = ((MonitorDataSelectOldNewEsChikiBO)selRow.get(i)).getNewDataList();

            // データ反映更新イベントテーブル登録を行います。
            if (selOld.getChikiId() != null && selNew.getChikiId() == null) {
                // パターン１：削除データ：あり、更新後データ：なしの場合

                // パラメータを設定します。
                EDataSaEventBO resBo1 = new EDataSaEventBO();
                resBo1.setDataSakbnCd(DataSakbnCdConstants.DEL_ALARM);  // データ反映区分ＣＤ(201:警報削除)
                resBo1.setBillId(null);                                 // ビルＩＤ(なし)
                resBo1.setXferId(selOld.getXferId());                   // 情報転送装置ＩＤ(更新前.情報転送装置ＩＤ)
                resBo1.setSotiId(selOld.getSotiId());                   // 監視装置ＩＤ(更新前.監視装置ＩＤ)
                resBo1.setKeihouCd(selOld.getKeihouCd());               // 警報内容ＣＤ(更新前.警報内容ＣＤ)
                resBo1.setKeihousbtCd(selOld.getKeihousbtCd());         // 警報種別ＣＤ(更新前.警報種別ＣＤ)
// CWK2-0107MA 削除行
                //resBo1.setKeihoSibtCd(KeihoSibtCdConstants.CHANGE_GROUND); // 警報識別ＣＤ(1:地気変化通知)
                if (resBo1.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE) {
                    // 警報種別ＣＤが3:通信異常の場合
// CWK2-0107MA 削除行
                    //resBo1.setKeihoSistCd(selTushinCenter.getKeihoSistCd()); // 警報識別詳細ＣＤ(設備通信異常.設備通信異常.警報識別ＣＤ)
// CWK2-0107MA 追加開始
                    // 地気端子種別が7:RE-U異常の場合
                    if (selOld.getTikitansisbtCd() == TikiTansiSbtCdConstants.REU_ERROR) {
                        resBo1.setKeihoSibtCd(KeihoSibtCdConstants.CHANGE_GROUND); // 警報識別ＣＤ(1:地気変化通知)
                        resBo1.setKeihoSistCd(KeihoSistCdConstants.MLU_COMM_ERROR); // 警報識別詳細ＣＤ(11:M/L-U通信異常)
                    } else {
                        // 地気端子種別が7:RE-U異常以外の場合
                        // 0000279 追加開始
//                        resBo1.setKeihoSibtCd(selTushinCenter.getKeihoSibtCd()); // 警報識別ＣＤ(設備通信異常.設備通信異常.警報識別ＣＤ)
                        resBo1.setKeihoSibtCd(KeihoSibtCdConstants.CHANGE_GROUND); // 警報識別ＣＤ(1:地気変化通知)
                        // 0000279 追加終了
                        resBo1.setKeihoSistCd(selTushinCenter.getKeihoSistCd()); // 警報識別詳細ＣＤ(設備通信異常.設備通信異常.警報識別詳細ＣＤ)
                    }
// CWK2-0107MA 追加終了
                } else {
                    // 警報種別ＣＤが3:通信異常以外の場合
// CWK2-0107MA 追加行
                    resBo1.setKeihoSibtCd(KeihoSibtCdConstants.CHANGE_GROUND); // 警報識別ＣＤ(1:地気変化通知)
                    resBo1.setKeihoSistCd(KeihoSistCdConstants.NON_SETUP); // 警報識別詳細ＣＤ(0:未設定)
                }

                // パラメータに共通項目を追加して、登録処理を行います。
                count += insertEDataEvent(conn, resBo1, dbo);

                // パターン２（追加）：削除データ：あり、更新後データ：なし、
                //                     地気端子種別：4(エンジン運転)or5(エンジン故障)の場合
                if (selOld.getTikitansisbtCd() == TikiTansiSbtCdConstants.BATTERY_DISCHARGE
                        || selOld.getTikitansisbtCd() == TikiTansiSbtCdConstants.BATTERY_CHARGE
                        || selOld.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_OPERATION
                        || selOld.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_TROUBLE) {

                    // パラメータを設定します。
                    EDataSaEventBO resBo2 = new EDataSaEventBO();
                    resBo2.setDataSakbnCd(DataSakbnCdConstants.ADD_ENGINE); // データ反映区分ＣＤ(204:エンジン追加)
                    resBo2.setBillId(null);                               // ビルＩＤ(なし)
                    resBo2.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                    resBo2.setSotiId(selOld.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
                    resBo2.setKeihouCd(NullValueConstants.INT_NULL);      // 警報内容ＣＤ(なし)
                    resBo2.setKeihousbtCd(NullValueConstants.INT_NULL);   // 警報種別ＣＤ(なし)
                    resBo2.setKeihoSibtCd(NullValueConstants.INT_NULL);   // 警報識別ＣＤ(なし)
                    resBo2.setKeihoSistCd(NullValueConstants.INT_NULL);   // 警報識別詳細ＣＤ(なし)

                    // パラメータに共通項目を追加して、登録処理を行います。
                    count += insertEDataEvent(conn, resBo2, dbo);
                }

                // パターン２：削除データ：あり、更新後データ：なし、時間しきい値１対象フラグ：対象の場合
                if (selOld.getTm1Flg() == CTaisyoFlgConstants.FLAG_ON) {

                    // パラメータを設定します。
                    EDataSaEventBO resBo2 = new EDataSaEventBO();
                    resBo2.setDataSakbnCd(DataSakbnCdConstants.DEL_TIMETHRHLDALARM); // データ反映区分ＣＤ(202:時間しきい値警報削除)
                    resBo2.setBillId(null);                               // ビルＩＤ(なし)
                    resBo2.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                    resBo2.setSotiId(selOld.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
                    resBo2.setKeihouCd(selOld.getKeihouCd());             // 警報内容ＣＤ(削除.警報内容ＣＤ)
                    resBo2.setKeihousbtCd(selOld.getTm1KhsbtCd());        // 警報種別ＣＤ(削除.時間しきい値１警報種別ＣＤ)
                    resBo2.setKeihoSibtCd(KeihoSibtCdConstants.TIME_THRESHOLD); // 警報識別ＣＤ(3:時間しきい値警報)
                    resBo2.setKeihoSistCd(KeihoSistCdConstants.TIME_THRHID1);   // 警報識別詳細ＣＤ(5:時間しきい値１)

                    // パラメータに共通項目を追加して、登録処理を行います。
                    count += insertEDataEvent(conn, resBo2, dbo);
                }

                // パターン３：削除データ：あり、更新後データ：なし、時間しきい値２対象フラグ：対象の場合
                if (selOld.getTm2Flg() == CTaisyoFlgConstants.FLAG_ON) {

                    // パラメータを設定します。
                    EDataSaEventBO resBo3 = new EDataSaEventBO();
                    resBo3.setDataSakbnCd(DataSakbnCdConstants.DEL_TIMETHRHLDALARM); // データ反映区分ＣＤ(202:時間しきい値警報削除)
                    resBo3.setBillId(null);                               // ビルＩＤ(なし)
                    resBo3.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
                    resBo3.setSotiId(selOld.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
                    resBo3.setKeihouCd(selOld.getKeihouCd());             // 警報内容ＣＤ(削除.警報内容ＣＤ)
                    resBo3.setKeihousbtCd(selOld.getTm2KhsbtCd());        // 警報種別ＣＤ(削除.時間しきい値２警報種別ＣＤ)
                    resBo3.setKeihoSibtCd(KeihoSibtCdConstants.TIME_THRESHOLD); // 警報識別ＣＤ(3:時間しきい値警報)
                    resBo3.setKeihoSistCd(KeihoSistCdConstants.TIME_THRHID2);   // 警報識別詳細ＣＤ(6:時間しきい値２)

                    // パラメータに共通項目を追加して、登録処理を行います。
                    count += insertEDataEvent(conn, resBo3, dbo);
                }

            // CWK2-0139 SI4 削除開始
//            } else if (selOld.getChikiId() != null && selNew.getChikiId() != null) {
//
//                // パターン４：削除・更新後データ：あり
//                // 情報転送装置ＩＤor監視装置ＩＤor地気端子番号or警報内容ＣＤor警報種別ＣＤor地気端子識別ＣＤ：変更ありの場合
//                String oldChikiTermNo = Integer.toString(selOld.getChikiTermNo());
//                String newChikiTermNo = Integer.toString(selNew.getChikiTermNo());
//                if (!selOld.getSotiId().equals(selNew.getSotiId())
//                        || !oldChikiTermNo.equals(newChikiTermNo)
//                        || selOld.getKeihouCd() != selNew.getKeihouCd()
//                        || selOld.getKeihousbtCd() != selNew.getKeihousbtCd()
//                        || selOld.getTikitansisbtCd() != selNew.getTikitansisbtCd()) {
//
//                    // パラメータを設定します。
//                    EDataSaEventBO resBo4 = new EDataSaEventBO();
//                    resBo4.setDataSakbnCd(DataSakbnCdConstants.DEL_ALARM);   // データ反映区分ＣＤ(201:警報削除)
//                    resBo4.setBillId(null);                               // ビルＩＤ(なし)
//                    resBo4.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
//                    resBo4.setSotiId(selOld.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
//                    resBo4.setKeihouCd(selOld.getKeihouCd());             // 警報内容ＣＤ(削除.警報内容ＣＤ)
//                    resBo4.setKeihousbtCd(selOld.getKeihousbtCd());       // 警報種別ＣＤ(削除.警報種別ＣＤ)
//                    resBo4.setKeihoSibtCd(KeihoSibtCdConstants.CHANGE_GROUND);   // 警報識別ＣＤ(1:地気変化通知)
//                    if (resBo4.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE) {
//                        // 警報種別ＣＤが3:通信異常の場合
//                        resBo4.setKeihoSistCd(selTushinCenter.getKeihoSistCd()); // 警報識別詳細ＣＤ(設備通信異常.設備通信異常.警報識別ＣＤ)
//                    } else {
//                        // 警報種別ＣＤが3:通信異常以外の場合
//                        resBo4.setKeihoSistCd(KeihoSistCdConstants.NON_SETUP); // 警報識別詳細ＣＤ(0:未設定)
//                    }
//
//                    // パラメータに共通項目を追加して、登録処理を行います。
//                    count += insertEDataEvent(conn, resBo4, dbo);
//
//                    // パターン追加１：削除・更新後データ：あり
//                    // 情報転送装置ＩＤor監視装置ＩＤor地気端子番号or警報内容ＣＤor警報種別ＣＤor地気端子識別ＣＤ：変更あり
//                    // 削除：地気端子種別ＣＤ：0(一般)or1(蓄電池放電)or2(蓄電池充電)or6(劣化判定試験)or7(ＲＥ・Ｕ異常)、
//                    // 更新後：地気端子種別ＣＤ：4(エンジン運転)or5(エンジン故障)の場合
//                    if ((selOld.getTikitansisbtCd() == TikiTansiSbtCdConstants.GENERAL
//                            || selOld.getTikitansisbtCd() == TikiTansiSbtCdConstants.REKKA_TEST
//                            || selOld.getTikitansisbtCd() == TikiTansiSbtCdConstants.REU_ERROR)
//                            && (selNew.getTikitansisbtCd() == TikiTansiSbtCdConstants.BATTERY_DISCHARGE
//                                    || selNew.getTikitansisbtCd() == TikiTansiSbtCdConstants.BATTERY_CHARGE
//                                    || selNew.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_OPERATION
//                                    || selNew.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_TROUBLE)) {
//
//                        // パラメータを設定します。
//                        EDataSaEventBO resBo5 = new EDataSaEventBO();
//                        resBo5.setDataSakbnCd(DataSakbnCdConstants.ADD_ENGINE); // データ反映区分ＣＤ(204:エンジン追加)
//                        resBo5.setBillId(null);                               // ビルＩＤ(なし)
//                        resBo5.setXferId(selNew.getXferId());                 // 情報転送装置ＩＤ(更新後.情報転送装置ＩＤ)
//                        resBo5.setSotiId(selNew.getSotiId());                 // 監視装置ＩＤ(更新後.監視装置ＩＤ)
//                        resBo5.setKeihouCd(NullValueConstants.INT_NULL);      // 警報内容ＣＤ(なし)
//                        resBo5.setKeihousbtCd(NullValueConstants.INT_NULL);   // 警報種別ＣＤ(なし)
//                        resBo5.setKeihoSibtCd(NullValueConstants.INT_NULL);   // 警報識別ＣＤ(なし)
//                        resBo5.setKeihoSistCd(NullValueConstants.INT_NULL);   // 警報識別詳細ＣＤ(なし)
//
//                        // パラメータに共通項目を追加して、登録処理を行います。
//                        count += insertEDataEvent(conn, resBo5, dbo);
//                    }
//
//                    // パターン追加２：削除・更新後データ：あり
//                    // 情報転送装置ＩＤor監視装置ＩＤor地気端子番号or警報内容ＣＤor警報種別ＣＤor地気端子識別ＣＤ：変更あり
//                    // 削除：地気端子種別ＣＤ：4(エンジン運転)or5(エンジン故障)、
//                    // 更新後：地気端子種別ＣＤ：0(一般)or1(蓄電池放電)or2(蓄電池充電)or6(劣化判定試験)or7(ＲＥ・Ｕ異常)の場合
//                    if ((selOld.getTikitansisbtCd() == TikiTansiSbtCdConstants.BATTERY_DISCHARGE
//                            || selOld.getTikitansisbtCd() == TikiTansiSbtCdConstants.BATTERY_CHARGE
//                            || selOld.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_OPERATION
//                            || selOld.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_TROUBLE)
//                            && (selNew.getTikitansisbtCd() == TikiTansiSbtCdConstants.GENERAL
//                                    || selNew.getTikitansisbtCd() == TikiTansiSbtCdConstants.REKKA_TEST
//                                    || selNew.getTikitansisbtCd() == TikiTansiSbtCdConstants.REU_ERROR)) {
//
//                        // パラメータを設定します。
//                        EDataSaEventBO resBo5 = new EDataSaEventBO();
//                        resBo5.setDataSakbnCd(DataSakbnCdConstants.ADD_ENGINE); // データ反映区分ＣＤ(204:エンジン追加)
//                        resBo5.setBillId(null);                               // ビルＩＤ(なし)
//                        resBo5.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
//                        resBo5.setSotiId(selOld.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
//                        resBo5.setKeihouCd(NullValueConstants.INT_NULL);      // 警報内容ＣＤ(なし)
//                        resBo5.setKeihousbtCd(NullValueConstants.INT_NULL);   // 警報種別ＣＤ(なし)
//                        resBo5.setKeihoSibtCd(NullValueConstants.INT_NULL);   // 警報識別ＣＤ(なし)
//                        resBo5.setKeihoSistCd(NullValueConstants.INT_NULL);   // 警報識別詳細ＣＤ(なし)
//
//                        // パラメータに共通項目を追加して、登録処理を行います。
//                        count += insertEDataEvent(conn, resBo5, dbo);
//                    }
//
//                    // パターン５：削除・更新後データ：あり
//                    // 情報転送装置ＩＤor監視装置ＩＤor地気端子番号or警報内容ＣＤor警報種別ＣＤor地気端子識別ＣＤ：変更あり
//                    // 時間しきい値１対象フラグ：対象の場合
//                    if (selOld.getTm1Flg() == CTaisyoFlgConstants.FLAG_ON) {
//
//                        // パラメータを設定します。
//                        EDataSaEventBO resBo5 = new EDataSaEventBO();
//                        resBo5.setDataSakbnCd(DataSakbnCdConstants.DEL_TIMETHRHLDALARM); // データ反映区分ＣＤ(202:時間しきい値警報削除)
//                        resBo5.setBillId(null);                               // ビルＩＤ(なし)
//                        resBo5.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
//                        resBo5.setSotiId(selOld.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
//                        resBo5.setKeihouCd(selOld.getKeihouCd());             // 警報内容ＣＤ(削除.警報内容ＣＤ)
//                        resBo5.setKeihousbtCd(selOld.getTm1KhsbtCd());        // 警報種別ＣＤ(削除.時間しきい値１警報種別ＣＤ)
//                        resBo5.setKeihoSibtCd(KeihoSibtCdConstants.TIME_THRESHOLD);   // 警報識別ＣＤ(3:時間しきい値警報)
//                        resBo5.setKeihoSistCd(KeihoSistCdConstants.TIME_THRHID1);   // 警報識別詳細ＣＤ(5:時間しきい値１)
//
//                        // パラメータに共通項目を追加して、登録処理を行います。
//                        count += insertEDataEvent(conn, resBo5, dbo);
//                    }
//
//                    // パターン６：削除・更新後データ：あり
//                    // 情報転送装置ＩＤor監視装置ＩＤor地気端子番号or警報内容ＣＤor警報種別ＣＤor地気端子識別ＣＤ：変更あり
//                    // 時間しきい値２対象フラグ：対象の場合
//                    if (selOld.getTm2Flg() == CTaisyoFlgConstants.FLAG_ON) {
//
//                        // パラメータを設定します。
//                        EDataSaEventBO resBo6 = new EDataSaEventBO();
//                        resBo6.setDataSakbnCd(DataSakbnCdConstants.DEL_TIMETHRHLDALARM); // データ反映区分ＣＤ(202:時間しきい値警報削除)
//                        resBo6.setBillId(null);                               // ビルＩＤ(なし)
//                        resBo6.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
//                        resBo6.setSotiId(selOld.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
//                        resBo6.setKeihouCd(selOld.getKeihouCd());             // 警報内容ＣＤ(削除.警報内容ＣＤ)
//                        resBo6.setKeihousbtCd(selOld.getTm2KhsbtCd());        // 警報種別ＣＤ(削除.時間しきい値２警報種別ＣＤ)
//                        resBo6.setKeihoSibtCd(KeihoSibtCdConstants.TIME_THRESHOLD);   // 警報識別ＣＤ(3:時間しきい値警報)
//                        resBo6.setKeihoSistCd(KeihoSistCdConstants.TIME_THRHID2);   // 警報識別詳細ＣＤ
//
//                        // パラメータに共通項目を追加して、登録処理を行います。
//                        count += insertEDataEvent(conn, resBo6, dbo);
//                    }
//                } else {
//
//                    // パターン７：削除・更新後データ：あり
//                    // 情報転送装置ＩＤor監視装置ＩＤor地気端子番号or警報内容ＣＤor警報種別ＣＤor地気端子識別ＣＤ：変更なし
//                    // 対応分類ＣＤor停電マスクフラグor警報マスクフラグ：変更ありの場合
//                    String oldTaioubunruiCd = Integer.toString(selOld.getTaioubunruiCd());
//                    String newTaioubunruiCd = Integer.toString(selNew.getTaioubunruiCd());
//                    if (!oldTaioubunruiCd.equals(newTaioubunruiCd)
//                            || selOld.getTidenmskFlg() != selNew.getTidenmskFlg()
//                            || selOld.getKeihoMskFlg() != selNew.getKeihoMskFlg()) {
//
//                        EDataSaEventBO resBo7 = new EDataSaEventBO();
//
//                        // パラメータを設定します。
//                        resBo7.setDataSakbnCd(DataSakbnCdConstants.UPD_UDGENALARM_CHIKI);   // データ反映区分ＣＤ(203)
//                        resBo7.setBillId(null);                                     // ビルＩＤ(なし)
//                        resBo7.setXferId(selOld.getXferId());                       // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
//                        resBo7.setSotiId(selOld.getSotiId());                       // 監視装置ＩＤ(削除.監視装置ＩＤ)
//                        resBo7.setKeihouCd(selOld.getKeihouCd());                   // 警報内容ＣＤ(削除.警報内容ＣＤ)
//                        resBo7.setKeihousbtCd(selOld.getKeihousbtCd());             // 警報種別ＣＤ(削除.警報種別ＣＤ)
//                        resBo7.setKeihoSibtCd(KeihoSibtCdConstants.CHANGE_GROUND);  // 警報識別ＣＤ(1:地気変化通知)
//                        if (resBo7.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE) {
//                            // 警報種別ＣＤが3:通信異常の場合
//                            resBo7.setKeihoSistCd(selTushinCenter.getKeihoSistCd()); // 警報識別詳細ＣＤ(設備通信異常.設備通信異常.警報識別ＣＤ)
//                        } else {
//                            // 警報種別ＣＤが3:通信異常以外の場合
//                            resBo7.setKeihoSistCd(KeihoSistCdConstants.NON_SETUP); // 警報識別詳細ＣＤ(0:未設定)
//                        }
//
//                        // パラメータに共通項目を追加して、登録処理を行います。
//                        count += insertEDataEvent(conn, resBo7, dbo);
//                    }
//
//                    // パターン８：削除・更新後データ：あり
//                    // 情報転送装置ＩＤor監視装置ＩＤor地気端子番号or警報内容ＣＤor警報種別ＣＤor地気端子識別ＣＤ：変更なし
//                    // 削除・更新後.時間しきい値１対象フラグ：対象
//                    // 時間しきい値１対応分類ＣＤor時間しきい値１停電マスクフラグor時間しきい値１警報マスクフラグ：変更あり
//                    String oldTm1ThbriCd = Integer.toString(selOld.getTm1ThbriCd());
//                    String newTm1ThbriCd = Integer.toString(selNew.getTm1ThbriCd());
//                    String oldTm1TmaskFlg = Integer.toString(selOld.getTm1TmaskFlg());
//                    String newTm1TmaskFlg = Integer.toString(selNew.getTm1TmaskFlg());
//                    String oldTm1MaskFlg = Integer.toString(selOld.getTm1MaskFlg());
//                    String newTm1MaskFlg = Integer.toString(selNew.getTm1MaskFlg());
//                    if (selOld.getTm1Flg() == CTaisyoFlgConstants.FLAG_ON
//                            && selNew.getTm1Flg() == CTaisyoFlgConstants.FLAG_ON
//                            && (!oldTm1ThbriCd.equals(newTm1ThbriCd)
//                            || !oldTm1TmaskFlg.equals(newTm1TmaskFlg)
//                            || !oldTm1MaskFlg.equals(newTm1MaskFlg))) {
//
//                        EDataSaEventBO resBo8 = new EDataSaEventBO();
//
//                        // パラメータを設定します。
//                        resBo8.setDataSakbnCd(DataSakbnCdConstants.UPD_UDGENALARM_CHIKI);   // データ反映区分ＣＤ(203)
//                        resBo8.setBillId(null);                                     // ビルＩＤ(なし)
//                        resBo8.setXferId(selOld.getXferId());                       // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
//                        resBo8.setSotiId(selOld.getSotiId());                       // 監視装置ＩＤ(削除.監視装置ＩＤ)
//                        resBo8.setKeihouCd(selOld.getKeihouCd());                   // 警報内容ＣＤ(削除.警報内容ＣＤ)
//                        resBo8.setKeihousbtCd(selOld.getTm1KhsbtCd());              // 警報種別ＣＤ(削除.時間しきい値１警報種別ＣＤ)
//                        resBo8.setKeihoSibtCd(KeihoSibtCdConstants.TIME_THRESHOLD); // 警報識別ＣＤ(3:時間しきい値警報)
//                        resBo8.setKeihoSistCd(KeihoSistCdConstants.TIME_THRHID1);   // 警報識別詳細ＣＤ(5:時間しきい値１)
//
//                        // パラメータに共通項目を追加して、登録処理を行います。
//                        count += insertEDataEvent(conn, resBo8, dbo);
//                    }
//
//                    // パターン９：削除・更新後データ：あり
//                    // 情報転送装置ＩＤor監視装置ＩＤor地気端子番号or警報内容ＣＤor警報種別ＣＤor地気端子識別ＣＤ：変更なし
//                    // 削除・更新後.時間しきい値２対象フラグ：対象
//                    // 時間しきい値２対応分類ＣＤor時間しきい値２停電マスクフラグor時間しきい値２警報マスクフラグ：変更あり
//                    String oldTm2ThbriCd = Integer.toString(selOld.getTm2ThbriCd());
//                    String newTm2ThbriCd = Integer.toString(selNew.getTm2ThbriCd());
//                    String oldTm2TmaskFlg = Integer.toString(selOld.getTm2TmaskFlg());
//                    String newTm2TmaskFlg = Integer.toString(selNew.getTm2TmaskFlg());
//                    String oldTm2MaskFlg = Integer.toString(selOld.getTm2MaskFlg());
//                    String newTm2MaskFlg = Integer.toString(selNew.getTm2MaskFlg());
//                    if (selOld.getTm2Flg() == CTaisyoFlgConstants.FLAG_ON
//                            && selNew.getTm2Flg() == CTaisyoFlgConstants.FLAG_ON
//                            && (!oldTm2ThbriCd.equals(newTm2ThbriCd)
//                                    || !oldTm2TmaskFlg.equals(newTm2TmaskFlg)
//                                    || !oldTm2MaskFlg.equals(newTm2MaskFlg))) {
//
//                        EDataSaEventBO resBo9 = new EDataSaEventBO();
//
//                        // パラメータを設定します。
//                        resBo9.setDataSakbnCd(DataSakbnCdConstants.UPD_UDGENALARM_CHIKI);   // データ反映区分ＣＤ(203)
//                        resBo9.setBillId(null);                                     // ビルＩＤ(なし)
//                        resBo9.setXferId(selOld.getXferId());                       // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
//                        resBo9.setSotiId(selOld.getSotiId());                       // 監視装置ＩＤ(削除.監視装置ＩＤ)
//                        resBo9.setKeihouCd(selOld.getKeihouCd());                   // 警報内容ＣＤ(削除.警報内容ＣＤ)
//                        resBo9.setKeihousbtCd(selOld.getTm2KhsbtCd());              // 警報種別ＣＤ(削除.時間しきい値２警報種別ＣＤ)
//                        resBo9.setKeihoSibtCd(KeihoSibtCdConstants.TIME_THRESHOLD); // 警報識別ＣＤ(3:時間しきい値警報)
//                        resBo9.setKeihoSistCd(KeihoSistCdConstants.TIME_THRHID2);   // 警報識別詳細ＣＤ(6:時間しきい値２)
//
//                        // パラメータに共通項目を追加して、登録処理を行います。
//                        count += insertEDataEvent(conn, resBo9, dbo);
//                    }
//
//                    // パターン１０：削除・更新後データ：あり
//                    // 情報転送装置ＩＤor監視装置ＩＤor地気端子番号or警報内容ＣＤor警報種別ＣＤor地気端子識別ＣＤ：変更なし
//                    // 削除データ時間しきい値１対象フラグ：対象、更新後データ時間しきい値１対象フラグ：対象外の場合
//                    if (selOld.getTm1Flg() == CTaisyoFlgConstants.FLAG_ON
//                            && selNew.getTm1Flg() == CTaisyoFlgConstants.FLAG_OFF) {
//
//                        // パラメータを設定します。
//                        EDataSaEventBO resBo10 = new EDataSaEventBO();
//                        resBo10.setDataSakbnCd(DataSakbnCdConstants.DEL_TIMETHRHLDALARM); // データ反映区分ＣＤ(202:時間しきい値警報削除)
//                        resBo10.setBillId(null);                               // ビルＩＤ(なし)
//                        resBo10.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
//                        resBo10.setSotiId(selOld.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
//                        resBo10.setKeihouCd(selOld.getKeihouCd());             // 警報内容ＣＤ(削除.警報内容ＣＤ)
//                        resBo10.setKeihousbtCd(selOld.getTm1KhsbtCd());        // 警報種別ＣＤ(削除.時間しきい値１警報種別ＣＤ)
//                        resBo10.setKeihoSibtCd(KeihoSibtCdConstants.TIME_THRESHOLD);   // 警報識別ＣＤ(3:時間しきい値警報)
//                        resBo10.setKeihoSistCd(KeihoSistCdConstants.TIME_THRHID1);   // 警報識別詳細ＣＤ(5:時間しきい値１)
//
//                        // パラメータに共通項目を追加して、登録処理を行います。
//                        count += insertEDataEvent(conn, resBo10, dbo);
//                    }
//
//                    // パターン１１：削除・更新後データ：あり
//                    // 情報転送装置ＩＤor監視装置ＩＤor地気端子番号or警報内容ＣＤor警報種別ＣＤor地気端子識別ＣＤ：変更なし
//                    // 削除データ時間しきい値２対象フラグ：対象、更新後データ時間しきい値２対象フラグ：対象外の場合
//                    if (selOld.getTm2Flg() == CTaisyoFlgConstants.FLAG_ON
//                            && selNew.getTm2Flg() == CTaisyoFlgConstants.FLAG_OFF) {
//
//                        // パラメータを設定します。
//                        EDataSaEventBO resBo11 = new EDataSaEventBO();
//                        resBo11.setDataSakbnCd(DataSakbnCdConstants.DEL_TIMETHRHLDALARM); // データ反映区分ＣＤ(202:時間しきい値警報削除)
//                        resBo11.setBillId(null);                               // ビルＩＤ(なし)
//                        resBo11.setXferId(selOld.getXferId());                 // 情報転送装置ＩＤ(削除.情報転送装置ＩＤ)
//                        resBo11.setSotiId(selOld.getSotiId());                 // 監視装置ＩＤ(削除.監視装置ＩＤ)
//                        resBo11.setKeihouCd(selOld.getKeihouCd());             // 警報内容ＣＤ(削除.警報内容ＣＤ)
//                        resBo11.setKeihousbtCd(selOld.getTm2KhsbtCd());        // 警報種別ＣＤ(削除.時間しきい値２警報種別ＣＤ)
//                        resBo11.setKeihoSibtCd(KeihoSibtCdConstants.TIME_THRESHOLD);   // 警報識別ＣＤ(3:時間しきい値警報)
//                        resBo11.setKeihoSistCd(KeihoSistCdConstants.TIME_THRHID2);   // 警報識別詳細ＣＤ(6:時間しきい値２)
//
//                        // パラメータに共通項目を追加して、登録処理を行います。
//                        count += insertEDataEvent(conn, resBo11, dbo);
//                    }
//                }
                // CWK2-0139 SI4 削除終了

            }
        }

        if (MHH.isDebug()) {
            MHH.debug("@@@地気En削除更新後データ登録 : (" + count + "件)");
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
        EsChikiSelectInsertReDAO esChikiSelInsDao =
                new EsChikiSelectInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList selRow = (ArrayList)esChikiSelInsDao.select(conn, dbo);
        int count = 0;

        for (int i = 0; i < selRow.size(); i++) {
            // 追加データを取得します。
            EsChikiBO selIns = (EsChikiBO)selRow.get(i);

            // パラメータを設定します。
            EDataSaEventBO resBo = new EDataSaEventBO();
            resBo.setDataSakbnCd(DataSakbnCdConstants.ADD_ENGINE); // データ反映区分ＣＤ(204:エンジン追加)
            resBo.setBillId(null);                               // ビルＩＤ
            resBo.setXferId(selIns.getXferId());                 // 情報転送装置ＩＤ(追加.情報転送装置ＩＤ)
            resBo.setSotiId(selIns.getSotiId());                 // 監視装置ＩＤ(追加.監視装置ＩＤ)
            resBo.setKeihouCd(NullValueConstants.INT_NULL);      // 警報内容ＣＤ
            resBo.setKeihousbtCd(NullValueConstants.INT_NULL);   // 警報種別ＣＤ
            resBo.setKeihoSibtCd(NullValueConstants.INT_NULL);   // 警報識別ＣＤ
            resBo.setKeihoSistCd(NullValueConstants.INT_NULL);   // 警報識別詳細ＣＤ

            // パラメータに共通項目を追加して、登録処理を行います。
            count += insertEDataEvent(conn, resBo, dbo);
       }

        if (MHH.isDebug()) {
            MHH.debug("@@@地気En追加データ登録 : (" + count + "件)");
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
 * $Log: MonitorDataInsertEvEsChikiReBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
