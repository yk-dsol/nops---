package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
// 故障管理ID:0000326 追加行
import java.util.HashSet;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
//CWK2-0015SP 追加行
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateCommon;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateReMdbMessageBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.ReSbtCdConstants;
import jp.co.ntt_f.ops.common.util.csv.CSVReader;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] REの設備管理のデータをＷＫにロードするビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/17 CWK2-0015SP 対応。
 *            2006/05/15 CWK2-0108SI4 対応。
 *            2006/10/06 CWK2-0063MA 対応。
 *            2006/12/15 CWK2-026S後 対応。
 *            2008/05/07 故障管理ID:0000326 対応。</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2006/03/17 鈴木 加奈 CWK2-0015SP 機能改善
 * @author 2006/05/15 広瀬 直之 CWK2-0108SI4 故障対応
 * @author 2006/10/06 広瀬 直之 CWK2-0063MA
 * @author 2006/12/14 中村 哲也 CWK2-0026S後
 * @author 2008/05/07 井堀 亮佑 故障管理ID:0000326 対応
 */
public final class MonitorDataImportReBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataImportReBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataImportReBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "RE設備管理データＷＫロード機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorDataImportReBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/03/17 CWK2-0015SP 対応により追加。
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

            String reCSVFileName = req.getReCSVFileName();                          // ＲＥのＣＳＶファイルの名前
            String rekouseiCSVFileName = req.getRekouseiCSVFileName();              // ＲＥ構成のＣＳＶファイルの名前
            String ifuniCSVFileName = req.getIfuniCSVFileName();                    // Ｉ／Ｆ変換ユニットのＣＳＶファイルの名前
            String kansiCSVFileName = req.getKansiCSVFileName();                    // 監視設備のＣＳＶファイルの名前
            String tikiinfoCSVFileName = req.getTikiinfoCSVFileName();              // 地気のＣＳＶファイルの名前
            String keisokuinfoCSVFileName = req.getKeisokuinfoCSVFileName();        // 計測のＣＳＶファイルの名前
            String macroCSVFileName = req.getMacroCSVFileName();                    // マクロ警報のＣＳＶファイルの名前
            String macrojyokenCSVFileName = req.getMacrojyokenCSVFileName();        // マクロ警報条件のＣＳＶファイルの名前
            String relayCSVFileName = req.getRelayCSVFileName();                    // リレー制御のＣＳＶファイルの名前
            String serialCSVFileName = req.getSerialCSVFileName();                  // シリアル制御のＣＳＶファイルの名前
            String kansikaisoCSVFileName = req.getKansikaisoCSVFileName();          // 監視設備階層のＣＳＶファイルの名前
            String sensorCSVFileName = req.getSensorCSVFileName();                  // センサー情報のＣＳＶファイルの名前
            String kaniresyuyoCSVFileName = req.getKaniresyuyoCSVFileName();        // 簡易ＲＥ収容情報のＣＳＶファイルの名前
            String kbfloorCSVFileName = req.getKbfloorCSVFileName();                // ビル・フロア対応のＣＳＶファイルの名前
            String sotihCSVFileName = req.getSotihCSVFileName();                    // 装置情報のＣＳＶファイルの名前
            String sotiuCSVFileName = req.getSotiuCSVFileName();                    // 内訳本体情報テーブルのＣＳＶファイルの名前
            String sotikCSVFileName = req.getSotikCSVFileName();                    // 構成品情報テーブルのＣＳＶファイルの名前
            String sotiengineCSVFileName = req.getSotiengineCSVFileName();          // 装置・エンジン情報のＣＳＶファイルの名前
            String hojikanriCSVFileName = req.getHojikanriCSVFileName();            // 耐用保持時間管理のＣＳＶファイルの名前
            String ksksetteiCSVFileName = req.getKsksetteiCSVFileName();            // 計測対象収容情報のＣＳＶファイルの名前
            String battinfoCSVFileName = req.getBatinfoCSVFileName();               // 蓄電池情報のＣＳＶファイルの名前
            String kansikoseiCSVFileName = req.getKansikoseiCSVFileName();          // 監視設備構成情報のＣＳＶファイルの名前
            // CWK2-0026S後 削除開始
            // CWK2-0063MA 追加開始
            // String comnVerCSVFileName = req.getComnVerCSVFileName();                // 共通データバージョン情報テーブルのＣＳＶファイルの名前
            // CWK2-0063MA 追加終了
            // CWK2-0026S後 削除終了

            if (MHH.isDebug()) {
                MHH.debug("<<RE>> ＲＥのＣＳＶファイルの名前 <<RE>>" + reCSVFileName);
                MHH.debug("<<RE>> ＲＥ構成のＣＳＶファイルの名前 <<RE>>" + rekouseiCSVFileName);
                MHH.debug("<<RE>> Ｉ／Ｆ変換ユニットのＣＳＶファイルの名前 <<RE>>" + ifuniCSVFileName);
                MHH.debug("<<RE>> 監視設備のＣＳＶファイルの名前 <<RE>>" + kansiCSVFileName);
                MHH.debug("<<RE>> 地気のＣＳＶファイルの名前 <<RE>>" + tikiinfoCSVFileName);
                MHH.debug("<<RE>> 計測のＣＳＶファイルの名前 <<RE>>" + keisokuinfoCSVFileName);
                MHH.debug("<<RE>> マクロ警報のＣＳＶファイルの名前 <<RE>>" + macroCSVFileName);
                MHH.debug("<<RE>> マクロ警報条件のＣＳＶファイルの名前 <<RE>>" + macrojyokenCSVFileName);
                MHH.debug("<<RE>> リレー制御のＣＳＶファイルの名前 <<RE>>" + relayCSVFileName);
                MHH.debug("<<RE>> シリアル制御のＣＳＶファイルの名前 <<RE>>" + serialCSVFileName);
                MHH.debug("<<RE>> 監視設備階層のＣＳＶファイルの名前 <<RE>>" + kansikaisoCSVFileName);
                MHH.debug("<<RE>> センサー情報のＣＳＶファイルの名前 <<RE>>" + sensorCSVFileName);
                MHH.debug("<<RE>> 簡易ＲＥ収容情報のＣＳＶファイルの名前 <<RE>>" + kaniresyuyoCSVFileName);
                MHH.debug("<<RE>> ビル・フロア対応のＣＳＶファイルの名前 <<RE>>" + kbfloorCSVFileName);
                MHH.debug("<<RE>> 装置情報のＣＳＶファイルの名前 <<RE>>" + sotihCSVFileName);
                MHH.debug("<<RE>> 内訳本体情報テーブルのＣＳＶファイルの名前 <<RE>>" + sotiuCSVFileName);
                MHH.debug("<<RE>> 構成品情報テーブルのＣＳＶファイルの名前 <<RE>>" + sotikCSVFileName);
                MHH.debug("<<RE>> 装置・エンジン情報のＣＳＶファイルの名前 <<RE>>" + sotiengineCSVFileName);
                MHH.debug("<<RE>> 耐用保持時間管理のＣＳＶファイルの名前 <<RE>>" + hojikanriCSVFileName);
                MHH.debug("<<RE>> 計測対象収容情報のＣＳＶファイルの名前 <<RE>>" + ksksetteiCSVFileName);
                MHH.debug("<<RE>> 蓄電池情報のＣＳＶファイルの名前 <<RE>>" + battinfoCSVFileName);
                MHH.debug("<<RE>> 監視設備構成情報のＣＳＶファイルの名前 <<RE>>" + kansikoseiCSVFileName);
                // CWK2-0026S後 削除開始
                // CWK2-0063MA 追加開始
                // MHH.debug("<<RE>> 共通データバージョン情報のＣＳＶファイルの名前 <<RE>>" + comnVerCSVFileName);
                // CWK2-0063MA 追加終了
                // CWK2-0026S後 削除終了
            }

            // CWK2-0026S後 削除開始
            // CWK2-0063MA 追加開始
