package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.csv.CSVReader;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect.GetDataReflectMdbMessageBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定期取得データ反映処理インポートビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上野 克彦
 */
public final class GetDataImportBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GetDataImportBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(GetDataImportBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "非同期処理データロード機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public GetDataImportBC(BusinessComponentContext context) {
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

        GetDataReflectMdbMessageBO req = (GetDataReflectMdbMessageBO)
                context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        DBConnection conn = null;
        DistrbGroupJudgeBO distrbBo = null;
        try {
            conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            distrbBo = (DistrbGroupJudgeBO) context.get(DistrbGroupJudgeBO.PARAM_KEY);

            if (distrbBo.isUntenTmBattNm()) {

                importTwTikiinfo(conn, req);        // 地気テーブル

                importTwKansi(conn, req);           // 監視設備テーブル

                importTwSotiEnginei(conn, req);     // 装置エンジンテーブル

                importTwKansiKosei(conn, req);      // 装置設備構成テーブル

                importTwSotiH(conn, req);           // 装置情報テーブル

                importTwHojiKanri(conn, req);       // 耐用保持時間管理テーブル

                importTwKskSettei(conn, req);       // 計測対象収容情報テーブル

                importTwBattInfo(conn, req);        // 蓄電池情報テーブル
            }

            if (distrbBo.isKikibillTokuteiFlgSagyo()) {

                ESagyoDeleteFixedDAO deleteDao = new ESagyoDeleteFixedDAO(req.getUserId());
                deleteDao.delete(conn, req);

                importTwTokuteisagyo(conn, req);    // 特定作業テーブル

                importTwSguyotei(conn, req);        // 作業予定テーブル
            }

            if (distrbBo.isSotiKyokyu()) {

                importTwSotiKyokyu(conn, req);      // 装置・供給先対応テーブル
            }

            if (distrbBo.isKikibillGyksotiFlg()) {

                importTwGyksoti(conn, req);         // 業拡本体装置情報テーブル
            }

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] CSVファイルを読みます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param csvFileName CSVファイル名
     * @return CSVファイルのデータ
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
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            try {
                reader.close();
            } catch (IOException e) {
                throw new EscapeBusinessComponentException();
            }
        }

        return list;
    }

    /**
     * <p>[概 要] CSVからのデータをロードします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dao データアクセスオブジェクト
     * @param csvName CSVファイル名
     * @param mdbBo 非同期処理データ変更要求電文オブジェクト
     * @param text 処理テーブル名
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void importTwTable(DBConnection conn, IInsertDataAccessObject dao, String csvName,
                    GetDataReflectMdbMessageBO mdbBo, String text) throws BusinessComponentException,
                    EscapeBusinessComponentException, SQLException {

        if (csvName != null) {
            ArrayList csvList = readCsvDocument(csvName);

            long allCnt = 0L;
            for (int i = 0; i < csvList.size(); i++) {
                String[] temp = (String[]) csvList.get(i);
                mdbBo.setCsvRowData(temp);
                int count = dao.insert(conn, mdbBo);
                allCnt = allCnt + count;
            }
            if (MHH.isDebug()) {
                MHH.debug("◇" + text + "◇登録件数 = " + allCnt);
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("◇" + text + "◇CSVファイルなし");
            }
        }
    }

    /**
     * <p>[概 要] 特定作業テーブルCSVからのデータをロードします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param mdbBo 非同期処理データ変更要求電文オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void importTwTokuteisagyo(DBConnection conn, GetDataReflectMdbMessageBO mdbBo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        String userId = mdbBo.getUserId();
        TwTokuteisagyoInsertDAO insDao = new TwTokuteisagyoInsertDAO(userId);
        String csvName = mdbBo.getTokuteiCSVFileName();

        importTwTable(conn, insDao, csvName, mdbBo, "特定作業");

    }

    /**
     * <p>[概 要] 作業予定テーブルCSVからのデータをロードします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param mdbBo 非同期処理データ変更要求電文オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void importTwSguyotei(DBConnection conn, GetDataReflectMdbMessageBO mdbBo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        String userId = mdbBo.getUserId();

        TwSguyoteiInsertDAO insDao = new TwSguyoteiInsertDAO(userId);
        String csvName = mdbBo.getSguyoteiCSVFileName();
        importTwTable(conn, insDao, csvName, mdbBo, "作業予定");

    }

    /**
     * <p>[概 要] 業拡本体装置情報テーブルCSVからのデータをロードします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param mdbBo 非同期処理データ変更要求電文オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void importTwGyksoti(DBConnection conn, GetDataReflectMdbMessageBO mdbBo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        String userId = mdbBo.getUserId();

        TwGyksotiInsertDAO insDao = new TwGyksotiInsertDAO(userId);
        String csvName = mdbBo.getGyksotiCSVFileName();
        importTwTable(conn, insDao, csvName, mdbBo, "業拡本体装置情報");

    }


    /**
     * <p>[概 要] 耐用保持時間管理テーブルCSVからのデータをロードします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param mdbBo 非同期処理データ変更要求電文オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void importTwHojiKanri(DBConnection conn, GetDataReflectMdbMessageBO mdbBo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        String userId = mdbBo.getUserId();

        TwHojiKanriInsertDAO insDao = new TwHojiKanriInsertDAO(userId);
        String csvName = mdbBo.getHojiCSVFileName();
        importTwTable(conn, insDao, csvName, mdbBo, "耐用保持時間管理");

    }


    /**
     * <p>[概 要] 計測対象収容情報テーブルCSVからのデータをロードします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param mdbBo 非同期処理データ変更要求電文オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void importTwKskSettei(DBConnection conn, GetDataReflectMdbMessageBO mdbBo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        String userId = mdbBo.getUserId();

        TwKskSetteInsertDAO insDao = new TwKskSetteInsertDAO(userId);
        String csvName = mdbBo.getKskCSVFileName();
        importTwTable(conn, insDao, csvName, mdbBo, "計測対象収容情報");

    }

    /**
     * <p>[概 要]  蓄電池情報テーブルCSVからのデータをロードします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param mdbBo 非同期処理データ変更要求電文オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void importTwBattInfo(DBConnection conn, GetDataReflectMdbMessageBO mdbBo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        String userId = mdbBo.getUserId();

        TwBattInfoInsertDAO insDao = new TwBattInfoInsertDAO(userId);
        String csvName = mdbBo.getBattCSVFileName();
        importTwTable(conn, insDao, csvName, mdbBo, "蓄電池情報");

    }

    /**
     * <p>[概 要] 監視設備テーブルCSVからのデータをロードします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param mdbBo 非同期処理データ変更要求電文オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void importTwKansi(DBConnection conn, GetDataReflectMdbMessageBO mdbBo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        String userId = mdbBo.getUserId();

        TwKansiInsertDAO insDao = new TwKansiInsertDAO(userId);
        String csvName = mdbBo.getKanCSVFileName();
        importTwTable(conn, insDao, csvName, mdbBo, "監視設備");

    }

    /**
     * <p>[概 要] 装置・供給先対応テーブルCSVからのデータをロードします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param mdbBo 非同期処理データ変更要求電文オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void importTwSotiEnginei(DBConnection conn, GetDataReflectMdbMessageBO mdbBo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        String userId = mdbBo.getUserId();

        TwSotiEngineiDAO insDao = new TwSotiEngineiDAO(userId);
        String csvName = mdbBo.getSotiengCSVFileName();
        importTwTable(conn, insDao, csvName, mdbBo, "装置・エンジン情報");

    }

    /**
     * <p>[概 要] 装置情報テーブルCSVからのデータをロードします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param mdbBo 非同期処理データ変更要求電文オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void importTwSotiH(DBConnection conn, GetDataReflectMdbMessageBO mdbBo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        String userId = mdbBo.getUserId();
        TwSotiHInsertDAO insDao = new TwSotiHInsertDAO(userId);
        String csvName = mdbBo.getSotihCSVFileName();

        if (csvName != null) {
            ArrayList csvList = readCsvDocument(csvName);

            int allCnt = 0;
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
                    mdbBo.setCsvRowData(temp);
                    int count = insDao.insert(conn, mdbBo);
                    allCnt = allCnt + count;
                }
            }
            if (MHH.isDebug()) {
                MHH.debug("◇装置情報◇登録件数 = " + allCnt);
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("◇装置情報◇CSVファイルなし");
            }
        }
    }


    /**
     * <p>[概 要] 監視設備構成テーブルCSVからのデータをロードします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param mdbBo 非同期処理データ変更要求電文オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void importTwKansiKosei(DBConnection conn, GetDataReflectMdbMessageBO mdbBo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        String userId = mdbBo.getUserId();

        TwKansiKoseiInsertDAO insDao = new TwKansiKoseiInsertDAO(userId);
        String csvName = mdbBo.getKansiCSVFileName();
        importTwTable(conn, insDao, csvName, mdbBo, "監視設備構成");

    }


    /**
     * <p>[概 要] 地気テーブルCSVからのデータをロードします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param mdbBo 非同期処理データ変更要求電文オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void importTwTikiinfo(DBConnection conn, GetDataReflectMdbMessageBO mdbBo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        String userId = mdbBo.getUserId();

        TwTikiinfoInsertDAO insDao = new TwTikiinfoInsertDAO(userId);
        String csvName = mdbBo.getTikiCSVFileName();
        importTwTable(conn, insDao, csvName, mdbBo, "地気");

    }

    /**
     * <p>[概 要] 装置・供給先対応テーブルCSVからのデータをロードします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param mdbBo 非同期処理データ変更要求電文オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void importTwSotiKyokyu(DBConnection conn, GetDataReflectMdbMessageBO mdbBo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        String userId = mdbBo.getUserId();

        TwSotiKyokyuInsertDAO insDao = new TwSotiKyokyuInsertDAO(userId);
        String csvName = mdbBo.getSotiCSVFileName();
        importTwTable(conn, insDao, csvName, mdbBo, "装置・供給先対応");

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
 * $Log: GetDataImportBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
