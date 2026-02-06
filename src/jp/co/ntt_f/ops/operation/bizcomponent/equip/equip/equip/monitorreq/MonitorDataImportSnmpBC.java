package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
// 故障管理ID:0000326 追加行
import java.util.HashSet;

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
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateSnmpMdbMessageBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.common.util.csv.CSVReader;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] SNMPのデータをＷＫにロードするビジネスコンポーネントです。</p>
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
public final class MonitorDataImportSnmpBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataImportSnmpBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataImportSnmpBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SNMPデータＷＫロード機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorDataImportSnmpBC(BusinessComponentContext context) {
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

        MonitorDataCreateSnmpMdbMessageBO req = (MonitorDataCreateSnmpMdbMessageBO) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        DataSakuseiBO dbo = req.getDataSakuseiBO();

        DBConnection conn = null;
        try {
            conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            String kansiCSVFileName = req.getKansiCSVFileName();               // 監視設備テーブルのＣＳＶファイルの名前
            String snmpJotaiCSVFileName = req.getSnmpJotaiCSVFileName();       // ＳＮＭＰ状態テーブルのＣＳＶファイルの名前
            String snmpMngCSVFileName = req.getSnmpMngCSVFileName();           // ＳＮＭＰ－ＭＩＢ管理テーブルのＣＳＶファイルの名前
            String tikiinfoCSVFileName = req.getTikiinfoCSVFileName();         // 地気テーブルのＣＳＶファイルの名前
            String keisokuinfoCSVFileName = req.getKeisokuinfoCSVFileName();   // 計測テーブルのＣＳＶファイルの名前
            String macroCSVFileName = req.getMacroCSVFileName();               // マクロ警報テーブルのＣＳＶファイルの名前
            String macrojyokenCSVFileName = req.getMacrojyokenCSVFileName();   // マクロ警報条件テーブルのＣＳＶファイルの名前
            String kbfloorCSVFileName = req.getKbfloorCSVFileName();           // ビル・フロア対応テーブルのＣＳＶファイルの名前
            String battInfoCSVFileName = req.getBattInfoCSVFileName();         // 蓄電池情報テーブルのＣＳＶファイルの名前
            String sotiHCSVFileName = req.getSotiHCSVFileName();               // 装置情報テーブルのＣＳＶファイルの名前
            String sotiEngineCSVFileName = req.getSotiEngineCSVFileName();     // 装置・エンジン情報テーブルのＣＳＶファイルの名前
            String hojiKanriCSVFileName = req.getHojiKanriCSVFileName();       // 耐用保持時間管理テーブルのＣＳＶファイルの名前
            String kskSetteiCSVFileName = req.getKskSetteiCSVFileName();       // 計測対象収容管理テーブルのＣＳＶファイルの名前
            String kaniresyuyoCSVFileName = req.getKaniresyuyoCSVFileName();   // 簡易RE収容情報テーブルのＣＳＶファイルの名前
            String kansikoseiCSVFileName = req.getKansikoseiCSVFileName();     // 監視設備構成情報のＣＳＶファイルの名前
            // CWK2-0026S後 削除開始
            // CWK2-0063MA 追加開始
            // String comnVerCSVFileName = req.getComnVerCSVFileName();           // 共通データバージョン情報テーブルのＣＳＶファイルの名前
            // CWK2-0063MA 追加終了
            // CWK2-0026S後 削除終了

            if (MHH.isDebug()) {
                MHH.debug("@@@@@ 監視設備テーブルのＣＳＶファイルの名前: " + kansiCSVFileName + " @@@@@");
                MHH.debug("@@@@@ ＳＮＭＰ状態テーブルのＣＳＶファイルの名前: " + snmpJotaiCSVFileName + " @@@@@");
                MHH.debug("@@@@@ ＳＮＭＰ－ＭＩＢ管理テーブルのＣＳＶファイルの名前: " + snmpMngCSVFileName + " @@@@@");
                MHH.debug("@@@@@ 地気テーブルのＣＳＶファイルの名前: " + tikiinfoCSVFileName + " @@@@@");
                MHH.debug("@@@@@ 計測テーブルのＣＳＶファイルの名前: " + keisokuinfoCSVFileName + " @@@@@");
                MHH.debug("@@@@@ マクロ警報テーブルのＣＳＶファイルの名前: " + macroCSVFileName + " @@@@@");
                MHH.debug("@@@@@ マクロ警報条件テーブルのＣＳＶファイルの名前: " + macrojyokenCSVFileName + " @@@@@");
                MHH.debug("@@@@@ ビル・フロア対応テーブルのＣＳＶファイルの名前: " + kbfloorCSVFileName + " @@@@@");
                MHH.debug("@@@@@ 蓄電池情報テーブルのＣＳＶファイルの名前: " + battInfoCSVFileName + " @@@@@");
                MHH.debug("@@@@@ 装置情報テーブルのＣＳＶファイルの名前: " + sotiHCSVFileName + " @@@@@");
                MHH.debug("@@@@@ 装置・エンジン情報テーブルのＣＳＶファイルの名前: " + sotiEngineCSVFileName + " @@@@@");
                MHH.debug("@@@@@ 耐用保持時間管理テーブルのＣＳＶファイルの名前: " + hojiKanriCSVFileName + " @@@@@");
                MHH.debug("@@@@@ 計測対象収容管理テーブルのＣＳＶファイルの名前: " + kskSetteiCSVFileName + " @@@@@");
                MHH.debug("@@@@@ 簡易RE収容情報テーブルのＣＳＶファイルの名前: " + kaniresyuyoCSVFileName + " @@@@@");
                MHH.debug("@@@@@ 監視設備構成情報テーブルのＣＳＶファイルの名前: " + kansikoseiCSVFileName + " @@@@@");
                // CWK2-0026S後 削除開始
                // CWK2-0063MA 追加開始
                // MHH.debug("@@@@@ 共通データバージョン情報テーブルのＣＳＶファイルの名前: " + comnVerCSVFileName + " @@@@@");
                // CWK2-0063MA 追加終了
                // CWK2-0026S後 削除終了
            }

            // CWK2-0026S後 削除開始
            // CWK2-0063MA 追加開始
            // if (comnVerCSVFileName != null) {
            //     ArrayList csv = getComnVer(conn, comnVerCSVFileName, dbo);
            //     context.put(ComVersionCheckBO.PARAM_KEY, csv);
            // }
            // IBusinessComponent comVersionCheckBC = new ComVersionCheckBC(context);
            // comVersionCheckBC.action();
            // CWK2-0063MA 追加終了
            // CWK2-0026S後 削除終了

            if (kansiCSVFileName != null) {
                insTwKansi(conn, kansiCSVFileName, dbo);             // 監視設備テーブルにＣＳＶからのデータを追加します
            }
            if (snmpJotaiCSVFileName != null) {
                insTwSnmpJotai(conn, snmpJotaiCSVFileName, dbo);     // ＳＮＭＰ状態テーブルにＣＳＶからのデータを追加します
            }
            if (snmpMngCSVFileName != null) {
                insTwSnmpMng(conn, snmpMngCSVFileName, dbo);         // ＳＮＭＰ－ＭＩＢ管理テーブルにＣＳＶからのデータを追加します
            }
            if (tikiinfoCSVFileName != null) {
                insTwTikiinfo(conn, tikiinfoCSVFileName, dbo);       // 地気テーブルにＣＳＶからのデータを追加します
            }
            if (keisokuinfoCSVFileName != null) {
                insTwKeisokuinfo(conn, keisokuinfoCSVFileName, dbo); // 計測テーブルにＣＳＶからのデータを追加します
            }
            if (macroCSVFileName != null) {
                insTwMacro(conn, macroCSVFileName, dbo);             // マクロ警報テーブルにＣＳＶからのデータを追加します
            }
            if (macrojyokenCSVFileName != null) {
                insTwMacrojyoken(conn, macrojyokenCSVFileName, dbo); // マクロ警報条件テーブルにＣＳＶからのデータを追加します
            }
            if (kbfloorCSVFileName != null) {
                insTwKbfloor(conn, kbfloorCSVFileName, dbo);         // ビル・フロア対応テーブルにＣＳＶからのデータを追加します
            }
            if (battInfoCSVFileName != null) {
                insTwBattInfo(conn, battInfoCSVFileName, dbo);       // 蓄電池情報テーブルにＣＳＶからのデータを追加します
            }
            if (sotiHCSVFileName != null) {
                insTwSotiH(conn, sotiHCSVFileName, dbo);             // 装置情報テーブルにＣＳＶからのデータを追加します
            }
            if (sotiEngineCSVFileName != null) {
                insTwSotiEngine(conn, sotiEngineCSVFileName, dbo);   // 装置・エンジン情報テーブルにＣＳＶからのデータを追加します
            }
            if (hojiKanriCSVFileName != null) {
                insTwHojiKanri(conn, hojiKanriCSVFileName, dbo);     // 耐用保持時間管理テーブルにＣＳＶからのデータを追加します
            }
            if (kskSetteiCSVFileName != null) {
                insTwKskSettei(conn, kskSetteiCSVFileName, dbo);     // 計測対象収容管理テーブルにＣＳＶからのデータを追加します
            }
            if (kaniresyuyoCSVFileName != null) {
                insTwKaniresyuyo(conn, kaniresyuyoCSVFileName, dbo); // 簡易RE収容情報テーブルにＣＳＶからのデータを追加します
            }
            if (kansikoseiCSVFileName != null) {
                insTwKansikosei(conn, kansikoseiCSVFileName, dbo);   // 監視設備構成情報テーブルにＣＳＶからのデータを追加します
            }

            // CWK2-0015SP 追加開始
            // データ作成対象設備のビルの存在チェックを行います
            IBusinessComponent billExistCheckBc = new EquipBillExistCheckBC(context);
            billExistCheckBc.action();
            // CWK2-0015SP 追加終了

            // データ反映処理状態に「データ更新中(3)」を更新
            MonitorDataCreateCommon.statusUpdate(context, dbo, MonitorDataCreateCommon.STATUS_3);

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (SQLException e) {
            req.setProcessResult(ProcessResultConstants.ERROR);
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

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
     * <p>[概 要] 監視設備テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo ビジネスオブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwKansi(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwDataSakuseiBO dataBo = new TwDataSakuseiBO(dbo);
        TwKansiInsertSnmpDAO kansiDAO = new TwKansiInsertSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        for (int i = 0; i < csvList.size(); i++) {
            String[] temp = (String[])csvList.get(i);
            dataBo.setCsvRowData(temp);
            int count = kansiDAO.insert(conn, dataBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("＠＠＠OK : 監視設備登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("＊＊＊ERR : 監視設備登録(Interface)");
                }
            }
        }
    }

    /**
     * <p>[概 要] ＳＮＭＰ状態テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo ビジネスオブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwSnmpJotai(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwDataSakuseiBO dataBo = new TwDataSakuseiBO(dbo);
        TwSnmpJotaiInsertSnmpDAO snmpJotaiDAO =
            new TwSnmpJotaiInsertSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        for (int i = 0; i < csvList.size(); i++) {
            String[] temp = (String[])csvList.get(i);
            dataBo.setCsvRowData(temp);
            int count = snmpJotaiDAO.insert(conn, dataBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("＠＠＠OK : ＳＮＭＰ状態登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("＊＊＊ERR : ＳＮＭＰ状態登録(Interface)");
                }
            }
        }
    }

    /**
     * <p>[概 要] ＳＮＭＰ－ＭＩＢ管理テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo ビジネスオブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwSnmpMng(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwDataSakuseiBO dataBo = new TwDataSakuseiBO(dbo);
        TwSnmpMngInsertSnmpDAO snmpMngDAO = new TwSnmpMngInsertSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        for (int i = 0; i < csvList.size(); i++) {
            String[] temp = (String[])csvList.get(i);
            dataBo.setCsvRowData(temp);
            int count = snmpMngDAO.insert(conn, dataBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("＠＠＠OK : ＳＮＭＰ－ＭＩＢ管理登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("＊＊＊ERR : ＳＮＭＰ－ＭＩＢ管理登録(Interface)");
                }
            }
        }
    }

    /**
     * <p>[概 要] 地気テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo ビジネスオブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwTikiinfo(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwDataSakuseiBO dataBo = new TwDataSakuseiBO(dbo);
        TwTikiinfoInsertSnmpDAO tikiinfoDAO =
            new TwTikiinfoInsertSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        // 故障管理ID:0000326 追加行
        // INSERT済のC_REC_IDを格納するHashSet
        HashSet insertAfterHash = new HashSet();

        for (int i = 0; i < csvList.size(); i++) {
            String[] temp = (String[])csvList.get(i);

            // 故障管理ID:0000326 変更開始
            // dataBo.setCsvRowData(temp);
            // int count = tikiinfoDAO.insert(conn, dataBo);
            // if (count == 1) {
            //     if (MHH.isDebug()) {
            //         MHH.debug("＠＠＠OK : 地気登録(Interface)");
            //     }
            // } else {
            //     if (MHH.isDebug()) {
            //         MHH.debug("＊＊＊ERR : 地気登録(Interface)");
            //     }
            // }

            // TW_TIKIINFO_KSにC_REC_IDがすでにINSERTされているかチェックを行う。
            if (!insertAfterHash.contains(temp[0])) {
                // TW_TIKIINFO_KSにINSERTされていない場合
                insertAfterHash.add(temp[0]);

                dataBo.setCsvRowData(temp);
                int count = tikiinfoDAO.insert(conn, dataBo);
                if (count == 1) {
                    if (MHH.isDebug()) {
                        MHH.debug("＠＠＠OK : 地気登録(Interface)");
                    }
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("＊＊＊ERR : 地気登録(Interface)");
                    }
                }
            // TW_TIKIINFO_KSにINSERTされている場合
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("＠＠＠重複 : 地気登録(INSERT済) C_REC_ID=" + temp[0]);
                }
            }
            // 故障管理ID:0000326 変更終了

        }
    }

    /**
     * <p>[概 要] 計測テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo ビジネスオブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwKeisokuinfo(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwDataSakuseiBO dataBo = new TwDataSakuseiBO(dbo);
        TwKeisokuinfoInsertSnmpDAO keisokuinfoDAO =
                new TwKeisokuinfoInsertSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        // 故障管理ID:0000326 追加行
        // INSERT済のC_REC_IDを格納するHashSet
        HashSet insertAfterHash = new HashSet();

        for (int i = 0; i < csvList.size(); i++) {
            String[] temp = (String[])csvList.get(i);

            // 故障管理ID:0000326 変更開始
            // dataBo.setCsvRowData(temp);
            // int count = keisokuinfoDAO.insert(conn, dataBo);
            // if (count == 1) {
            //     if (MHH.isDebug()) {
            //         MHH.debug("＠＠＠OK : 計測登録(Interface)");
            //     }
            // } else {
            //     if (MHH.isDebug()) {
            //         MHH.debug("＊＊＊ERR : 計測登録(Interface)");
            //     }
            // }

            // TW_KEISOKUINFOにC_REC_IDがすでにINSERTされているかチェックを行う。
            if (!insertAfterHash.contains(temp[0])) {
                // TW_KEISOKUINFOにINSERTされていない場合
                insertAfterHash.add(temp[0]);

                dataBo.setCsvRowData(temp);
                int count = keisokuinfoDAO.insert(conn, dataBo);
                if (count == 1) {
                    if (MHH.isDebug()) {
                        MHH.debug("＠＠＠OK : 計測登録(Interface)");
                    }
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("＊＊＊ERR : 計測登録(Interface)");
                    }
                }
            // TW_KEISOKUINFOにINSERTされている場合
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("＠＠＠重複 : 計測登録(INSERT済) C_REC_ID=" + temp[0]);
                }
            }
            // 故障管理ID:0000326 変更終了
        }
    }

    /**
     * <p>[概 要] マクロ警報テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo ビジネスオブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwMacro(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwDataSakuseiBO dataBo = new TwDataSakuseiBO(dbo);
        TwMacroInsertSnmpDAO twMacroDAO = new TwMacroInsertSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        for (int i = 0; i < csvList.size(); i++) {
            String[] temp = (String[])csvList.get(i);
            dataBo.setCsvRowData(temp);
            int count = twMacroDAO.insert(conn, dataBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("＠＠＠OK : マクロ警報登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("＊＊＊ERR : マクロ警報登録(Interface)");
                }
            }
        }
    }

    /**
     * <p>[概 要] マクロ警報条件テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo ビジネスオブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwMacrojyoken(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // CWK2-0108 SI4 修正開始
//        TwDataSakuseiBO dataBo = new TwDataSakuseiBO(dbo);
//        TwMacrojyokenInsertSnmpDAO macrojyokenDAO =
//                new TwMacrojyokenInsertSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
//        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
//        for (int i = 0; i < csvList.size(); i++) {
//            String[] temp = (String[])csvList.get(i);
//            dataBo.setCsvRowData(temp);
//            int count = macrojyokenDAO.insert(conn, dataBo);
//            if (count == 1) {
//                if (MHH.isDebug()) {
//                    MHH.debug("＠＠＠OK : マクロ警報条件登録(Interface)");
//                }
//            } else {
//                if (MHH.isDebug()) {
//                    MHH.debug("＊＊＊ERR : マクロ警報条件登録(Interface)");
//                }
//            }
//        }

        ArrayList csvList = readCsvDocument(csvFileName);

        BusinessComponentContext context = getBusinessComponentContext();

        TwDataSakuseiBO dataBo = new TwDataSakuseiBO(dbo);
        TwMacrojyokenInsertSnmpDAO macrojyokenInsDao =
            new TwMacrojyokenInsertSnmpDAO(context, dbo.getUserId());

        TwDataSakuseiBO chkBo = new TwDataSakuseiBO(dbo);
        TwMacrojyokenCheckSelectDAO chkDao = new TwMacrojyokenCheckSelectDAO(context, dbo.getUserId());

        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);

            // 重複チェック
            chkBo.setCsvRowData(new String[]{row[0], row[18]});
            ArrayList chkList = (ArrayList) chkDao.select(conn, chkBo);
            if (chkList.size() == 0) {

                // 重複していない場合のみ追加
                dataBo.setCsvRowData(row);
                int count = macrojyokenInsDao.insert(conn, dataBo);
                if (count == 1) {
                    if (MHH.isDebug()) {
                        MHH.debug("＠＠＠OK : マクロ警報条件登録(Interface)");
                    }
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("＊＊＊ERR : マクロ警報条件登録(Interface)");
                    }
                }
            }
        }
        // CWK2-0108 SI4 修正終了
    }

    /**
     * <p>[概 要] ビル・フロア対応テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo ビジネスオブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwKbfloor(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwDataSakuseiBO dataBo = new TwDataSakuseiBO(dbo);
        TwKbfloorInsertSnmpDAO kbfloorInsDao =
                new TwKbfloorInsertSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        for (int i = 0; i < csvList.size(); i++) {
            String[] temp = (String[])csvList.get(i);
            boolean isReapeat = false;
            for (int j = i + 1; j < csvList.size(); j++) {
                if (temp[0].equals(((String[])csvList.get(j))[0])) {
                    isReapeat = true;
                    break;
                }
            }

            if (!isReapeat) {
                dataBo.setCsvRowData(temp);
                int count = kbfloorInsDao.insert(conn, dataBo);
                if (count == 1) {
                    if (MHH.isDebug()) {
                        MHH.debug("＠＠＠OK : ビル・フロア対応登録(Interface)");
                    }
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("＊＊＊ERR : ビル・フロア対応登録(Interface)");
                    }
                }
            }
        }
    }

    /**
     * <p>[概 要] 蓄電池情報テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo ビジネスオブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwBattInfo(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwDataSakuseiBO dataBo = new TwDataSakuseiBO(dbo);
        TwBattInfoInsertSnmpDAO twBattInfoDAO =
                new TwBattInfoInsertSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        for (int i = 0; i < csvList.size(); i++) {
            String[] temp = (String[])csvList.get(i);
            boolean isReapeat = false;
            for (int j = i + 1; j < csvList.size(); j++) {
                if (temp[0].equals(((String[])csvList.get(j))[0])) {
                    isReapeat = true;
                    break;
                }
            }

            if (!isReapeat) {
                dataBo.setCsvRowData(temp);
                int count = twBattInfoDAO.insert(conn, dataBo);
                if (count == 1) {
                    if (MHH.isDebug()) {
                        MHH.debug("＠＠＠OK : 蓄電池情報登録(Interface)");
                    }
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("＊＊＊ERR : 蓄電池情報登録(Interface)");
                    }
                }
            }
        }
    }

    /**
     * <p>[概 要] 装置情報テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo ビジネスオブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwSotiH(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwDataSakuseiBO dataBo = new TwDataSakuseiBO(dbo);
        TwSotiHInsertSnmpDAO sotiHDAO = new TwSotiHInsertSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
//      チェック用
        TwDataSakuseiBO dataCkBo = new TwDataSakuseiBO(dbo);
        TwSotiHCheckSelectDAO checkDao = new TwSotiHCheckSelectDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        for (int i = 0; i < csvList.size(); i++) {
            String[] temp = (String[])csvList.get(i);
            boolean isReapeat = false;
            for (int j = i + 1; j < csvList.size(); j++) {
                if (temp[0].equals(((String[])csvList.get(j))[0])) {
                    isReapeat = true;
                    break;
                }
            }

            if (!isReapeat) {
                dataBo.setCsvRowData(temp);
                dataCkBo.setCsvRowData(new String[]{temp[0], temp[10]});
                // チェックSELECT 取得結果が無ければINSERT
                ArrayList re = (ArrayList)checkDao.select(conn, dataCkBo);
                int count = 0;
                if (re.size() == 0) {
                    count = sotiHDAO.insert(conn, dataBo);
                }
                if (count == 1) {
                    if (MHH.isDebug()) {
                        MHH.debug("＠＠＠OK : 装置情報登録(Interface)");
                    }
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("＊＊＊ERR : 装置情報登録(Interface)");
                    }
                }
            }
        }
    }

    /**
     * <p>[概 要] 装置・エンジン情報テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo ビジネスオブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwSotiEngine(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwDataSakuseiBO dataBo = new TwDataSakuseiBO(dbo);
        TwSotiEngineInsertSnmpDAO sotiEngineDAO =
                new TwSotiEngineInsertSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        // チェック用
        TwDataSakuseiBO dataCkBo = new TwDataSakuseiBO(dbo);
        TwSotiEngineCheckSelectDAO checkDao =
            new TwSotiEngineCheckSelectDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        for (int i = 0; i < csvList.size(); i++) {
            String[] temp = (String[])csvList.get(i);
            dataBo.setCsvRowData(temp);
            dataCkBo.setCsvRowData(new String[]{temp[0], temp[5]});
            // チェックSELECT 取得結果が無ければINSERT
            ArrayList re = (ArrayList)checkDao.select(conn, dataCkBo);
            int count = 0;
            if (re.size() == 0) {
                count = sotiEngineDAO.insert(conn, dataBo);
            }
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("＠＠＠OK : 装置・エンジン情報登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("＊＊＊ERR : 装置・エンジン情報登録(Interface)");
                }
            }
        }
    }

    /**
     * <p>[概 要] 耐用保持時間管理テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo ビジネスオブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwHojiKanri(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwDataSakuseiBO dataBo = new TwDataSakuseiBO(dbo);
        TwHojiKanriInsertSnmpDAO hojiKanriDAO =
                new TwHojiKanriInsertSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        // チェック用
        TwDataSakuseiBO dataCkBo = new TwDataSakuseiBO(dbo);
        TwHojiKanriCheckSelectDAO checkDao =
            new TwHojiKanriCheckSelectDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        for (int i = 0; i < csvList.size(); i++) {
            String[] temp = (String[])csvList.get(i);
            dataBo.setCsvRowData(temp);
            dataCkBo.setCsvRowData(new String[]{temp[0], temp[6]});
            // チェックSELECT 取得結果が無ければINSERT
            ArrayList re = (ArrayList)checkDao.select(conn, dataCkBo);
            int count = 0;
            if (re.size() == 0) {
                if (MHH.isDebug()) {
                    MHH.debug("◆重複無し（Insert実行）");
                }
                count = hojiKanriDAO.insert(conn, dataBo);
            }
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("＠＠＠OK : 耐用保持時間管理登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("＊＊＊ERR : 耐用保持時間管理登録(Interface)");
                }
            }
        }
    }

    /**
     * <p>[概 要] 計測対象収容管理テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo ビジネスオブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwKskSettei(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwDataSakuseiBO dataBo = new TwDataSakuseiBO(dbo);
        TwKskSetteiInsertSnmpDAO kskSetteiDAO =
            new TwKskSetteiInsertSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        // チェック用
        TwDataSakuseiBO dataCkBo = new TwDataSakuseiBO(dbo);
        TwKskSetteiCheckSelectDAO checkDao =
            new TwKskSetteiCheckSelectDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        for (int i = 0; i < csvList.size(); i++) {
            String[] temp = (String[])csvList.get(i);
            dataBo.setCsvRowData(temp);
            dataCkBo.setCsvRowData(new String[]{temp[0], temp[6]});
            // チェックSELECT 取得結果が無ければINSERT
            ArrayList re = (ArrayList)checkDao.select(conn, dataCkBo);
            int count = 0;
            if (re.size() == 0) {
                count = kskSetteiDAO.insert(conn, dataBo);
            }
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("＠＠＠OK : 計測対象収容管理登録(Interface)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("＊＊＊ERR : 計測対象収容管理登録(Interface)");
                }
            }
        }
    }

    /**
     * <p>[概 要] 簡易RE収容情報テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo ビジネスオブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwKaniresyuyo(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwDataSakuseiBO dataBo = new TwDataSakuseiBO(dbo);
        TwKaniresyuyoInsertSnmpDAO kaniresyuyoDAO =
                new TwKaniresyuyoInsertSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        for (int i = 0; i < csvList.size(); i++) {
            String[] temp = (String[])csvList.get(i);
            boolean isReapeat = false;
            for (int j = i + 1; j < csvList.size(); j++) {
                if (temp[0].equals(((String[])csvList.get(j))[0])) {
                    isReapeat = true;
                    break;
                }
            }

            if (!isReapeat) {
                dataBo.setCsvRowData(temp);
                int count = kaniresyuyoDAO.insert(conn, dataBo);
                if (count == 1) {
                    if (MHH.isDebug()) {
                        MHH.debug("＠＠＠OK : 簡易RE収容情報登録(Interface)");
                    }
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("＊＊＊ERR : 簡易RE収容情報登録(Interface)");
                    }
                }
            }
        }
    }

    /**
     * <p>[概 要] 監視設備構成情報テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo ビジネスオブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwKansikosei(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwDataSakuseiBO dataBo = new TwDataSakuseiBO(dbo);
        TwKansikoseiInsertSnmpDAO kansikoseiDAO =
            new TwKansikoseiInsertSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        for (int i = 0; i < csvList.size(); i++) {
            String[] temp = (String[])csvList.get(i);
            boolean isReapeat = false;
            for (int j = i + 1; j < csvList.size(); j++) {
                if (temp[0].equals(((String[])csvList.get(j))[0])) {
                    isReapeat = true;
                    break;
                }
            }

            if (!isReapeat) {
                dataBo.setCsvRowData(temp);
                int count = kansikoseiDAO.insert(conn, dataBo);
                if (count == 1) {
                    if (MHH.isDebug()) {
                        MHH.debug("＠＠＠OK : 監視設備構成情報登録(Interface)");
                    }
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("＊＊＊ERR : 監視設備構成情報登録(Interface)");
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
 * $Log: MonitorDataImportSnmpBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