//            if (comnVerCSVFileName != null) {
//                ArrayList csv = getComnVer(conn, comnVerCSVFileName, dbo);
//                context.put(ComVersionCheckBO.PARAM_KEY, csv);
//            }
//
//            IBusinessComponent comVersionCheckBC = new ComVersionCheckBC(context);
//            comVersionCheckBC.action();
            // CWK2-0063MA 追加終了
            // CWK2-0026S後 削除終了

            if (reCSVFileName != null) {
                // ＲＥテーブルにＣＳＶからのデータを追加します
                insRe(conn, reCSVFileName, dbo);
            }
            if (rekouseiCSVFileName != null) {
                // ＲＥ構成テーブルにＣＳＶからのデータを追加します
                insRekousei(conn, rekouseiCSVFileName, dbo);
            }
            if (ifuniCSVFileName != null) {
                // Ｉ／Ｉ／Ｆ変換ユニットテーブルにＣＳＶからのデータを追加します
                insIfuni(conn, ifuniCSVFileName, dbo);
            }
            if (kansiCSVFileName != null) {
                // 監視設備テーブルにＣＳＶからのデータを追加します
                insKansi(conn, kansiCSVFileName, dbo);
            }
            if (tikiinfoCSVFileName != null) {
                // 地気テーブルにＣＳＶからのデータを追加します
                insTikiinfo(conn, tikiinfoCSVFileName, dbo);
            }
            if (keisokuinfoCSVFileName != null) {
                // 計測テーブルにＣＳＶからのデータを追加します
                insKeisokuinfo(conn, keisokuinfoCSVFileName, dbo);
            }
            if (macroCSVFileName != null) {
                // マクロ警報テーブルにＣＳＶからのデータを追加します
                insMacro(conn, macroCSVFileName, dbo);
            }
            if (macrojyokenCSVFileName != null) {
                // マクロ警報条件テーブルにＣＳＶからのデータを追加します
                insMacrojyoken(conn, macrojyokenCSVFileName, dbo);
            }
            if (relayCSVFileName != null) {
                // リレー制御テーブルにＣＳＶからのデータを追加します
                insRelay(conn, relayCSVFileName, dbo);
            }
            if (serialCSVFileName != null) {
                // シリアル制御テーブルにＣＳＶからのデータを追加します
                insSerial(conn, serialCSVFileName, dbo);
            }
            if (kansikaisoCSVFileName != null) {
                // 監視設備階層テーブルにＣＳＶからのデータを追加します
                insKansikaiso(conn, kansikaisoCSVFileName, dbo);
            }
            if (sensorCSVFileName != null) {
                // センサー情報テーブルにＣＳＶからのデータを追加します
                insSensor(conn, sensorCSVFileName, dbo);
            }
            if (kaniresyuyoCSVFileName != null) {
                // 簡易ＲＥ収容情報テーブルにＣＳＶからのデータを追加します
                insKaniresyuyo(conn, kaniresyuyoCSVFileName, dbo);
            }
            if (kbfloorCSVFileName != null) {
                // ビル・フロア対応テーブルにＣＳＶからのデータを追加します
                insKbfloor(conn, kbfloorCSVFileName, dbo);
            }
            if (sotihCSVFileName != null) {
                // 装置情報テーブルにＣＳＶからのデータを追加します
                insSotih(conn, sotihCSVFileName, dbo);
            }
            if (sotiuCSVFileName != null) {
                // 内訳本体情報テーブルにＣＳＶからのデータを追加します
                insSotiu(conn, sotiuCSVFileName, dbo);
            }
            if (sotikCSVFileName != null) {
                // 構成品情報テーブルにＣＳＶからのデータを追加します
                insSotik(conn, sotikCSVFileName, dbo);
            }
            if (sotiengineCSVFileName != null) {
                // 装置・エンジン情報テーブルにＣＳＶからのデータを追加します
                insSotiengine(conn, sotiengineCSVFileName, dbo);
            }
            if (hojikanriCSVFileName != null) {
                // 耐用保持時間管理テーブルにＣＳＶからのデータを追加します
                insHojikanri(conn, hojikanriCSVFileName, dbo);
            }
            if (ksksetteiCSVFileName != null) {
                // 計測対象収容情報テーブルにＣＳＶからのデータを追加します
                insKsksettei(conn, ksksetteiCSVFileName, dbo);
            }
            if (battinfoCSVFileName != null) {
                // 蓄電池情報テーブルにＣＳＶからのデータを追加します
                insBattinfo(conn, battinfoCSVFileName, dbo);
            }
            if (kansikoseiCSVFileName != null) {
                // 監視設備構成情報テーブルにＣＳＶからのデータを追加します
                insKansikosei(conn, kansikoseiCSVFileName, dbo);
            }

            // CWK2-0015SP 追加開始
            // データ作成対象設備のビルの存在チェックを行います
            IBusinessComponent billExistCheckBc = new EquipBillExistCheckBC(context);
            billExistCheckBc.action();
            // CWK2-0015SP 追加終了

            if (isVirtualRe(conn, dbo)) {
                // RE種別が仮想REの場合、装置情報テーブルにダミーデータを追加します
                insSotihDummy(conn, dbo);
            }

            // データ反映処理状態に「データ更新中(3)」を更新
            MonitorDataCreateCommon.statusUpdate(context, dbo, MonitorDataCreateCommon.STATUS_3);

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

          // CWK2-0015 SP 修正行
          // } catch (Exception e) {
          } catch (SQLException e) {
            req.setProcessResult(ProcessResultConstants.ERROR);
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] データ作成対象のREが仮想REか判定します。</p>
     * <p>[詳 細] 仮想RE(18)の場合、trueを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo データ作成要求管理テーブル格納クラス
     * @return RE種別の判定結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    private boolean isVirtualRe(DBConnection conn, DataSakuseiBO dbo) throws SQLException {
        boolean bool = false;

        TwReSelectReDAO twReCheckDao = new TwReSelectReDAO(getBusinessComponentContext(), dbo.getDataYoukyuId());
        List reList = (ArrayList)twReCheckDao.select(conn, dbo);

        if (!reList.isEmpty()) {
            int resbtCd = ((TwReBO)reList.get(0)).getResbtCd();
            if (MHH.isDebug()) {
                MHH.debug("ＲＥ種別 = [" + resbtCd + "]");
            }
            // RE種別が仮想REの場合、trueを返します。
            if (resbtCd == ReSbtCdConstants.TEMP_RE) {
                bool = true;
            }
        }
        return bool;
    }

    /**
     * <p>[概 要] ＲＥにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo データ作成要求管理テーブル格納クラス
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insRe(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwReInsertReDAO reInsDao = new TwReInsertReDAO(getBusinessComponentContext(), dbo.getDataYoukyuId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        TwDataSakuseiBO dataSakuseiBo = new TwDataSakuseiBO(dbo);
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            dataSakuseiBo.setCsvRowData(row);

            int count = reInsDao.insert(conn, dataSakuseiBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>OK : ＲＥ登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>ERR : ＲＥ登録(Interface)");
                }
            }
        }
    }

    /**
     * <p>[概 要] ＲＥ構成にＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo データ作成要求管理テーブル格納クラス
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insRekousei(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwRekouseiInsertReDAO rekouseiInsDao = new TwRekouseiInsertReDAO(
                                          getBusinessComponentContext(), dbo.getDataYoukyuId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        TwDataSakuseiBO dataSakuseiBo = new TwDataSakuseiBO(dbo);
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);

            dataSakuseiBo.setCsvRowData(row);

            int count = rekouseiInsDao.insert(conn, dataSakuseiBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>OK : ＲＥ構成登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>ERR : ＲＥ構成登録(Interface)");
                }
            }
        }
    }

    /**
     * <p>[概 要] Ｉ／Ｆ変換ユニットにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo データ作成要求管理テーブル格納クラス
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insIfuni(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwIfunitInsertReDAO ifuniInsDao = new TwIfunitInsertReDAO(getBusinessComponentContext(), dbo.getDataYoukyuId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        TwDataSakuseiBO dataSakuseiBo = new TwDataSakuseiBO(dbo);
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);

            dataSakuseiBo.setCsvRowData(row);

            int count = ifuniInsDao.insert(conn, dataSakuseiBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>OK : Ｉ／Ｆ変換ユニット登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>ERR : Ｉ／Ｆ変換ユニット登録(Interface)");
                }
            }
        }
    }

    /**
     * <p>[概 要] 監視設備にＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo データ作成要求管理テーブル格納クラス
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insKansi(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwKansiInsertReDAO kansiInsDao = new TwKansiInsertReDAO(getBusinessComponentContext(), dbo.getDataYoukyuId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        TwDataSakuseiBO dataSakuseiBo = new TwDataSakuseiBO(dbo);
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);

            dataSakuseiBo.setCsvRowData(row);

            int count = kansiInsDao.insert(conn, dataSakuseiBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>OK : 監視設備登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>ERR : 監視設備登録(Interface)");
                }
            }
        }
    }

    /**
     * <p>[概 要] 地気にＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo データ作成要求管理テーブル格納クラス
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTikiinfo(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwTikiinfoInsertReDAO tikiinfoInsDao = new TwTikiinfoInsertReDAO(
                                       getBusinessComponentContext(), dbo.getDataYoukyuId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        // 故障管理ID:0000326 追加行
        // INSERT済のC_REC_IDを格納するHashSet
        HashSet insertAfterHash = new HashSet();

        TwDataSakuseiBO dataSakuseiBo = new TwDataSakuseiBO(dbo);
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);

            // 故障管理ID:0000326 変更開始
            // dataSakuseiBo.setCsvRowData(row);
            // int count = tikiinfoInsDao.insert(conn, dataSakuseiBo);
            // if (count == 1) {
            //     if (MHH.isDebug()) {
            //         MHH.debug("<<<RE>>>OK : 地気登録(Interface)");
            //     }
            // } else {
            //     if (MHH.isDebug()) {
            //         MHH.debug("<<<RE>>>ERR : 地気登録(Interface)");
            //     }
            // }

            // TW_TIKIINFO_KSにC_REC_IDがすでにINSERTされているかチェックを行う。
            if (!insertAfterHash.contains(row[0])) {
                // TW_TIKIINFO_KSにINSERTされていない場合
                insertAfterHash.add(row[0]);

                dataSakuseiBo.setCsvRowData(row);
                int count = tikiinfoInsDao.insert(conn, dataSakuseiBo);
                if (count == 1) {
                    if (MHH.isDebug()) {
                        MHH.debug("<<<RE>>>OK : 地気登録(Interface)");
                    }
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("<<<RE>>>ERR : 地気登録(Interface)");
                    }
                }
            // TW_TIKIINFO_KSにINSERTされている場合
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>重複 : 地気登録(INSERT済) C_REC_ID=" + row[0]);
                }
            }
            // 故障管理ID:0000326 変更終了
        }
    }

    /**
     * <p>[概 要] 計測にＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo データ作成要求管理テーブル格納クラス
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insKeisokuinfo(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwKeisokuinfoInsertReDAO keisokuinfoInsDao =
                new TwKeisokuinfoInsertReDAO(getBusinessComponentContext(), dbo.getDataYoukyuId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        // 故障管理ID:0000326 追加行
        // INSERT済のC_REC_IDを格納するHashSet
        HashSet insertAfterHash = new HashSet();

        TwDataSakuseiBO dataSakuseiBo = new TwDataSakuseiBO(dbo);
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);

            // 故障管理ID:0000326 変更開始
            // dataSakuseiBo.setCsvRowData(row);
            // int count = keisokuinfoInsDao.insert(conn, dataSakuseiBo);
            // if (count == 1) {
            //     if (MHH.isDebug()) {
            //         MHH.debug("<<<RE>>>OK : 計測登録(Interface)");
            //     }
            // } else {
            //     if (MHH.isDebug()) {
            //         MHH.debug("<<<RE>>>ERR : 計測登録(Interface)");
            //     }
            // }

            // TW_KEISOKUINFOにC_REC_IDがすでにINSERTされているかチェックを行う。
            if (!insertAfterHash.contains(row[0])) {
                // TW_KEISOKUINFOにINSERTされていない場合
                insertAfterHash.add(row[0]);

                dataSakuseiBo.setCsvRowData(row);
                int count = keisokuinfoInsDao.insert(conn, dataSakuseiBo);
                if (count == 1) {
                    if (MHH.isDebug()) {
                        MHH.debug("<<<RE>>>OK : 計測登録(Interface)");
                    }
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("<<<RE>>>ERR : 計測登録(Interface)");
                    }
                }
            // TW_KEISOKUINFOにINSERTされている場合
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>重複 : 計測登録(INSERT済) C_REC_ID=" + row[0]);
                }
            }
            // 故障管理ID:0000326 変更終了
        }
    }

    /**
     * <p>[概 要] マクロ警報にＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo データ作成要求管理テーブル格納クラス
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insMacro(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwMacroInsertReDAO macroInsDao = new TwMacroInsertReDAO(getBusinessComponentContext(), dbo.getDataYoukyuId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        TwDataSakuseiBO dataSakuseiBo = new TwDataSakuseiBO(dbo);
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);

            dataSakuseiBo.setCsvRowData(row);

            int count = macroInsDao.insert(conn, dataSakuseiBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>OK : マクロ警報登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>ERR : マクロ警報登録(Interface)");
                }
            }
        }
    }

    /**
     * <p>[概 要] マクロ警報条件にＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo データ作成要求管理テーブル格納クラス
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insMacrojyoken(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // CWK2-0108 SI4 修正開始
//        TwMacrojyokenInsertReDAO macrojyokenInsDao =
//                new TwMacrojyokenInsertReDAO(getBusinessComponentContext(), dbo.getDataYoukyuId());
//        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
//
//        TwDataSakuseiBO dataSakuseiBo = new TwDataSakuseiBO(dbo);
//        for (int i = 0; i < csvList.size(); i++) {
//            String[] row = (String[])csvList.get(i);
//
//            dataSakuseiBo.setCsvRowData(row);
//
//            int count = macrojyokenInsDao.insert(conn, dataSakuseiBo);
//            if (count == 1) {
//                if (MHH.isDebug()) {
//                    MHH.debug("<<<RE>>>OK : マクロ警報条件登録(Interface)");
//                }
//            } else {
//                if (MHH.isDebug()) {
//                    MHH.debug("<<<RE>>>ERR : マクロ警報条件登録(Interface)");
//                }
//            }
//        }

        ArrayList csvList = readCsvDocument(csvFileName);

        BusinessComponentContext context = getBusinessComponentContext();

        TwDataSakuseiBO dataSakuseiBo = new TwDataSakuseiBO(dbo);
        TwMacrojyokenInsertReDAO macrojyokenInsDao =
            new TwMacrojyokenInsertReDAO(context, dbo.getDataYoukyuId());

        TwDataSakuseiBO chkBo = new TwDataSakuseiBO(dbo);
        TwMacrojyokenCheckSelectDAO chkDao = new TwMacrojyokenCheckSelectDAO(context, dbo.getDataYoukyuId());

        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);

            // 重複チェック
            chkBo.setCsvRowData(new String[]{row[0], row[18]});
            ArrayList chkList = (ArrayList) chkDao.select(conn, chkBo);
            if (chkList.size() == 0) {

                // 重複していない場合のみ追加
                dataSakuseiBo.setCsvRowData(row);
                int count = macrojyokenInsDao.insert(conn, dataSakuseiBo);
                if (count == 1) {
                    if (MHH.isDebug()) {
                        MHH.debug("<<<RE>>>OK : マクロ警報条件登録(Interface)");
                    }
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("<<<RE>>>ERR : マクロ警報条件登録(Interface)");
                    }
                }
            }
        }
        // CWK2-0108 SI4 修正終了
    }

    /**
     * <p>[概 要] リレー制御にＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo データ作成要求管理テーブル格納クラス
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insRelay(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwRelayCtrlInsertReDAO relayInsDao =
                new TwRelayCtrlInsertReDAO(getBusinessComponentContext(), dbo.getDataYoukyuId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        TwDataSakuseiBO dataSakuseiBo = new TwDataSakuseiBO(dbo);
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);

            dataSakuseiBo.setCsvRowData(row);

            int count = relayInsDao.insert(conn, dataSakuseiBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>OK : リレー制御登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>ERR : リレー制御登録(Interface)");
                }
            }
        }
    }

    /**
     * <p>[概 要] シリアル制御にＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo データ作成要求管理テーブル格納クラス
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insSerial(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwSerialCtrlInsertReDAO serialInsDao = new TwSerialCtrlInsertReDAO(
                                        getBusinessComponentContext(), dbo.getDataYoukyuId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        TwDataSakuseiBO dataSakuseiBo = new TwDataSakuseiBO(dbo);
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);

            dataSakuseiBo.setCsvRowData(row);

            int count = serialInsDao.insert(conn, dataSakuseiBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>OK : シリアル制御登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>ERR : シリアル制御登録(Interface)");
                }
            }
        }
    }

    /**
     * <p>[概 要] センサー情報にＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo データ作成要求管理テーブル格納クラス
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insSensor(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwSensorInsertReDAO sensorInsDao = new TwSensorInsertReDAO(
                                            getBusinessComponentContext(), dbo.getDataYoukyuId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        TwDataSakuseiBO dataSakuseiBo = new TwDataSakuseiBO(dbo);
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);

            dataSakuseiBo.setCsvRowData(row);

            int count = sensorInsDao.insert(conn, dataSakuseiBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>OK : センサー情報登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>ERR : センサー情報登録(Interface)");
                }
            }
        }
    }

    /**
     * <p>[概 要] 監視設備階層にＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo データ作成要求管理テーブル格納クラス
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insKansikaiso(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwKansikaisoInsertReDAO kansikaisoInsDao = new TwKansikaisoInsertReDAO(
                                            getBusinessComponentContext(), dbo.getDataYoukyuId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        TwDataSakuseiBO dataSakuseiBo = new TwDataSakuseiBO(dbo);
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            boolean isReapeat = false;
            for (int j = i + 1; j < csvList.size(); j++) {
                if (row[0].equals(((String[])csvList.get(j))[0])) {
                    isReapeat = true;
                    break;
                }
            }

            if (!isReapeat) {
                dataSakuseiBo.setCsvRowData(row);

                int count = kansikaisoInsDao.insert(conn, dataSakuseiBo);
                if (count == 1) {
                    if (MHH.isDebug()) {
                        MHH.debug("<<<RE>>>OK : 監視設備階層登録(Interface)");
                    }
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("<<<RE>>>ERR : 監視設備階層登録(Interface)");
                    }
                }
            }
        }
    }

    /**
     * <p>[概 要] 簡易ＲＥ収容情報にＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo データ作成要求管理テーブル格納クラス
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insKaniresyuyo(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwKaniresyuyoInsertReDAO kaniresyuyoInsDao =
                new TwKaniresyuyoInsertReDAO(getBusinessComponentContext(), dbo.getDataYoukyuId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        TwDataSakuseiBO dataSakuseiBo = new TwDataSakuseiBO(dbo);
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            boolean isReapeat = false;
            for (int j = i + 1; j < csvList.size(); j++) {
                if (row[0].equals(((String[])csvList.get(j))[0])) {
                    isReapeat = true;
                    break;
                }
            }

            if (!isReapeat) {
                dataSakuseiBo.setCsvRowData(row);

                int count = kaniresyuyoInsDao.insert(conn, dataSakuseiBo);
                if (count == 1) {
                    if (MHH.isDebug()) {
                        MHH.debug("<<<RE>>>OK : 簡易ＲＥ収容情報登録(Interface)");
                    }
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("<<<RE>>>ERR : 簡易ＲＥ収容情報登録(Interface)");
                    }
                }
            }
        }
    }

    /**
     * <p>[概 要] ビル・フロア対応にＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo データ作成要求管理テーブル格納クラス
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insKbfloor(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwKbfloorInsertReDAO kbfloorInsDao = new TwKbfloorInsertReDAO(
                                          getBusinessComponentContext(), dbo.getDataYoukyuId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        TwDataSakuseiBO dataSakuseiBo = new TwDataSakuseiBO(dbo);
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);

            dataSakuseiBo.setCsvRowData(row);

            int count = kbfloorInsDao.insert(conn, dataSakuseiBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>OK : ビル・フロア対応登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>ERR : ビル・フロア対応登録(Interface)");
                }
            }
        }
    }

    /**
     * <p>[概 要] 装置情報にＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo データ作成要求管理テーブル格納クラス
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insSotih(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwSotiHInsertReDAO sotihInsDao = new TwSotiHInsertReDAO(getBusinessComponentContext(), dbo.getDataYoukyuId());
        TwSotiHCheckSelectDAO checkDao = new TwSotiHCheckSelectDAO(
                                           getBusinessComponentContext(), dbo.getDataYoukyuId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        // チェック用
        TwDataSakuseiBO selectBo = new TwDataSakuseiBO(dbo);
        // 登録用
        TwDataSakuseiBO dataSakuseiBo = new TwDataSakuseiBO(dbo);
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);

            boolean isReapeat = false;
            for (int j = i + 1; j < csvList.size(); j++) {
                if (row[0].equals(((String[])csvList.get(j))[0])) {
                    isReapeat = true;
                    break;
                }
            }

            if (!isReapeat) {

                // チェックSELECT 取得結果が無ければINSERT
                selectBo.setCsvRowData(new String[]{row[0], row[9]});
                ArrayList re = (ArrayList)checkDao.select(conn, selectBo);
                int count = 0;
                if (re.size() == 0) {
                    dataSakuseiBo.setCsvRowData(row);
                    count = sotihInsDao.insert(conn, dataSakuseiBo);
                    // CWK2-0108 SI4 追加開始
                    if (count == 1) {
                        if (MHH.isDebug()) {
                            MHH.debug("<<<RE>>>OK : 装置情報登録(Interface)");
                        }
                    } else {
                        if (MHH.isDebug()) {
                            MHH.debug("<<<RE>>>ERR : 装置情報登録(Interface)");
                        }
                    }
                    // CWK2-0108 SI4 追加終了
                }
                // CWK2-0108 SI4 削除開始
//                if (count == 1) {
//                    if (MHH.isDebug()) {
//                        MHH.debug("<<<RE>>>OK : 装置情報登録(Interface)");
//                    }
//                } else {
//                    if (MHH.isDebug()) {
//                        MHH.debug("<<<RE>>>ERR : 装置情報登録(Interface)");
//                    }
//                }
                // CWK2-0108 SI4 削除終了
            }
        }
    }

    // CWK2-0108 SI4 修正開始
//    /**
//     * <p>[概 要] 装置情報にダミーデータを追加します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param conn データコネクション
//     * @param dbo 検索条件
//     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
//     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
//     * @throws SQLException データベースアクセスエラーの場合
//     */
//    private void insSotihDummy(DBConnection conn, DataSakuseiBO dbo)
//             throws BusinessComponentException, EscapeBusinessComponentException, SQLException {
    /**
     * <p>[概 要] 装置情報にダミーデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void insSotihDummy(DBConnection conn, DataSakuseiBO dbo)
             throws SQLException {
    // CWK2-0108 SI4 修正開始

        TwSotiHVirtualReInsertReDAO insertDao =
                new TwSotiHVirtualReInsertReDAO(getBusinessComponentContext(), dbo.getDataYoukyuId());
        int count = insertDao.insert(conn, dbo);

        if (MHH.isDebug()) {
            MHH.debug(dbo.toString());
            MHH.debug("<<<RE>>>OK : 装置情報ダミーデータ登録 " + count + "件(Interface)");
        }
    }

    /**
     * <p>[概 要] 内訳本体情報にＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo データ作成要求管理テーブル格納クラス
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insSotiu(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwSotiUBO sotiUBo = new TwSotiUBO(dbo);
        TwSotiUInsertReDAO sotiuInsDao = new TwSotiUInsertReDAO(getBusinessComponentContext(), dbo.getDataYoukyuId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        for (int i = 0; i < csvList.size(); i++) {
            String[] temp = (String[])csvList.get(i);

            sotiUBo.setRecId(nullFormat(temp[0]));          // レコードID
            sotiUBo.setHonkikiId(nullFormat(temp[1]));      // 本体機器ID
            sotiUBo.setKansiId(nullFormat((temp[2])));      // 監視設備ＩＤ
            sotiUBo.setDataSaId(Long.parseLong(nullFormat(temp[3])));       // データ作成要求ＩＤ
            sotiUBo.setKansiIraiId(Long.parseLong(nullFormat(temp[4])));    // 監視依頼ＩＤ
            sotiUBo.setDataSaFlg(Integer.parseInt(nullFormat(temp[5])));      // データ作成フラグ
            sotiUBo.setUserId(dbo.getDataYoukyuId());

            int count = sotiuInsDao.insert(conn, sotiUBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>OK : 内訳本体情報登録(Interface)");                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>ERR : 内訳本体情報登録(Interface)");
                }
            }
        }
    }

    /**
     * <p>[概 要] 構成品情報にＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo データ作成要求管理テーブル格納クラス
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insSotik(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwSotiKBO sotiKBo = new TwSotiKBO(dbo);
        TwSotiKInsertReDAO sotikInsDao = new TwSotiKInsertReDAO(getBusinessComponentContext(), dbo.getDataYoukyuId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        for (int i = 0; i < csvList.size(); i++) {
            String[] temp = (String[])csvList.get(i);

            sotiKBo.setRecId(nullFormat(temp[0]));          // レコードID
            sotiKBo.setHonkikiId(nullFormat(temp[1]));      // 本体機器ID
            sotiKBo.setKansiId(nullFormat((temp[2])));      // 監視設備ＩＤ
            sotiKBo.setDataSaId(Long.parseLong(nullFormat(temp[3])));       // データ作成要求ＩＤ
            sotiKBo.setKansiIraiId(Long.parseLong(nullFormat(temp[4])));    // 監視依頼ＩＤ
            sotiKBo.setDataSaFlg(Integer.parseInt(nullFormat(temp[5])));      // データ作成フラグ
            sotiKBo.setUserId(dbo.getDataYoukyuId());

            int count = sotikInsDao.insert(conn, sotiKBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>OK : 構成品情報登録(Interface)");                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>ERR : 構成品情報登録(Interface)");
                }
            }
        }
    }

    /**
     * <p>[概 要] 装置・エンジン情報にＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo データ作成要求管理テーブル格納クラス
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insSotiengine(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwSotiEngineInsertReDAO sotiengineInsDao = new TwSotiEngineInsertReDAO(
                                         getBusinessComponentContext(), dbo.getDataYoukyuId());
        TwSotiEngineCheckSelectDAO checkDao = new TwSotiEngineCheckSelectDAO(
                                         getBusinessComponentContext(), dbo.getDataYoukyuId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        // チェック用
        TwDataSakuseiBO selectBo = new TwDataSakuseiBO(dbo);
        // 登録用
        TwDataSakuseiBO dataSakuseiBo = new TwDataSakuseiBO(dbo);
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);

            // チェックSELECT 取得結果が無ければINSERT
            selectBo.setCsvRowData(new String[]{row[0], row[5]});
            ArrayList re = (ArrayList)checkDao.select(conn, selectBo);
            int count = 0;
            if (re.size() == 0) {
                dataSakuseiBo.setCsvRowData(row);
                count = sotiengineInsDao.insert(conn, dataSakuseiBo);
            }
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>OK : 装置・エンジン情報登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>ERR : 装置・エンジン情報登録(Interface)");
                }
            }
        }
    }

    /**
     * <p>[概 要] 耐用保持時間管理にＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo データ作成要求管理テーブル格納クラス
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insHojikanri(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwHojiKanriInsertReDAO hojikanriInsDao = new TwHojiKanriInsertReDAO(
                                           getBusinessComponentContext(), dbo.getDataYoukyuId());
        TwHojiKanriCheckSelectDAO checkDao = new TwHojiKanriCheckSelectDAO(
                                           getBusinessComponentContext(), dbo.getDataYoukyuId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        // チェック用
        TwDataSakuseiBO selectBo = new TwDataSakuseiBO(dbo);
        // 登録用
        TwDataSakuseiBO dataSakuseiBo = new TwDataSakuseiBO(dbo);
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);

            // チェックSELECT 取得結果が無ければINSERT
            selectBo.setCsvRowData(new String[]{row[0], row[6]});
            ArrayList re = (ArrayList)checkDao.select(conn, selectBo);
            int count = 0;
            if (re.size() == 0) {
                dataSakuseiBo.setCsvRowData(row);
                count = hojikanriInsDao.insert(conn, dataSakuseiBo);
            }
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>OK : 耐用保持時間管理登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>ERR : 耐用保持時間管理登録(Interface)");
                }
            }
        }
    }

    /**
     * <p>[概 要] 計測対象収容情報にＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo データ作成要求管理テーブル格納クラス
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insKsksettei(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwKskSetteiInsertReDAO kskgetteiInsDao = new TwKskSetteiInsertReDAO(
                                           getBusinessComponentContext(), dbo.getDataYoukyuId());
        TwKskSetteiCheckSelectDAO checkDao = new TwKskSetteiCheckSelectDAO(
                                           getBusinessComponentContext(), dbo.getDataYoukyuId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        // チェック用
        TwDataSakuseiBO selectBo = new TwDataSakuseiBO(dbo);
        // 登録用
        TwDataSakuseiBO dataSakuseiBo = new TwDataSakuseiBO(dbo);
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);

            // チェックSELECT 取得結果が無ければINSERT
            selectBo.setCsvRowData(new String[]{row[0], row[5]});
            ArrayList re = (ArrayList)checkDao.select(conn, selectBo);
            int count = 0;
            if (re.size() == 0) {
                dataSakuseiBo.setCsvRowData(row);
                count = kskgetteiInsDao.insert(conn, dataSakuseiBo);
            }
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>OK : 計測対象収容情報登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("<<<RE>>>ERR : 計測対象収容情報登録(Interface)");
                }
            }
        }
    }

    /**
     * <p>[概 要] 蓄電池情報にＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo ビジネスオブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insBattinfo(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwBattInfoInsertReDAO batinfoInsDao = new TwBattInfoInsertReDAO(
                                          getBusinessComponentContext(), dbo.getDataYoukyuId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        TwDataSakuseiBO dataSakuseiBo = new TwDataSakuseiBO(dbo);
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);

            boolean isReapeat = false;
            for (int j = i + 1; j < csvList.size(); j++) {
                if (row[0].equals(((String[])csvList.get(j))[0])) {
                    isReapeat = true;
                    break;
                }
            }
            if (!isReapeat) {
                dataSakuseiBo.setCsvRowData(row);

                int count = batinfoInsDao.insert(conn, dataSakuseiBo);
                if (count == 1) {
                    if (MHH.isDebug()) {
                        MHH.debug("<<<RE>>>OK : 蓄電池情報登録(Interface)");
                    }
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("<<<RE>>>ERR : 蓄電池情報登録(Interface)");
                    }
                }
            }
        }
    }

    /**
     * <p>[概 要] 監視設備構成情報にＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo データ作成要求管理テーブル格納クラス
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insKansikosei(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwKansikoseiInsertReDAO kansikoseiInsDao = new TwKansikoseiInsertReDAO(
                                         getBusinessComponentContext(), dbo.getDataYoukyuId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        TwDataSakuseiBO dataSakuseiBo = new TwDataSakuseiBO(dbo);
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);

            boolean isReapeat = false;
            for (int j = i + 1; j < csvList.size(); j++) {
                if (row[0].equals(((String[])csvList.get(j))[0])) {
                    isReapeat = true;
                    break;
                }
            }
            if (!isReapeat) {
                dataSakuseiBo.setCsvRowData(row);

                int count = kansikoseiInsDao.insert(conn, dataSakuseiBo);
                if (count == 1) {
                    if (MHH.isDebug()) {
                        MHH.debug("<<<RE>>>OK : 監視設備構成情報登録(Interface)");
                    }
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("<<<RE>>>ERR : 監視設備構成情報登録(Interface)");
                    }
                }
            }
        }
    }

//  CWK2-0026S後 削除開始
    // CWK2-0063MA 追加開始
//    /**
//     * <p>[概 要] ＣＳＶより ComVersionBO オブジェクトに格納します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param conn データコネクション
//     * @param csvFileName ＣＳＶファイルの名前
//     * @param dbo ビジネスオブジェクト
//     * @return ComVersionBO オブジェクトの集合
//     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
//     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
//     */
//    public ArrayList getComnVer(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
//            throws BusinessComponentException, EscapeBusinessComponentException {
//
//        ArrayList csvList = readCsvDocument(csvFileName);
//
//        ArrayList csvRows = new ArrayList();
//        for (int i = 0; i < csvList.size(); i++) {
//            String[] temp = (String[])csvList.get(i);
//
//            ComVersionBO csvRow = new ComVersionBO();
//            csvRow.setSetubiTblNm(temp[0]); // テーブル名
//            csvRow.setVersionNo(Integer.parseInt(temp[1])); // バージョン番号
//
//            csvRows.add(csvRow);
//        }
//        return csvRows;
//    }
    // CWK2-0063MA 追加終了
