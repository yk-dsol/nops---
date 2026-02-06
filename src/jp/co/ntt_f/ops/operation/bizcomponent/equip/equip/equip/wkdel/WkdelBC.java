package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.wkdel;

import java.sql.SQLException;
// CWK2-0150 MA 追加開始
import java.sql.Timestamp;
import java.util.HashMap;
// CWK2-0150 MA 追加終了
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0150 MA 追加行
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＷＫ設備管理情報削除のトランザクションコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/09/15 CWK2-0150 MA 対応。</p>
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 胡 震鈺
 * @author 2006/09/15 鈴木 加奈 CWK2-0150 MA 故障対応
 */
public final class WkdelBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WkdelBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＷＫ設備管理情報削除機能";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(WkdelBC.class);

    // CWK2-0150 MA 追加開始
    /**
     * 定時計測同時実行数の汎用コードマスタ検索用のコード値です。
     */
    private static final String DATA_PRESERV_CODE = "1";
    // CWK2-0150 MA 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public WkdelBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {
        DBConnection conn = null;
        try {
            // コネクションの取得
            conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            // BOの作成
            DataSakuseiBO dataSakuseiBO = new DataSakuseiBO();
            AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            if (req != null) {
                dataSakuseiBO.setUserId(req.getUserId());
            }

            // CWK2-0150 MA 追加開始
            // 削除処理にて使用するシステム日付を取得します。
            Timestamp sysDate = new Timestamp(System.currentTimeMillis());
            dataSakuseiBO.setSysDate(sysDate);
            // データ作成要求管理情報保存期間を設定
            dataSakuseiBO.setPreservPeriod(getPreservPeriod(conn));
            // CWK2-0150 MA 追加終了

            // データ反映更新イベント削除処理
            DataSaEventDelDAO dataSaEventDelDAO = new DataSaEventDelDAO();
            int countDelData = dataSaEventDelDAO.delete(conn, dataSakuseiBO);
            if (MHH.isDebug()) {
                MHH.debug("データ反映更新イベントの" + countDelData + "件を削除しました");
            }

            // 検索処理
            DataSakuseiSelectDAO dataSakuseiSelectDAO = new DataSakuseiSelectDAO();
            Iterator it = dataSakuseiSelectDAO.select(conn, dataSakuseiBO).iterator();
            int countSel = 0;
            while (it.hasNext()) {
                countSel++;
                DataSakuseiBO row = (DataSakuseiBO) it.next();

                if (MHH.isDebug()) {
                    MHH.debug("データ作成管理表の検索した" + countSel + "件目");
                    MHH.debug("データ作成要求ＩＤ:" + row.getDataSaId());
                    MHH.debug("監視依頼ＩＤ:" + row.getKansiIraiId());
                }

                // 削除処理
                // 蓄電池情報
                BattInfoDAO battInfoDAo = new BattInfoDAO();
                int countDel = battInfoDAo.delete(conn, row);

                // 耐用保持時間管理
                HojiKanriDAO hojiKanriDAO = new HojiKanriDAO();
                countDel += hojiKanriDAO.delete(conn, row);

                // I/F変換ユニット
                IfUnitDAO ifUnitDAO = new IfUnitDAO();
                countDel += ifUnitDAO.delete(conn, row);

                // 簡易RE
                KaniReDAO kaniReDAO = new KaniReDAO();
                countDel += kaniReDAO.delete(conn, row);

                // 簡易RE収容情報
                KaniReSyuyoDAO kaniReSyuyoDAO = new KaniReSyuyoDAO();
                countDel += kaniReSyuyoDAO.delete(conn, row);

                // 監視設備
                KansiDAO kansiDAO = new KansiDAO();
                countDel += kansiDAO.delete(conn, row);

                // 監視設備階層
                KansiKaisoDAO kansiKaisoDAO = new KansiKaisoDAO();
                countDel += kansiKaisoDAO.delete(conn, row);

                // 監視設備構成
                KansiKoseiDAO kansiKoseiDAO = new KansiKoseiDAO();
                countDel += kansiKoseiDAO.delete(conn, row);

                // ビル・フロア対応
                KbFloorDAO kbFloorDAO = new KbFloorDAO();
                countDel += kbFloorDAO.delete(conn, row);

                // 計測
                KeisokuInfoDAO keisokuInfoDAO = new KeisokuInfoDAO();
                countDel += keisokuInfoDAO.delete(conn, row);

                // 機器設置ビル管理
                KikiBillDAO kikiBillDAO = new KikiBillDAO();
                countDel += kikiBillDAO.delete(conn, row);

                // 計測対象収容管理
                KskSetteiDAO kskSetteiDAO = new KskSetteiDAO();
                countDel += kskSetteiDAO.delete(conn, row);

                // マクロ警報
                MacroDAO macroDAO = new MacroDAO();
                countDel += macroDAO.delete(conn, row);

                // マクロ警報条件
                MacroJyokenDAO macroJyokenDAO = new MacroJyokenDAO();
                countDel += macroJyokenDAO.delete(conn, row);

                // RE
                ReDAO reDAO = new ReDAO();
                countDel += reDAO.delete(conn, row);

                // RE構成
                ReKouseiDAO reKouseiDAO = new ReKouseiDAO();
                countDel += reKouseiDAO.delete(conn, row);

                // リレー制御
                RelayCtrlDAO relayCtrlDAO = new RelayCtrlDAO();
                countDel += relayCtrlDAO.delete(conn, row);

                // センサー情報
                SensorDAO sensorDAO = new SensorDAO();
                countDel += sensorDAO.delete(conn, row);

                // シリアル制御
                SerialCtrlDAO serialCtrlDAO = new SerialCtrlDAO();
                countDel += serialCtrlDAO.delete(conn, row);

                // 停電／エンジン共有ビル
                ShareBillDAO shareBillDAO = new ShareBillDAO();
                countDel += shareBillDAO.delete(conn, row);

                // ＳＮＭＰ状態
                SnmpJotaiDAO snmpJotaiDAO = new SnmpJotaiDAO();
                countDel += snmpJotaiDAO.delete(conn, row);

                // ＳＮＭＰ-ＭＩＢ管理
                SnmpMngDAO snmpMngDAO = new SnmpMngDAO();
                countDel += snmpMngDAO.delete(conn, row);

                // 装置・エンジン情報
                SotiEngineDAO sotiEngineDAO = new SotiEngineDAO();
                countDel += sotiEngineDAO.delete(conn, row);

                // 装置情報
                SotiHDAO sotiHDAO = new SotiHDAO();
                countDel += sotiHDAO.delete(conn, row);

                // 内訳本体情報
                SotiUDAO sotiUDAO = new SotiUDAO();
                countDel += sotiUDAO.delete(conn, row);

                // 構成品情報
                SotiKDAO sotiKDAO = new SotiKDAO();
                countDel += sotiKDAO.delete(conn, row);

                // 地気
                TikiInfoDAO tikiInfoDAO = new TikiInfoDAO();
                countDel += tikiInfoDAO.delete(conn, row);

                // 業拡本体装置情報
                GykSotiDAO gykSotiDAO = new GykSotiDAO();
                countDel += gykSotiDAO.delete(conn, row);

                // 作業予定
                SguYoTeiDAO sguYoTeiDAO = new SguYoTeiDAO();
                countDel += sguYoTeiDAO.delete(conn, row);

                // 特定作業
                TokuteiSagyoDAO tokuteiSagyoDAO = new TokuteiSagyoDAO();
                countDel += tokuteiSagyoDAO.delete(conn, row);

                // データ作成要求管理
                DataSakuseiDelDAO dataSakuseiDelDAO = new DataSakuseiDelDAO();
                countDel += dataSakuseiDelDAO.delete(conn, row);

                if (MHH.isDebug()) {
                    MHH.debug("WorkTableの" + countDel + "件が削除しました");
                }
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 汎用コードマスタよりデータ作成要求管理保存時間を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0150 MA 対応により追加。</p>
     * @param conn DBコネクション
     * @return 実行機能名
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int getPreservPeriod(DBConnection conn) throws SQLException {
        // データ作成要求管理保存時間(デフォルト値)
        int preservPeriod = 0;
        Iterator multiItr =
            MultipurpCodeManager.getMultipurpCodeIt(conn, MultipurpCodeManager.DATA_SAKUSEI_PRESERV_PERIOD, DATA_PRESERV_CODE);
        if (multiItr.hasNext()) {
            HashMap multiMap = (HashMap)multiItr.next();
            preservPeriod = Integer.parseInt((String)multiMap.get(MultipurpCodeManager.CODE_PROP1));
        }
        return preservPeriod;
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
 * $Log: WkdelBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
