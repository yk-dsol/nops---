package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.comreq.ComDataCreateMdbMessageBO;
import jp.co.ntt_f.ops.common.util.csv.CSVReader;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 共通データバージョン情報のデータをＷＫにロードするビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 松田 哲郎
 */
public final class VersionDataImportBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: VersionDataImportBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(VersionDataImportBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "共通データバージョン情報データＷＫロード機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public VersionDataImportBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理。</p>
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

        ComDataCreateMdbMessageBO req = (ComDataCreateMdbMessageBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        String userID = req.getUserId();

        DBConnection conn = null;
        try {
            conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            String comnVerCSVFileName = req.getComnVerCSVFileName();         // 共通データバージョン情報テーブルのＣＳＶファイルの名前

            if (MHH.isDebug()) {
                MHH.debug("@@@@@ 共通データバージョン情報テーブルのＣＳＶファイルの名前: " + comnVerCSVFileName + " @@@@@");
            }

            if (comnVerCSVFileName != null) {
                insTwComnVer(conn, comnVerCSVFileName, userID);       // 共通データバージョン情報テーブルにＣＳＶからのデータを追加します
            }

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (SQLException e) {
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
     * <p>[概 要] 共通データバージョン情報テーブルにＣＳＶからのデータを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param csvFileName ＣＳＶファイルの名前
     * @param userID 作成要求者ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insTwComnVer(DBConnection conn, String csvFileName, String userID)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        VersionDataImportDAO comnVerInsDao = new VersionDataImportDAO();
        ArrayList csvList = readCsvDocument(csvFileName);     // ＣＳＶファイルを読みます
        ComDataCreateMdbMessageBO reqMesBo = new ComDataCreateMdbMessageBO();
        if (MHH.isDebug()) {
            MHH.debug("＆＆＆＆＆＆＆＆＆ ＷＫ登録 START ＆＆＆＆＆＆＆＆＆");
        }
        for (int i = 0; i < csvList.size(); i++) {
            String[] row = (String[])csvList.get(i);
            reqMesBo.setCsvRowData(row);
            reqMesBo.setUserId(userID);

            int count = comnVerInsDao.insert(conn, reqMesBo);

            if (count == 1) {
                if (MHH.isDebug()) {
                    MHH.debug("＠＠＠OK : 共通データバージョン情報(Interfalse)");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("＊＊＊ERR : 共通データバージョン情報(Interfalse)");
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("＆＆＆＆＆＆＆＆＆ ＷＫ登録 END ＆＆＆＆＆＆＆＆＆");
        }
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
 * $Log: VersionDataImportBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