//  CWK2-0026S後 削除終了

    /**
     * <p>[概 要] ＣＳＶファイルを読みます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param csvFileName ＣＳＶファイルの名前
     * @return ＣＳＶファイルのデータ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    public ArrayList readCsvDocument(String csvFileName)
            throws BusinessComponentException, EscapeBusinessComponentException {

        ArrayList list = new ArrayList();

        CSVReader reader = null;
        try {

            reader = new CSVReader(csvFileName);
            String[] row;

            do {
                row = reader.readLine();
                if (row != null) {
                    list.add(row);
                }
            } while (row != null);

        } catch (FileNotFoundException ef) {
            if (MHH.isDebug()) {
                MHH.debug(ef.getMessage());
            }
            throw new EscapeBusinessComponentException();
        } catch (IOException e) {
            if (MHH.isDebug()) {
                MHH.debug(e.getMessage());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            try {
                reader.close();
            } catch (IOException e) {
                if (MHH.isDebug()) {
                    MHH.debug(e.getMessage());
                }
            }
        }

        return list;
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
     * <p>[概 要] nullを""に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value DB検索データ
     * @return 変換結果
     */
    private String nullFormat(String value) {
        if (value == null) {
            value = "";
        }

        return value;
    }
}

/*
 * $Log: MonitorDataImportReBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
