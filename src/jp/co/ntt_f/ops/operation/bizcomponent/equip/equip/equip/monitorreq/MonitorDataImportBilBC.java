package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
//CWK2-0015SP 追加行
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateBilMdbMessageBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateCommon;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.common.util.csv.CSVReader;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ビルの設備管理のデータをＷＫにロードするビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/17 CWK2-0015SP 対応。
 *            2006/10/06 CWK2-0063MA 対応。
 *            2006/12/15 CWK2-026S後 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2006/03/17 鈴木 加奈 CWK2-0015SP 機能改善
 * @author 2006/10/06 広瀬 直之 CWK2-0063MA
 * @author 2006/12/14 中村 哲也 CWK2-0026S後
 */
public final class MonitorDataImportBilBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataImportBilBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataImportBilBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル設備管理データＷＫロード機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorDataImportBilBC(BusinessComponentContext context) {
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

        MonitorDataCreateBilMdbMessageBO req = (MonitorDataCreateBilMdbMessageBO) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        DataSakuseiBO dbo = req.getDataSakuseiBO();

        DBConnection conn = null;
        try {
            conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            String kikiCSVFileName = req.getKikiCSVFileName();         // 機器設置ビル管理テーブルのＣＳＶファイルの名前
            String kanCSVFileName = req.getKanCSVFileName();           // 簡易ＲＥテーブルのＣＳＶファイルの名前
            String kaniresCSVFileName = req.getKaniresCSVFileName();   // 簡易ＲＥ収容情報テーブルのＣＳＶファイルの名前
            String shareCSVFileName = req.getShareCSVFileName();       // 停電／エンジン共有ビルテーブルのＣＳＶファイルの名前
            String kbfloorCSVFileName = req.getKbfloorCSVFileName();   // ビル・フロア対応テーブルのＣＳＶファイルの名前
            String sotihCSVFileName = req.getSotihCSVFileName();       // 装置情報テーブルのＣＳＶファイルの名前
            String sotiuCSVFileName = req.getSotiuCSVFileName();       // 内訳本体情報テーブルのＣＳＶファイルの名前
            String sotikCSVFileName = req.getSotikCSVFileName();       // 構成品情報テーブルのＣＳＶファイルの名前
            // CWK2-0026S後 削除開始
            //// CWK2-0063MA 追加開始
            // String comnVerCSVFileName = req.getComnVerCSVFileName();   // 共通データバージョン情報テーブルのＣＳＶファイルの名前
            //// CWK2-0063MA 追加終了
            // CWK2-0026S後 削除終了

            if (MHH.isDebug()) {
                MHH.debug("@@@@@ 機器設置ビル管理テーブルのＣＳＶファイルの名前: " + kikiCSVFileName + " @@@@@");
                MHH.debug("@@@@@ 簡易ＲＥテーブルのＣＳＶファイルの名前: " + kanCSVFileName + " @@@@@");
                MHH.debug("@@@@@ 簡易ＲＥ収容情報テーブルのＣＳＶファイルの名前: " + kaniresCSVFileName + " @@@@@");
                MHH.debug("@@@@@ 停電／エンジン共有ビルテーブルのＣＳＶファイルの名前: " + shareCSVFileName + " @@@@@");
                MHH.debug("@@@@@ ビル・フロア対応テーブルのＣＳＶファイルの名前: " + kbfloorCSVFileName + " @@@@@");
                MHH.debug("@@@@@ 装置情報テーブルのＣＳＶファイルの名前: " + sotihCSVFileName + " @@@@@");
                MHH.debug("@@@@@ 内訳本体情報テーブルのＣＳＶファイルの名前: " + sotiuCSVFileName + " @@@@@");
                MHH.debug("@@@@@ 構成品情報テーブルのＣＳＶファイルの名前: " + sotikCSVFileName + " @@@@@");
                // CWK2-0026S後 削除開始
                //// CWK2-0063MA 追加開始
                // MHH.debug("@@@@@ 共通データバージョン情報テーブルのＣＳＶファイルの名前: " + comnVerCSVFileName + " @@@@@");
                //// CWK2-0063MA 追加終了
                // CWK2-0026S後 削除終了

            }

            // CWK2-0026S後 削除開始
            //// CWK2-0063MA 追加開始
            //if (comnVerCSVFileName != null) {
            //    ArrayList csv = getComnVer(conn, comnVerCSVFileName, dbo);
            //    context.put(ComVersionCheckBO.PARAM_KEY, csv);
            //}
            //
            //IBusinessComponent comVersionCheckBC = new ComVersionCheckBC(context);
            //comVersionCheckBC.action();
            //// CWK2-0063MA 追加終了
            // CWK2-0026S後 削除終了

            if (kikiCSVFileName != null) {
                insTwKikiBill(conn, kikiCSVFileName, dbo); // 機器設置ビル管理テーブルにＣＳＶからのデータを追加します
            }

            if (kanCSVFileName != null) {
                insTwKanire(conn, kanCSVFileName, dbo); // 簡易ＲＥテーブルにＣＳＶからのデータを追加します
            }

            if (kaniresCSVFileName != null) {
                insTwKaniresyuyo(conn, kaniresCSVFileName, dbo); // 簡易ＲＥ収容情報テーブルにＣＳＶからのデータを追加します
            }

            if (shareCSVFileName != null) {
                insTwSharebill(conn, shareCSVFileName, dbo); // 停電／エンジン共有ビルテーブルにＣＳＶからのデータを追加します
            }

            if (kbfloorCSVFileName != null) {
                insTwKbfloor(conn, kbfloorCSVFileName, dbo); // ビル・フロア対応テーブルにＣＳＶからのデータを追加します
            }

            if (sotihCSVFileName != null) {
                insTwSotiH(conn, sotihCSVFileName, dbo); // 装置情報テーブルにＣＳＶからのデータを追加します
            }

            if (sotiuCSVFileName != null) {
                insTwSotiU(conn, sotiuCSVFileName, dbo); // 内訳本体情報テーブルにＣＳＶからのデータを追加します
            }

            if (sotikCSVFileName != null) {
                insTwSotiK(conn, sotikCSVFileName, dbo); // 構成品情報テーブルにＣＳＶからのデータを追加します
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
     * <p>[概 要] 機器設置ビル管理テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo ビジネスオブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwKikiBill(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwKikiBillBO kikiBo = new TwKikiBillBO(dbo);
        TwKikibillInsertDAO kikiInsDao = new TwKikibillInsertDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        for (int i = 0; i < csvList.size(); i++) {
            String[] temp = (String[])csvList.get(i);

            kikiBo.setRecId(nullFormat(temp[0]));                   // レコードID
            kikiBo.setTimestamp(nullFormat(temp[1]));               // タイムスタンプ
            kikiBo.setDeleteFlg(nullFormat(temp[2]));               // 削除済フラグ
            kikiBo.setSitenCd(nullFormat((temp[3])));               // ブロック支店コード
            kikiBo.setEigyoCd(nullFormat((temp[4])));               // 県域支店コード
            kikiBo.setScCd(nullFormat(temp[5]));                    // サービスセンタコード
            kikiBo.setBillgrpId(nullFormat(temp[6]));               // ビルグループID(レコードID)
            kikiBo.setSikitiCd(nullFormat(temp[7]));                // 敷地コード
            kikiBo.setTouCd(nullFormat(temp[8]));                   // 棟コード
            kikiBo.setBillNm(nullFormat(temp[9]));                  // ビル名称
            kikiBo.setBillKana(nullFormat(temp[10]));               // 読み仮名
            kikiBo.setSyozaiNm(nullFormat(temp[11]));               // 所在地
            kikiBo.setSyozaiKana(nullFormat(temp[12]));             // 所在地読み仮名
            kikiBo.setIdo(nullFormat(temp[13]));                    // 緯度
            kikiBo.setKeido(nullFormat(temp[14]));                  // 経度
            kikiBo.setRenrakuTel1(nullFormat(temp[15]));            // 連絡先(TEL)
            kikiBo.setRenrakuTel2(nullFormat(temp[16]));            // 他ビル収容連絡先(TEL)
            kikiBo.setMainTel(nullFormat(temp[17]));                // 代表電話番号
            kikiBo.setSetubiFlg(nullFormat(temp[18]));              // 設備保有フラグ
            kikiBo.setBlrankCd(nullFormat(temp[19]));               // ビルランクコード
            kikiBo.setBlkeitaiCd(nullFormat(temp[20]));             // ビル形態コード
            kikiBo.setHzBandCd(nullFormat(temp[21]));               // 周波数帯域コード
            kikiBo.setSisnkaiCd(nullFormat(temp[22]));              // 資産管理会社コード
            kikiBo.setSisnjghbCd(nullFormat(temp[23]));             // 資産管理事業本部コード
            kikiBo.setSisnjgbuCd(nullFormat(temp[24]));             // 資産管理事業部コード
            kikiBo.setSisnjgshCd(nullFormat(temp[25]));             // 資産管理事業所コード
            kikiBo.setHosykbnCd(nullFormat(temp[26]));              // 設備保守契約区分コード
            kikiBo.setHosysyosaiCd(nullFormat(temp[27]));           // 設備保守契約詳細コード
            kikiBo.setKyksotigrpCd(nullFormat(temp[28]));           // 契約装置品名グループコード
            kikiBo.setKyksotiCd(nullFormat(temp[29]));              // 契約装置品名コード
            kikiBo.setDenryokuId(nullFormat(temp[30]));             // 電力会社ID(レコードID)
            kikiBo.setRenPtnId1(nullFormat(temp[31]));              // 要請者パターンID
            kikiBo.setRenPtnId2(nullFormat(temp[32]));              // 駆付者パターンID
            kikiBo.setRenPtnId3(nullFormat(temp[33]));              // その他パターンID
            kikiBo.setYobi1(nullFormat(temp[34]));                  // 予備1
            kikiBo.setYobi2(nullFormat(temp[35]));                  // 予備2
            kikiBo.setInsertUid(nullFormat(temp[36]));              // 登録ユーザＩＤ
            kikiBo.setInsertDt(nullFormat(temp[37]));               // 登録日時
            kikiBo.setUpdateUid(nullFormat(temp[38]));              // 更新ユーザＩＤ
            kikiBo.setUpdateDt(nullFormat(temp[39]));               // 更新日時

            if (MHH.isDebug()) {
                MHH.debug("＆＆＆＆＆＆＆＆＆機器設置ビル管理 DATA SET END ＆＆＆＆＆＆＆＆＆");
            }

            int count = kikiInsDao.insert(conn, kikiBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("＠＠＠機器設置ビル管理登OK");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("＊＊＊機器設置ビル管理登録なし");
                }
            }
        }
    }

    /**
     * <p>[概 要] 簡易ＲＥテーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo ビジネスオブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwKanire(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwKanireBO kanireBo = new TwKanireBO(dbo);
        TwKanireInsertDAO kanireInsDao = new TwKanireInsertDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        for (int i = 0; i < csvList.size(); i++) {
            String[] temp = (String[])csvList.get(i);

            kanireBo.setRecId(nullFormat(temp[0]));                 // レコードID
            kanireBo.setTimestamp(nullFormat(temp[1]));             // タイムスタンプ
            kanireBo.setDeleteFlg(nullFormat(temp[2]));             // 削除済フラグ
            kanireBo.setEigyoCd(nullFormat((temp[3])));             // 県域支店コード
            kanireBo.setBillId(nullFormat((temp[4])));              // ビルID
            kanireBo.setFloorCd(nullFormat(temp[5]));               // フロアコード
            kanireBo.setKanreNm1(nullFormat(temp[6]));              // 簡易RE名称（共有）
            kanireBo.setKanreNm2(nullFormat(temp[7]));              // 簡易RE名称（個別）
            kanireBo.setGoki(nullFormat(temp[8]));                  // 号器
            kanireBo.setIpAddress(nullFormat(temp[9]));             // IPアドレス
            kanireBo.setSetubiId(nullFormat(temp[10]));             // 設備ID
            kanireBo.setKikiCd(nullFormat(temp[11]));               // 機器品名コード
            kanireBo.setTutiFlg(nullFormat(temp[12]));              // 通知対象フラグ
            kanireBo.setRegistFlg(nullFormat(temp[13]));            // 登録済フラグ
            kanireBo.setInsertUid(nullFormat(temp[14]));            // 登録ユーザＩＤ
            kanireBo.setInsertDt(nullFormat(temp[15]));             // 登録日時
            kanireBo.setUpdateUid(nullFormat(temp[16]));            // 更新ユーザＩＤ
            kanireBo.setUpdateDt(nullFormat(temp[17]));             // 更新日時

            if (MHH.isDebug()) {
                MHH.debug("＆＆＆＆＆＆＆＆＆簡易ＲＥ DATA SET END ＆＆＆＆＆＆＆＆＆");
            }

            int count = kanireInsDao.insert(conn, kanireBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("＠＠＠簡易ＲＥ登録OK");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("＊＊＊簡易ＲＥ登録なし");
                }
            }
        }
    }

    /**
     * <p>[概 要] 簡易ＲＥ収容情報テーブルにＣＳＶからのデータを追加します。</p>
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

        TwKaniresyuyoBO kaniresyuyoBo = new TwKaniresyuyoBO(dbo);
        TwKaniresyuyoInsertDAO kaniresyuyoInsDao =
            new TwKaniresyuyoInsertDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        for (int i = 0; i < csvList.size(); i++) {
            String[] temp = (String[])csvList.get(i);

            kaniresyuyoBo.setRecId(nullFormat(temp[0]));                    // レコードID
            kaniresyuyoBo.setTimestamp(nullFormat(temp[1]));                // タイムスタンプ
            kaniresyuyoBo.setDeleteFlg(nullFormat(temp[2]));                // 削除済フラグ
            kaniresyuyoBo.setEigyoCd(nullFormat((temp[3])));                // 県域支店コード
            kaniresyuyoBo.setBillId(nullFormat((temp[4])));                 // ビルID
            kaniresyuyoBo.setKanireId(nullFormat(temp[5]));                 // 簡易REID
            kaniresyuyoBo.setSnmpId(nullFormat(temp[6]));                   // SNMP設備ID
            kaniresyuyoBo.setReId(nullFormat(temp[7]));                     // REID

            if (MHH.isDebug()) {
                MHH.debug("＆＆＆＆＆＆＆＆＆簡易ＲＥ収容情報 DATA SET END ＆＆＆＆＆＆＆＆＆");
            }

            int count = kaniresyuyoInsDao.insert(conn, kaniresyuyoBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("＠＠＠簡易ＲＥ収容情報登録OK");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("＊＊＊簡易ＲＥ収容情報登録なし");
                }
            }
        }
    }

    /**
     * <p>[概 要] 停電／エンジン共有ビルテーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo ビジネスオブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwSharebill(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwSharebillBO sharebillBo = new TwSharebillBO(dbo);
        TwSharebillInsertDAO sharebillInsDao = new TwSharebillInsertDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        for (int i = 0; i < csvList.size(); i++) {
            String[] temp = (String[])csvList.get(i);

            sharebillBo.setRecId(nullFormat(temp[0]));                  // レコードID
            sharebillBo.setTimestamp(nullFormat(temp[1]));              // タイムスタンプ
            sharebillBo.setEigyoCd(nullFormat(temp[2]));                // 県域支店コード
            sharebillBo.setOyaBillId(nullFormat((temp[3])));            // 親ビルID
            sharebillBo.setKoBillId(nullFormat((temp[4])));             // 子ビルID
            sharebillBo.setMokutekiKbn(nullFormat(temp[5]));            // 目的区分

            if (MHH.isDebug()) {
                MHH.debug("＆＆＆＆＆＆＆＆＆停電／エンジン共有ビル DATA SET END ＆＆＆＆＆＆＆＆＆");
            }

            int count = sharebillInsDao.insert(conn, sharebillBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("＠＠＠停電／エンジン共有ビル登録OK");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("＊＊＊停電／エンジン共有ビル登録なし");
                }
            }
        }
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

        TwKbfloorBO kbfloorBo = new TwKbfloorBO(dbo);
        TwKbfloorInsertDAO kbfloorInsDao = new TwKbfloorInsertDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        for (int i = 0; i < csvList.size(); i++) {
            String[] temp = (String[])csvList.get(i);

            kbfloorBo.setRecId(nullFormat(temp[0]));                  // レコードID
            kbfloorBo.setTimestamp(nullFormat(temp[1]));              // タイムスタンプ
            kbfloorBo.setEigyoCd(nullFormat(temp[2]));                // 県域支店コード
            kbfloorBo.setBillId(nullFormat((temp[3])));               // ビルID(レコードID)
            kbfloorBo.setFloorCd(nullFormat((temp[4])));              // 設置フロアコード

            if (MHH.isDebug()) {
                MHH.debug("＆＆＆＆＆＆＆＆＆ビル・フロア対応 DATA SET END ＆＆＆＆＆＆＆＆＆");
            }

            int count = kbfloorInsDao.insert(conn, kbfloorBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("＠＠＠ビル・フロア対応登録OK");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("＊＊＊ビル・フロア対応登録なし");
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

        TwSotiHBO sotiHBo = new TwSotiHBO(dbo);
        TwSotiHInsertDAO sotiHInsDao = new TwSotiHInsertDAO(getBusinessComponentContext(), dbo.getUserId());
//      チェック用
        TwDataSakuseiBO reqCkBo = new TwDataSakuseiBO(dbo);
        TwSotiHCheckSelectDAO checkDao = new TwSotiHCheckSelectDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        for (int i = 0; i < csvList.size(); i++) {
            String[] temp = (String[])csvList.get(i);

            sotiHBo.setRecId(nullFormat(temp[0]));                  // レコードID
            sotiHBo.setSisnkaiCd(nullFormat(temp[1]));              // 資産管理会社コード
            sotiHBo.setSisnjghbCd(nullFormat(temp[2]));             // 資産管理事業本部コード
            sotiHBo.setSisnjgbuCd(nullFormat((temp[3])));           // 資産管理事業部コード
            sotiHBo.setSisnjgshCd(nullFormat((temp[4])));           // 資産管理事業所コード
            sotiHBo.setKansiId(nullFormat((temp[5])));              // 監視設備ＩＤ

            reqCkBo.setCsvRowData(new String[]{temp[0], temp[8]});

            // チェックSELECT 取得結果が無ければINSERT
            ArrayList re = (ArrayList)checkDao.select(conn, reqCkBo);

            if (MHH.isDebug()) {
                MHH.debug("＆＆＆＆＆＆＆＆＆装置情報 DATA SET END ＆＆＆＆＆＆＆＆＆");
            }

            int count = 0;
            if (re.size() == 0) {
                count = sotiHInsDao.insert(conn, sotiHBo);
            }
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("＠＠＠装置情報登録OK");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("＊＊＊装置情報登録なし");
                }
            }
        }
    }

    /**
     * <p>[概 要] 内訳本体情報テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo ビジネスオブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwSotiU(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwSotiUBO sotiUBo = new TwSotiUBO(dbo);
        TwSotiUInsertDAO sotiUInsDao = new TwSotiUInsertDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        for (int i = 0; i < csvList.size(); i++) {
            String[] temp = (String[])csvList.get(i);

            sotiUBo.setRecId(nullFormat(temp[0]));          // レコードID
            sotiUBo.setHonkikiId(nullFormat(temp[1]));      // 本体機器ID
            sotiUBo.setKansiId(nullFormat((temp[2])));      // 監視設備ＩＤ

            if (MHH.isDebug()) {
                MHH.debug("＆＆＆＆＆＆＆＆＆内訳本体情報 DATA SET END ＆＆＆＆＆＆＆＆＆");
            }

            int count = sotiUInsDao.insert(conn, sotiUBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("＠＠＠内訳本体情報登録OK");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("＊＊＊内訳本体情報登録なし");
                }
            }
        }
    }

    /**
     * <p>[概 要] 構成品情報テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param dbo ビジネスオブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwSotiK(DBConnection conn, String csvFileName, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        TwSotiKBO sotiKBo = new TwSotiKBO(dbo);
        TwSotiKInsertDAO sotiKInsDao = new TwSotiKInsertDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます

        for (int i = 0; i < csvList.size(); i++) {
            String[] temp = (String[])csvList.get(i);

            sotiKBo.setRecId(nullFormat(temp[0]));          // レコードID
            sotiKBo.setHonkikiId(nullFormat(temp[1]));      // 本体機器ID
            sotiKBo.setKansiId(nullFormat((temp[2])));      // 監視設備ＩＤ

            if (MHH.isDebug()) {
                MHH.debug("＆＆＆＆＆＆＆＆＆構成品情報 DATA SET END ＆＆＆＆＆＆＆＆＆");
            }

            int count = sotiKInsDao.insert(conn, sotiKBo);
            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("＠＠＠構成品情報登録OK");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("＊＊＊構成品情報登録なし");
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

    /**
     * <p>[概 要] nullを""に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value DB検索データ
     * @return 転換結果
     */
    private String nullFormat(String value) {
        if (value == null) {
            value = "";
        }

        return value;
    }
}

/*
 * $Log: MonitorDataImportBilBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
